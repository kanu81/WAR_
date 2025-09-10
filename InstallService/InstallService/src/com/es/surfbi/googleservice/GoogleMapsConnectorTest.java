package com.es.surfbi.googleservice;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.googleservice.bean.DistanceBean;

public class GoogleMapsConnectorTest {
	
	private static final Logger log = LoggerFactory.getLogger(GoogleMapsConnectorTest.class.getName());
	private HttpURLConnection httpConnection = null;
	private static String urlString = "http://maps.googleapis.com/maps/api/geocode/xml?address=";// 
	//private static String urlString = "http://maps.googleapis.com/maps/api/geocode/xml?latlng=";//
	
	public static void main(String[] args) {
		try {
			//GoogleMapsConnectorTest connect = new GoogleMapsConnectorTest();
			GeocodingService service = GeocodingService.instance();
			
			///String response = connect.invoke("INDIA+500090");
			//String response = connect.invoke("LINE1+LINE2+CA"); 
//			String response = connect.invoke("3500+Granada+Ave,+Santa+Clara,+CA+95054"); 
			//System.out.println("response xml::"+response);
			//GeocodeResponseParser parser = new GeocodeResponseParser(response);
			//parser.getAddressList();
			//List<AddressBean> listAdd = service.getAddressByZipCode("500090");
			List<DistanceBean> listAdd = service.getDistanceByCoordinates(32.4966756, -92.06500999, 32.39948723, -90.13309338,5);
			/*for (AddressBean addressBean : listAdd) {
				System.out.println(addressBean.getCity() + " = "+addressBean.getCountry());
			}
			*/
			
		} catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public String invoke(String completeAddressLine) {
		
		String responseXml = null;
		PrintWriter pw = null;
		BufferedReader reader = null;
		try {
			URL url = new URL(urlString + completeAddressLine + "&sensor=true");
			httpConnection = (HttpURLConnection)url.openConnection();
			httpConnection.setDoOutput(true);
			httpConnection.setDoInput(true);
			httpConnection.setAllowUserInteraction(false);
			httpConnection.setRequestMethod("GET");

			pw = new PrintWriter(httpConnection.getOutputStream());
			StringBuffer answer = new StringBuffer();
			reader = new BufferedReader(new InputStreamReader(httpConnection
					.getInputStream()));
			log.info("Before reading the data ");
			String line;

			while ((line = reader.readLine()) != null) {
				answer.append(line);
			}
			responseXml = answer.toString();
		} catch(Exception ex) {
			
		}		
		return responseXml;		
	}
}
 