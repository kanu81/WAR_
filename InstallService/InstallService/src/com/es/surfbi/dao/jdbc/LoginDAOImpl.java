package com.es.surfbi.dao.jdbc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.ILoginDAO;
import com.es.surfbi.dto.DataSourceDTO;
import com.es.surfbi.dto.MyAppDTO;
import com.es.surfbi.dto.PeopleDTO;
import com.es.surfbi.dto.UserDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.parsers.DataSourcesParser;
import com.es.surfbi.parsers.LoginParser;
import com.es.surfbi.parsers.MyAppsParser;
import com.es.surfbi.parsers.PeopleParser;
import com.es.surfbi.util.ClientHttpRequest;
import com.es.surfbi.util.SurfBIUtil;

public class LoginDAOImpl extends ABaseDAO implements ILoginDAO {

	private static final Logger log = LoggerFactory.getLogger(LoginDAOImpl.class.getName());

	public UserDTO authenticate(String uname, String pwd, String orgName, String timezone) throws DataAccessException 
	{
		log.info(" Entering LoginDAOImpl ---> authenticate ---> Username ---> "+ uname + " orgName ---> "+ orgName + " timezone ---> " + timezone );
		if (uname != null && uname.length() > 0 && pwd != null && pwd.length() > 0 && orgName != null && orgName.length() > 0) 
		{
			InputStream resp	=	null;

			try {
				//Encrypt the pwd before sending it to webservice
				String encryptedPwd = SurfBIUtil.encrypt(pwd); 
				String serverUrl = DataAccessFactory.instance().getServerUrl();
				if(timezone == null)
				{
					timezone = "";
				}
				String url	=	serverUrl+"services/LoginWebservice/authenticate";
				log.debug("Login url is : " + url + "?uname=" + uname+ "&orgName=" + orgName + "&timeZone=" + timezone);
				ClientHttpRequest req = new ClientHttpRequest(url);
				req.setParameter("uname", uname);
				req.setParameter("pwd", encryptedPwd);
				req.setParameter("orgName", orgName);
				req.setParameter("timeZone", timezone);

				resp = req.post();
				if(resp != null)
				{
					// send xml response to parser, it should return UserDTO

					SAXParserFactory parserFactory = SAXParserFactory.newInstance();
					SAXParser sp = parserFactory.newSAXParser();

					LoginParser loginParser = new LoginParser();
					sp.parse(resp, loginParser);
					UserDTO userDTO	=	loginParser.getUserDTO();
					log.debug("DAOs loaded: " + userDTO.getMessage());
					log.info(" Exiting LoginDAOImpl ---> authenticate ");
					return userDTO;
				}
				
			}catch(Exception e) {
				log.error("SocketException: "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
			finally {
				if (resp != null) {
					try {
						resp.close();
					} catch (IOException e) {
						log.error("Unable to close resp input streem : "+e.getMessage() +" " + Calendar.getInstance().getTime());
						throw new DataAccessException(e);
					}
				}
			}
		}
		log.info(" Exiting LoginDAOImpl ---> authenticate ");
		return null;
	}

	public String changePassword(String uname,String firstname,String lastname,String oldPassword,String newPassword, String orgName) throws DataAccessException 
	{
		log.info(" Entering LoginDAOImpl ---> changePassword ---> Username ---> "+ uname +" orgName ---> "+ orgName  );
		if (uname != null && uname.length() > 0 && firstname != null && firstname.length() > 0 && lastname != null && lastname.length() > 0  && oldPassword != null && oldPassword.length() > 0 && newPassword != null && newPassword.length() > 0) 
		{
			InputStream resp	=	null;
			
			try {
				
				String serverUrl = DataAccessFactory.instance().getServerUrl();
				String url	=	serverUrl+"/services/LoginWebservice/changeProfile";
				log.debug("Login url is : " + url + "?uname=" + uname+ "&orgName="+orgName+ "&firstname="+firstname+"&lastname="+lastname);
				ClientHttpRequest req = new ClientHttpRequest(url);
				req.setParameter("uname", uname);
				req.setParameter("firstname", firstname);
				req.setParameter("lastname", lastname);
				req.setParameter("oldPassword", SurfBIUtil.encrypt(oldPassword));
				req.setParameter("newPassword", SurfBIUtil.encrypt(newPassword));
				req.setParameter("orgName", orgName);
				
				resp = req.post();
				StringBuilder out =  new StringBuilder();
				try{
					BufferedReader br = new BufferedReader(new InputStreamReader(resp));
					String line;
					while ((line = br.readLine()) != null){
						out.append(line);
					}
					br.close();
				}catch(Exception e){
					e.printStackTrace();
					System.out.println(e.getMessage() +" " + Calendar.getInstance().getTime());
				}
				String response = out.toString();
				log.info(" Exiting LoginDAOImpl ---> changePassword");
				if(response.contains("true")){
					return "success";
				}else{
					return "fail";
				}				
				
			}catch(Exception e) {
				log.error("SocketException: "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
			finally {
				if (resp != null) {
					try {
						resp.close();
					} catch (IOException e) {
						log.error("Unable to close resp input streem : "+e.getMessage() +" " + Calendar.getInstance().getTime());
						throw new DataAccessException(e);
					}
				}
			}
		}
		log.info(" Exiting LoginDAOImpl ---> changePassword");
		return null;
	}

	@Override
	public List<MyAppDTO> getMyApps(String tokenId, String orgId, int userId) throws DataAccessException {
		log.info(" Entering LoginDAOImpl ---> getMyApps ---> userId ---> "+ userId +" tokenId ---> "+ tokenId + " orgId ---> "+ orgId);
		if (orgId != null && orgId.length() > 0 && userId > 0) 
		{
			InputStream resp	=	null;

			try {
				String serverUrl = DataAccessFactory.instance().getServerUrl();
				String url	=	serverUrl+"services/MetaDataService/getMyApps";
				log.debug("MyApps url is : " + url + "?orgId=" + orgId+ "&userId=" + userId);
				
				ClientHttpRequest req = new ClientHttpRequest(url);
				req.setHeader(tokenId);
				req.setParameter("orgId", orgId);
				req.setParameter("userId", userId);				

				resp = req.post();
				
				/*InputStreamReader is = new InputStreamReader(resp);
				
				BufferedReader br = new BufferedReader(is);
				
				String read = br.readLine();

				while(read != null) {
				    System.out.println(read);
				   
				    read =br.readLine();

				}*/
				
				
				
				if(resp != null)
				{
					// send xml response to parser, it should return List<MyAppDTO>

					SAXParserFactory parserFactory = SAXParserFactory.newInstance();
					SAXParser sp = parserFactory.newSAXParser();
					MyAppsParser myAppsParser = new MyAppsParser();
					sp.parse(resp, myAppsParser);
					List<MyAppDTO> myAppDTOs	=	myAppsParser.getMyApps();	
					for(MyAppDTO myapp : myAppDTOs)
					{
						System.out.println("Detail::"+myapp.getDetail());
					}
					log.info(" Exiting LoginDAOImpl ---> getMyApps "); 
					return myAppDTOs;
				}
				
			}catch(Exception e) {
				log.error("SocketException: "+e.getMessage() +" " + Calendar.getInstance().getTime());
				
			}
			finally {
				if (resp != null) {
					try {
						resp.close();
					} catch (IOException e) {
						log.error("Unable to close resp input streem : "+e.getMessage() +" " + Calendar.getInstance().getTime());
						throw new DataAccessException(e);
					}
				}
			}
		}
		log.info(" Exiting LoginDAOImpl ---> getMyApps ");
		return null;
	}
	
	/*private String convertStreamToString(java.io.InputStream is) {
	    java.util.Scanner s = new java.util.Scanner(is).useDelimiter("\\A");
	    return s.hasNext() ? s.next() : "";
	}*/
	
	
	public String createUser(String uname, String pwd, String firstName, String lastName, String installId,String status, String emailId, String[] roles,String sourceId,String type,String endDate) throws DataAccessException {
		log.info(" Entering LoginDAOImpl ---> createUser ");
		
		if (uname != null && uname.length() > 0 ) 
		{
			InputStream resp	=	null;
			
			try {
		
				String serverUrl = DataAccessFactory.instance().getServerUrl();
				String url	=	serverUrl+"services/LoginWebservice/createEsUser";
				log.debug("People url is : " + url + "?username="+uname+"&firstName="+firstName+"&lastName="+lastName+"&installId="+installId+"&status=Active&emailId="+emailId+"&authType=SAML&phoneNumber=&roleIds="+roles+"&sourceId="+sourceId);
				
				ClientHttpRequest req = new ClientHttpRequest(url);
				
				req.setParameter("username", uname);
				req.setParameter("firstName", firstName);
				req.setParameter("lastName", lastName);
				req.setParameter("installId", installId);
				req.setParameter("status", "Active");
				req.setParameter("emailId", emailId);
				if(roles != null && roles.length > 0)
				{
					for(String role : roles)
					{
						req.setParameter("roleNames", role.trim());
					}
				}else {
					req.setParameter("roleNames", "");
				}
				
				req.setParameter("type", type);
				if(endDate != null && !endDate.isEmpty()){
				req.setParameter("effectiveEndDate", endDate);
				}
				//	if(!"-11".equalsIgnoreCase(sourceId))
				if(pwd != null && !pwd.isEmpty()){
					req.setParameter("authType", "DEFAULT");
					pwd = SurfBIUtil.encrypt(pwd);
					req.setParameter("password", pwd);
				}
				else{
					req.setParameter("sourceId", sourceId.split(":`:")[0]);
					req.setParameter("authType", sourceId.split(":`:")[1]);
				}
				resp = req.post();
				if(resp != null)
				{
					// send xml response to parser, it should return UserDTO
					BufferedReader reader = new BufferedReader(new InputStreamReader(resp));
					StringBuilder out = new StringBuilder();
					String line;
					while ((line = reader.readLine()) != null) {
						out.append(line);
					}
					log.debug(out.toString());   //Prints the string content read from input stream
					reader.close();
					if(out.toString().contains("User Name Already Exist"))
					{
						log.info(" Exiting LoginDAOImpl ---> createUser ---> User Name Already Exist");
						return "User Name Already Exist";
					}
					if(out.toString().contains("Invalid Password. Password should have min 8 characters and maximum 15 characters, both numbers and letters, upper case/lower case,and one special character"))
					{
						log.info(" Exiting LoginDAOImpl ---> createUser ---> Invalid Password");
						return "Invalid Password. Password should have min 8 characters and maximum 15 characters, both numbers and letters, upper case/lower case,and one special character";
					}
				}
				
			}catch(Exception e) {
				log.error("SocketException: "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
				
			}
			finally {
				if (resp != null) {
					try {
						resp.close();
					} catch (IOException e) {
						log.error("Unable to close resp input streem : "+e.getMessage() +" " + Calendar.getInstance().getTime());
						throw new DataAccessException(e);
					}
				}
			}
		}
		log.info(" Exiting LoginDAOImpl ---> createUser ");
		return "success";
	}
	
	public static void main(String[] args) {
		try {
			
			PeopleDTO dto = new PeopleDTO();
			dto.setSsoid("lcraftchick");
			new LoginDAOImpl().getPeopleDetail(dto, 7);
			
		} catch (DataAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println(e.getMessage() +" " + Calendar.getInstance().getTime());
		}
	}

	@Override
	public List<DataSourceDTO> getDataSources(String tenantName)
			throws DataAccessException {
		log.info(" Entering LoginDAOImpl ---> getDataSources ");
		List<DataSourceDTO> dataSources = new ArrayList<DataSourceDTO>();
		if (tenantName != null && tenantName.length() > 0 ) 
		{
			InputStream resp	=	null;

			try {
				
				String serverUrl = DataAccessFactory.instance().getServerUrl();
				//String serverUrl = "http://localhost:8081/ESCloud/";
				String url	=	serverUrl+"services/LoginWebservice/getDataSourceList";
				log.debug("Login url is : " + url + "?tenantName="+tenantName);
				
				ClientHttpRequest req = new ClientHttpRequest(url);
				req.setParameter("tenantName", tenantName);
				
				resp = req.post();
				if(resp != null)
				{
				
					SAXParserFactory parserFactory = SAXParserFactory.newInstance();
					SAXParser sp = parserFactory.newSAXParser();

					DataSourcesParser loginParser = new DataSourcesParser();
					sp.parse(resp, loginParser);
					dataSources	=	loginParser.getDataSourceDTO();
					log.info(" Exiting LoginDAOImpl ---> getDataSources ");		        
			        return dataSources;
			    }
				
			}catch(Exception e) {
				log.error("SocketException: "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
				
			}
			finally {
				if (resp != null) {
					try {
						resp.close();
					} catch (IOException e) {
						log.error("Unable to close resp input streem : "+e.getMessage() +" " + Calendar.getInstance().getTime());
						throw new DataAccessException(e);
					}
				}
			}
		}
		log.info(" Exiting LoginDAOImpl ---> getDataSources ");
		return null;
	}
	
	

	@Override
	public PeopleDTO getPeopleDetail(PeopleDTO peopleDTO,int tenantId)throws DataAccessException 
	{		
		log.info(" Entering LoginDAOImpl ---> getPeopleDetail ");
		if (tenantId > 0 ) 
		{
			InputStream resp	=	null;
			PeopleDTO people = null;
			try {				
				String serverUrl = DataAccessFactory.instance().getServerUrl();				
				String url	=	serverUrl+"services/LoginWebservice/createEsUser";
									
				ClientHttpRequest req = new ClientHttpRequest(url);
				req.setParameter("username", peopleDTO.getSsoid());
				req.setParameter("installId", ""+tenantId);
				req.setParameter("roleIds", "");
				req.setParameter("roleNames", "");
				req.setParameter("type", "get");
				
				resp = req.post();
				if(resp != null)
				{
				
					SAXParserFactory parserFactory = SAXParserFactory.newInstance();
					SAXParser sp = parserFactory.newSAXParser();

					PeopleParser peopleParser = new PeopleParser();
					sp.parse(resp, peopleParser);
					
					
					people	=	peopleParser.getPeopleDTO();
					log.info(" Exiting LoginDAOImpl ---> getPeopleDetail ");
					return people;
			    }
				
			}catch(Exception e) {
				log.error("SocketException: "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
				
			}
			finally {
				if (resp != null) {
					try {
						resp.close();
					} catch (IOException e) {
						log.error("Unable to close resp input streem : "+e.getMessage() +" " + Calendar.getInstance().getTime());
						throw new DataAccessException(e);
					}
				}
			}
		}
		log.info(" Exiting LoginDAOImpl ---> getPeopleDetail ");
		return null;
	}

	

		

	
}
