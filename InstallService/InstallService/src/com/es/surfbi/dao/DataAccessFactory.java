package com.es.surfbi.dao;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.servlet.ServletContext;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.IArchwayDAO;
import com.es.surfbi.dao.impl.ArchwayDAOImpl;
import com.es.surfbi.dao.impl.BoxDAOImpl;
import com.es.surfbi.dao.impl.CrewDAOImpl;
import com.es.surfbi.dao.jdbc.InteractivesDAOImpl;
import com.es.surfbi.dao.jdbc.LoginDAOImpl;
import com.es.surfbi.dao.jdbc.PeopleDAO;
import com.es.surfbi.dao.jdbc.ProductHierarchyDAOImpl;
import com.es.surfbi.dao.jdbc.ProjectDAOImpl;
import com.es.surfbi.dao.jdbc.StoresDAOImpl;
import com.es.surfbi.dao.jdbc.SurveyDAO;
import com.es.surfbi.dao.jdbc.TagDAOImpl;
import com.es.surfbi.dao.jdbc.TemplateDAO;
import com.es.surfbi.dao.jdbc.TerritoryDAOImpl;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.QueriesConfigHandler;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;

public class DataAccessFactory {

	private static final Logger log = LoggerFactory.getLogger(DataAccessFactory.class.getName());
	private static final DataAccessFactory instance = new DataAccessFactory();
	private QueriesConfigHandler queriesConfig;
	
	public static final String ROAMADMIN_DB_TYPE_DEFAULT = "MySQL";
	public static final String ROAMADMIN_DB_TYPE_MSSQL = "MSSQL";
	public static final String ROAMADMIN_DB_TYPE_ORACLE = "Oracle";
	
	private static final String ESCLOUD_SERVER_URL = "ESCLOUD_SERVER_URL";
	private static final String DEFAULT_TENANT = "DEFAULT_TENANT";
	private static final String SURFBI_BOX_APP_KEY = "SURFBI_BOX_APP_KEY";
	private static final String SURFBI_BOX_AUTH_SECRET = "SURFBI_BOX_AUTH_SECRET";
	private static final String ESCLOUD_REDIRECT_URL = "ESCLOUD_REDIRECT_URL";
	private static final String BOX_ENABLE = "BOX_ENABLE";
	private static final String ARCHWAY_URL = "ARCHWAY_URL";
	private static final String FTP_SERVER_ADDRESS = "FTP_SERVER_ADDRESS";
	private static final String FTP_USER_ID = "FTP_USER_ID";
	private static final String FTP_PASSWORD = "FTP_PASSWORD";
	private  static final String FSM_USER_NAME_PROP = "FSM_USER_NAME";
	private  static final String FSM_PASSWORD_PROP = "FSM_PASSWORD";
	private  static final String LOGIN_URL_PROP = "LOGIN_URL";
	private  static final String ONE_TIME_URL_PROP = "ONE_TIME_URL";
	private  static final String API_URL = "API_URL";
	private  static final String TENANT_DETAILS_PROP = "TENANT_DETAILS";
	//private  static final String PASS_WORD = "FSM_PASSWORD";
	//private  static final String USER_NAME = "FSM_USER_NAME";
	private String apiUrl = null;
	private String user = null;
	private String password = null;
	private ServletContext context = null;	
	private String contextPath = null;
	private Properties props = new Properties();
	private Properties hostTenantProps = new Properties();	
	
	private String dbType 		= 	null;
	private String serverUrl 	= 	null;	
	private String defaultTenant= 	"";	
	private String boxApiKey	=	"";
	private String boxSecretKey	=	"";
	private String boxRedirect	=	"";
	private String enableBox	=	"";
	private String archwayUrl 	= 	"";
	private String defTenant = "";
	private String FTPServerURL = null;
	private String FTPUserId = null;
	private String FTPUserPassword = null;
	
	private String FSM_USER_NAME = null;
	private String FSM_PASSWORD = null;
	private String LOGIN_URL = null;
	private String ONE_TIME_URL = null;
	private String tenantDetails = null;
	
	public String getFSM_USER_NAME() {
		return FSM_USER_NAME;
	}

	public void setFSM_USER_NAME(String fSM_USER_NAME) {
		FSM_USER_NAME = fSM_USER_NAME;
	}

	public String getFSM_PASSWORD() {
		return FSM_PASSWORD;
	}

	public void setFSM_PASSWORD(String fSM_PASSWORD) {
		FSM_PASSWORD = fSM_PASSWORD;
	}

	public String getLOGIN_URL() {
		return LOGIN_URL;
	}

	public void setLOGIN_URL(String lOGIN_URL) {
		LOGIN_URL = lOGIN_URL;
	}

	public String getONE_TIME_URL() {
		return ONE_TIME_URL;
	}

	public void setONE_TIME_URL(String oNE_TIME_URL) {
		ONE_TIME_URL = oNE_TIME_URL;
	}

	
	
	public static Map<Integer, Map<String,String>> roamBusinessRuleMap = new HashMap<Integer, Map<String,String>>();
	
	private DataAccessFactory() {
		
	}
	
	public void initProperties()
	{	
		loadProperties();
		
		loadHostTenantMappingProperties();
			
		if(props != null && props.size() > 0)
		{	
			if(props.getProperty(ESCLOUD_SERVER_URL) != null)
			{
				String tempServerUrl = props.getProperty(ESCLOUD_SERVER_URL).trim();
				if(tempServerUrl.endsWith("/"))
					setServerUrl(tempServerUrl);
				else
					setServerUrl(tempServerUrl+"/");
			}
			
			if(props.getProperty(DEFAULT_TENANT) != null)
			{
				setDefaultTenant(props.getProperty(DEFAULT_TENANT).trim());
			}
			
			if(props.getProperty(SURFBI_BOX_APP_KEY) != null)
			{
				setBoxApiKey(props.getProperty(SURFBI_BOX_APP_KEY).trim());
			}
			
			if(props.getProperty(SURFBI_BOX_AUTH_SECRET) != null)
			{
				setBoxSecretKey(props.getProperty(SURFBI_BOX_AUTH_SECRET).trim());
			}
			
			if(props.getProperty(ESCLOUD_REDIRECT_URL) != null)
			{
				setBoxRedirect(props.getProperty(ESCLOUD_REDIRECT_URL).trim());
			}
			
			if(props.getProperty(BOX_ENABLE) != null)
			{
				setEnableBox(props.getProperty(BOX_ENABLE).trim());
			}
			
			if(props.getProperty(ARCHWAY_URL) != null)
			{
				setArchwayUrl(props.getProperty(ARCHWAY_URL).trim());
			}
			
			if(props.getProperty(DEFAULT_TENANT) != null)
			{
				defTenant = props.getProperty(DEFAULT_TENANT).trim();
			}
			
			if(props.getProperty(FTP_SERVER_ADDRESS) != null)
			{
				setFTPServerURL(props.getProperty(FTP_SERVER_ADDRESS).trim());
			}
			
			if(props.getProperty(FTP_USER_ID) != null)
			{
				setFTPUserId(props.getProperty(FTP_USER_ID).trim());
			}
			
			if(props.getProperty(FTP_PASSWORD) != null)
			{
				setFTPUserPassword(props.getProperty(FTP_PASSWORD).trim());
			}
			
			if(props.getProperty(FSM_USER_NAME_PROP) != null)
			{
				setFSM_USER_NAME(props.getProperty(FSM_USER_NAME_PROP).trim());
			}
			
			if(props.getProperty(FSM_PASSWORD_PROP) != null)
			{
				setFSM_PASSWORD(props.getProperty(FSM_PASSWORD_PROP).trim());
			}
			
			if(props.getProperty(LOGIN_URL_PROP) != null)
			{
				setLOGIN_URL(props.getProperty(LOGIN_URL_PROP).trim());
			}
			
			if(props.getProperty(ONE_TIME_URL_PROP) != null)
			{
				setONE_TIME_URL(props.getProperty(ONE_TIME_URL_PROP).trim());
			}
			if(props.getProperty(API_URL) != null)
			{
				setApiUrl(props.getProperty(API_URL).trim());
			}
			if(props.getProperty(API_URL) != null)
			{
				setApiUrl(props.getProperty(API_URL).trim());
			}
			if(props.getProperty(TENANT_DETAILS_PROP) != null)
			{
				setTenantDetails(props.getProperty(TENANT_DETAILS_PROP).trim());
			}
		}
		
		loadQueries();
	}
	
	private void loadHostTenantMappingProperties() 
	{
		InputStream stream = null;
		
		if(getContextPath() != null)
		{			
			File propsFile = new File(getContextPath()+"/conf/HostTenantMapping.properties");			
			try {
				stream = new FileInputStream(propsFile);
			} catch (FileNotFoundException e) {				
				System.out.println(e.getMessage());
			}			
		}		
		
	    if (stream == null) 
	    {
			// Old implementation			
			 stream = DataAccessFactory.class.getClassLoader().getResourceAsStream("../conf/HostTenantMapping.properties");
			 
			 if(stream==null)
			 {
			   stream=DataAccessFactory.class.getResourceAsStream("../../../../../conf/HostTenantMapping.properties");	 
			 }
			
			 // for weblogic support
			 if (stream == null) {
			    	stream = DataAccessFactory.class.getResourceAsStream("../../../../HostTenantMappingHostTenantMapping.properties");
			 }		
	    }
	    
		if(stream != null)
		{
			try {
				hostTenantProps.load(stream);
			} catch (IOException e) {
				log.error("Unable to load the HostTenantMapping.properties file", e);
			}
		}		
	}

	private void loadRoamBusinessRuleTables() 
	{
		String sqlQuery = "SELECT install_id, token, value FROM SCEA_ES_BUSINESS_RULES";
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			con = ConnectionManager.instance().getConnection();
			stmt = con.createStatement();
			rs = stmt.executeQuery(sqlQuery);
			Map<String, String> rulesMap = null;

			while(rs.next())
			{
				Integer installId = rs.getInt("install_id");
				if(roamBusinessRuleMap.containsKey(installId))
				{
					rulesMap = roamBusinessRuleMap.get(installId);
				}else {
					rulesMap = new HashMap<String, String>();
				}

				rulesMap.put(rs.getString("token"), rs.getString("value"));
				roamBusinessRuleMap.put(installId, rulesMap);
			}
		} catch (SQLException e) { 
			System.out.println("Unable to execute the query - loadRoamBusinessRuleTables" + e.getMessage());
		} catch (DataAccessException e) {
			System.out.println("Unable to get connection object - loadRoamBusinessRuleTables" + e.getMessage());    
		} catch(Exception e) {
			System.out.println("Exception occured - loadRoamBusinessRuleTables" + e.getMessage());
		} finally {
			try {
				ConnectionManager.instance().cleanUp(rs, stmt, con);
			} catch (DataAccessException e) {
				System.out.println("Unable to close connection object - loadRoamBusinessRuleTables" + e.getMessage());    
			}
		}
	}

	private void loadProperties() 
	{
		InputStream stream = null;		
		
		if(getServletContext() != null)
		{				
			stream = getServletContext().getResourceAsStream("/WEB-INF/conf/InstallService.properties");
		}
		
		/*if(getContextPath() != null)
		{			
			File propsFile = new File(getContextPath()+"/conf/ESCloudWeb.properties");			
			try {
				stream = new FileInputStream(propsFile);
			} catch (FileNotFoundException e) {				
				System.out.println(e.getMessage());
			}			
		}		
		
	    if (stream == null) 
	    {
			// Old implementation			
			 stream = DataAccessFactory.class.getClassLoader().getResourceAsStream("../conf/ESCloudWeb.properties");
			 
			 if(stream==null)
			 {
			   stream=DataAccessFactory.class.getResourceAsStream("../../../../../conf/ESCloudWeb.properties");	 
			 }
			
			 // for weblogic support
			 if (stream == null) {
			    	stream = DataAccessFactory.class.getResourceAsStream("../../../../ESCloudWeb.properties");
			 }		
	    }*/
	    
		if(stream != null)
		{
			try {
				props.load(stream);
			} catch (IOException e) {
				log.error("Unable to load the ESCloudWeb.properties file", e);
			}
		}		
	}

	private void loadQueries() 
	{
		try {			
			InputStream stream = null;
			
			stream = DataAccessFactory.class.getResourceAsStream("queries.xml");
			SAXParserFactory parserFactory = SAXParserFactory.newInstance();
			SAXParser sp = parserFactory.newSAXParser();

			queriesConfig = new QueriesConfigHandler();
			sp.parse(stream, queriesConfig);
			log.debug("DAOs loaded: " + queriesConfig.mDAOs);
//			System.out.println("DAOs loaded: " + queriesConfig.mDAOs);
		} catch (Exception e) {
			log.error("Unable to parse the queries.xml file", e);
		}
	}

	public static DataAccessFactory instance() {
		return instance;
	}

	public ILoginDAO getLoginDAO() {
		//this.profileUrl	=	profileip;
		LoginDAOImpl loginDao = new LoginDAOImpl();		
		//configureDAO(loginDao);
		return loginDao;
	}	
	

	public ISurveyDAO getSurveyDAO() {
		SurveyDAO surveyDAO = new SurveyDAO();
		configureDAO(surveyDAO);
		return surveyDAO;
	}
	
	public IPeopleDAO getPeopleDAO() {
		PeopleDAO peopleDAO = new PeopleDAO();
		configureDAO(peopleDAO);
		return peopleDAO;
	}

	public IProjectDAO getProjectDAO() {
		//this.profileUrl	=	profileip;
		ProjectDAOImpl projectDao = new ProjectDAOImpl();		
		configureDAO(projectDao);
		return projectDao;
	}
	
	public IStoresDAO getStoresDAO() {
		//this.profileUrl	=	profileip;
		StoresDAOImpl storeDao = new StoresDAOImpl();		
		configureDAO(storeDao);
		return storeDao;
	}
	
	public ITemplateDAO getTemplateDAO() {
		TemplateDAO templateDAO = new TemplateDAO();	
		configureDAO(templateDAO);
		return templateDAO;
	}
	
	public IProductHierarchyDAO getProductHierarchyDAO() {
		ProductHierarchyDAOImpl productHierarchyDAO = new ProductHierarchyDAOImpl();		
		configureDAO(productHierarchyDAO);
		return productHierarchyDAO;
	}
	
	
	public ITerritoryDAO getTerritoryDAO() {
		TerritoryDAOImpl territoryDAO = new TerritoryDAOImpl();	
		configureDAO(territoryDAO);
		return territoryDAO;
	}
	
	/*public IMetadataDAO getMetadataDAO(String profileip) {
		this.profileUrl	=	profileip;
		MetadataDAOImpl metadataDao = new MetadataDAOImpl();		
		return metadataDao;
	}*/	
	
	public IBoxDAO getBoxDAO() {
		BoxDAOImpl boxDao = new BoxDAOImpl();		
		return boxDao;
	}
	
	public IArchwayDAO getArchwayDAO() {
		ArchwayDAOImpl archWayDAO = new ArchwayDAOImpl(); 
		configureDAO( archWayDAO);
		return archWayDAO;
	}
	
	public IInteractivesDAO getIntertactivesDAO() {
		InteractivesDAOImpl interactivesDAO = new InteractivesDAOImpl();
		configureDAO( interactivesDAO);
		return interactivesDAO;
	} 
	
	public ITagDAO getTagDAO() {
		TagDAOImpl tagDao = new TagDAOImpl();		
		configureDAO( tagDao);
		return tagDao;
	}
	
	// Un comment and use below method to populate the queries to fro queries.xml  
	private void configureDAO(ABaseDAO dao) {
		
		List<String> daoSuperClasses = new ArrayList<String>();
		
		Class<?> cls = dao.getClass();
		String daoClass = cls.getName();		
		daoSuperClasses.add(daoClass);
		
		while((cls = cls.getSuperclass()) != null)
		{
			if(!"java.lang.Object".equals(cls.getName()))
			{
				daoSuperClasses.add(cls.getName());
			}	
		}
		
		log.info(" retrieving queries for "+daoClass);
		
		// Get all super classes of the class and add all the queries to that
		Map<String, Query> queriesAll = new HashMap<String, Query>();
		
		for (String clsName : daoSuperClasses) {
			Map<String, Query> queries = (Map<String, Query>)queriesConfig.mDAOs.get(clsName);
			if(queries != null && queries.size() > 0)
			{
				queriesAll.putAll(queries);
			}			
		}		
		
		log.info(" got queries = "+ queriesAll.keySet().size());
		dao.setQueries(queriesAll);		

	}	
	
	
	
	public ServletContext getServletContext() {
		return context;
	}

	public void setServletContext(ServletContext context) {
		this.context = context;
	}
	
	public String getDbType() {
		return dbType;
	}

	public void setDbType(String dbType) {
		this.dbType = dbType;
	}

	public String getServerUrl() {
		return serverUrl;
	}

	public void setServerUrl(String serverUrl) {
		this.serverUrl = serverUrl;
	}
	
	public String getProperty(String name)
	{
		return props.getProperty(name);
	}
	
	public String getDefaultfTenant() {
		return defaultTenant;
	}

	public void setDefaultTenant(String defaultTenant) {
		this.defaultTenant = defaultTenant;
	}
	
	public String getBoxApiKey() {
		return boxApiKey;
	}

	public void setBoxApiKey(String boxApiKey) {
		this.boxApiKey = boxApiKey;
	}

	public String getBoxSecretKey() {
		return boxSecretKey;
	}
	
	public String getApiUrl() {
		return apiUrl;
	}
	public String getUser() {
		return user;
	}
	public String getPassword() {
		return password;
	}

	public void setBoxSecretKey(String boxSecretKey) {
		this.boxSecretKey = boxSecretKey;
	}

	public String getBoxRedirect() {
		return boxRedirect;
	}

	public void setBoxRedirect(String boxRedirect) {
		this.boxRedirect = boxRedirect;
	}

	public String getEnableBox() {
		return enableBox;
	}

	public void setEnableBox(String enableBox) {
		this.enableBox = enableBox;
	}

	public String getArchwayUrl() {
		return archwayUrl;
	}

	public void setArchwayUrl(String archwayUrl) {
		this.archwayUrl = archwayUrl;
	}
	
	public String getFTPServerURL() {
		return FTPServerURL;
	}

	public void setFTPServerURL(String FTPServerURL) {
		this.FTPServerURL = FTPServerURL;
	}
	
	public String getFTPUserId() {
		return FTPUserId;
	}

	public void setFTPUserId(String FTPUserId) {
		this.FTPUserId = FTPUserId;
	}
	
	public String getFTPUserPassword() {
		return FTPUserPassword;
	}

	public void setFTPUserPassword(String FTPUserPassword) {
		this.FTPUserPassword = FTPUserPassword;
	}

	public String getContextPath() {
		return contextPath;
	}

	public void setContextPath(String contextPath) {
		this.contextPath = contextPath;
	}

	public String getDefTenant() {
		return defTenant;
	}

	public void setDefTenant(String defTenant) {
		this.defTenant = defTenant;
	}
	
	public String getTenantName(String hostName) 
	{		
		if(hostName != null && hostTenantProps.getProperty(hostName) != null)
		{
			return hostTenantProps.getProperty(hostName);
		}
		
		return defTenant;
	}
	public ICrewDAO getCrewDAO() {
		ICrewDAO crewDao = new CrewDAOImpl();
		return crewDao;
	}

	public void setApiUrl(String apiUrl) {
		this.apiUrl = apiUrl;
	}

	public String getTenantDetails() {
		return tenantDetails;
	}

	public void setTenantDetails(String tenantDetails) {
		this.tenantDetails = tenantDetails;
	}
	
	
	
	
}
