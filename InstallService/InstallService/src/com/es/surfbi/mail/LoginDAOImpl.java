package com.es.surfbi.mail;



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.ILoginDAO;

import com.es.surfbi.dto.UserDTO;

import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.exception.ErrorCode;

import com.es.surfbi.parsers.LoginParser;
import com.es.surfbi.util.ClientHttpRequest;
import com.es.surfbi.util.SurfBIUtil;

public class LoginDAOImpl {
      
	private static final Logger log = LoggerFactory.getLogger(LoginDAOImpl.class.getName());

	public com.es.surfbi.mail.UserDTO authenticate(String uname, String pwd, String orgName, String timezone, String ip,List<String> deviceDetails,String internalIp,String currentLat,String currentLong,String deviceId) throws DataAccessException {
    log.info(">> authenticate " + orgName);
    System.out.println(">> authenticate " + orgName);
	String setCookieHeader=null;
    
	if (uname != null && uname.length() > 0 && pwd != null && pwd.length() > 0 && orgName != null && orgName.length() > 0) 
	{
		InputStream resp	=	null;
	
	
		try {
			//Encrypt the pwd before sending it to webservice
			//String encryptedPwd = SurfBIUtil.encrypt(pwd);
			//String serverUrl = DataAccessFactory.instance().getProfileUrl();
			//String appVersion = DataAccessFactory.instance().getApp_version();
//			if(appVersion != null && appVersion.indexOf("(") > -1){
//				appVersion = appVersion.replace("(", ".");	
//			}
//			if(appVersion != null && appVersion.indexOf(")") > -1){
//				appVersion = appVersion.replace(")", "");	
//			}	
//			String deviceModel = SurfBIUtil.getDeviceModelFromUserAgent(deviceDetails);
//			if(timezone == null)
//			{
//				timezone = "";
//			}
			if(internalIp == null){
				internalIp = "";
			}
			if(currentLat == null){
				currentLat = "";
			}
			if(currentLong == null){
				currentLong = "";
			}
			if(deviceId == null){
				deviceId = "";
			}
			
			String password= DataAccessFactory.instance().getFSM_PASSWORD();
			System.out.println(">> authenticate password " + password);
			String userName = DataAccessFactory.instance().getFSM_USER_NAME();
			System.out.println(">> authenticate userName " + userName);
			String encoded = Base64.getEncoder().encodeToString(( userName+":"+password).getBytes());
			System.out.println(">> authenticate encoded " + encoded);
			String urlTest = DataAccessFactory.instance().getLOGIN_URL();
			System.out.println(">> authenticate urlTest " + urlTest);
			
			
			String url = DataAccessFactory.instance().getLOGIN_URL();
			System.out.println(">> authenticate url " + url);
			ClientHttpRequest req = new ClientHttpRequest(url);
			//req.setParameter("uname", "kgapiesuser");
			//req.setParameter("pwd", encryptedPwd);*/
			req.setAuthorization(encoded);
			req.setParameter("orgName", orgName);
			req.setParameter("timeZone", "America/Los_Angeles");
			req.setParameter("appVersion","KG-Master");
			req.setParameter("ipAddress", "0:0:0:0:0:0:0:1");
			req.setParameter("latitude","17.4508313");
			req.setParameter("longitude","78.3785231");
			req.setParameter("internalIpAddress","192.168.8.254");
			req.setParameter("osVersion","Windows 10");
			req.setParameter("deviceModel","Chrome 72.0.3626.121");
			req.setParameter("deviceId", deviceId);
			resp = req.post();
			//get the set-cookie header from response headers :saisri
			Map<String, List<String>> headersMap = req.getHeadersMap();
			if(headersMap.containsKey("Set-Cookie"))
			{
			 setCookieHeader=headersMap.get("Set-Cookie").toString();
			 setCookieHeader=setCookieHeader.substring(1, setCookieHeader.length()-1);
			}
			else
			{
				setCookieHeader=null;
			}
			       
			if(resp != null)
			{
				/*StringWriter writer = new StringWriter();
				IOUtils.copy(resp, writer,"UTF-8");
				String theString = writer.toString();
				System.out.println("the String:::"+theString);*/
				// send xml response to parser, it should return UserDTO

				SAXParserFactory parserFactory = SAXParserFactory.newInstance();
				SAXParser sp = parserFactory.newSAXParser();

				com.es.surfbi.mail.LoginParser loginParser = new com.es.surfbi.mail.LoginParser();
				sp.parse(resp, loginParser);
				com.es.surfbi.mail.UserDTO userDTO	=	loginParser.getUserDTO();
				//userDTO.setCookie(setCookieHeader);
				//userDTO.setEstokenId(userDTO.getSession_id());
			
//				if (log.isDebugEnabled()){
//					log.debug("userDTO.getMessage(): " + userDTO.getMessage());
//					log.debug("userDTO.getErrorCode(): " + userDTO.getErrorCode());
//					log.debug("userDTO.getSession_id(): " + userDTO.getSession_id());
//					log.debug("userDTO.getFsmSession_id(): " + userDTO.getToken());
//				}
				log.info("<< authenticate");
				return userDTO;
			}
			
		}catch(Exception e) {
			log.error("SocketException: "+e.getMessage());
			
		}
		finally {
			if (resp != null) {
				try {
					resp.close();
				} catch (IOException e) {
					log.error("Unable to close resp input streem : "+e.getMessage());
					throw new DataAccessException(e);
				}
			}
		}
	}

	return null;
}
 public static void main(String[] args) {
	LoginDAOImpl logindaoimpl = new LoginDAOImpl();
	List<String> list = new ArrayList<>();
	list.add("a");
	try {
		com.es.surfbi.mail.UserDTO userDTO = logindaoimpl.authenticate("a", "a", "a", "a", "a", list,"a", "a", "a", "a");
		
		System.out.println(userDTO.getFsmApiUrl());
		System.out.println(userDTO.getInstallId());
	} catch (DataAccessException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}

}
