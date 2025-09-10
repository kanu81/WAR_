package com.es.surfbi.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.zip.GZIPInputStream;

import javax.json.JsonObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.DataAccessFactory;



public class SessionTokenHandle {

	private static final SessionTokenHandle instance = new SessionTokenHandle();
	private static final Logger mLogger = LoggerFactory.getLogger(SessionTokenHandle.class.getName());

	private SessionTokenHandle() {

	}

	public static SessionTokenHandle instance() {
		return instance;
	}

	public synchronized JsonObject getTokenJson(String tenantName) {
		
		
			mLogger.info(">> inside getToken");
			String resource = DataAccessFactory.instance().getApiUrl() + "user/authenticate";
			//String resource = "https://internal-demopclone-api.kloudgin.com/kloudgin-fsmapi/" + "user/authenticate";

			String username = DataAccessFactory.instance().getUser();
			String password = DataAccessFactory.instance().getPassword();
			//String username = "kgapiesuser";
			//String password = "Welcome@135";
			String encoded = Base64.getEncoder().encodeToString(( username+":"+password).getBytes());
			Map<String, String> params = new HashMap<String, String>();
			params.put("tenant", tenantName);

			String paramsUrl = getParamsUrl(params);
			if (paramsUrl != null && paramsUrl.length() > 0) {
				resource += "?" + paramsUrl;
			}
			System.out.println(">> resource  - " + resource);
			JsonObject opJson = null;
		
			try {
				// mLogger.info( "Calling - "+resource);
				URL url = new URL(resource);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setDoOutput(true);
				connection.setDoInput(true);
				connection.setRequestMethod("GET");
				connection.setRequestProperty("Accept", "application/json");
				connection.setInstanceFollowRedirects(false);
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("charset", "utf-8");
				connection.setRequestProperty("Authorization","Basic "+encoded);
				StringBuilder sb = new StringBuilder();

				int HttpResult = connection.getResponseCode();
				String output = "";
				if(HttpResult ==HttpURLConnection.HTTP_OK){

					BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(),"utf-8"));  

					String line = null;  

					while ((line = br.readLine()) != null) {  
						sb.append(line + "\n");  
					}  

					br.close();  
					output = sb.toString();
					mLogger.info(""+sb.toString());  

				}else{
					mLogger.error("Error Response Message from API - "+connection.getResponseMessage());  
				}  
				JsonObject json = DocumentFactory.createJsonFromString(output,"0");
				mLogger.info( "json --------"+json);
				
				if (json == null || (!json.containsKey("output") && !json.containsKey("msg"))) {
					mLogger.error("Missing ouput parameter in the json");
				}else if(json != null && json.containsKey("access_token")){
					return json;
				}else{
					opJson= json.getJsonObject("msg");
				}
				
				if(opJson != null){
					mLogger.info( "JSON Response from "+resource+" - "+opJson.toString());
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		return opJson;
	}
	
/*	public synchronized User getSessionUser(String tenantName) {
			
			System.out.println(">> inside getSessionUser " + tenantName);
			String resource = DataAccessFactory.instance().getApiUrl() + "user/authenticate";

			String username = DataAccessFactory.instance().getUser();
			String password = DataAccessFactory.instance().getPassword();
			
			String sessionId=null;
			User user =null;
			
			String resource = SchedulerProperties.KG_API_URL + "user/authenticate";

			String username = SchedulerProperties.FSM_USER;
			String password = SchedulerProperties.FSM_PASSWORD;
			String tenantName = SchedulerProperties.FSM_TENANT;


			Map<String, String> params = new HashMap<String, String>();
			params.put("user", username);
			params.put("tenant", tenantName);

			String paramsUrl = getParamsUrl(params);
			if (paramsUrl != null && paramsUrl.length() > 0) {
				resource += "?" + paramsUrl;
			}
			// System.out.println(">> resource  - " + resource);
			JsonObject opJson = null;
			// User user = null;
			try {
				// mLogger.info( "Calling - "+resource);
				URL url = new URL(resource);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setDoOutput(true);
				connection.setDoInput(true);
				connection.setRequestMethod("GET");
				connection.setRequestProperty("Accept", "application/json");
				connection.setInstanceFollowRedirects(false);
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("charset", "utf-8");
				connection.setRequestProperty("kgpwd", password);
				StringBuilder sb = new StringBuilder();

				int HttpResult = connection.getResponseCode();
				String output = "";
				// System.out.println(">> HttpResult " + HttpResult);
				if (HttpResult == HttpURLConnection.HTTP_OK) {

					BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(), "utf-8"));

					String line = null;

					while ((line = br.readLine()) != null) {
						sb.append(line + "\n");
					}

					br.close();
					output = sb.toString();

				} else {
				}
				//JsonObject json = DocumentFactory.createJsonFromString(output, SchedulerProperties.KG_TENANT);

				JsonObject json = DocumentFactory.createJsonFromString(output, DataAccessFactory.instance().getTenantNumber());

				if (json == null || (!json.containsKey("output") && !json.containsKey("msg"))) {
				} else if (json.containsKey("msg") && !json.containsKey("output")) {
					opJson = json.getJsonArray("msg").getJsonObject(0);
				} else {
					opJson = json.getJsonObject("output");
				}
				if (opJson != null && opJson.containsKey("user")) {
					JsonObject userJson = opJson.getJsonObject("user");
					//	user = (User) DocumentFactory.createClassObjectFromJson(userJson, User.class,
					//	SchedulerProperties.KG_TENANT);
					user = (User) DocumentFactory.createClassObjectFromJson(userJson, User.class,
							DataAccessFactory.instance().getTenantNumber());
					// System.out.println(">> user.apiSessionId " + user.apiSessionId);
					if (user != null && user.apiSessionId != null) {
						sessionId = user.apiSessionId;
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

		// System.out.println(">> sessionId " + sessionId);
		return user;
	}*/
	
/*	public synchronized String getToken() {
			// System.out.println(">> inside getToken");
			//	String resource = SchedulerProperties.KG_API_URL + "batchprocess/GeoTabDailyReport";
			String resource = DataAccessFactory.instance().getApiUrl() + "batchprocess/GeoTabDailyReport";
			String token =null;
			String sessionId =null;
			String username = SchedulerProperties.FSM_USER;
			String password = SchedulerProperties.FSM_PASSWORD;
			String tenantName = SchedulerProperties.FSM_TENANT;

			Map<String, String> params = new HashMap<String, String>();
			params.put("user", username);
			params.put("tenant", tenantName);

			String paramsUrl = getParamsUrl(params);
			if (paramsUrl != null && paramsUrl.length() > 0) {
				resource += "?" + paramsUrl;
			}
			BatchProcessDocument batchProcessDocument = null;
			// System.out.println(">> resource  - " + resource);
			JsonObject opJson = null;
			User user = null;
			boolean isValidToken = false;
			try {
				// mLogger.info( "Calling - "+resource);
				URL url = new URL(resource);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setDoOutput(true);
				connection.setDoInput(true);
				connection.setRequestMethod("GET");
				connection.setRequestProperty("Accept", "application/json");
				connection.setInstanceFollowRedirects(false);
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("charset", "utf-8");
				connection.setRequestProperty("Accept-Encoding", "gzip");
				// connection.setRequestProperty("kgpwd", password);
				if(sessionId!=null){
					connection.setRequestProperty("Cookie", "JSESSIONID="+sessionId);
				}
				StringBuilder sb = new StringBuilder();

				int HttpResult = connection.getResponseCode();
				String output = "";
				// System.out.println(">>>> sessionId token HttpResult " + HttpResult);
				if (HttpResult == HttpURLConnection.HTTP_OK) {
					String contentEncoding = connection.getContentEncoding();
					// TenantLogger.debug(tenantId, "Content Encoding : " + contentEncoding);
					if ("gzip".equalsIgnoreCase(contentEncoding)) {
						// TenantLogger.debug(tenantId, "Response reading with
						// GZIPInputStream");
						InputStreamReader isr = new InputStreamReader(new GZIPInputStream(connection.getInputStream()),
								"utf-8");
						StringWriter sw = new StringWriter();
						char[] chars = new char[1024];
						for (int len; (len = isr.read(chars)) > 0;) {
							sw.write(chars, 0, len);
						}
						output = sw.toString();
					} else {
						// TenantLogger.debug(tenantId, "Response reading with
						// InputStreamReader");
						BufferedReader br = new BufferedReader(
								new InputStreamReader(connection.getInputStream(), "utf-8"));

						String line = null;

						while ((line = br.readLine()) != null) {
							sb.append(line + "\n");
						}

						br.close();
						output = sb.toString();
					}
				}else if(HttpResult ==HttpURLConnection.HTTP_UNAUTHORIZED){
					
					
					mLogger.info("Session Expiry Message from API - "+connection.getResponseMessage());
					throw new ESCloudException("Session Expired. Please login again");
				}else{
					
					mLogger.info("Error Response Message from API - "+connection.getResponseMessage());
					throw new ESCloudException("Exception occurred in callGETAPI : "+"Error Response from the API");
				}  
				System.out.println(">>>>\n\n\n\n sessionId token output " + output);
				//JsonObject json = DocumentFactory.createJsonFromString(output, SchedulerProperties.KG_TENANT);
				JsonObject json = DocumentFactory.createJsonFromString(output, DataAccessFactory.instance().getTenantNumber());
				System.out.println(">>>> sessionId token json " + json);

				if (json == null || (!json.containsKey("output") && !json.containsKey("msg"))) {
				} else if (json.containsKey("msg") && !json.containsKey("output")) {
					opJson = json.getJsonArray("msg").getJsonObject(0);
				} else {
					opJson = json.getJsonObject("output");
				}
				
				//	batchProcessDocument = (BatchProcessDocument) DocumentFactory.createClassObjectFromJson(opJson, BatchProcessDocument.class,
				//	SchedulerProperties.FSM_TENANT);
				batchProcessDocument = (BatchProcessDocument) DocumentFactory.createClassObjectFromJson(opJson, BatchProcessDocument.class,
						DataAccessFactory.instance().getTenantName());
				
				if(batchProcessDocument.userDefined.containsKey("expires_in") 
						&& batchProcessDocument.getUserDefined("expires_in") != null
						&& !"".equals(batchProcessDocument.getUserDefined("expires_in").toString())) {
					if(Long.parseLong(batchProcessDocument.getUserDefined("expires_in").toString()) - ISODate.nowAsDate().getTime() > 86400) {
						isValidToken = true;
					}
				}
				String tokenResource = ResourceURLs.geoTabTokenUrl;
				String userName = ResourceURLs.geoTabUserName;
				String password = ResourceURLs.geoTabPwd;
				
				Map<String, String> tokenMap = null;
				if(isValidToken && batchProcessDocument.userDefined.containsKey("access_token")) {
					token = batchProcessDocument.getUserDefined("access_token").toString();
				} else {
					if (tokenResource != null && userName != null && password != null) {
						// tokenMap = getToken(tokenResource, userName, password, config);
						
						//String sessionId = null;
						String expiresIn = null;
						String expires = null;
						String issued = null;
						// Map<String, String> tokenMap = new HashMap<String, String>();
						if (sessionId == null) {
							try {
								//TenantLogger.info(""+config.getTenantId(),"Calling - " + resource);
								URL url2 = new URL(resource);
								HttpURLConnection connection2 = (HttpURLConnection) url2.openConnection();
								connection2.setDoOutput(true);
								connection2.setDoInput(true);
								connection2.setRequestMethod("POST");
								connection2.setRequestProperty("Accept", "application/json");
								connection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
								connection2.setRequestProperty("charset", "utf-8");
								String urlParameters  = "grant_type=password&username="+userName+"&password="+password;
								byte[] postData       = urlParameters.getBytes( StandardCharsets.UTF_8 );
								int    postDataLength = postData.length;
								 
								if (postDataLength>0){
									connection2.setRequestProperty("Content-Length",	"" + postDataLength);
								}
								if (postData != null) {
									if (!"DELETE".equalsIgnoreCase("POST")) {
										connection2.getOutputStream().write(postData);
										connection2.getOutputStream().flush();
									}
								}
								StringBuilder sb2 = new StringBuilder();

								int HttpResult2 = connection2.getResponseCode();
								String output2 = "";
								mLogger.info("Response code from Token" + resource + " - " + HttpResult2);
								if (HttpResult2 == HttpURLConnection.HTTP_OK) {
									BufferedReader br2 = new BufferedReader(new InputStreamReader(connection2.getInputStream(), "utf-8"));
									String line = null;
									while ((line = br2.readLine()) != null) {
										sb2.append(line + "\n");
									}
									br2.close();
									output2 = sb2.toString();
								} else {
									
									mLogger.info(connection2.getResponseMessage());
									
									// return tokenMap;
								}
								JsonObject json2 = DocumentFactory.createJsonFromString(output2, "0");
								if (json2 == null || !json2.containsKey("access_token")) {
									//System.out.println("Missing ouput parameter in the json");
								} else if (json2.containsKey("access_token")) {
									sessionId = json2.get("access_token").toString();
									sessionId=sessionId.replace("\"", "");
									tokenMap.put("access_token", sessionId);
								}
								
								if (json2 == null || !json2.containsKey("expires_in")) {
									//System.out.println("Missing ouput parameter in the json");
								} else if (json2.containsKey("expires_in")) {
									expiresIn = json2.get("expires_in").toString();
									expiresIn=expiresIn.replace("\"", "");
									tokenMap.put("expires_in", expiresIn);
								}
								
								if (json2 == null || !json2.containsKey(".issued")) {
									//System.out.println("Missing ouput parameter in the json");
								} else if (json2.containsKey(".issued")) {
									issued = json2.get(".issued").toString();
									issued=issued.replace("\"", "");
									tokenMap.put("issued", issued);
								}
								
								if (json2 == null || !json2.containsKey(".expires")) {
									//System.out.println("Missing ouput parameter in the json");
								} else if (json2.containsKey(".expires")) {
									expires = json2.get(".expires").toString();
									expires=expires.replace("\"", "");
									tokenMap.put("expires", expires);
								}
							} catch (Exception e) {
								e.printStackTrace();
								throw new ESCloudException("Exception occurred in callPOSTOrPUTAPI" + e.getMessage());
							}

						}
						//return tokenMap;
						
					} else {
						
						mLogger.info("Unable to fetch the token");
					}
					
					if(tokenMap != null && tokenMap.containsKey("access_token")) {
						token = tokenMap.get("access_token");
					}
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}

		// System.out.println(">>>> sessionId token " + token);
		return token;
	}*/

	/*
	 * public static void setToken(){
	 * 
	 * sessionId = "";
	 * 
	 * }
	 */
	/*public static void resetToken() {
		sessionId = null;
	}
	public static void resetSessionUser() {
		user = null;
	}
*/
	public static String getParamsUrl(Map<String, String> params) {
		String paramsUrl = "";
		if (params != null && params.size() > 0) {
			Iterator it = params.entrySet().iterator();
			for (Entry<String, String> e : params.entrySet()) {
				paramsUrl += e.getKey() + "=" + e.getValue() + "&";
			}
			paramsUrl = paramsUrl.substring(0, paramsUrl.length() - 1);
		}
		return paramsUrl;
	}
	
	
	public synchronized String getToken(String tenantName) {
		String token = null;
		
		mLogger.info(">> inside getToken");
		String resource = DataAccessFactory.instance().getApiUrl() + "user/authenticate";
		//String resource = "https://internal-demopclone-api.kloudgin.com/kloudgin-fsmapi/" + "user/authenticate";

		String username = DataAccessFactory.instance().getFSM_USER_NAME();
		String password = DataAccessFactory.instance().getFSM_PASSWORD();
		String encoded = Base64.getEncoder().encodeToString(( username+":"+password).getBytes());
		Map<String, String> params = new HashMap<String, String>();
		params.put("tenant", tenantName);

		String paramsUrl = getParamsUrl(params);
		if (paramsUrl != null && paramsUrl.length() > 0) {
			resource += "?" + paramsUrl;
		}
		System.out.println(">> resource  - " + resource);
		JsonObject opJson = null;
	
		try {
			// mLogger.info( "Calling - "+resource);
			URL url = new URL(resource);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setDoOutput(true);
			connection.setDoInput(true);
			connection.setRequestMethod("GET");
			connection.setRequestProperty("Accept", "application/json");
			connection.setInstanceFollowRedirects(false);
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("charset", "utf-8");
			connection.setRequestProperty("Authorization","Basic "+encoded);
			StringBuilder sb = new StringBuilder();

			int HttpResult = connection.getResponseCode();
			String output = "";
			if(HttpResult ==HttpURLConnection.HTTP_OK){

				BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(),"utf-8"));  

				String line = null;  

				while ((line = br.readLine()) != null) {  
					sb.append(line + "\n");  
				}  

				br.close();  
				output = sb.toString();
				mLogger.info(""+sb.toString());  

			}else{
				mLogger.error("Error Response Message from API - "+connection.getResponseMessage());  
			}  
			JsonObject json = DocumentFactory.createJsonFromString(output,"0");
			mLogger.info( "json --------"+json);
			
			 if(json != null && json.containsKey("access_token")){
				token = json.getString("access_token");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	return token;
}

}
