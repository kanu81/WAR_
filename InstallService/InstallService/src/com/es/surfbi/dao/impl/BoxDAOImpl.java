package com.es.surfbi.dao.impl;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import net.sf.json.JSONArray;
import net.sf.json.JSONException;
import net.sf.json.JSONObject;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.json.simple.parser.JSONParser;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.IBoxDAO;
import com.es.surfbi.dto.BoxCollaborationDTO;
import com.es.surfbi.dto.BoxJSONDTO;
import com.es.surfbi.dto.BoxUserDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.exception.ErrorCode;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ClientHttpRequest;
import com.es.surfbi.util.ConnectionManager;
import com.es.surfbi.util.SurfBIUtil;


public class BoxDAOImpl extends ABaseDAO implements IBoxDAO
{
	private static final Logger	log					= LoggerFactory.getLogger(BoxDAOImpl.class.getName());

	private String				apiKey				= "";
	private String				authToken			= "n48qm6q3wqmnjcvm2szdw36p4lvakcr1";
	private String 				secret 				= "";
	private String				params				= "nozip";
	private int					folderId			= 0;
	private Map<String, String>	fileIdNameMap		= null;
	private Map<String, String>	authUrlTicketMap	= new HashMap<String, String>();

	private String getAccountTreeUrl()
	{
		String fullUrl = BOX_ACCOUNT_TREE_REST_URL;
		fullUrl += "&" + BOX_PARAM_API_KEY + "=" + apiKey;
		fullUrl += "&" + BOX_PARAM_AUTH_TOKEN + "=" + authToken;
		fullUrl += "&" + BOX_PARAM_FOLDER_ID + "=" + folderId;
		fullUrl += "&" + BOX_PARAM_PARAMS + "=" + params;
		return fullUrl;
	}
	
	private String getAccountInfoURL()
	{
		String fullUrl = BOX_ACCOUNT_INFO_REST_URL;
		fullUrl += "&" + BOX_PARAM_API_KEY + "=" + apiKey;
		fullUrl += "&" + BOX_PARAM_AUTH_TOKEN + "=" + authToken;
		return fullUrl;
	}

	public String getUserAuthenticationUrl() {
		String fullUrl	=	BOX_OAUTH_URL;
		fullUrl += BOX_RESPONSE_TYPE + "=code";
		fullUrl += "&" + BOX_CLIENT_ID + "=" + getApiKey();
		fullUrl += "&" + BOX_SECRET + "=" + getSecret();
		return fullUrl;
	}
	
	public void setApiKey(String apiKey)
	{
		this.apiKey = apiKey;
	}
	
	public String getApiKey()
	{
		return this.apiKey;
	}
	
	public String getSecret()
	{
		return this.secret;
	}
	
	public void setSecret(String secret)
	{
		this.secret	=	secret;
	}

	public void setAuthToken(String authToken)
	{
		this.authToken = authToken;
	}

	public void setParams(String params)
	{
		this.params = params;
	}

	public void setFolderId(int folderId)
	{
		this.folderId = folderId;
	}

	private Map<String, String> getFilePaths(String url) throws DataAccessException
	{
		String responseXml = getRestResponse(url);
		Document newDoc = null;
		try
		{
			newDoc = (Document) DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(responseXml)));
			Element rootEle = newDoc.getDocumentElement();
			Element rootFolderEle = (Element) ((Element) rootEle.getElementsByTagName(BOX_TAG_TREE_ELEMENT).item(0)).getElementsByTagName(
					BOX_TAG_FOLDER_ELEMENT).item(0);

			Map<String, String> filePaths = getFilepaths(rootFolderEle);
			fileIdNameMap = filePaths;
			return filePaths;
		}
		catch (SAXException e)
		{
			log.error("Unable to parse Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (IOException e)
		{
			log.error("IO error while parsing Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (ParserConfigurationException e)
		{
			log.error("ParserConfigurationException while parsing Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (NullPointerException e) 
		{
			log.error("Unable to parse Box response for url " + url+" Error:"+e.getMessage());
			return null;
		}
	}

	private Map<String, String> getFilepaths(Element folderEle)
	{
		Map<String, String> filePaths = new LinkedHashMap<String, String>();
		String name = folderEle.getAttribute("name");
		name = (name == null) ? FILE_PATH_SEPARATOR : name + FILE_PATH_SEPARATOR;

		Element foldersElement = getFoldersElement(folderEle);
		Element filesElement = getFilesElement(folderEle);

		if (foldersElement != null)
		{
			NodeList childFolders = foldersElement.getChildNodes();
			for (int i = 0; i < childFolders.getLength(); i++)
			{
				Element childFolder = (Element) childFolders.item(i);
				if (BOX_TAG_FOLDER_ELEMENT.equalsIgnoreCase(childFolder.getTagName()))
				{
					Map<String, String> childFilePaths = getFilepaths(childFolder);
					appendFolderName(childFilePaths, name);
					filePaths.putAll(childFilePaths);
				}
			}
		}

		if (filesElement != null)
		{
			NodeList childFiles = filesElement.getChildNodes();
			for (int i = 0; i < childFiles.getLength(); i++)
			{
				Element childFile = (Element) childFiles.item(i);
				if (BOX_TAG_FILE_ELEMENT.equalsIgnoreCase(childFile.getTagName()))
				{
					String id = childFile.getAttribute(BOX_FILE_ATTRIBUTE_ID);
					String fileName = childFile.getAttribute(BOX_FILE_ATTRIBUTE_NAME);
					filePaths.put(id, name + fileName);
				}
			}
		}

		return filePaths;
	}
	
	private Map<String, String> getFolderPaths(String url) throws DataAccessException
	{
		String responseXml = getRestResponse(url);
		Document newDoc = null;
		try
		{
			newDoc = (Document) DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(responseXml)));
			Element rootEle = newDoc.getDocumentElement();
			Element rootFolderEle = (Element) ((Element) rootEle.getElementsByTagName(BOX_TAG_TREE_ELEMENT).item(0)).getElementsByTagName(
					BOX_TAG_FOLDER_ELEMENT).item(0);

			Map<String, String> folderPaths = getFolderPaths(rootFolderEle);
			fileIdNameMap = folderPaths;
			return folderPaths;
		}
		catch (SAXException e)
		{
			log.error("Unable to parse Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (IOException e)
		{
			log.error("IO error while parsing Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (ParserConfigurationException e)
		{
			log.error("ParserConfigurationException while parsing Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (NullPointerException e) 
		{
			log.error("Unable to parse Box response for url " + url+" Error:"+e.getMessage());
			return null;
		}
	}
	
	private Map<String, String> getFolderPaths(Element folderEle)
	{
		Map<String, String> folderPaths = new LinkedHashMap<String, String>();
		String name = folderEle.getAttribute("name");
		name = (name == null||name.length()==0) ? FILE_PATH_SEPARATOR : name + FILE_PATH_SEPARATOR;
		String id = folderEle.getAttribute(BOX_FILE_ATTRIBUTE_ID);
		folderPaths.put(id, name);
		
		Element foldersElement = getFoldersElement(folderEle);

		if (foldersElement != null)
		{
			
			NodeList childFolders = foldersElement.getChildNodes();
			for (int i = 0; i < childFolders.getLength(); i++)
			{
				Element childFolder = (Element) childFolders.item(i);
				if (BOX_TAG_FOLDER_ELEMENT.equalsIgnoreCase(childFolder.getTagName()))
				{
					Map<String, String> childFolderPaths = getFolderPaths(childFolder);
					appendFolderName(childFolderPaths, name);
					folderPaths.putAll(childFolderPaths);
				}
			}
		}

		return folderPaths;
	}

	private Map<String, String> appendFolderName(Map<String, String> childFilePaths, String name)
	{
		if (childFilePaths != null)
		{
			for (String id : childFilePaths.keySet())
			{
				String filePath = childFilePaths.get(id);
				filePath = name + filePath;
				childFilePaths.put(id, filePath);
			}
			return childFilePaths;
		}
		return null;
	}

	private Element getFoldersElement(Element folderEle)
	{
		NodeList nodeList = folderEle.getChildNodes();
		// Child nodes are "tags","folders" and "files"
		for (int i = 0; i < nodeList.getLength(); i++)
		{
			Element childEle = (Element) nodeList.item(i);
			if (childEle.getTagName().equalsIgnoreCase(BOX_TAG_FOLDERS_ELEMENT))
			{
				return childEle;
			}
		}
		return null;
	}

	private Element getFilesElement(Element folderEle)
	{
		NodeList nodeList = folderEle.getChildNodes();
		// Child nodes are "tags","folders" and "files"
		for (int i = 0; i < nodeList.getLength(); i++)
		{
			Element childEle = (Element) nodeList.item(i);
			if (childEle.getTagName().equalsIgnoreCase(BOX_TAG_FILES_ELEMENT))
			{
				return childEle;
			}
		}
		return null;
	}

	private String getRestResponse(String url) throws DataAccessException
	{
		if (url != null && (url = url.trim()).length() > 0)
		{
			InputStream stream = null;
			FileOutputStream out = null;
			try
			{
				log.info("Hitting url:\n"+url);
				ClientHttpRequest request = new ClientHttpRequest(url);
				InputStream responseStream = request.post();
				if (responseStream != null)
				{
					BufferedReader reader = null;
					StringBuffer respXml = new StringBuffer();
					try
					{
						reader = new BufferedReader(new InputStreamReader(responseStream, "UTF-8"));
						String line = null;
						while ((line = reader.readLine()) != null)
						{
							respXml.append(line);
							respXml.append("\n");
						}
					}
					catch (UnsupportedEncodingException e)
					{
						log.error("UTF-8 encoding not Supported");
						throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
					}
					catch (IOException e)
					{
						log.error("Unable to get response from Box url " + url);
						throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
					}
					finally
					{
						reader.close();
					}
					return respXml.toString();
				}
			}
			catch (IOException e)
			{
				log.error("Unable to get response from Box url " + url);
				throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
			}
			finally
			{
				try
				{
					if (out != null)
					{
						out.close();
					}
					if (stream != null)
					{
						stream.close();
					}
				}
				catch (IOException e)
				{
					log.error("Error while closing stream from Box");
				}
			}
		}
		return null;
	}

	@Override
	public boolean downloadFile(String apiKey, String authToken, String filePath, String outFile) throws DataAccessException
	{
		File file = new File(outFile);
		String fileId = null;
		try
		{
			log.info("creating file " + outFile);
			/*file.createNewFile();*/
			if (fileIdNameMap == null)
			{
				getFilePaths(apiKey, authToken);
			}
			fileId = SurfBIUtil.getKeyByValue(fileIdNameMap, filePath);
			log.info("fileId:" + fileId);
			//DownloadRequest downloadRequest = BoxRequestFactory.createDownloadRequest(authToken, fileId, true, file);
			//DownloadResponse downloadResponse = iBoxExternalAPI.download(downloadRequest);
			/*if (downloadResponse != null)
			{
				return true;
			}*/
		}
		catch (Exception e)
		{
			log.error("Cannot download file " + filePath + " with id " + fileId);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		return false;
	}

	/*public long downloadFilebyId(String apiKey, String authToken, String fileId, String outFile) throws DataAccessException
	{
		File file = new File(outFile);
		long workbookUpdatedTime = System.currentTimeMillis();
		try
		{
			DownloadRequest downloadRequest = BoxRequestFactory.createDownloadRequest(authToken, fileId, true, file);
			DownloadResponse downloadResponse = iBoxExternalAPI.download(downloadRequest);
			if (downloadResponse != null)
			{
				GetFileInfoRequest fileInfoRequest = BoxRequestFactory.createGetFileInfoRequest(apiKey, authToken, fileId);
				GetFileInfoResponse fileResponse = iBoxExternalAPI.getFileInfo(fileInfoRequest);
				if(fileResponse != null && fileResponse.getFile() != null) 
				{
					workbookUpdatedTime = fileResponse.getFile().getUpdated() * 1000;
				}
			}
		}
		catch (IOException e)
		{
			log.error("Cannot create file " + fileId);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (BoxException e)
		{
			log.error("Cannot download file with id " + fileId);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		return workbookUpdatedTime;
	}*/

	@Override
	public Map<String, String> getFilePaths(String apiKey, String authToken) throws DataAccessException
	{
		setApiKey(apiKey);
		setAuthToken(authToken);
		return getFilePaths(getAccountTreeUrl());
	}
	
	public Map<String, String> getFolderPaths(String apiKey, String authToken) throws DataAccessException
	{
		String fullUrl = BOX_ACCOUNT_TREE_REST_URL;
		fullUrl += "&" + BOX_PARAM_API_KEY + "=" + apiKey;
		fullUrl += "&" + BOX_PARAM_AUTH_TOKEN + "=" + authToken;
		fullUrl += "&" + BOX_PARAM_FOLDER_ID + "=" + folderId;
		fullUrl += "&" + BOX_PARAM_PARAMS + "=" + params;
		return getFolderPaths(fullUrl);
	}

	@Override
	public String getAuthURL(String apiKey) throws DataAccessException
	{
		if (apiKey == null)
		{
			log.error("Box apiKey not valid");
			return null;
		}
		// get a ticket by API key.
//		GetTicketRequest getTicketRequest = BoxRequestFactory.createGetTicketRequest(apiKey);
		try
		{
			log.info("Ticket response: testing...");
			/*GetTicketResponse getTicketResponse = iBoxExternalAPI.getTicket(getTicketRequest);
			log.info("Ticket response:" + getTicketResponse.toString());
			String ticket = getTicketResponse.getTicket();
			if (ticket != null && ticket.length() > 0)
			{
				String url = BOX_OAUTH_URL + ticket;
				authUrlTicketMap.put(url, ticket);
				return url;
			}*/
		}
		catch (Exception e)
		{
			log.error("Error while getting ticket from Box");
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		return null;
	}

	@Override
	public BoxUserDTO getAuthToken(String apiKey, String urlOrTicket) throws DataAccessException
	{
		if (urlOrTicket == null || urlOrTicket.length() == 0)
		{
			log.error("Box Auth Url not valid");
			return null;
		}
		String ticket = authUrlTicketMap.get(urlOrTicket);
		if (ticket == null)
		{
			int index = urlOrTicket.lastIndexOf("/");
			if (index == -1)
			{
				ticket = urlOrTicket;
			}
			else
			{
				ticket = urlOrTicket.substring(index+1, urlOrTicket.length());
				log.info("Calculated ticket:" + ticket);
			}
		}

		//GetAuthTokenRequest getAuthTokenRequest = BoxRequestFactory.createGetAuthTokenRequest(apiKey, ticket);
		//GetAuthTokenResponse getAuthTokenResponse;
		try
		{
			/*getAuthTokenResponse = iBoxExternalAPI.getAuthToken(getAuthTokenRequest);
			if (BoxConstant.STATUS_NOT_LOGGED_IN.equals(getAuthTokenResponse.getStatus()))
			{
				log.error("User not yet logged in to the following url:\n" + urlOrTicket);
				return null;
			}
			BoxUserDTO boxUserDTO = new BoxUserDTO(getAuthTokenResponse.getUser());
			boxUserDTO.setAuthToken(getAuthTokenResponse.getAuthToken());
			return boxUserDTO;*/
		}
		catch (Exception e)
		{
			log.error("Error while getting auth token from Box");
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		return null;
	}

	@Override
	public JSONArray getJsonArray(String apiKey, String authToken) throws DataAccessException
	{
		List<String> filePaths = null;
		if (fileIdNameMap == null)
		{
			getFilePaths(apiKey, authToken);
		}

		filePaths = new ArrayList<String>(fileIdNameMap.values());
		BoxJSONDTO root = new BoxJSONDTO("", "rootfolder", "");
		for (String filePath : filePaths)
		{
			root.addItem(filePath);
		}

		return root.getItemJSONArray();
	}

	public JSONArray getJSONFromXML(String apiKey, String authToken) throws DataAccessException
	{
		setApiKey(apiKey);
		setAuthToken(authToken);
		return getJSONFromXML(getAccountTreeUrl());
	}

	public JSONArray getJSONFromXML(String url) throws DataAccessException
	{
		String responseXml = getRestResponse(url);
		Document newDoc = null;
		try
		{
			newDoc = (Document) DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(responseXml)));
			Element rootEle = newDoc.getDocumentElement();
			String status = rootEle.getElementsByTagName("status").item(0).getTextContent();
			if(!"listing_ok".equalsIgnoreCase(status))
			{
				throw new DataAccessException(ErrorCode.ERR_BOX_ACCOUNT_INFO, new Exception(), log);
			}
			Element rootFolderEle = (Element) ((Element) rootEle.getElementsByTagName(BOX_TAG_TREE_ELEMENT).item(0))
					.getElementsByTagName(BOX_TAG_FOLDER_ELEMENT).item(0);

			JSONObject jsonObject = getJSONObjectFromEle(rootFolderEle);
			try
			{
				JSONArray jsonArray = jsonObject.getJSONArray("items");
				return jsonArray;
			}
			catch(JSONException e)
			{
				// User does not have any files or folders
				return new JSONArray();
			}
		}
		catch (SAXException e)
		{
			log.error("Unable to parse Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (IOException e)
		{
			log.error("IO error while parsing Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
		catch (ParserConfigurationException e)
		{
			log.error("ParserConfigurationException while parsing Box response for url " + url);
			throw new DataAccessException(ErrorCode.ERR_DEFAULT, e, log);
		}
	}

	private JSONObject getJSONObjectFromEle(Element folderEle)
	{
		JSONObject jsonObject = new JSONObject();
		String name = folderEle.getAttribute("name");
		jsonObject.put("text", name);
		jsonObject.put("spriteCssClass", BoxJSONDTO.getSpriteCSSClasName(name));
		jsonObject.put("id", folderEle.getAttribute(BOX_FILE_ATTRIBUTE_ID));
		name = (name == null) ? FILE_PATH_SEPARATOR : name + FILE_PATH_SEPARATOR;

		Element foldersElement = getFoldersElement(folderEle);
		Element filesElement = getFilesElement(folderEle);

		JSONArray childs = new JSONArray();

		if (foldersElement != null)
		{
			NodeList childFolders = foldersElement.getChildNodes();
			for (int i = 0; i < childFolders.getLength(); i++)
			{
				Element childFolder = (Element) childFolders.item(i);
				if (BOX_TAG_FOLDER_ELEMENT.equalsIgnoreCase(childFolder.getTagName()))
				{
					JSONObject childJSON = getJSONObjectFromEle(childFolder);
					childs.add(childJSON);
				}
			}
		}

		if (filesElement != null)
		{
			NodeList childFiles = filesElement.getChildNodes();
			for (int i = 0; i < childFiles.getLength(); i++)
			{
				Element childFile = (Element) childFiles.item(i);
				if (BOX_TAG_FILE_ELEMENT.equalsIgnoreCase(childFile.getTagName()))
				{
					String id = childFile.getAttribute(BOX_FILE_ATTRIBUTE_ID);
					String fileName = childFile.getAttribute(BOX_FILE_ATTRIBUTE_NAME);
					JSONObject childJsonObject = new JSONObject();
					childJsonObject.put("text", fileName);
					childJsonObject.put("id", id);
					childJsonObject.put("spriteCssClass", BoxJSONDTO.getSpriteCSSClasName(fileName));
					childs.add(childJsonObject);
				}
			}
		}

		jsonObject.put("items", childs);

		return jsonObject;
	}

	public String getAuthTokenFromDB(int installId, int userId) throws DataAccessException
	{

		if (installId != 0 && userId != 0)
		{
			Query query = (Query) getQueries().get("getBoxAuthToken");
			String sql = query.getQuery();
			log.debug("SQL Query: " + sql);

			Connection con = ConnectionManager.instance().getConnection();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try
			{
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, installId);
				pstmt.setInt(2, userId);
				rs = pstmt.executeQuery();

				String accessTokenPair = null;
				if (rs.next())
				{
					accessTokenPair = rs.getString(BOX_AUTH_TOKEN);
				}

				if (accessTokenPair != null)
				{
					return accessTokenPair;
				}
				return null;

			}
			catch (SQLException e)
			{
				log.error("Unable to execute the query - getBoxAuthToken", e);
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e, log);
			}
			catch (Exception ex)
			{
				log.error("Unable to execute the query - getBoxAuthToken", ex);
			}
			finally
			{
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}

		return null;
	}

	public boolean getTemplateShareFlag(int installId, int userId) throws DataAccessException
	{

		if (installId != 0 && userId != 0)
		{
			Query query = (Query) getQueries().get("getTemplateShareFlagBox");
			String sql = query.getQuery();
			log.debug("SQL Query: " + sql);

			Connection con = ConnectionManager.instance().getConnection();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try
			{
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, installId);
				pstmt.setInt(2, userId);
				rs = pstmt.executeQuery();

				String shareFlag = null;
				if (rs.next())
				{
					shareFlag = rs.getString(BOX_TEMPLATE_SHARE_FLAG);
				}

				if (shareFlag != null && shareFlag.trim().equalsIgnoreCase("y"))
				{
					return true;
				}
			}
			catch (SQLException e)
			{
				log.error("Unable to execute the query - getTemplateShareFlagBox", e);
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e, log);
			}
			catch (Exception ex)
			{
				log.error("Unable to execute the query - getTemplateShareFlagBox", ex);
			}
			finally
			{
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		return false;
	}
	
	public void setAuthTokenInDB(int installId, int userId, String authToken) throws DataAccessException
	{

		if (installId != 0 && userId != 0)
		{
			Query query = (Query) getQueries().get("setBoxAuthToken");
			String sql = query.getQuery();
			log.debug("SQL Query: " + sql);

			Connection con = ConnectionManager.instance().getConnection();
			PreparedStatement pstmt = null;

			try
			{
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, authToken);
				pstmt.setInt(2, installId);
				pstmt.setInt(3, userId);
				pstmt.executeUpdate();

			}
			catch (SQLException e)
			{
				log.error("Unable to execute the query - setBoxAuthToken", e);
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e, log);
			}
			catch (Exception ex)
			{
				log.error("Unable to execute the query - setBoxAuthToken", ex);
			}
			finally
			{
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}

	}

	public void setTemplateShareFlag(int installId, int userId, String shareFlag) throws DataAccessException
	{

		if (installId != 0 && userId != 0)
		{
			Query query = (Query) getQueries().get("setTemplateShareFlagBox");
			String sql = query.getQuery();
			log.debug("SQL Query: " + sql);

			Connection con = ConnectionManager.instance().getConnection();
			PreparedStatement pstmt = null;

			try
			{
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, shareFlag);
				pstmt.setInt(2, installId);
				pstmt.setInt(3, userId);
				pstmt.executeUpdate();

			}
			catch (SQLException e)
			{
				log.error("Unable to execute the query - setTemplateShareFlagBox", e);
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e, log);
			}
			catch (Exception ex)
			{
				log.error("Unable to execute the query - setTemplateShareFlagBox", ex);
			}
			finally
			{
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}

	}
	
	public BoxCollaborationDTO inviteCollaborators(String apiKey,String authToken,String target,Long targetId,Long userId,String email,String role,boolean resendInvite,boolean noEmail) throws DataAccessException
	{
		String url = addParam(BOX_INVITE_COLLABORATORS, BOX_PARAM_API_KEY, apiKey);
		url = addParam(url, BOX_PARAM_AUTH_TOKEN, authToken);
		url = addParam(url, BOX_PARAM_TARGET, target);
		
		if(targetId!=null)
			url = addParam(url, BOX_PARAM_TARGET_ID, targetId.toString());
		
		url = addParam(url, BOX_PARAM_USER_IDS, userId==null?"":userId.toString());
		
		url = addParam(url, BOX_PARAM_EMAILS, email);
		
		url = addParam(url, BOX_PARAM_ITEM_ROLE_NAME, role);
		url = addParam(url, BOX_PARAM_RESEND_INVITE, resendInvite?"1":"0");
		url = addParam(url, BOX_PARAM_NO_EMAIL, noEmail?"1":"0");
		
		String responseXML = getRestResponse(url);
		BoxCollaborationDTO boxCollaborationDTO = new BoxCollaborationDTO();
		if(responseXML!=null)
		{
			if(responseXML.contains(BOX_INVITE_COLLABORATION_SUCCESS))
			{
				if(responseXML.contains(BOX_COLLABORATION_ACCEPT))
				{
					boxCollaborationDTO.setAcceptedStatus(IBoxDAO.EXCEL_TEMPLATES_SHARE_SUCCESS);
				}
				Document newDoc = null;
				try
				{
					newDoc = (Document) DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(responseXML)));
					Element rootEle = newDoc.getDocumentElement();
					NodeList nl = rootEle.getElementsByTagName("collaboration").item(0).getChildNodes();
					for(int i=0;i<nl.getLength();i++)
					{
						Node node = nl.item(i);
						if("id".equalsIgnoreCase(node.getNodeName()))
						{
							String id = node.getNodeValue();
							boxCollaborationDTO.setCollaborationId(Long.getLong(id));
							return boxCollaborationDTO;
						}
					}
				}
				catch(Exception e)
				{
					throw new DataAccessException(ErrorCode.ERR_BOX_COLLABORATION, e, log);
				}
			}
			else if(responseXML.contains(BOX_INVITE_ALREADY_SHARED))
			{
				boxCollaborationDTO.setAcceptedStatus(IBoxDAO.EXCEL_TEMPLATES_SHARE_ALREADY);
				return boxCollaborationDTO;
			}
		}
		log.error("Box invite collaborator error for "+Arrays.asList(email));
		log.error(responseXML);
		boxCollaborationDTO.setAcceptedStatus(EXCEL_TEMPLATES_SHARE_FAIL);
		return boxCollaborationDTO;
	}
	
	public boolean acceptCollaboration(String apiKey,String authToken,Long collaborationId,boolean accept) throws DataAccessException
	{
		String responseXML="";
		if(collaborationId!=null)
		{
			String url = addParam(BOX_ACCEPT_COLLABORATION_URL, BOX_PARAM_API_KEY, apiKey);
			url = addParam(url, BOX_PARAM_AUTH_TOKEN, authToken);
			url = addParam(url, BOX_PARAM_COLLABORATION_ID, collaborationId.toString());
			url = addParam(url, BOX_PARAM_ACCEPT, accept?"1":"0");
			responseXML = getRestResponse(url);
			if(responseXML!=null && 
					responseXML.contains(BOX_ACCEPT_COLLABORATION_SUCCESS)&&
					responseXML.contains(BOX_COLLABORATION_ACCEPT))
			{
				return true;
			}
		}
		log.error("Box invite collaboration error for collaboration id:"+collaborationId);
		log.error(responseXML);
		return false;
	}
	
	private String addParam(String url,String param,String value)
	{
		return url+"&"+param+"="+(value==null?"":value);
	}
	
	public static void main(String[] args)
	{
		IBoxDAO boxDAO = new BoxDAOImpl();
		String authToken = "n48qm6q3wqmnjcvm2szdw36p4lvakcr1";
		String apiKey = "qdzsg2stx3xitg7ln3que0nrv7p65su7";
		/*Map<String,String> filePaths = null;
		String folder = "./BoxFiles";
		String authUrl = boxDAO.getAuthURL(apiKey);
		try
		{
			//authToken = "n48qm6q3wqmnjcvm2szdw36p4lvakcr1";
			Runtime.getRuntime().exec("cmd /c start "+authUrl); 
		    System.out.println("Press 'Y' key and enter after you are authenticated from the launched box.net page");
		    
		    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			br.readLine();
			authToken = boxDAO.getAuthToken(apiKey, authUrl).getAuthToken();
			filePaths = boxDAO.getFilePaths(apiKey, authToken);
			for (String filePath : filePaths.values())
			{
				System.out.println(filePath);
				String downloadedFilePath = folder+filePath;
				
				int index = downloadedFilePath.lastIndexOf("/");
				if (index == -1)
				{
					log.error("invalid file path");
					return;
				}
				downloadedFilePath = downloadedFilePath.substring(0,index);
				
				File file = new File(downloadedFilePath);
				file.mkdirs();
				file.createNewFile();
				downloadedFilePath = folder+filePath;
				boxDAO.downloadFile(apiKey, authToken, filePath, downloadedFilePath);
			}
		}
		catch (IOException e)
		{
			log.error("error occured");
			e.printStackTrace();
		}*/

		/*System.out.println("JSONARRAY:"+boxDAO.getJsonArray(apiKey,authToken));
		System.out.println("JSONARRAY:" + boxDAO.getJSONFromXML(apiKey, authToken));
		System.out.println("username:" + boxDAO.getBoxUserDTO(apiKey, authToken));*/
		
		//Invite Collaboration test
		authToken = "n48qm6q3wqmnjcvm2szdw36p4lvakcr1";
		String folderName = "/Sample Excels/";
		
		try {
			Map<String, String> folderPaths = boxDAO.getFolderPaths(apiKey, authToken);
			Long folderId=Long.parseLong(SurfBIUtil.getKeyByValue(folderPaths, folderName));
			BoxCollaborationDTO boxCollaborationDTO=boxDAO.inviteCollaborators(apiKey, authToken, "folder", folderId, null, "vporeddy@surfbi.com", "Viewer", false, false);
			String authtokenRecipient = "189w7a1cewzmgiltg8mwitx27t5uu8uz";
			IBoxDAO boxDAORecipient = new BoxDAOImpl();
			boxDAORecipient.acceptCollaboration(apiKey, authtokenRecipient, boxCollaborationDTO.getCollaborationId(), true);
		} catch (DataAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public long downloadFilebyId(String apiKey, String authToken,
			String fileId, String outFile) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public BoxUserDTO getBoxUserDTO(String apiKey, String authToken)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}
	
	public String fetchFoldersAndFiles(String accToken, String folderId) throws IOException{
			
		//String stringUrl = "https://api.box.com/2.0/folders/" + folderId + "/items?limit=10&offset=0";
		String stringUrl = "https://api.box.com/2.0/folders/" + folderId + "/items";
        BufferedReader br = null;
        StringBuilder sb = null;
		try {
			URL url = new URL(stringUrl);
	        URLConnection uc = url.openConnection();

	        uc.setRequestProperty("X-Requested-With", "Curl");
	        uc.setRequestProperty("Authorization", "Bearer " + accToken);
			
	        InputStreamReader inputStreamReader = new InputStreamReader(uc.getInputStream());
	        
			sb = new StringBuilder();
			String line;
			br = new BufferedReader(inputStreamReader);
			while ((line = br.readLine()) != null) {
				sb.append(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("Exception : " + e.toString());
			throw e;
		} finally {
			if (br != null) {
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				//System.out.println("json : 0 : " + sb.toString());
				return sb.toString();
			}
		}
		return null;
	}
	public String fetchFoldersAndFilesForPublicUrl(String boxApiKey, String folderId, String boxPublicUrl) throws IOException{
		
		//String stringUrl = "https://api.box.com/2.0/folders/" + folderId + "/items?limit=10&offset=0";
		String stringUrl = "https://api.box.com/2.0/folders/" + folderId + "/items";
        BufferedReader br = null;
        StringBuilder sb = null;
		try {
			URL url = new URL(stringUrl);
	        URLConnection uc = url.openConnection();
	        uc.setRequestProperty("X-Requested-With", "Curl");
	        uc.setRequestProperty("Authorization", "BoxAuth api_key=" +boxApiKey+ "&shared_link="+boxPublicUrl);
	        InputStreamReader inputStreamReader = new InputStreamReader(uc.getInputStream());
	        
			sb = new StringBuilder();
			String line;
			br = new BufferedReader(inputStreamReader);
			while ((line = br.readLine()) != null) {
				sb.append(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("Exception : " + e.toString());
			throw e;
		} finally {
			if (br != null) {
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				return sb.toString();
			}
		}
		return null;
	}
	public String downloadFileFromBox(String fileId, String accToken) {
		String stringUrl = "https://api.box.com/2.0/files/" + fileId + "/content";
        
		try {
			URL url = new URL(stringUrl);
	        HttpURLConnection uc = (HttpURLConnection) url.openConnection();
	        //URLConnection uc = url.openConnection();
	        
	        uc.setInstanceFollowRedirects(false);
	        uc.setRequestProperty("X-Requested-With", "Curl");
	        uc.setRequestProperty("Authorization", "Bearer " + accToken);
			
			 //System.out.println("uc.getHeaderFields() : " +uc.getHeaderField("Location"));
			 return uc.getHeaderField("Location");
			 
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception : " + e.toString());
		} 
		return null;
	}

	@Override
	public String getBoxUserName(String accToken) {
		String stringUrl = "https://api.box.com/2.0/users/me";
		BufferedReader br = null;
        StringBuilder sb = null;
		try {
			URL url = new URL(stringUrl);
	        HttpURLConnection uc = (HttpURLConnection) url.openConnection();
	        //URLConnection uc = url.openConnection();
	        
	        uc.setInstanceFollowRedirects(false);
	        uc.setRequestProperty("X-Requested-With", "Curl");
	        uc.setRequestProperty("Authorization", "Bearer " + accToken);
			
	        InputStreamReader inputStreamReader = new InputStreamReader(uc.getInputStream());
	        
			sb = new StringBuilder();
			String line;
			br = new BufferedReader(inputStreamReader);
			while ((line = br.readLine()) != null) {
				sb.append(line);
			}	        
			System.out.println("sb############# : " +sb.toString());
			
			JSONParser jsonParser = new JSONParser();
			org.json.simple.JSONObject jsonObject = (org.json.simple.JSONObject) jsonParser.parse(sb.toString());
			
			return jsonObject.get("login").toString();
			//return sb.toString();
			 
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception : " + e.toString());
		} finally {
				if (br != null) {
					try {
						br.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
					//System.out.println("json : 0 : " + sb.toString());
					//return sb.toString();
				}
		}
		return null;
	}

	@Override
	public String postMyAppsDataToServer(String tokenId, String userId, int installId, String accToken, String refreshToken, String boxUserInfo) throws DataAccessException
	{
		InputStream resp	=	null;

		try {
			String serverUrl = DataAccessFactory.instance().getServerUrl();
			String finalUrl	=	serverUrl+"services/ReportDataService/postAppInfo";
			//System.out.println("Bachi: Apps data final url: " + finalUrl + "?accToken=" + accToken + "&refreshToken=" + refreshToken);
			System.out.println("Bachi: ============== after Post data hit ======================== ");
			ClientHttpRequest req = new ClientHttpRequest(finalUrl);
			
			JSONObject keyValuesObject	=	new JSONObject();
			keyValuesObject.put("key", accToken);
			keyValuesObject.put("value", refreshToken);
			keyValuesObject.put("detail", boxUserInfo);
			
			JSONArray keyValuesArray	=	new JSONArray();
			keyValuesArray.add(keyValuesObject);
			
			JSONObject infoObject	=	new JSONObject();
			infoObject.put("location", "");
			infoObject.put("description", "");
			infoObject.put("isPublic", "");
			infoObject.put("dueDate", "");
			infoObject.put("entityPKValue", "");
			infoObject.put("appType", "Box");
			infoObject.put("entityId", "");
			infoObject.put("level", "User");
			infoObject.put("keyValues", keyValuesArray);
			infoObject.put("noteCreationDate", "");
			infoObject.put("noteImgFileName", "");
			infoObject.put("noteTitle", "");
			infoObject.put("noteID", "");
			infoObject.put("PKColumnID", "");
			infoObject.put("noteImgFileContent", "");
			
			JSONObject myAppsInfoObject	=	new JSONObject();
			myAppsInfoObject.put("Information", infoObject);
			myAppsInfoObject.put("type", "appInfo");
			myAppsInfoObject.put("action", "Add");
			
			JSONObject jsonObject =	new JSONObject();
			jsonObject.put("myappinfo", myAppsInfoObject);
			
			String jsonString	=	jsonObject.toString();
			jsonString	=	"[" + jsonString + "]";
			
			req.setHeader(tokenId);
			req.setParameter("installId", installId);
			req.setParameter("userId", userId + "");
			req.setParameter("deviceType", "5");
			req.setParameter("json", jsonString);
			
			resp = req.post();
			
			Map<String, List<String>> headersMap = req.getHeadersMap();
			/*if(headersMap != null && headersMap.get("SessionErrorCode") != null)
			{
				throw new SessionTimeOutException(ErrorCode.ERR_SERVER_SESSION_TIMEOUT);
			}*/
			
			if(resp != null)
			{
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
				}
				String response = out.toString();
				System.out.println("Response: " +response);
				
				return response;

			}	
		}/*catch(SessionTimeOutException se){
			throw new SessionTimeOutException(ErrorCode.ERR_SERVER_SESSION_TIMEOUT);
		}*/catch(Exception e) {
			log.error("SocketException"+e.getMessage());
		}
		finally {
			if (resp != null) {
				try {
					resp.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		
		return null;
	}
	
}
