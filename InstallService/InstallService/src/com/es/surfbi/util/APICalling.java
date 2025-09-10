package com.es.surfbi.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPInputStream;

import javax.json.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class APICalling {

	private static final Logger	log	= LoggerFactory.getLogger(APICalling.class);
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {

	}
	
	public static JsonObject callGETAPI(String resource, String tenantId, String tokenId) {
		return callGETAPI(resource, tenantId, false,tokenId);
	}
	public static JsonObject callGETAPI(String resource, String tenantId, Boolean gzip, String tokenId) {
		
		JsonObject opJson= null;
		try{
			Long startTime = System.currentTimeMillis();
		log.info( "Calling - "+resource+" with tokenId : "+tokenId);
		System.out.println("Calling - "+resource+" with tokenId : "+tokenId);
		URL url = new URL(resource);
		HttpURLConnection connection = (HttpURLConnection)url.openConnection();			
		connection.setDoOutput(true);
		connection.setDoInput(true);
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Accept", "application/json");
		connection.setInstanceFollowRedirects(false);
		connection.setRequestProperty("Content-Type", "application/json"); 
		connection.setRequestProperty("charset", "utf-8");
		connection.setRequestProperty("Accept-Encoding", "gzip");
		
		if(tokenId != null && tokenId.length() > 0) {
			connection.setRequestProperty("Authorization", "Bearer "+tokenId);
		}
		StringBuilder sb = new StringBuilder(); 
		
		int HttpResult =connection.getResponseCode(); 
		String output = "";
		log.info( "Response code from "+resource+" - "+HttpResult);
		System.out.println("Calling - "+resource+" with tokenId : "+tokenId);
		if(HttpResult ==HttpURLConnection.HTTP_OK){
			String contentEncoding = connection.getContentEncoding();
			log.info( "Content Encoding : "+contentEncoding);
			if("gzip".equalsIgnoreCase(contentEncoding)){
				log.info( "Response reading with GZIPInputStream");
				InputStreamReader isr = new InputStreamReader(new GZIPInputStream(connection.getInputStream()), "utf-8");
	            StringWriter sw = new StringWriter();
	            char[] chars = new char[1024];
	            for (int len; (len = isr.read(chars)) > 0; ) {
	                sw.write(chars, 0, len);
	            }
	            output = sw.toString();
	        } else {
	        	log.info( "Response reading with InputStreamReader");
	        	BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(),"utf-8"));  
	
				String line = null;  
	
				while ((line = br.readLine()) != null) {  
						sb.append(line + "\n");  
				}  
	
				br.close();  
				output = sb.toString();    
				// TenantLogger.info(""+tenantId, "Output : "+output);
	        }	
		}else if(HttpResult ==HttpURLConnection.HTTP_UNAUTHORIZED){
			
			log.error( "Session Expiry Message from API - "+connection.getResponseMessage());
			throw new ESCloudException("Session Expired. Please login again");
		}else{
			log.error( "Error Response Message from API - "+connection.getResponseMessage());
			throw new ESCloudException("Exception occurred in callGETAPI : "+"Error Response from the API");
		}  
		Long endTime = System.currentTimeMillis();
		log.info( "Time taken for the API call "+resource+" - "+ (endTime-startTime) + "ms");
		JsonObject json = DocumentFactory.createJsonFromString(output, tenantId);
		
	    if (json == null || !json.containsKey("output")) {
    	  log.error( "Missing ouput parameter in the json");
    	  return null;
	    }
    	opJson= json.getJsonObject("output");
    	//log.info( "JSON Response from "+resource+" - "+opJson.toString());
	} catch (ESCloudException e) {
		throw e;
	} catch (Exception e) {
		log.error( "Exception occurred in callGETAPI" + e.getMessage());
		e.printStackTrace();
		throw new ESCloudException("Exception occurred in callGETAPI" + e.getMessage());
	} 

	return opJson;
	}
	
	public static JsonObject callPOSTOrPUTAPI(String resource, String jsonPayload, String tenantId, String requestMethod, String tokenId) {
		
		JsonObject opJson= null;
		try{
			Long startTime = System.currentTimeMillis();
			log.info( "Calling - "+resource+" with tokenId : "+tokenId);
		log.info( "Payload : "+jsonPayload);
		URL url = new URL(resource);
		HttpURLConnection connection = (HttpURLConnection)url.openConnection();			
		connection.setDoOutput(true);
		connection.setDoInput(true);
		connection.setRequestMethod(requestMethod);
		connection.setRequestProperty("Accept", "application/json");
		connection.setInstanceFollowRedirects(false);
		connection.setRequestProperty("Content-Type", "application/json"); 
		connection.setRequestProperty("charset", "utf-8");
		if(jsonPayload != null)
			connection.setRequestProperty("Content-Length", "" + Integer.toString(jsonPayload.getBytes().length));
		if(tokenId != null && tokenId.length() > 0) {
			connection.setRequestProperty("Authorization", "Bearer "+tokenId);
		}
			
		if(jsonPayload != null){
			if(!"DELETE".equalsIgnoreCase(requestMethod)){
				connection.getOutputStream().write(jsonPayload.getBytes("utf-8"));
			
				connection.getOutputStream().flush();
			}
		}
		StringBuilder sb = new StringBuilder(); 
		
		int HttpResult =connection.getResponseCode(); 
		String output = "";
		
		if(HttpResult ==HttpURLConnection.HTTP_OK){

		    BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(),"utf-8"));  

		    String line = null;  

		    while ((line = br.readLine()) != null) {  
		    sb.append(line + "\n");  
		    }  

		    br.close();  
		    output = sb.toString();
//		    log.info( ""+sb.toString());  

		}else{
			log.info( connection.getResponseMessage());  
		}  
//		log.info( "JSON Response Code from "+resource+" - " + HttpResult + "- Response  : "+output);
		Long endTime = System.currentTimeMillis();
		log.info( "Time taken for the API call "+resource+" - "+ (endTime-startTime) + "ms");
		opJson = DocumentFactory.createJsonFromString(output, tenantId);
		
		   /* if (!json.containsKey("output")) {
		      if (log .isEnabledFor(Priority.ERROR))
		        log.error("Missing input parameter in the json");
		    }
	    	opJson= json.getJsonObject("output");*/
		//log.info( "JSON Response from "+resource+" - " + opJson.toString());
	} catch (Exception e) {
		log.error( "Exception occurred in callPOSTOrPUTAPI" + e.getMessage());
		e.printStackTrace();
		throw new ESCloudException("Exception occurred in callPOSTOrPUTAPI" + e.getMessage());
	} 

	return opJson;
	}
	public static String callCostGuardPOSTAPI(String resource, String tenantId, String requestMethod) {
		String outputString = "";
log.info( "Calling... - "+resource);
//		TenantLogger.info(tenantId, "Payload : "+queryParam);
		try {
			URL url = new URL( resource ); 
			HttpURLConnection connection = (HttpURLConnection)url.openConnection();	
			connection.setRequestMethod(requestMethod);
			connection.setRequestProperty("Accept", "application/json");
//			connection.setRequestProperty("Content-Type", "application/json"); 
			int HttpResult =connection.getResponseCode(); 
//			System.out.println("------------------HttpResult:"+HttpResult);
			BufferedReader in = null;
			InputStreamReader isr =  new InputStreamReader(connection.getInputStream());
			in = new BufferedReader(isr);
			String responseString = "";
			//Write the SOAP message response to a String.
			while ((responseString = in.readLine()) != null) {
				outputString =	outputString + responseString ;
			}
log.info("Final Output from costguard API::"+outputString);

			in.close();
			connection.disconnect();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return outputString;
		
	}
}
