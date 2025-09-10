package com.es.surfbi.dao;

import java.io.IOException;
import java.util.Map;

import net.sf.json.JSONArray;

import com.es.surfbi.dto.BoxCollaborationDTO;
import com.es.surfbi.dto.BoxUserDTO;
import com.es.surfbi.exception.DataAccessException;

public interface IBoxDAO
{
	public static final String	BOX_REST_URL				= "http://www.box.com/api/1.0/rest";
	public static final String	BOX_ACCOUNT_TREE_REST_URL	= BOX_REST_URL+"?action=get_account_tree";
	public static final String	BOX_ACCOUNT_INFO_REST_URL	= BOX_REST_URL+"?action=get_account_info";
	public static final String	BOX_INVITE_COLLABORATORS	= BOX_REST_URL+"?action=invite_collaborators";
	public static final String	BOX_ACCEPT_COLLABORATION_URL= BOX_REST_URL+"?action=accept_collaboration";
	public static final String	BOX_OAUTH_URL				= "https://www.box.com/api/oauth2/authorize?";
	public static final String	BOX_CLIENT_ID				= "client_id";
	public static final String	BOX_SECRET					= "secret";
	public static final String	BOX_RESPONSE_TYPE			= "response_type";

	public static final String	FILE_PATH_SEPARATOR			= "/";
	public static final String	BOX_PARAM_API_KEY			= "api_key";
	public static final String	BOX_PARAM_AUTH_TOKEN		= "auth_token";
	public static final String	BOX_PARAM_FOLDER_ID			= "folder_id";
	public static final String	BOX_PARAM_COLLABORATION_ID	= "collaboration_id";
	public static final String	BOX_PARAM_ACCEPT			= "accept";
	public static final String	BOX_PARAM_TARGET			= "target";
	public static final String	BOX_PARAM_USER_IDS			= "user_ids[]";
	public static final String	BOX_PARAM_EMAILS			= "emails[]";
	public static final String	BOX_PARAM_ITEM_ROLE_NAME	= "item_role_name";
	public static final String	BOX_PARAM_RESEND_INVITE		= "resend_invite";
	public static final String	BOX_PARAM_NO_EMAIL			= "no_email";
	public static final String	BOX_PARAM_TARGET_ID			= "target_id";
	public static final String	BOX_PARAM_PARAMS			= "params[]";
	
	public static final String	BOX_INVITE_COLLABORATION_SUCCESS= "s_invite_collaborators";
	public static final String	BOX_ACCEPT_COLLABORATION_SUCCESS= "s_accept_collaboration";
	public static final String	BOX_INVITE_ALREADY_SHARED		= "user_already_collaborator";
	public static final String	BOX_COLLABORATION_ACCEPT		= "accepted";
	

	public static final String	BOX_TAG_TREE_ELEMENT			= "tree";
	public static final String	BOX_TAG_FOLDER_ELEMENT			= "folder";
	public static final String	BOX_TAG_FILE_ELEMENT			= "file";
	public static final String	BOX_TAG_FOLDERS_ELEMENT			= "folders";
	public static final String	BOX_TAG_FILES_ELEMENT			= "files";
	public static final String	BOX_TAG_COLLABORATION			= "collaboration";
	public static final String	BOX_FILE_ATTRIBUTE_NAME			= "file_name";
	public static final String	BOX_FILE_ATTRIBUTE_ID			= "id";
	public static final String	BOX_AUTH_TOKEN					= "BOX_AUTH_TOKEN";
	public static final String	BOX_TEMPLATE_SHARE_FLAG			= "IS_TEMPLATES_SHARED_TO_BOX";
	public static final int		EXCEL_TEMPLATES_SHARE_SUCCESS	= 1;
	public static final int		EXCEL_TEMPLATES_SHARE_ALREADY	= 2;
	public static final int		EXCEL_TEMPLATES_SHARE_FAIL		= 3;
	
	
	public Map<String, String> getFilePaths(String apiKey, String authToken) throws DataAccessException;
	public boolean downloadFile(String apiKey, String authToken, String filePath, String outFile) throws DataAccessException;
	public String getAuthURL(String apiKey) throws DataAccessException;
	
	/**
	 * Should be called after user logs in to the Auth URL
	 * @return authToken, null if user has not yet logged in.
	 * @throws DataAccessException 
	 */
	public BoxUserDTO getAuthToken(String apiKey, String urlOrTicket) throws DataAccessException;
	public JSONArray getJsonArray(String apiKey, String authToken) throws DataAccessException;
	public JSONArray getJSONFromXML(String apiKey, String authToken) throws DataAccessException;
	public long downloadFilebyId(String apiKey, String authToken, String fileId, String outFile) throws DataAccessException;
	public String getAuthTokenFromDB(int installId, int userId) throws DataAccessException;
	public void setAuthTokenInDB(int installId, int userId, String authToken) throws DataAccessException;
	public BoxUserDTO getBoxUserDTO(String apiKey, String authToken) throws DataAccessException;
	public BoxCollaborationDTO inviteCollaborators(String apiKey,String authToken,String target,Long targetId,Long userId,String email,String role,boolean resendInvite,boolean noEmail) throws DataAccessException;
	public boolean acceptCollaboration(String apiKey,String authToken,Long collaborationId,boolean accept) throws DataAccessException;
	public Map<String, String> getFolderPaths(String apiKey, String authToken) throws DataAccessException;
	public boolean getTemplateShareFlag(int installId, int userId) throws DataAccessException;
	public void setTemplateShareFlag(int installId, int userId, String shareFlag) throws DataAccessException;
	public String fetchFoldersAndFiles(String accToken, String folderId) throws IOException;
	public String getBoxUserName(String accToken);
	public String postMyAppsDataToServer(String tokenId, String userId, int installId, String accessToken, String refreshToken, String boxUserInfo)  throws DataAccessException;
	public String fetchFoldersAndFilesForPublicUrl(String boxApiKey, String folderOrFileId, String boxPublicUrl) throws IOException;
	
}
