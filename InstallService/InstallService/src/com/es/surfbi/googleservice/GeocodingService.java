/**
 * 
 */
package com.es.surfbi.googleservice;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.IPeopleDAO;
import com.es.surfbi.dao.ITerritoryDAO;
import com.es.surfbi.dao.jdbc.PeopleDAO;
import com.es.surfbi.dao.jdbc.TerritoryDAOImpl;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.exception.ErrorCode;
import com.es.surfbi.exception.GeocodingServiceException;
import com.es.surfbi.googleservice.bean.AddressBean;
import com.es.surfbi.googleservice.bean.DistanceBean;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;
import com.es.surfbi.util.SurfBIBase64;


/**
 * @author fcs-inc
 * 
 */
public class GeocodingService {
	
	private static final Logger log = LoggerFactory.getLogger(GeocodingService.class.getName());

	private static final GeocodingService instance = new GeocodingService();
	
	IPeopleDAO peopleDAO= DataAccessFactory.instance().getPeopleDAO();
	
	private HttpURLConnection httpConnection = null;
	private static String urlStringToQueryByAddress = "http://maps.googleapis.com/maps/api/geocode/xml?address=";
	private static String urlStringToQueryByLatiLongi = "http://maps.googleapis.com/maps/api/geocode/xml?latlng=";
	private static String urlStringToQueryCalculateDistanceBetweenTwoLocactions="https://maps.googleapis.com/maps/api/distancematrix/xml?origins=";
	private String addressString = null;
	private String responseXml = null;
	private static String clientString = "&client=gme-kloudgininc";
	
	private GeocodingService() {
		
	}
	
	public static GeocodingService instance()
	{
		return instance;
	}	
	
	/**
	 * 
	 * @param city
	 * @param state
	 * @return
	 * @throws GeocodingServiceException
	 */
	public List<AddressBean> getAddressByCity(String city, String state,int tenantId) throws GeocodingServiceException {
		
		try{
			peopleDAO.insertGoogleAPIUsageTracking(null, null, null, null, null, null,  city, state, "US", null, "GEOCODING",tenantId);
		}catch(Exception e){
			log.error("Exception occured in cacheGeocodingAPIHit", e);
		}
		
		log.debug("Entering getAddressByCity(String city, String state) method");
		List<AddressBean> addressList = null;
		try {
			addressString = constructUrlString(urlStringToQueryByAddress,null, null, city, state, "US",
					null,clientString);
			
			addressString = urlSigner(addressString);
			/*
			 * Invoke google API
			 */
			invokeGoogleGeocodingApi(urlStringToQueryByAddress, addressString);

			/*
			 * Parse the response XML and construct address elements
			 */
			GeocodeResponseParser geocodeResponseParser = new GeocodeResponseParser(
					responseXml);
			addressList = geocodeResponseParser.getAddressList();

		} catch (GeocodingServiceException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("Exception occurred", ex);
			throw new GeocodingServiceException(ErrorCode.ERR_DEFAULT_ERROR);
		}
		return addressList;
	}
	
	/**
	 * 
	 * @param latitude
	 * @param longitude
	 * @return
	 * @throws GeocodingServiceException
	 */
	public List<DistanceBean> getDistanceByCoordinates(double srclatitude, double srclongitude,double destlatitude, double destlongitude,int tenantId) throws GeocodingServiceException {
		
		try{
			peopleDAO.insertGoogleAPIUsageTracking(srclatitude+"", srclongitude+"", destlatitude+"", destlongitude+"", null, null,  null, null, null, null, "DISTANCEMATRIX",tenantId);
		}catch(Exception e){
			log.error("Exception occured in cacheGeocodingAPIHit", e);
		}
		
		List<DistanceBean> addressList = null;
		try {
			
			addressString = srclatitude + "," + srclongitude+"&destinations="+destlatitude+","+destlongitude+"&mode=driving&units=imperial";

			/*
			 * Invoke google API
			 */
			invokeGoogleGeocodingApi(urlStringToQueryCalculateDistanceBetweenTwoLocactions, addressString);

			/*
			 * Parse the response XML and construct address elements
			 */
			GeocodeResponseParser geocodeResponseParser = new GeocodeResponseParser(
					responseXml);
			addressList = geocodeResponseParser.getDistance();

		} catch (GeocodingServiceException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("Exception occurred", ex);
			throw new GeocodingServiceException(ErrorCode.ERR_DEFAULT_ERROR);
		}
		return addressList;
	}
	
	/**
	 * 
	 * @param zipCode
	 * @return
	 * @throws GeocodingServiceException
	 */
	public List<AddressBean> getAddressByZipCode(String zipCode,int tenantId) throws GeocodingServiceException {
		
		try{
			peopleDAO.insertGoogleAPIUsageTracking(null, null, null, null, null, null,  null, null, null, zipCode, "GEOCODING",tenantId);
		}catch(Exception e){
			log.error("Exception occured in cacheGeocodingAPIHit", e);
		}
		
		List<AddressBean> addressList = null;
		try {
			addressString = constructUrlString(urlStringToQueryByAddress, null, null, null, null, "", zipCode, clientString);

			addressString = urlSigner(urlStringToQueryByAddress+addressString);
			//System.out.println(addressString);
			/*
			 * Invoke google API
			 */
			invokeGoogleGeocodingApi(urlStringToQueryByAddress, addressString);

			/*
			 * Parse the response XML and construct address elements
			 */
			GeocodeResponseParser geocodeResponseParser = new GeocodeResponseParser(responseXml);
			addressList = geocodeResponseParser.getAddressList();

		} catch (GeocodingServiceException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("Exception occurred", ex);
			throw new GeocodingServiceException(ErrorCode.ERR_DEFAULT_ERROR);
		}
		return addressList;
	}
	
	/**
	 * 
	 * @param addressLine1
	 * @param addressLine2
	 * @param city
	 * @param state
	 * @param country
	 * @return
	 * @throws GeocodingServiceException
	 */
	public List<AddressBean> getAddressByCompleteAddress(String addressLine1, String addressLine2, String city, String state, String zipCode, String country,int tenantId) throws GeocodingServiceException {
		try{
			peopleDAO.insertGoogleAPIUsageTracking(null, null, null, null, addressLine1, addressLine2,  city, state, country, zipCode, "GEOCODING",tenantId);
		}catch(Exception e){
			log.error("Exception occured in cacheGeocodingAPIHit", e);
		}
		List<AddressBean> addressList = null;
		try {
			addressString = constructUrlString(urlStringToQueryByAddress, addressLine1, addressLine2,
					city, state, country, zipCode, clientString);
			
			addressString = urlSigner(addressString);
			/*
			 * Invoke google API
			 */
			invokeGoogleGeocodingApi(urlStringToQueryByAddress, addressString);

			/*
			 * Parse the response XML and construct address elements
			 */
			GeocodeResponseParser geocodeResponseParser = new GeocodeResponseParser(
					responseXml);
			addressList = geocodeResponseParser.getAddressList();

		} catch (GeocodingServiceException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("Exception occurred", ex);
			throw new GeocodingServiceException(ErrorCode.ERR_DEFAULT_ERROR);
		}
		return addressList;
	}
	
	
	/**
	 * 
	 * @param latitude
	 * @param longitude
	 * @return
	 * @throws GeocodingServiceException
	 */
	public List<AddressBean> getAddressByCoordinates(double latitude, double longitude,int tenantId) throws GeocodingServiceException {

		try{
			peopleDAO.insertGoogleAPIUsageTracking(latitude+"", longitude+"", null, null, null, null,  null, null, null, null, "GEOCODING",tenantId);
		}catch(Exception e){
			log.error("Exception occured in cacheGeocodingAPIHit", e);
		}
		List<AddressBean> addressList = null;
		try {
			addressString = latitude + "," + longitude;

			/*
			 * Invoke google API
			 */
			invokeGoogleGeocodingApi(urlStringToQueryByLatiLongi, addressString);

			/*
			 * Parse the response XML and construct address elements
			 */
			GeocodeResponseParser geocodeResponseParser = new GeocodeResponseParser(
					responseXml);
			addressList = geocodeResponseParser.getAddressList();

		} catch (GeocodingServiceException ex) {
			throw ex;
		} catch (Exception ex) {
			log.error("Exception occurred", ex);
			throw new GeocodingServiceException(ErrorCode.ERR_DEFAULT_ERROR);
		}
		return addressList;
	}
	
	/**
	 * 
	 */
	private String invokeGoogleGeocodingApi(String urlStringToQuery, String queryParams) throws GeocodingServiceException {
		
		BufferedReader reader = null;
		try {
			URL url = new URL( queryParams + "&sensor=false");
			System.out.println("URL : "+url.toString());
			//System.out.println("Url String::"+(urlStringToQuery + queryParams + "&sensor=false"));
			httpConnection = (HttpURLConnection) url.openConnection();
			httpConnection.setDoOutput(true);
			httpConnection.setDoInput(true);
			httpConnection.setAllowUserInteraction(false);
			httpConnection.setRequestMethod("GET");

			StringBuffer answer = new StringBuffer();
			reader = new BufferedReader(new InputStreamReader(
					httpConnection.getInputStream()));
			log.info("Before reading the data ");
			String line;

			while ((line = reader.readLine()) != null) {
				answer.append(line);
			}
			responseXml = answer.toString();
		} catch (Exception ex) {
			log.error("Exception occured while sending request", ex);
			throw new GeocodingServiceException(ErrorCode.ERR_DEFAULT_ERROR);
		}
		return responseXml;
	}

	private String constructUrlString(String baseURL,String addressLine1, String addressLine2, String city, String state, String country, String zipCode, String client) {
		
		StringBuffer finalQueryString = new StringBuffer();
		if (baseURL != null) {
			baseURL = baseURL.trim();
			if (baseURL.length() > 0) {
				baseURL = baseURL.replaceAll(" ", "+") + "+";
			}
		} else {
			baseURL = "";
		}
		if (addressLine1 != null) {
			addressLine1 = addressLine1.trim();
			if (addressLine1.length() > 0) {
				addressLine1 = addressLine1.replaceAll(" ", "+") + "+";
			}
		} else {
			addressLine1 = "";
		}
		if (addressLine2 != null) {
			addressLine2 = addressLine2.trim();
			if (addressLine2.length() > 0) {
				addressLine2 = addressLine2.replaceAll(" ", "+") + "+";
			}
		} else {
			addressLine2 = "";
		}
		if (city != null) {
			city = city.trim();
			if (city.length() > 0) {
				city = city.replaceAll(" ", "+") + "+";
			}
		} else {
			city = "";
		}
		if (state != null) {
			state = state.trim();
			if (state.length() > 0) {
				state = state.replaceAll(" ", "+") + "+";
			}
		} else {
			state = "";
		}
		if (country != null) {
			country = country.trim();
			if (country.length() > 0) {
				country = country.replaceAll(" ", "+") + "+";
			}
		} else {
			country = "";
		}
		if (zipCode != null) {
			zipCode = zipCode.trim();
			if (zipCode.length() > 0) {
				zipCode = getFormattedZipCodeAsString(zipCode);
				zipCode = zipCode.replaceAll(" ", "+") + "+";
			}
		} else {
			zipCode = "";
		}
		if (client != null) {
			client = client.trim();
			if (client.length() > 0) {
				client = client.replaceAll(" ", "+");
			}
		} else {
			client = "";
		}
		finalQueryString = finalQueryString.append(baseURL).append(addressLine1)
				.append(addressLine2).append(city).append(state).append(country)
				.append(zipCode).append(client);
		if (finalQueryString.toString().length() == 0) {
			return null;
		} else {
			return finalQueryString.toString();
		}
	}
	
	private static String getFormattedZipCodeAsString(String zipCode) {
		
		String formatedZipCode = zipCode+"";
		int length = (zipCode + "").length();
		if (length == 5) {
			return formatedZipCode;
		} else if (length < 5) {
			StringBuffer appendStr = new StringBuffer();
			for (int i = 0; i < (5 - length); i++) {
				appendStr = appendStr.append("0");
			}
			formatedZipCode = appendStr.toString() + zipCode;
			return formatedZipCode;
		}
		return formatedZipCode;
	}

	private static String urlSigner(String url) {
		try {
			String keyString = "6G0B-QxQzMSXTESJa3sJSPBVVr4=";//"I0sHB6_g1LcRSoZ4Ih6sn4aUCH4=";
			byte[] key;
			keyString = keyString.replace('-', '+');
			keyString = keyString.replace('_', '/');
			key = SurfBIBase64.decode(keyString);
			URL newURL = new URL(url);
			String request = signRequest(newURL.getPath(), newURL.getQuery(), key);
			request = newURL.getProtocol() + "://" + newURL.getHost() + request;
			return request;
		} catch (Exception ex) {

		}
		return null;
	}

	private static String signRequest(String path, String query, byte[] key) throws NoSuchAlgorithmException,
	InvalidKeyException, UnsupportedEncodingException, URISyntaxException {

		// Retrieve the proper URL components to sign
		String resource = path + '?' + query;

		// Get an HMAC-SHA1 signing key from the raw key bytes
		SecretKeySpec sha1Key = new SecretKeySpec(key, "HmacSHA1");

		// Get an HMAC-SHA1 Mac instance and initialize it with the HMAC-SHA1 key
		Mac mac = Mac.getInstance("HmacSHA1");
		mac.init(sha1Key);

		// compute the binary signature for the request
		byte[] sigBytes = mac.doFinal(resource.getBytes());

		// base 64 encode the binary signature
		String signature = SurfBIBase64.encode(sigBytes);

		// convert the signature to 'web safe' base 64
		signature = signature.replace('+', '-');
		signature = signature.replace('/', '_');

		return resource + "&signature=" + signature;
	}
}
