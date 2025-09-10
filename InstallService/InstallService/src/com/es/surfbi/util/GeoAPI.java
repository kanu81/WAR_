package com.es.surfbi.util;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

import javax.json.JsonArray;
import javax.json.JsonObject;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.es.surfbi.documents.LocationDocument;
import com.es.surfbi.enums.StatusCode;



public class GeoAPI {
  public static final String BASE_URL = "https://maps.googleapis" +
          ".com/maps/api/geocode/json";

  public static Client mClient = null;

  private static final Logger log	= LoggerFactory.getLogger(GeoAPI.class);

  public static LocationDocument getGeoCode(LocationDocument location, String tenantId) {
    if (location == null)
      return location;

    if (location.address1 == null) {
      throw new ESCloudException("Address1 field cannot be null",
              StatusCode.MISSING_MANDATORY_PARAMETER);
    }

    if (location.city == null) {
      throw new ESCloudException("City field cannot be null",
              StatusCode.MISSING_MANDATORY_PARAMETER);
    }

    if (location.state == null) {
      throw new ESCloudException("State field cannot be null",
              StatusCode.MISSING_MANDATORY_PARAMETER);
    }
    if (location.country == null) {
      throw new ESCloudException("Country field cannot be null",
              StatusCode.MISSING_MANDATORY_PARAMETER);
    }

    StringBuilder addressBuilder =  new StringBuilder();
    addressBuilder.append(location.address1 + ",");
    if (location.address2 != null)
      addressBuilder.append(location.address2 + ",");
    addressBuilder.append(location.city + ",");
    addressBuilder.append(location.state + ",");
    addressBuilder.append(location.country);
    if(location.zip != null)
      addressBuilder.append("," + location.zip);

    
      log.info("Looking up address: " + addressBuilder.toString());

    String encodedAddress = null;
    try {
      encodedAddress = URLEncoder.encode(addressBuilder.toString(),"utf-8");
    } catch(UnsupportedEncodingException e) {
      
        log.error(e.getStackTrace().toString());

      throw new ESCloudException("Caught UnsupportedEncodingException: " + e
              .toString(), StatusCode.FATAL_ERROR);
    }

    // call google API
    String url = BASE_URL + "?address=" + encodedAddress;

    JsonObject response = getHTTResponse(url, tenantId);

    if (response.getString("status").equals("OK") && response.containsKey
            ("results")) {
      JsonArray resultSet = response.getJsonArray("results");
      if (resultSet.size() == 1 ) {

        JsonObject result = resultSet.getJsonObject(0);
        if (result.containsKey("geometry")) {

          JsonObject geometry = result.getJsonObject("geometry");
          if (geometry.containsKey("location")) {
            JsonObject geoLocation = geometry.getJsonObject("location");
            if (geoLocation.containsKey("lat"))
              location.latitude = new Double(geoLocation.getJsonNumber("lat")
                      .toString());
            if (geoLocation.containsKey("lng"))
              location.longitude = new Double(geoLocation.getJsonNumber("lng")
                      .toString());
          }

           {
            log.info("lat: " + location.latitude
                + ", lng: " + location.longitude);
          }
        }
      }
    } else {
      
        log.info("Could not get response for http request");
    }

    return location;
   }

   private static JsonObject getHTTResponse(String url, String tenantId) {

     
       log.info("Sending HTTP request: " + url);

     if (mClient == null)
        mClient = ClientBuilder.newClient();

     Response response = mClient.target(url).request(MediaType
             .APPLICATION_JSON).get();
     if (response.getStatus() == Status.OK.getStatusCode()) {

     } else {
       
         log.error("Could not call Geo API: " + url + "\nResponse Code: "
                 + response.getStatus());
       return null;

     }

     String output = response.readEntity(String.class);
     
      log.info("Response:\n" + output);

     return DocumentFactory.createJsonFromString(output, tenantId);
   }

}
