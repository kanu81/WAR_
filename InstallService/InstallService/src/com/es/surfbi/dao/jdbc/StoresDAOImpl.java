package com.es.surfbi.dao.jdbc;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.IExcelStatus;
import com.es.surfbi.dao.IStoresDAO;
import com.es.surfbi.dto.CreateStoreDTO;
import com.es.surfbi.dto.DropDownDTO;
import com.es.surfbi.dto.ExcelStatusDTO;
import com.es.surfbi.dto.InteractiveChangesDTO;
import com.es.surfbi.dto.InteractiveDTO;
import com.es.surfbi.dto.ProjectDTO;
import com.es.surfbi.dto.StatusDTO;
import com.es.surfbi.dto.StoreInfoDTO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.dto.StoreProfileDTO;
import com.es.surfbi.dto.StoreProjectSurveyDTO;
import com.es.surfbi.dto.StoreSearchParamDTO;
import com.es.surfbi.dto.StoreViewDTO;
import com.es.surfbi.dto.TransitGeographyDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;


public class StoresDAOImpl extends ABaseDAO implements IStoresDAO{

	@Override
	public List<StoreListDTO> getStoreList(StoreSearchParamDTO storeSearchParams, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int createStore(CreateStoreDTO createStoreDTO, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int createStoreInfoExcel(Map<String, List<StoreInfoDTO>> storeInfoMap, int tenantId, String loggedInUser)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int createStoreTransitExcel(Map<String, List<TransitGeographyDTO>> transitGeoMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int createStoreProfileExcel(Map<String, List<StoreProfileDTO>> storeProfileMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int createStoreInteractiveExcel(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateStoreInteractiveExcel(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteStoreInteractiveExcel(Map<String, List<InteractiveChangesDTO>> interactiveDeleteMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteStoreInfoExcel(Map<String, List<StoreInfoDTO>> storeInfodeleteMap, int tenantId,
			String loggedInUser) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteStoreProfileExcel(Map<String, List<StoreProfileDTO>> storeProfileDeleteMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteStoreTransitExcel(Map<String, List<TransitGeographyDTO>> transitGeoDeleteMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void deleteStore(Connection con, String storeId, String status, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteStoreTraits(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateStore(String editStoreId, CreateStoreDTO createStoreDTO, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public CreateStoreDTO getselectedStoreDetails(int tenantId, String storeID) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DropDownDTO> getDropList(String field, int tenantId, Connection con) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int moveStore(List<String> storeIds, String targetRepId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public XSSFWorkbook getStoreListExport(List<String> storeIds, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public XSSFWorkbook getStoreProjectListExport(List<Integer> storeIds, int tenantId, String storeId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ProjectDTO> getProjectStoreList(String merchandiserId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int checkProjectStoreList(String merchandiserId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<ProjectDTO> getStoreProjectList(String storeId, String startDate, String endDate, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public StoreViewDTO getStoreInfo(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void assignProjectsToStore(List<String> projectIds, int storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<StoreViewDTO> getStoreInteractiveInfo(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StoreViewDTO> getStoreTraitsInfo(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StoreViewDTO> getStoreCommentInfo(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StoreViewDTO> getStoreCompletedVisitsInfo(String storeId, String startDate, String endDate,
			int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StoreViewDTO> getStoreUpcomingVisitsInfo(String storeId, String startDate, String endDate, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DropDownDTO> getModelDropList(List<String> platformValueList, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DropDownDTO> getStateDropList(List<String> platformValueList, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StoreProjectSurveyDTO> getStoreProjectSurvey(String storeId, String projectId, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StoreListDTO> getStoreIdsForArchway(Set<String> storeNames, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteStoreGeoTraits(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void insertStoreTraits(int count, String[] catArray, String[] valArray, String storeId, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void insertStoreGeoTraits(int count, String[] catGArray, String[] valGArray, String storeId, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<StoreViewDTO> getStoreTraitsGeoInfo(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<StoreViewDTO> getStoreInteractiveTraitsInfo(String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int deleteInteractive(String id, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void updateInteractiveQuantity(String interactiveId, String storeId, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteTrait(String id, String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteGeoTrait(String id, String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void editStoreInteractiveTraits(int count, Map<String, List<InteractiveDTO>> storeIntMap, String storeId,
			int tenantId, String loggedInUser) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void insertExcelStatus(int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<ExcelStatusDTO> getUploadStatusInfo(String startDate, String endDate, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ExcelStatusDTO> getUploadReportInfo(String fileId, String fileName, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DropDownDTO> getInteractiveDropList(String field, int tenantId, int storeId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void uploadStoreGeoData(Map<String, List<StoreInfoDTO>> storeInfoMap, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Map<String, String> getStoreAndTerrInfo(List<String> storeIds, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean insertTerrRunningLogs(Map<String, String> fromTerritoryIds, Map<String, String> toTerritoryIds,
			String toTerritoryId, int tenantId, String userName, String changeType, String modifiedFrom)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Map<String, String> getStoreAndTerrInfoWithNames(List<String> storeNames, int tenantId)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public HashMap<String, StoreViewDTO> getStoreInteractives(Connection con, ArrayList<Integer> interactiveIds,
			String storeId, int tenantId) throws DataAccessException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean insertStoreInteractvRunningLogs(Connection con, HashMap<String, StoreViewDTO> oldInteractives,
			HashMap<String, StoreViewDTO> hashMap, String storeId, HashMap<Integer, Integer> storeInteractiveMap,
			int tenantId, String loggedInUser, String string, String string2) throws DataAccessException {
		// TODO Auto-generated method stub
		return false;
	}/*
	
	private static final Logger log = LoggerFactory.getLogger(StoresDAOImpl.class.getName());

	protected static final String COL_PROJECT_ID = "Project Number";
	protected static final String COL_PROJECT_NAME = "Project Name";
	protected static final String COL_NO_OF_STORES = "Number of Stores";
	protected static final String COL_COMPLETION_PERCENTAGE = "Completion%";
	protected static final String COL_CREATED_ON = "Created On";
	protected static final String COL_CREATED_BY = "Created By";
	protected static final String COL_START_DATE = "Start Date";
	protected static final String COL_END_DATE = "End Date";
	protected static final String COL_STATUS = "Status";
	protected static final String COL_STORE_NAME = "NAME";
	protected static final String COL_STORE_ADDRESS = "ADDRESS";
	protected static final String COL_STORE_STATE = "STATE";
	protected static final String COL_STORE_ZIP_CODE = "ZIP";
	protected static final String COL_STORE_PHONE = "PHONE";
	protected static final String COL_STORE_CITY = "CITY";
	protected static final String COL_STORE_MERCHANT = "MERCHANT";
	protected static final String COL_STORE_MODEL = "MODEL";
	protected static final String COL_STORE_CATEGORY = "category";
	protected static final String COL_STORE_VALUE = "value";
	protected static final String COL_STORE_VISIT_DATE = "VISIT_DATE";
	protected static final String COL_STORE_UPCMING_VISIT_DATE = "MEETING_DATE";
	protected static final String COL_STORE_PLAYSTATION_REP = "PLAYSTATION_REP";
	protected static final String COL_STORE_COMMENTS = "COMMENTS";
	protected static final String COL_SURVEY_NAME = "Survey";
	protected static final String COL_COMPLETED_ON = "Completed On";
	protected static final String COL_QUESTION = "Question";
	protected static final String COL_ANSWER = "Answer";
	protected static final String COL_COMMENT = "store_comment";
	protected static final String COL_COMMENT_DATE = "Creation Date";
	protected static final String COL_FIXTURE_SERIAL_NUM = "fixture_serialnumber";
	protected static final String COL_CONSOLE_SERIAL_NUM = "interactive_serialnumber";
	protected static final String COL_CONSOLE_SERIAL_NAME = "interactive_console_name";
	protected static final String COL_INTERACTIVE_COMMENT = "comments";
	protected static final String COL_FIXTURE_NAME = "fixture_name";
	protected static final String COL_INSTALL_DATE = "install_date";
	protected static final String COL_INTERACTIVE_ID = "Interactive Id";
	protected static final String COL_TRAIT_ID = "Trait Id";
	protected static final String COL_INTERACTIVE_PUSH_ID = "Id";
	protected static final String COL_MAC_ADDRESS = "MAC Address";
	protected static final String COL_IP_ADDRESS = "IP Address";
	protected static final String COL_NAT_TYPE = "NAT TYPE";
	protected static final String COL_NOTES = "NOTES";
	protected static final String COL_LANGUAGE = "LANGUAGE";
	protected static final String COL_HARDWIRED = "HARDWIRED";
	protected static final String COL_SYSTEM_NAME = "SYSTEM NAME";
	protected static final String COL_FIRMWARE_VERSION = "FIRMWARE VERSION";
	protected static final String COL_FILE_NAME= "FILE_NAME";
	protected static final String COL_UPLOADED_DATE = "UPLOADED_DATE";
	protected static final String COL_UPLOADED_BY= "UPLOADED_BY";
	protected static final String COL_UPLOAD_ID= "ID";
	protected static final String COL_UPLOADED_STATUS = "STATUS";
	protected static final String COL_STORE_BUGS = "BUG_DESCRIPTION_STORE" ;
	protected static final String COL_TRANSIT_BUGS = "BUG_DESCRIPTION_TRANSIT" ;
	protected static final String COL_PROFILE_BUGS = "BUG_DESCRIPTION_PROFILE";
	protected static final String COL_INTERACTIVE_BUGS = "BUG_DESCRIPTION_INTERACTIVE";
	protected static final String COL_INSERTED_RECORDS = "INSERTED_RECORDS";
	protected static final String COL_UPDATED_RECORDS = "UPDATED_RECORDS";
	protected static final String COL_DELETED_RECORDS = "DELETED_RECORDS";
	protected static final String COL_UNPROCESSED_RECORDS = "UNPROCESSED_RECORDS" ;
	protected static final String COL_STORE_LATITUDE = "LATITUDE" ;
	protected static final String COL_STORE_LONGITUDE = "LONGITUDE" ;
    protected static final String COL_STORE_TYPE = "STORE_TYPE" ;

	
	@Override
	public List<StoreListDTO> getStoreList(
			StoreSearchParamDTO storeSearchParams, int tenantId)
					throws DataAccessException {
		log.info("Entering StoresDAOImpl ---> getStoreList");
		boolean searchStringCheck = false;
		List<StoreListDTO> storeListDTOs = new ArrayList<StoreListDTO>();

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("getStoresList");
			String sql = query.getQuery();
			sql = sql.trim();
			sql = sql.replace(":INSTALLID", ""+tenantId);
			if(storeSearchParams.getMerchant().size() > 0)
			{
				sql = sql.concat(" AND SMMT.NAME IN (?) ");
				sql = setList(sql, storeSearchParams.getMerchant(),5);
				searchStringCheck = true;
			}
			if(storeSearchParams.getState().size() > 0)
			{
				sql = sql.concat(" AND STT.ABBREVIATION IN (?) ");
				sql = setList(sql, storeSearchParams.getState(), 5);
				searchStringCheck = true;
			}
			if(storeSearchParams.getTerritory().size() > 0)
			{
				sql = sql.concat(" AND SMT.NAME IN (?) ");
				sql = setList(sql, storeSearchParams.getTerritory(), 5);
				searchStringCheck = true;
			}
			if(storeSearchParams.getMerchandiser().size() > 0)
			{
				sql = sql.concat(" AND CONCAT(SMM.FIRST_NAME,' ',SMM.LAST_NAME) IN (?) ");
				sql = setList(sql, storeSearchParams.getMerchandiser(), 5);
				searchStringCheck = true;
			}
			if(storeSearchParams.getDmStore().size() > 0)
			{
				sql = sql.concat(" AND CONCAT(DM.FIRST_NAME,' ',DM.LAST_NAME) IN (?) ");
				sql = setList(sql, storeSearchParams.getDmStore(), 5);
				searchStringCheck = true;
			}
			if(storeSearchParams.getCityStore().size() > 0)
			{
				sql = sql.concat(" AND SMS.CITY IN (?) ");
				sql = setList(sql, storeSearchParams.getCityStore(), 5);
				searchStringCheck = true;
			}
			if(storeSearchParams.getTerritoryStatus().size() > 0)
			{
				sql = sql.concat(" AND CASE WHEN SMM.ID IS NULL THEN 'Non-Merch' ELSE STTY.DESCRIPTION END IN (?)");
				sql = setList(sql, storeSearchParams.getTerritoryStatus(), 5);
				searchStringCheck = true;
			}

			if(storeSearchParams.getPlatform().size() > 0)
			{
				sql = sql.concat(" AND PLATFORM.NAME IN (?) ");

				sql = setList(sql, storeSearchParams.getPlatform(), 5);
				searchStringCheck = true;

			}
			if(storeSearchParams.getModel().size() > 0)
			{
				sql = sql.concat(" AND MODEL.MODEL IN (?) ");

				sql = setList(sql, storeSearchParams.getModel(), 5);
				searchStringCheck = true;

			}

			if(storeSearchParams.getSpaceDesc().size() > 0)
			{
				sql = sql.concat(" AND SD.VALUE IN (?) ");

				sql = setList(sql, storeSearchParams.getSpaceDesc(), 5);
				searchStringCheck = true;

			}
			if(storeSearchParams.getCustomerType().size() > 0)
			{
				sql = sql.concat(" AND CT.VALUE IN (?) ");

				sql = setList(sql, storeSearchParams.getCustomerType(), 5);
				searchStringCheck = true;

			}
			if(storeSearchParams.getEndCapSize().size() > 0)
			{
				sql = sql.concat(" AND ECS.VALUE IN (?) ");

				sql = setList(sql, storeSearchParams.getEndCapSize(), 5);
				searchStringCheck = true;

			}
			if(storeSearchParams.getEndCapDesc().size() > 0)
			{
				sql = sql.concat(" AND ECD.VALUE IN (?) ");
				sql = setList(sql, storeSearchParams.getEndCapDesc(), 5);
				searchStringCheck = true;

			}
			if(storeSearchParams.getStoreType().size() > 0)
			{
				sql = sql.concat(" AND ST.VALUE IN (?) ");

				sql = setList(sql, storeSearchParams.getStoreType(), 5);
				searchStringCheck = true;

			}
			if(storeSearchParams.getAcv() != null && storeSearchParams.getAcv().trim().length()>0)
			{
				sql = sql.concat(" AND ACV.VALUE like '%" + storeSearchParams.getAcv().toUpperCase() + "%'");
				searchStringCheck = true;
				//	pstmt.setString(5, "%"+storeSearchParams.getAcv()+ "%");
				searchStringCheck = true;
			}

			if(searchStringCheck == false)
			{
				sql = sql.concat(" ORDER BY SMS.MODIFIED_ON DESC LIMIT 100");
			}else {
				sql = sql.concat(" ORDER BY SMS.ID DESC");
			}


			if(("yes").equalsIgnoreCase(storeSearchParams.getActiveStore()))
			{
				sql = sql.replace(":INACTIVE", "AND ifnull(SMS.INACTIVE_DATE,sysdate()+1) > sysdate()");
			}
			else {
				sql = sql.replace(":INACTIVE", "");
			}

			if(("yes").equalsIgnoreCase(storeSearchParams.getInactiveStore()))
			{
				sql = sql.replace(":INACTIVE", "AND SMS.INACTIVE_DATE is not null");

			}
			else 
			{
				sql = sql.replace(":INACTIVE", "AND ifnull(SMS.INACTIVE_DATE,sysdate()+1) > sysdate()");
			}
            
            if(("yes").equalsIgnoreCase(storeSearchParams.getRemoteStores()))
            {
                sql = sql.replace(":STORETYPE", "AND UPPER(SMS.STORE_TYPE) = 'REMOTE' ");
            }
            else if(("yes").equalsIgnoreCase(storeSearchParams.getMerchandisedStores()))
            {
                sql = sql.replace(":STORETYPE", "AND UPPER(SMS.STORE_TYPE) = 'MERCHANDISED' ");
            }else if(("yes").equalsIgnoreCase(storeSearchParams.getNonMerchandisedStores()))
            {
                sql = sql.replace(":STORETYPE", "AND UPPER(SMS.STORE_TYPE) = 'NON-MERCH' ");
            }else
            {
                sql = sql.replace(":STORETYPE", " ");
            }


			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {		
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, "%"+storeSearchParams.getStoreName()+ "%");
				//	pstmt.setString(2, "%"+storeSearchParams.getAcv()+ "%");
				//	pstmt.setString(3, "%"+storeSearchParams.getDm()+ "%");
				pstmt.setDate(2,  getStringAsDate(storeSearchParams.getStartDate()));
				pstmt.setDate(3,  getStringAsDate(storeSearchParams.getEndDate()));
				pstmt.setInt(4, tenantId);
				rs = pstmt.executeQuery();

				StoreListDTO storeListDTO = null;
				while (rs.next()) 
				{
					storeListDTO = new StoreListDTO();
					storeListDTO.setAddress(rs.getString("Address"));
					storeListDTO.setAddress2(rs.getString("Address2"));
					storeListDTO.setRetailer(rs.getString("Merchant"));
					storeListDTO.setCity(rs.getString("City"));
					storeListDTO.setPhone(rs.getString("Phone"));
					storeListDTO.setRepName(rs.getString("Playstation Rep"));
					storeListDTO.setStateAbbr(rs.getString("State"));
					storeListDTO.setStoreId(rs.getInt("Store ID"));
					storeListDTO.setStoreName(rs.getString("Store"));
					storeListDTO.setTerritory(rs.getString("Territory"));
					storeListDTO.setZip(rs.getString("Zip"));
					storeListDTO.setRm(rs.getString("RM"));
					storeListDTO.setDm(rs.getString("DM"));
					storeListDTO.setTerritoryStatus(rs.getString("Territory Status"));
					storeListDTO.setState(rs.getString("StateName"));
					storeListDTO.setRating(rs.getString("Rating"));
					storeListDTO.setStoreNumber(rs.getString("Code"));
					storeListDTO.setStateId(rs.getInt("STATE ID"));
					storeListDTO.setTerritoryId(rs.getInt("Territory ID"));
					storeListDTO.setMerchantId(rs.getInt("MERCHANT ID")); 
					storeListDTO.setStatus(rs.getString(COL_STATUS));
					storeListDTO.setLatitude(rs.getString(COL_STORE_LATITUDE));
					storeListDTO.setLongitude(rs.getString(COL_STORE_LONGITUDE));
                    storeListDTO.setStoreType(rs.getString(COL_STORE_TYPE));
					//storeListDTO = getLatitudeLongitude(storeListDTO,tenantId);
					storeListDTOs.add(storeListDTO);
				}
				log.info("Exiting StoresDAOImpl ---> getStoreList");
				return storeListDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query " +e.getMessage() +" " + Calendar.getInstance().getTime());		
				e.printStackTrace();
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		
		log.info("Exiting StoresDAOImpl ---> getStoreList");
		return null;	

	}

	private StoreListDTO getLatitudeLongitude(StoreListDTO storeListDTO,int tenantId) throws DataAccessException
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> getLatitudeLongitude ");
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getLatitudeLongitude");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		//StoreListDTO storeListDTO = new StoreViewDTO();
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, storeListDTO.getStoreId());
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			while (rs.next()) 
			{
				storeListDTO.setLatitude(rs.getString(COL_STORE_LATITUDE));
				storeListDTO.setLongitude(rs.getString(COL_STORE_LONGITUDE));
				
			}
		
			return storeListDTO;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreInfo " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			log.info(tenantId + " Exiting StoresDAOImpl ---> getLatitudeLongitude");
		}
	}
	
	return null;	
	
	
	
	}

	@Override
	public int createStore(CreateStoreDTO createStoreDTO, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> createStore---> " + createStoreDTO.getStoreName());
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		int storeId= -1;
		try {
			
				Query query = (Query) getQueries().get("insertStore");
				String sqlQuery = query.getQuery();
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				pstmt.setInt(1, createStoreDTO.getTerritory());
				pstmt.setInt(2, createStoreDTO.getMerchantAssociation());
				pstmt.setInt(3, createStoreDTO.getStateOrProv());
				pstmt.setString(4, createStoreDTO.getStoreName());
				pstmt.setString(5, createStoreDTO.getAddress());
				pstmt.setString(6, createStoreDTO.getAddress2());
				pstmt.setString(7, createStoreDTO.getCity());
				pstmt.setString(8, createStoreDTO.getZipCode());
				pstmt.setString(9, createStoreDTO.getPhone());
				pstmt.setInt(10, createStoreDTO.getStoreNumber());
				pstmt.setString(11, createStoreDTO.getStoreRating());
				pstmt.setInt(12, tenantId);
                pstmt.setString(13, createStoreDTO.getStoreType());
                pstmt.setInt(14, createStoreDTO.getMerchantAssociation());
                pstmt.setString(15, createStoreDTO.getStoreName());
                pstmt.setString(16, createStoreDTO.getAddress());
                pstmt.setString(17, createStoreDTO.getAddress2());
                pstmt.setString(18, createStoreDTO.getCity());
                pstmt.setInt(19, createStoreDTO.getStateOrProv());
                pstmt.setString(20, createStoreDTO.getZipCode());
                pstmt.setString(21, createStoreDTO.getPhone());
                pstmt.setInt(22, createStoreDTO.getTerritory());
                pstmt.setString(23, createStoreDTO.getStoreType());
                
				int inserted = pstmt.executeUpdate();
				if(inserted > 0)
				{
					rs = pstmt.getGeneratedKeys();
					if(rs.next())
					{
						storeId = rs.getInt(1);
					}
				}
				if(tenantId == 5)
					insertLatitudeLongitude(""+storeId,createStoreDTO,tenantId);	
			log.info("Exiting StoresDAOImpl ---> createStore");	
			return storeId;
			
		} catch (Exception ex) {
			log.error(tenantId+"Unable to execute the query createStore " +ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			
		}
		
	
	}


	@Override
	public CreateStoreDTO getselectedStoreDetails(int tenantId, String storeID)throws DataAccessException {
		log.info("Entering StoresDAOImpl ---> getselectedStoreDetails --->storeId-->" +storeID);
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getStoreInfo");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeID);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			
			CreateStoreDTO createStoreDTO = new CreateStoreDTO();
			while (rs.next()) 
			{
				
				createStoreDTO.setTerritoryName(rs.getString("Territory"));
				
			}
			
			return createStoreDTO;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreInfo",e);	
			
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info("Exiting StoresDAOImpl ---> getselectedStoreDetails");
	return null;	
	

	
	}



	@Override
	public int moveStore(List<String> storeIds,String id, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> moveStore ---> storeIds ---> " + storeIds + " territoryId--->" +id);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		int count = 0;
			
		try {
			//	if(action.equalsIgnoreCase("territoryMove") ){
				Query query = (Query) getQueries().get("updateStoreTerritory");
				String sqlQuery = query.getQuery();
				con = ConnectionManager.instance().getConnection();
				sqlQuery = setList(sqlQuery, storeIds, 2);
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setString(1, id);
				pstmt.setInt(2, tenantId);
				count = pstmt.executeUpdate();	
			
		} catch (Exception ex) {
			log.error(tenantId+"Unable to execute the query - moveStore",ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> moveStore");
		return count;

	
	}

	@Override
	public XSSFWorkbook getStoreListExport(List<String> storeIds, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreListExport ---> storeIds ---> " + storeIds);
		int itemCount = storeIds.size();
		Query query = (Query) getQueries().get("getStoreListExport");
		String sql = query.getQuery();
		for ( int ic = 0 ; ic < itemCount ; ic ++)
			if(ic == 0){
				sql = sql.trim() +" and SMS.ID = "+storeIds.get(ic);
			}else{
				sql = sql.trim() +" or SMS.ID = "+storeIds.get(ic);
			}
			
			
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {		
			con = ConnectionManager.instance().getConnection();
			
			XSSFWorkbook workbook = new XSSFWorkbook();
		    //Create a blank sheet
		    XSSFSheet sheet = workbook.createSheet("Store List");
		   	pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, tenantId);
			rs = pstmt.executeQuery();
			ResultSetMetaData  metaData = rs.getMetaData();
			int columnsCount = metaData.getColumnCount();
			int rownum = 0;
	        Row row = sheet.createRow(rownum++);
	        for(int i = 0; i<columnsCount;i++)
	        {
	        	Cell cell = row.createCell(i);
				cell.setCellValue(metaData.getColumnLabel(i+1));
	        }
	        while(rs.next())
			{
			 	row = sheet.createRow(rownum++);
		        for(int i = 0; i<columnsCount ;i++)
		        {
		        	Cell cell = row.createCell(i);
		        	String value  = rs.getString(i+1);
		        	if(value != null)
		        	{
		        		cell.setCellValue(value.trim());	
		        	}else
		        	{
		        		cell.setCellValue(value);
		        	}
		        }			        
			}
	        
	        return workbook;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreListExport",e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreListExport");
		return null;	
	
	}

	@Override
	public void updateStore(String editStoreId, CreateStoreDTO createStoreDTO,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> updateStore ---> " + createStoreDTO.getStoreName());
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		try {
			
				Query query = (Query) getQueries().get("updateStore");
				String sqlQuery = query.getQuery();
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				//pstmt = con.prepareStatement(sqlQuery);
				pstmt.setString(1, editStoreId);
				pstmt.setInt(2, createStoreDTO.getTerritory());
				pstmt.setInt(3, createStoreDTO.getMerchantAssociation());
				pstmt.setInt(4, createStoreDTO.getStateOrProv());
				pstmt.setString(5, createStoreDTO.getStoreName());
				pstmt.setString(6, createStoreDTO.getAddress());
				pstmt.setString(7, createStoreDTO.getAddress2());
				pstmt.setString(8, createStoreDTO.getCity());
				pstmt.setString(9, createStoreDTO.getZipCode());
				pstmt.setString(10, createStoreDTO.getPhone());
				pstmt.setInt(11, createStoreDTO.getStoreNumber());
				pstmt.setString(12, createStoreDTO.getStoreRating());
				pstmt.setInt(13, tenantId);
                pstmt.setString(14, createStoreDTO.getStoreType());
                pstmt.setString(15, editStoreId);

				System.out.println(pstmt.toString());
				pstmt.executeUpdate();
				if(tenantId == 5)
					insertLatitudeLongitude(editStoreId,createStoreDTO,tenantId);
			
		} catch (Exception ex) {
			log.error(tenantId+"Unable to execute the query " +ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
			
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> updateStore");
	
	}

	private void insertLatitudeLongitude(String storeId,CreateStoreDTO createStoreDTO, int tenantId) throws DataAccessException
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> insertLatitudeLongitude ---> storeId " + storeId);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		Query query = null;
		query = (Query) getQueries().get("insertLatitudeLongitude");
		String sql = query.getQuery();		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeId);
			if("".equals(createStoreDTO.getLongitude()))
				pstmt.setNull(2, Types.DOUBLE);
			else
				pstmt.setString(2, createStoreDTO.getLongitude());
			if("".equals(createStoreDTO.getLatitude()))
				pstmt.setNull(3, Types.DOUBLE);
			else
				pstmt.setString(3, createStoreDTO.getLatitude());
			pstmt.setInt(4, tenantId);
			if("".equals(createStoreDTO.getLongitude()))
				pstmt.setNull(5, Types.DOUBLE);
			else
				pstmt.setString(5, createStoreDTO.getLongitude());
			if("".equals(createStoreDTO.getLongitude()))
				pstmt.setNull(6, Types.DOUBLE);
			else
				pstmt.setString(6, createStoreDTO.getLatitude());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			log.error("TenantId - " + tenantId + " Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			log.info(tenantId + " Exiting StoresDAOImpl ---> insertLatitudeLongitude ");
		}
	}

	@Override
	public List<ProjectDTO> getProjectStoreList(String merchandiserId,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getProjectStoreList ---> merchandiserId " + merchandiserId);
		List<ProjectDTO> projectDTOs = new ArrayList<ProjectDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getStoreProjectList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, merchandiserId);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			ProjectDTO projectDTO = null;
			while (rs.next()) 
			{
				projectDTO = new ProjectDTO();
				projectDTO.setCompletionPercentage(rs.getString(COL_COMPLETION_PERCENTAGE));
				projectDTO.setCreatedBy(rs.getString(COL_CREATED_BY));
				projectDTO.setCreatedOn(rs.getString(COL_CREATED_ON));
				projectDTO.setEndDate(rs.getString(COL_END_DATE));
				projectDTO.setNumberOfStores(rs.getInt(COL_NO_OF_STORES));
				projectDTO.setProjectName(rs.getString(COL_PROJECT_NAME));
				projectDTO.setProjectNumber(rs.getInt(COL_PROJECT_ID));
				projectDTO.setStartDate(rs.getString(COL_START_DATE));
				projectDTO.setStatus(rs.getString(COL_STATUS));
				projectDTOs.add(projectDTO);
			}
			
			return projectDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreProjectList " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getProjectStoreList");
	return null;	
	
	
	}

	@Override
	public StoreViewDTO getStoreInfo(String storeId, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreInfo ---> storeId " + storeId);
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getStoreDetails");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		StoreViewDTO storeViewDTO = new StoreViewDTO();
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeId);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			while (rs.next()) 
			{
				storeViewDTO.setStoreName(rs.getString(COL_STORE_NAME));
				storeViewDTO.setAddress(rs.getString(COL_STORE_ADDRESS));
				storeViewDTO.setZip(rs.getString(COL_STORE_ZIP_CODE));
				storeViewDTO.setPhone(rs.getString(COL_STORE_PHONE));
				storeViewDTO.setState(rs.getString(COL_STORE_STATE));
				storeViewDTO.setCity(rs.getString(COL_STORE_CITY));
				storeViewDTO.setMerchant(rs.getString(COL_STORE_MERCHANT));
                storeViewDTO.setStoreType(rs.getString(COL_STORE_TYPE));

			}
		
			return storeViewDTO;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreInfo " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreInfo");
	return null;	
	
	
	
	}
	
	

	@Override
	public void assignProjectsToStore(List<String> projectIds, int storeId,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> assignProjectsToStore ---> storeId ---> " + storeId +" projectIds ---> "+ projectIds);
		if (tenantId > 0 ) {			
			String sql = null;
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			Query query1 = null;
			Query query2 = null;
			
		try {		
			con = ConnectionManager.instance().getConnection();
			query1 = (Query) getQueries().get("insertStoreProjectMapping");
			sql = query1.getQuery();
			sql = setList(sql, projectIds, 4);
			pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setInt(1, storeId);
			pstmt.setInt(2, storeId);
			pstmt.setInt(3,tenantId);
			int insertStoreProjectMapping = pstmt.executeUpdate();
		}catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - insertStoreProjectMapping " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		try{
			query2 = (Query) getQueries().get("insertStoreProjectSurveyMapping");
			sql = query2.getQuery();
			sql = setList(sql, projectIds, 2);
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, storeId);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - insertStoreProjectSurveyMapping " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
		log.info(tenantId + " Exiting StoresDAOImpl ---> assignProjectsToStore");
	}

	@Override
	public List<DropDownDTO> getDropList(String field, int tenantId,
			Connection  con) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getDropList ---> " + field);
		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();
		if (tenantId > 0 ) 
		{	
			String sql  = null;
			if("dm".equalsIgnoreCase(field))
			{
				sql = "getdmlistStore";
			}else if("stateAbbr".equalsIgnoreCase(field)){
				sql = "getStateAbbrList";
			}else if("terRep".equalsIgnoreCase(field)){
				sql = "getTerRepList";
			}else if("repOnly".equalsIgnoreCase(field)){
				sql = "getRepOnlyList";
			}else if("interactive".equalsIgnoreCase(field)){
			sql = "getInteractiveList";
		}
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				if("repOnly".equalsIgnoreCase(field) || "dm".equalsIgnoreCase(field))
				{
					pstmt.setInt(2, tenantId);
				}
				rs = pstmt.executeQuery();
				
				DropDownDTO dropDownDTO = null;
				while (rs.next()) 
				{
					dropDownDTO = new DropDownDTO();
					dropDownDTO.setId(rs.getInt(1));
					dropDownDTO.setValue(rs.getString(2));
					dropDownDTOs.add(dropDownDTO);
				}
				log.info(tenantId + " Exiting StoresDAOImpl ---> getDropList ");
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - "+sql+ " " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getDropList ");
		return null;
	}

	@Override
	public List<StoreViewDTO> getStoreInteractiveInfo(String storeId,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreInteractiveInfo ---> storeId ---> " + storeId);
		List<StoreViewDTO> storeViewDTOs = new ArrayList<StoreViewDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getInteractiveForStoreList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeId);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			
			StoreViewDTO storeViewDTO = null;
			while (rs.next()) 
			{
				storeViewDTO = new StoreViewDTO();
				storeViewDTO.setInteractiveName(rs.getString(COL_STORE_NAME));
				storeViewDTO.setInteractiveType(rs.getString(COL_STORE_MODEL));
				
				storeViewDTOs.add(storeViewDTO);
			}
			
			return storeViewDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getInteractiveForStoreList " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreInteractiveInfo");
	return null;	
	
	
	}

	@Override
	public List<StoreViewDTO> getStoreTraitsInfo(String storeId, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreTraitsInfo ---> storeId ---> " + storeId);
		List<StoreViewDTO> storeViewDTOs = new ArrayList<StoreViewDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getTraitsForStoreList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeId);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			
			StoreViewDTO storeViewDTO = null;
			while (rs.next()) 
			{
				storeViewDTO = new StoreViewDTO();
				storeViewDTO.setTraitName(rs.getString(COL_STORE_CATEGORY));
				storeViewDTO.setTraitType(rs.getString(COL_STORE_VALUE));
				storeViewDTO.setId(rs.getString(COL_TRAIT_ID));
				storeViewDTOs.add(storeViewDTO);
			}
			
			return storeViewDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getTraitsForStoreList " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreTraitsInfo");
	return null;	
	
	
	}

	@Override
	public List<StoreViewDTO> getStoreCompletedVisitsInfo(String storeId,String startDate, String endDate, int tenantId)throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreTraitsInfo ---> storeId ---> " + storeId);
		List<StoreViewDTO> storeViewDTOs = new ArrayList<StoreViewDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getStoreCompletedVisitsList");
		String sql = query.getQuery();
		
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, startDate);
			pstmt.setString(2, endDate);
			pstmt.setString(3, storeId);
			pstmt.setInt(4 ,tenantId);
			rs = pstmt.executeQuery();
			
			StoreViewDTO storeViewDTO = null;
			while (rs.next()) 
			{
				storeViewDTO = new StoreViewDTO();
				storeViewDTO.setCompletedVisitName(rs.getString(COL_STORE_NAME));
				storeViewDTO.setCompletedVisitDate(rs.getString(COL_STORE_VISIT_DATE));
				
				storeViewDTOs.add(storeViewDTO);
			}
			
			return storeViewDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreCompletedVisitsList "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreTraitsInfo");
	return null;	
	
	}

	@Override
	public List<StoreViewDTO> getStoreUpcomingVisitsInfo(String storeId,String startDate, String endDate, int tenantId)throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreUpcomingVisitsInfo ---> storeId ---> " + storeId + "startDate---> " + startDate + "endDate---> " +   endDate);

		List<StoreViewDTO> storeViewDTOs = new ArrayList<StoreViewDTO>();

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("getStoreUpcomingVisitsList");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, storeId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();

				StoreViewDTO storeViewDTO = null;
				while (rs.next()) 
				{
					storeViewDTO = new StoreViewDTO();
					storeViewDTO.setMeetingDate(rs.getString(COL_STORE_UPCMING_VISIT_DATE));
					storeViewDTO.setPlayStationRep(rs.getString(COL_STORE_PLAYSTATION_REP));
					storeViewDTO.setVisitComment(rs.getString(COL_STORE_COMMENTS));

					storeViewDTOs.add(storeViewDTO);
				}

				return storeViewDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - getStoreUpcomingVisitsList " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreUpcomingVisitsInfo");
		return null;	


	}

	@Override
    public int createStoreInfoExcel(Map<String, List<StoreInfoDTO>> storeInfoMap, int tenantId, String loggedInUser) throws DataAccessException
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> createStoreInfoExcel  ");
		if(storeInfoMap != null && storeInfoMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;
			PreparedStatement pstmtId = null;
			ResultSet rs = null;

			Query queryId = null;
			String sqlId = null;		
			Query query = (Query) getQueries().get("insertStore");		
			String sql = query.getQuery();
            List<String> storesList = new ArrayList<String>();

			try {
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);

				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}

                List<String> storeNames = new ArrayList<String>();
				for(Entry<String, List<StoreInfoDTO>> entry : storeInfoMap.entrySet()) 
				{	
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					for(StoreInfoDTO storeInfoDTO : entry.getValue())
					{					
						if(storeInfoDTO.getState() == null || storeInfoDTO.getTerritory() == null || storeInfoDTO.getChain() == null)
						{							

							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@STATE@", storeInfoDTO.getState());
							placeHolderValueMap.put("@TERRITORY@", storeInfoDTO.getTerritory());
							placeHolderValueMap.put("@CHAIN@", storeInfoDTO.getChain());
							placeHolderValueMap.put("@STORENAME@", storeInfoDTO.getStoreName());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STATE_TERRITORY_CHAIN_ABSENT, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
							continue;
						}

						int stateId = -1;
						int territoryId = -1;
						int merchantId = -1;

						queryId = (Query) getQueries().get("getStateIdExcel");
						sqlId = queryId.getQuery();
						pstmtId = con.prepareStatement(sqlId);
						pstmtId.setString(1, storeInfoDTO.getState());
						pstmtId.setInt(2, tenantId);
						rs = pstmtId.executeQuery();
						if(rs.next()) {
							stateId = rs.getInt(1);
						}
						else{
							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@STATE@", storeInfoDTO.getState());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STATE_INVALID, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
						}

						queryId = (Query) getQueries().get("getTerritoryId");
						sqlId = queryId.getQuery();
						pstmtId = con.prepareStatement(sqlId);
						pstmtId.setString(1, storeInfoDTO.getTerritory());
						pstmtId.setInt(2, tenantId);
						rs = pstmtId.executeQuery();
						if(rs.next()) {
							territoryId = rs.getInt(1);
						}	
						else{
							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@TERRITORY@", storeInfoDTO.getTerritory());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.TERRITORY_INVALID, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
						}

						queryId = (Query) getQueries().get("getMerchantId");
						sqlId = queryId.getQuery();
						pstmtId = con.prepareStatement(sqlId);
						pstmtId.setString(1, storeInfoDTO.getChain());
						pstmtId.setInt(2, tenantId);					
						rs = pstmtId.executeQuery();
						if(rs.next()) {
							merchantId = rs.getInt(1);
						}
						else{
							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@CHAIN@", storeInfoDTO.getChain());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.MERCHANT_INVALID, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
						}

						if(territoryId > 0 && merchantId > 0 && stateId > 0){
                        storeNames.add(storeInfoDTO.getStoreName());

							String code = null;
							if((storeInfoDTO.getStoreName().toLowerCase()).contains(((storeInfoDTO.getChain().toLowerCase()))))
							{
								code = (storeInfoDTO.getStoreName().toLowerCase()).replace((storeInfoDTO.getChain().toLowerCase()),""); 
								code = code.trim();

							} else {
								// When the storeName doesnot contain the chainName, get the last numeric digits for the code, else null
								String[] storeTokens = storeInfoDTO.getStoreName().split(" ");
								if(storeTokens != null && storeTokens.length > 0)
								{
									String lastToken = storeTokens[storeTokens.length-1];
									log.info("Store Name : "+storeInfoDTO.getStoreName()+"; Store Chain : "+storeInfoDTO.getChain()+"; Last String Token : " + lastToken);
									lastToken = lastToken.replaceAll("\\D+", "");
									if(lastToken != null && lastToken.trim().length() > 0)
									{
										code = lastToken.trim();										
									}
								}
							}
							
							pstmt.setInt(1, territoryId);
							pstmt.setInt(2, merchantId);
							pstmt.setInt(3, stateId);
							pstmt.setString(4, storeInfoDTO.getStoreName());
							pstmt.setString(5, storeInfoDTO.getAddress());
							pstmt.setString(6, storeInfoDTO.getAddress2());
							pstmt.setString(7, storeInfoDTO.getCity());
							pstmt.setString(8, storeInfoDTO.getZip());
							pstmt.setString(9, storeInfoDTO.getPhone());
							pstmt.setObject(10, code);
							pstmt.setString(11, storeInfoDTO.getRating());
							pstmt.setInt(12, tenantId);
							if(storeInfoDTO.getStoreType() != null && storeInfoDTO.getStoreType().length() > 0){								
								pstmt.setString(13, storeInfoDTO.getStoreType().toUpperCase());
							}
							else{
								pstmt.setString(13, "MERCHANDISED");
							}
							pstmt.setInt(14, merchantId);
							pstmt.setString(15, storeInfoDTO.getStoreName());
							pstmt.setString(16, storeInfoDTO.getAddress());
							pstmt.setString(17, storeInfoDTO.getAddress2());
							pstmt.setString(18, storeInfoDTO.getCity());
							pstmt.setInt(19, stateId);
							pstmt.setString(20, storeInfoDTO.getZip());
							pstmt.setString(21, storeInfoDTO.getPhone());
							pstmt.setInt(22, territoryId);
							if(storeInfoDTO.getStoreType() != null && storeInfoDTO.getStoreType().length() > 0){								
								pstmt.setString(23, storeInfoDTO.getStoreType().toUpperCase());
							}
							else{
								pstmt.setString(23, "MERCHANDISED");
							}
							pstmt.addBatch();							
						}else{
							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@STATE@", storeInfoDTO.getState());
							placeHolderValueMap.put("@TERRITORY@", storeInfoDTO.getTerritory());
							placeHolderValueMap.put("@CHAIN@", storeInfoDTO.getChain());
							placeHolderValueMap.put("@STORENAME@", storeInfoDTO.getStoreName());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STATE_TERRITORY_CHAIN_INVALID, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
						}
					}
					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addStoreInfoerr(excelStatusDTO);					
					}
				}
                Map<String,String> fromTerritoryIds = getStoreAndTerrInfoWithNames(storeNames,tenantId);
				int[] insertedStore = pstmt.executeBatch();				
                Map<String,String> toTerritoryIds = getStoreAndTerrInfoWithNames(storeNames,tenantId);

				for(int i : insertedStore){
					if(i == 1){
						statusDTO.setInserted((statusDTO.getInserted())+1);
					}
					else if(i == 2){
						statusDTO.setUpdated((statusDTO.getUpdated())+1);
					}
				}
                if(insertedStore.length > 0)
                {
                    insertTerrRunningLogs(fromTerritoryIds, toTerritoryIds, null, tenantId, loggedInUser, null, "STORE UPLOAD");
                }
                
				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);
				return 0;
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage(),e);
			} finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> createStoreInfoExcel  ");
		return 0;
	}
	
	@Override
	public int createStoreTransitExcel(Map<String, List<TransitGeographyDTO>> transitGeoMap, int tenantId) throws DataAccessException
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> createStoreTransitExcel  ");
		if(transitGeoMap != null && transitGeoMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;
			PreparedStatement pstmdId = null;
			PreparedStatement pstmtUpd = null;
			ResultSet rs = null;

			Query query = (Query) getQueries().get("insertStoreTransit");
			Query queryId = (Query) getQueries().get("getStoreId");
			Query queryUpd = (Query) getQueries().get("updateStoreModified");

			String sqlId = queryId.getQuery();
			String sql = query.getQuery();
			String sqlUpd = queryUpd.getQuery();

			try {
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmdId = con.prepareStatement(sqlId);
				pstmtUpd = con.prepareStatement(sqlUpd);
				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}

				for(Entry<String, List<TransitGeographyDTO>> entry : transitGeoMap.entrySet()) 
				{	
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					int storeId = -1;
					if(entry.getKey() != null)
					{
						pstmdId.setString(1, entry.getKey());
						pstmdId.setInt(2, tenantId);
						rs = pstmdId.executeQuery();
						if(rs.next())
						{
							storeId = rs.getInt(1);
						}

						for(TransitGeographyDTO storeTransitDTO : entry.getValue())
						{
							if(storeId > 0)
							{
								pstmt.setInt(1, storeId);
								pstmt.setString(2, storeTransitDTO.getTransitGeographyCategory());
								pstmt.setString(3, storeTransitDTO.getTrait());
								pstmt.setInt(4, tenantId);
								pstmt.setString(5, storeTransitDTO.getTrait());
								pstmt.addBatch();	

								pstmtUpd.setInt(1, storeId);
								pstmtUpd.setInt(2, tenantId);
								pstmtUpd.executeUpdate();
							} else {
								Map<String, String> placeHolderValueMap = new HashMap<String, String>();
								placeHolderValueMap.put("@CATEGORY@", storeTransitDTO.getTransitGeographyCategory());
								placeHolderValueMap.put("@STORENAME@", entry.getKey());
								excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_TRANSIT_ADD, placeHolderValueMap));
								statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
							}
						}
					}else {
						Map<String, String> placeHolderValueMap = new HashMap<String, String>();
						TransitGeographyDTO storeTransitDTO = (entry.getValue() != null) ? entry.getValue().get(0) : null;
						placeHolderValueMap.put("@CATEGORY@", (storeTransitDTO == null) ? "" : storeTransitDTO.getTransitGeographyCategory());
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_ABSENT_TRANSIT_ADD, placeHolderValueMap));
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}	

					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addTransitGeoerr(excelStatusDTO);					
					}
				}
				int[] insertedTransit = pstmt.executeBatch();				
				for(int i : insertedTransit){
					if(i == 1){
						statusDTO.setInserted((statusDTO.getInserted())+1);
					}
					else if(i == 2){
						statusDTO.setUpdated((statusDTO.getUpdated())+1);
					}
				}
				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage(),e);
			} finally {
				ConnectionManager.instance().cleanUp(null, pstmdId, null);
				ConnectionManager.instance().cleanUp(null, pstmtUpd, null);
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> createStoreTransitExcel  ");
		return 0;
	}

	@Override
	public int createStoreProfileExcel(Map<String, List<StoreProfileDTO>> storeProfileMap, int tenantId) throws DataAccessException 
	{	
		log.info(tenantId + " Entering StoresDAOImpl ---> createStoreProfileExcel  ");
		if(storeProfileMap != null && storeProfileMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;
			PreparedStatement pstmdId = null;
			PreparedStatement pstmtUpd = null;
			ResultSet rs = null;

			Query query = (Query) getQueries().get("insertStoreProfile");
			Query queryId = (Query) getQueries().get("getStoreId");
			Query queryUpd = (Query) getQueries().get("updateStoreModified");

			String sql = query.getQuery();
			String sqlId = queryId.getQuery();			
			String sqlUpd = queryUpd.getQuery();			

			try {
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmdId = con.prepareStatement(sqlId);
				pstmtUpd = con.prepareStatement(sqlUpd);
				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}
				for(Entry<String, List<StoreProfileDTO>> entry : storeProfileMap.entrySet()) 
				{
					int storeId= -1;
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					if(entry.getKey() != null)
					{
						pstmdId.setString(1, entry.getKey());
						pstmdId.setInt(2, tenantId);
						rs = pstmdId.executeQuery();
						if(rs.next())
						{
							storeId = rs.getInt(1);
						}
						for(StoreProfileDTO storeProfileDTO : entry.getValue())
						{
							if(storeId > 0)
							{
								pstmt.setInt(1, storeId);
								pstmt.setString(2, storeProfileDTO.getStoreProfileCategory());
								pstmt.setString(3, storeProfileDTO.getTrait());
								pstmt.setInt(4, tenantId);
								pstmt.setString(5, storeProfileDTO.getTrait());
								pstmt.addBatch();	
								
								pstmtUpd.setInt(1, storeId);
								pstmtUpd.setInt(2, tenantId);
								pstmtUpd.executeUpdate();
							} else {
								Map<String, String> placeHolderValueMap = new HashMap<String, String>();
								placeHolderValueMap.put("@CATEGORY@", storeProfileDTO.getStoreProfileCategory());
								placeHolderValueMap.put("@STORENAME@", entry.getKey());
								excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_PROFILE_ADD, placeHolderValueMap));
								statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
							}
						}
					}else {
						Map<String, String> placeHolderValueMap = new HashMap<String, String>();
						StoreProfileDTO storeProfileDTO = (entry.getValue() != null) ? entry.getValue().get(0) : null;
						placeHolderValueMap.put("@CATEGORY@", (storeProfileDTO == null) ? "" : storeProfileDTO.getStoreProfileCategory());
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_ABSENT_PROFILE_ADD, placeHolderValueMap));
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}

					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addStoreProfErr(excelStatusDTO);					
					}
				}
				int[] insertedProfile = pstmt.executeBatch();				
				for(int i : insertedProfile){
					if(i == 1){
						statusDTO.setInserted((statusDTO.getInserted())+1);
					}
					else if (i ==2){
						statusDTO.setUpdated((statusDTO.getUpdated())+1);
					}
				}

				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage(),e);
			} finally {
				ConnectionManager.instance().cleanUp(null, pstmdId, null);
				ConnectionManager.instance().cleanUp(null, pstmtUpd, null);
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> createStoreProfileExcel  ");
		return 0;
	}

	@Override
	public int createStoreInteractiveExcel(
			Map<String, List<InteractiveChangesDTO>> interactiveMap,
			int tenantId) throws DataAccessException  {
		log.info(tenantId + " Entering StoresDAOImpl ---> createStoreInteractiveExcel  ");
		int storeId= -1;
		int interactiveId = -1;
		int[] inserted  = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtId = null;
		PreparedStatement pstmtSId = null;
		PreparedStatement pstmtUpd = null;
		ResultSet rs = null;
		Connection con = null;
		Query query = null;
		Query queryId = null;
		Query queryUpd = null;
		Query querySId = null;
		query = (Query) getQueries().get("insertStorePushInteractive");
		querySId = (Query) getQueries().get("getStoreId");
		queryUpd = (Query) getQueries().get("updateStoreModified");
		String sqlId = querySId.getQuery();
		String sql = query.getQuery();
		String sqlUpd = queryUpd.getQuery();
		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmtSId = con.prepareStatement(sqlId);
			pstmtUpd = con.prepareStatement(sqlUpd);

			for (Entry<String, List<InteractiveChangesDTO>> entry : interactiveMap.entrySet()) {
				String key = entry.getKey();
				if(key != null){
					pstmtSId.setString(1, key);
					pstmtSId.setInt(2, tenantId);
					rs = pstmtSId.executeQuery();
					if(rs.next())
					{
						storeId = rs.getInt(1);
					}
				}
				if(storeId > 0){
					List<InteractiveChangesDTO> interactiveDTOs = entry.getValue();

					for(InteractiveChangesDTO interactiveDTO : interactiveDTOs ){
						if(interactiveDTO.getModel() != null || interactiveDTO.getInteractiveCategory() != null){
							queryId = (Query) getQueries().get("getInteractiveId");
							sqlId = queryId.getQuery();
							pstmtId = con.prepareStatement(sqlId);
							pstmtId.setString(1, interactiveDTO.getModel());
							pstmtId.setString(2, interactiveDTO.getInteractiveCategory());
							pstmtId.setInt(3, tenantId);
							rs = pstmtId.executeQuery();
							if(rs.next())
							{
								interactiveId = rs.getInt(1);
							}
						}
						if(interactiveId > 0){
							pstmt.setInt(1, storeId);
							pstmt.setInt(2, interactiveId);
							pstmt.setString(3, interactiveDTO.getCurrConSerNum());
							pstmt.setString(4, interactiveDTO.getConsoleName());
							pstmt.setString(5, interactiveDTO.getFixtureSerialNum());
							pstmt.setString(6, interactiveDTO.getFixtureSerialName());
							pstmt.setInt(7,tenantId);
							pstmt.setString(8,interactiveDTO.getQty());
							//	pstmt.setString(9, interactiveDTO.getUpdConSerNum());
							pstmt.addBatch();

							pstmtUpd.setInt(1, storeId);
							pstmtUpd.setInt(2,tenantId);
							pstmtUpd.addBatch();
						}
						pstmtUpd.executeBatch();
						inserted = pstmt.executeBatch();
					}
				}
			}
		}catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {
			try {
				pstmtId.close();
				pstmtUpd.close();
				pstmtSId.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> createStoreInteractiveExcel  ");
		if(inserted != null)
			return inserted.length;
			else
				return 0;
	}

	@Override
	public int deleteStoreInteractiveExcel(
			Map<String, List<InteractiveChangesDTO>> deleteInteractiveMap,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteStoreInteractiveExcel  ");
		int storeId= -1;
		int interactiveId = -1;
		int[] deleted  = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmdId = null;
		PreparedStatement pstmtUpd = null;
		PreparedStatement pstmdSId = null;
		ResultSet rs = null;
		Connection con = null;
		Query query = null;
		Query queryId = null;
		Query querySId = null;
		Query queryUpd = null;
		query = (Query) getQueries().get("deleteStorePushInteractive");
		querySId = (Query) getQueries().get("getStoreId");
		queryUpd = (Query) getQueries().get("updateStoreModified");
		String sqlId = querySId.getQuery();
		String sql = query.getQuery();
		String sqlUpd = queryUpd.getQuery();		
		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmdSId = con.prepareStatement(sqlId);
			pstmtUpd = con.prepareStatement(sqlUpd);

			for (Entry<String, List<InteractiveChangesDTO>> entry : deleteInteractiveMap.entrySet()) {
				String key = entry.getKey();
				if(key != null){
					pstmdSId.setString(1, key);
					pstmdSId.setInt(2, tenantId);
					rs = pstmdSId.executeQuery();
					if(rs.next())
					{
						storeId = rs.getInt(1);
					}
				}
				if(storeId > 0){
					List<InteractiveChangesDTO> interactiveDTOs = entry.getValue();
					for(InteractiveChangesDTO interactiveDTO : interactiveDTOs ){

						if(interactiveDTO.getModel() != null || interactiveDTO.getInteractiveCategory() != null){
							queryId = (Query) getQueries().get("getInteractiveId");
							sqlId = queryId.getQuery();
							pstmdId = con.prepareStatement(sqlId);
							pstmdId.setString(1, interactiveDTO.getModel());
							pstmdId.setString(2, interactiveDTO.getInteractiveCategory());
							pstmdId.setInt(3, tenantId);
							rs = pstmdId.executeQuery();
							if(rs.next())
							{
								interactiveId = rs.getInt(1);
							}

						}else
							break;


						pstmt.setInt(1, storeId);
						pstmt.setInt(2, interactiveId);
						pstmt.setString(3, interactiveDTO.getCurrConSerNum());
						pstmt.setString(4, interactiveDTO.getConsoleName());
						pstmt.setString(5, interactiveDTO.getFixtureSerialNum());
						pstmt.setString(6, interactiveDTO.getFixtureSerialName());
						pstmt.setInt(7,tenantId);

						pstmtUpd.setInt(1,storeId );
						pstmtUpd.setInt(2, tenantId);
						pstmtUpd.addBatch();
						pstmt.addBatch();
					}
					pstmtUpd.executeBatch();
					deleted = pstmt.executeBatch();
				}
			} 
		}catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {					
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteStoreInteractiveExcel  ");
		if(deleted != null)
			return deleted.length;
			else
				return 0;
	}

	@Override
    public int deleteStoreInfoExcel(Map<String, List<StoreInfoDTO>> storeInfodeleteMap, int tenantId, String loggedInUser) throws DataAccessException  
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteStoreInfoExcel  ");
		int storeId= -1;
        int territoryId = 0;
		if(storeInfodeleteMap != null && storeInfodeleteMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;	
			PreparedStatement pstmdId = null;
			ResultSet rs = null;
			Query query = (Query) getQueries().get("inactiveStore");
			Query querySId = (Query) getQueries().get("getStoreId");
			String sql = query.getQuery();
			String sqlId = querySId.getQuery();
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmdId = con.prepareStatement(sqlId);
				StatusDTO statusDTO = null;
                Map<String,String> storeListMap = new HashMap<String,String>();

				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}
				for(Entry<String, List<StoreInfoDTO>> entry : storeInfodeleteMap.entrySet()) 
				{	
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					String key = entry.getKey();
					if(key != null){
						pstmdId.setString(1, key);
						pstmdId.setInt(2, tenantId);
						rs = pstmdId.executeQuery();
						if(rs.next())
						{
							storeId = rs.getInt(1);
                            territoryId = rs.getInt(2);
                            storeListMap.put(storeId+"", territoryId+"");
						}
					}else{						
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_ABSENT_DELETE, null));
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}

					for(StoreInfoDTO storeInfoDTO : entry.getValue())
					{
						if(storeId > 0)
						{
							pstmt.setString(1,storeInfoDTO.getStoreName());
							pstmt.setInt(2, tenantId);
							pstmt.addBatch();
						}
						else{
							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@STORENAME@", (storeInfoDTO == null) ? "" : storeInfoDTO.getStoreName());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_STORE_DELETE, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);						}
					}

					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addStoreInfoerr(excelStatusDTO);					
					}
				}	
				int[] deletedStore = pstmt.executeBatch();				
				
                insertTerrRunningLogs(storeListMap,null, null, tenantId, loggedInUser, "STORE CLOSED", "STORE UPLOAD");

				for(int i : deletedStore){
					if(i == 1){
						statusDTO.setDeleted((statusDTO.getDeleted())+1);
					}
				}
				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage() ,e);
			} finally {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteStoreInfoExcel  ");
		return 0;
	}

	@Override
	public int deleteStoreProfileExcel(Map<String, List<StoreProfileDTO>> storeProfileDeleteMap, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteStoreProfileExcel  ");
		if(storeProfileDeleteMap != null && storeProfileDeleteMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;
			PreparedStatement pstmdId = null;
			PreparedStatement pstmdUpd = null;
			ResultSet rs = null;

			Query query = (Query) getQueries().get("deleteStoreProfile");
			Query queryId = (Query) getQueries().get("getStoreId");
			Query queryUpd= (Query) getQueries().get("updateStoreModified");

			String sql = query.getQuery();
			String sqlId = queryId.getQuery();			
			String sqlUpd = queryUpd.getQuery();			

			try {
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmdId = con.prepareStatement(sqlId);
				pstmdUpd = con.prepareStatement(sqlUpd);
				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}
				for(Entry<String, List<StoreProfileDTO>> entry : storeProfileDeleteMap.entrySet()) 
				{
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					int storeId = -1;
					if(entry.getKey() != null)
					{
						pstmdId.setString(1, entry.getKey());
						pstmdId.setInt(2, tenantId);
						rs = pstmdId.executeQuery();
						if(rs.next())
						{
							storeId = rs.getInt(1);
						}
					}else{
						Map<String, String> placeHolderValueMap = new HashMap<String, String>();
						StoreProfileDTO storeProfileDTO = (entry.getValue() != null) ? entry.getValue().get(0) : null;
						placeHolderValueMap.put("@CATEGORY@", (storeProfileDTO == null) ? "" : storeProfileDTO.getStoreProfileCategory());
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_ABSENT_PROFILE_DELETE, placeHolderValueMap));						
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}

					for(StoreProfileDTO storeProfileDTO : entry.getValue())
					{
						if(storeId > 0)
						{
							if(storeProfileDTO.getStoreProfileCategory() == null)
							{
								Map<String, String> placeHolderValueMap = new HashMap<String, String>();
								placeHolderValueMap.put("@CATEGORY@", (storeProfileDTO == null) ? "" : storeProfileDTO.getStoreProfileCategory());
								placeHolderValueMap.put("@STORENAME@", entry.getKey());
								excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.CATEGORY_INVALID_PROFILE_DELETE, placeHolderValueMap));
								statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
								continue;
							}

							pstmt.setInt(1, storeId);
							pstmt.setString(2, storeProfileDTO.getStoreProfileCategory());
							pstmt.setInt(3, tenantId);
							pstmt.addBatch();	

							pstmdUpd.setInt(1,storeId);
							pstmdUpd.setInt(2, tenantId);
							pstmdUpd.executeUpdate();
						}else {
							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@STORENAME@", entry.getKey());
							placeHolderValueMap.put("@CATEGORY@", (storeProfileDTO == null) ? "" : storeProfileDTO.getStoreProfileCategory());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_PROFILE_DELETE, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
						}
					}

					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addStoreProfErr(excelStatusDTO);					
					}
				}

				int[] deletedProfile = pstmt.executeBatch();				
				for(int i : deletedProfile){
					if(i == 1){
						statusDTO.setDeleted((statusDTO.getDeleted())+1);
					}
				}

				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage(),e);
			} finally {
				ConnectionManager.instance().cleanUp(null, pstmdId, null);
				ConnectionManager.instance().cleanUp(null, pstmdUpd, null);
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteStoreProfileExcel  ");
		return 0;
	}

	@Override
	public int deleteStoreTransitExcel(Map<String, List<TransitGeographyDTO>> transitGeoDeleteMap, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteStoreTransitExcel  ");
		if(transitGeoDeleteMap != null && transitGeoDeleteMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;
			PreparedStatement pstmdId = null;
			PreparedStatement pstmtUpd = null;
			ResultSet rs = null;

			Query query = (Query) getQueries().get("deleteStoreTransit");
			Query queryId = (Query) getQueries().get("getStoreId");
			Query queryUpd = (Query) getQueries().get("updateStoreModified");

			String sqlId = queryId.getQuery();
			String sql = query.getQuery();
			String sqlUpd = queryUpd.getQuery();

			try {
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmdId = con.prepareStatement(sqlId);
				pstmtUpd = con.prepareStatement(sqlUpd);
				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}
				for(Entry<String, List<TransitGeographyDTO>> entry : transitGeoDeleteMap.entrySet()) 
				{	
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					int storeId = -1;
					if(entry.getKey() != null)
					{
						pstmdId.setString(1, entry.getKey());
						pstmdId.setInt(2, tenantId);
						rs = pstmdId.executeQuery();
						if(rs.next())
						{
							storeId = rs.getInt(1);
						}
					}else {
						Map<String, String> placeHolderValueMap = new HashMap<String, String>();
						TransitGeographyDTO storeTransitDTO = (entry.getValue() != null) ? entry.getValue().get(0) : null;
						placeHolderValueMap.put("@CATEGORY@", (storeTransitDTO == null) ? "" : storeTransitDTO.getTransitGeographyCategory());
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_ABSENT_TRANSIT_DELETE, placeHolderValueMap));	
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}
					
					for(TransitGeographyDTO storeTransitDTO : entry.getValue())
					{
						if(storeId > 0)
						{
							if(storeTransitDTO.getTransitGeographyCategory() == null)
							{
								Map<String, String> placeHolderValueMap = new HashMap<String, String>();
								placeHolderValueMap.put("@STORENAME@", entry.getKey());
								placeHolderValueMap.put("@CATEGORY@", storeTransitDTO.getTransitGeographyCategory());
								excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.CATEGORY_INVALID_TRANSIT_DELETE, placeHolderValueMap));
								statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
								continue;
							}

							pstmt.setInt(1,storeId );
							pstmt.setString(2, storeTransitDTO.getTransitGeographyCategory());
							pstmt.setInt(3, tenantId);
							pstmt.addBatch();
							pstmtUpd.setInt(1,storeId );
							pstmtUpd.setInt(2, tenantId);
							pstmtUpd.executeUpdate();
						}else {
							Map<String, String> placeHolderValueMap = new HashMap<String, String>();
							placeHolderValueMap.put("@STORENAME@", entry.getKey());
							placeHolderValueMap.put("@CATEGORY@", storeTransitDTO.getTransitGeographyCategory());
							excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_TRANSIT_DELETE, placeHolderValueMap));
							statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
						}
					}


					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addTransitGeoerr(excelStatusDTO);					
					}
				}

				int[] deletedTransit = pstmt.executeBatch();				
				for(int i : deletedTransit){
					if(i == 1){
						statusDTO.setDeleted((statusDTO.getDeleted())+1);
					}
				}
				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage(),e);
			} finally {				
				ConnectionManager.instance().cleanUp(null, pstmdId, null);
				ConnectionManager.instance().cleanUp(null, pstmtUpd, null);
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteStoreTransitExcel  ");
		
		return 0;		
	}

	@Override
	public List<ProjectDTO> getStoreProjectList(String storeId,String startDate,String endDate, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreProjectList ---> storeId ---> "+ storeId);
		List<ProjectDTO> projectDTOs = new ArrayList<ProjectDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getStoreProjectsList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeId);
			pstmt.setString(2, startDate);
			pstmt.setString(3, endDate);
			pstmt.setInt(4, tenantId);
			rs = pstmt.executeQuery();
			
			ProjectDTO projectDTO = null;
			while (rs.next()) 
			{
				projectDTO = new ProjectDTO();
				
				
				projectDTO.setEndDate(rs.getString(COL_END_DATE));
				
				projectDTO.setProjectName(rs.getString(COL_PROJECT_NAME));
				projectDTO.setProjectNumber(rs.getInt(COL_PROJECT_ID));
				
				projectDTOs.add(projectDTO);
			}
			
			return projectDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreProjectsList " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreProjectList");
	return null;	
	
	
	}

	@Override
	public XSSFWorkbook getStoreProjectListExport(List<Integer> projectIds,
			int tenantId,String storeId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreProjectListExport ---> storeId ---> "+ storeId + " projectIds ---> " + projectIds);
		int itemCount = projectIds.size();
		Query query = (Query) getQueries().get("getStoreProjectListExport");
		String sql = query.getQuery();
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		int[] listArr = new int[itemCount];
		for(int i =0 ;i<projectIds.size();i++){
			listArr[i] = projectIds.get(i).intValue();
		}
		try {		
			con = ConnectionManager.instance().getConnection();
			
			XSSFWorkbook workbook = new XSSFWorkbook();
		    //Create a blank sheet
		    XSSFSheet sheet = workbook.createSheet("Project List");
		    sql = setArray(sql, listArr, 1);
		   	pstmt = con.prepareStatement(sql);
		   	pstmt.setString(1, storeId);
		   	pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			
			ResultSetMetaData  metaData = rs.getMetaData();
			int columnsCount = metaData.getColumnCount();
			int rownum = 0;
	        Row row = sheet.createRow(rownum++);
	        for(int i = 0; i<columnsCount;i++)
	        {
	        	Cell cell = row.createCell(i);
				cell.setCellValue(metaData.getColumnLabel(i+1));
	        }
	        while(rs.next())
			{
			 	row = sheet.createRow(rownum++);
		        for(int i = 0; i<columnsCount ;i++)
		        {
		        	Cell cell = row.createCell(i);
		        	String value  = rs.getString(i+1);
		        	if(value != null)
		        	{
		        		cell.setCellValue(value.trim());	
		        	}else
		        	{
		        		cell.setCellValue(value);
		        	}
		        }			        
			}
	        
	        return workbook;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreProjectListExport " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreProjectListExport");
		return null;	
	
	}

	@Override
	public int checkProjectStoreList(String merchandiserId, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> checkProjectStoreList ---> merchandiserId ---> "+ merchandiserId);
		int count = 0;
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("checkStoreProjectList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, merchandiserId);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			
			while (rs.next()) 
			{
			 count = rs.getInt("COUNT");
			}
			

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreProjectList " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
		log.info(tenantId + " Exiting StoresDAOImpl ---> checkProjectStoreList");
		return count;

	
	
	}

	@Override
	public void deleteStore(Connection con,String storeId, String status, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteStore ---> storeId ---> "+ storeId );
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("inactiveStoreUI");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			try {				
				pstmt = con.prepareStatement(sql);
				if("Active".equalsIgnoreCase(status))
				{
					pstmt.setDate(1, new java.sql.Date(System.currentTimeMillis()));
				}
				else if("InActive".equalsIgnoreCase(status))
				{
					pstmt.setNull(1, Types.DATE);
				}
				pstmt.setString(2, storeId);
				pstmt.setInt(3, tenantId);
				pstmt.executeUpdate();
			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - inactiveStoreUI " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, null);
			}
		}

		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteStore ");
	}

	@Override
	public List<DropDownDTO> getModelDropList(List<String> platformValue, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getModelDropList");
		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();
		if (tenantId > 0 ) 
		{	
			String sql  = "getPlatformModelList";
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {	
				con = ConnectionManager.instance().getConnection();
				sql = setList(sql, platformValue, 1);
				pstmt = con.prepareStatement(sql);
				
			//	pstmt.setString(1, platformValue);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
				
				DropDownDTO dropDownDTO = null;
				while (rs.next()) 
				{
					dropDownDTO = new DropDownDTO();
					dropDownDTO.setId(rs.getInt(1));
					dropDownDTO.setValue(rs.getString(2));
					dropDownDTOs.add(dropDownDTO);
				}
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - "+sql +" "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getModelDropList");
		return null;
	}

	@Override
	public List<StoreProjectSurveyDTO> getStoreProjectSurvey(String storeId,
			String projectId, int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreProjectSurvey ---> storeId ---> "+ storeId + " projectId ---> "+ storeId );
		List<StoreProjectSurveyDTO> storeProjectSurveyDTOs = new ArrayList<StoreProjectSurveyDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getStoreProjectSurveyList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeId);
			pstmt.setString(2, projectId);
			pstmt.setInt(3, tenantId);
			rs = pstmt.executeQuery();
			
			StoreProjectSurveyDTO storeProjectSurveyDTO = null;
			while (rs.next()) 
			{
				storeProjectSurveyDTO = new StoreProjectSurveyDTO();
				
				
				storeProjectSurveyDTO.setName(rs.getString(COL_SURVEY_NAME));
				storeProjectSurveyDTO.setCreatedDate(rs.getString(COL_COMPLETED_ON));
				storeProjectSurveyDTO.setQuestion(rs.getString(COL_QUESTION));
				storeProjectSurveyDTO.setAnswer(rs.getString(COL_ANSWER));
				
				storeProjectSurveyDTOs.add(storeProjectSurveyDTO);
			}
			
			return storeProjectSurveyDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreProjectSurveyList " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreProjectSurvey");
	return null;	
	
	
	}

	@Override
	public List<DropDownDTO> getStateDropList(List<String> stateValue,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStateDropList");
		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();
		if (tenantId > 0 ) 
		{	
			String sql  = "getStateTerrList";
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {	
				con = ConnectionManager.instance().getConnection();
				sql = setList(sql, stateValue, 1);
				pstmt = con.prepareStatement(sql);
				
			//	pstmt.setString(1, platformValue);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
				
				DropDownDTO dropDownDTO = null;
				while (rs.next()) 
				{
					dropDownDTO = new DropDownDTO();
					dropDownDTO.setId(rs.getInt(1));
					dropDownDTO.setValue(rs.getString(2));
					dropDownDTOs.add(dropDownDTO);
				}
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - "+sql + " "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStateDropList");
		return null;
	}

	@Override
	public List<StoreListDTO> getStoreIdsForArchway(Set<String> storeNames, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreIdsForArchway");
		List<StoreListDTO> dropDownDTOs = new ArrayList<StoreListDTO>();
		if (tenantId > 0 && storeNames.size() > 0) 
		{	
			String sql  = "getStoreIdForArchway";
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				List<String> tempList = new ArrayList<String>(storeNames);
				sql = setList(sql, tempList, 1);
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
				
				StoreListDTO dropDownDTO = null;
				while (rs.next()) 
				{
					dropDownDTO = new StoreListDTO();
					dropDownDTO.setStoreId(rs.getInt(1));
					dropDownDTOs.add(dropDownDTO);
				}
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - "+sql+" "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreIdsForArchway");
		return null;
	}

	@Override
	public List<StoreViewDTO> getStoreCommentInfo(String storeId, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreIdsForArchway ---> storeId ---> " + storeId);
		List<StoreViewDTO> storeViewDTOs = new ArrayList<StoreViewDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getStoreComments");
		String sql = query.getQuery();
	//	System.out.println("sql ==== " + sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, storeId);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			
			StoreViewDTO storeViewDTO = null;
			while (rs.next()) 
			{
				storeViewDTO = new StoreViewDTO();
				storeViewDTO.setStoreComment(rs.getString(COL_COMMENT));
				storeViewDTO.setCommentDate(rs.getString(COL_COMMENT_DATE));
				
				storeViewDTOs.add(storeViewDTO);
			}
			
			return storeViewDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getStoreComments " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
    log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreIdsForArchway");
	return null;	
	
	
	}

	@Override
	public int updateStoreInteractiveExcel(
			Map<String, List<InteractiveChangesDTO>> interactiveMap,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> updateStoreInteractiveExcel");
		int storeId= -1;
		int interactiveId = -1;
		int[] inserted  = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtId = null;
		PreparedStatement pstmtSId = null;
		PreparedStatement pstmtUpd = null;
		ResultSet rs = null;
		Connection con = null;
		Query query = null;
		Query queryId = null;
		Query queryUpd = null;
		Query querySId = null;
		query = (Query) getQueries().get("updateStorePushInteractive");
		querySId = (Query) getQueries().get("getStoreId");
		queryUpd = (Query) getQueries().get("updateStoreModified");
		String sqlId = querySId.getQuery();
		String sql = query.getQuery();
		String sqlUpd = queryUpd.getQuery();
		
		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmtSId = con.prepareStatement(sqlId);
			pstmtUpd = con.prepareStatement(sqlUpd);

			for (Entry<String, List<InteractiveChangesDTO>> entry : interactiveMap.entrySet()) {
				String key = entry.getKey();
				if(key != null){
					pstmtSId.setString(1, key);
					pstmtSId.setInt(2, tenantId);
					rs = pstmtSId.executeQuery();
					if(rs.next())
					{
						storeId = rs.getInt(1);
					}
				}
				if(storeId > 0){
					List<InteractiveChangesDTO> interactiveDTOs = entry.getValue();

					for(InteractiveChangesDTO interactiveDTO : interactiveDTOs ){
						if(interactiveDTO.getModel() != null || interactiveDTO.getInteractiveCategory() != null){
							queryId = (Query) getQueries().get("getInteractiveId");
							sqlId = queryId.getQuery();
							pstmtId = con.prepareStatement(sqlId);
							pstmtId.setString(1, interactiveDTO.getModel());
							pstmtId.setString(2, interactiveDTO.getInteractiveCategory());
							pstmtId.setInt(3, tenantId);
							rs = pstmtId.executeQuery();
							if(rs.next())
							{
								interactiveId = rs.getInt(1);
							}
						}
						if(interactiveId > 0){
							pstmt.setString(1, interactiveDTO.getUpdConSerNum());
							pstmt.setString(2, interactiveDTO.getQty());
							pstmt.setInt(3, storeId);
							pstmt.setInt(4, interactiveId);
							pstmt.setString(5, interactiveDTO.getCurrConSerNum());
							pstmt.setInt(6,tenantId);
							//pstmt.setString(8,interactiveDTO.getQty());

							pstmt.addBatch();

							pstmtUpd.setInt(1, storeId);
							pstmtUpd.setInt(2,tenantId);
							pstmtUpd.addBatch();
						}
						pstmtUpd.executeBatch();
						inserted = pstmt.executeBatch();
					}
				}
			}
		}catch (SQLException e) {
				log.error("TenantId- " + tenantId + " Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {
			try {
				pstmtId.close();
				pstmtUpd.close();
				pstmtSId.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> updateStoreInteractiveExcel");
		if(inserted != null)
			return inserted.length;
			else
				return 0;
	}

	@Override
	public void deleteStoreTraits(String storeId, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteStoreTraits ---> storeId " + storeId);

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("deleteStoreTraits");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, storeId);
				pstmt.setInt(2, tenantId);
				pstmt.executeUpdate();


			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - deleteStoreTraits "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}

		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteStoreTraits");


	}

	@Override
	public void insertStoreTraits(int count, String[] catArray,
			String[] valArray, String storeId, int tenantId) throws DataAccessException {

		log.info(tenantId + " Entering StoresDAOImpl ---> insertStoreTraits ---> storeId " + storeId);
		
		PreparedStatement pstmt = null;
		
		ResultSet rs = null;
		Connection con = null;
		Query query = null;
		
		query = (Query) getQueries().get("insertStoreTraits");
		
		String sql = query.getQuery();		
		
		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);

			for (int i =0 ; i < count ;i++) {

				pstmt.setString(1, storeId);
				pstmt.setString(2, catArray[i]);
				pstmt.setString(3, valArray[i]);
				pstmt.setInt(4, tenantId);
				pstmt.addBatch();		

			}

			pstmt.executeBatch();
		} catch (SQLException e) {
				e.printStackTrace();
				log.error("TenantId - " + tenantId + " Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> insertStoreTraits ");
	}


	@Override
	public void deleteStoreGeoTraits(String storeId, int tenantId)
			throws DataAccessException {

		log.info(tenantId + " Entering StoresDAOImpl ---> deleteStoreGeoTraits ---> storeId " + storeId);
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("deleteStoreGeoTraits");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, storeId);
				pstmt.setInt(2, tenantId);
				pstmt.executeUpdate();


			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - deleteStoreGeoTraits "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteStoreGeoTraits");
	}
	
	@Override
	public void insertStoreGeoTraits(int count, String[] catGArray,
			String[] valGArray, String storeId, int tenantId)
					throws DataAccessException {

		log.info(tenantId + " Entering StoresDAOImpl ---> insertStoreGeoTraits ---> storeId " + storeId);

		PreparedStatement pstmt = null;

		ResultSet rs = null;
		Connection con = null;
		Query query = null;

		query = (Query) getQueries().get("insertStoreGeoTraits");

		String sql = query.getQuery();

		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);

			for (int i =0 ; i < count ;i++) {

				pstmt.setString(1, storeId);
				pstmt.setString(2, catGArray[i]);
				pstmt.setString(3, valGArray[i]);
				pstmt.setInt(4, tenantId);
				pstmt.addBatch();		

			}
			pstmt.executeBatch();
		} catch (SQLException e) {
			log.error("TenantId - " + tenantId + "Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(), e);
		}finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> insertStoreGeoTraits");

	}
	
	@Override
	public List<StoreViewDTO> getStoreTraitsGeoInfo(String storeId, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreTraitsInfo ---> storeId " + storeId);
		List<StoreViewDTO> storeViewDTOs = new ArrayList<StoreViewDTO>();

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("getGeoTraitsForStore");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, storeId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();

				StoreViewDTO storeViewDTO = null;
				while (rs.next()) 
				{
					storeViewDTO = new StoreViewDTO();
					storeViewDTO.setTraitName(rs.getString(COL_STORE_CATEGORY));
					storeViewDTO.setTraitType(rs.getString(COL_STORE_VALUE));
					storeViewDTO.setId(rs.getString(COL_TRAIT_ID));	
					storeViewDTOs.add(storeViewDTO);
				}

				return storeViewDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - getGeoTraitsForStore " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreTraitsInfo");

		return null;	


	}

	@Override
	public List<StoreViewDTO> getStoreInteractiveTraitsInfo(String storeId,
			int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreInteractiveTraitsInfo ---> storeId " + storeId);
		List<StoreViewDTO> storeViewDTOs = new ArrayList<StoreViewDTO>();

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("getStoreInteractiveTraitsInfo");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, storeId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();

				StoreViewDTO storeViewDTO = null;
				while (rs.next()) 
				{
					storeViewDTO = new StoreViewDTO();
					storeViewDTO.setId(rs.getString(COL_INTERACTIVE_PUSH_ID));
					storeViewDTO.setFixSerialNum(rs.getString(COL_FIXTURE_SERIAL_NUM));
					storeViewDTO.setConSerialNum(rs.getString(COL_CONSOLE_SERIAL_NUM));
					storeViewDTO.setConSerialName(rs.getString(COL_CONSOLE_SERIAL_NAME));
					storeViewDTO.setComments(rs.getString(COL_INTERACTIVE_COMMENT));
					storeViewDTO.setInteractiveName(rs.getString(COL_FIXTURE_NAME));
					storeViewDTO.setInstallDate(rs.getString(COL_INSTALL_DATE));
					storeViewDTO.setInteractiveId(rs.getString(COL_INTERACTIVE_ID));

					storeViewDTO.setFirmwareVersion(rs.getString(COL_FIRMWARE_VERSION));
					storeViewDTO.setMacAddress(rs.getString(COL_MAC_ADDRESS));
					storeViewDTO.setIpAddress(rs.getString(COL_IP_ADDRESS));
					storeViewDTO.setNotes(rs.getString(COL_NOTES));
					storeViewDTO.setLanguage(rs.getString(COL_LANGUAGE));
					storeViewDTO.setSytemName(rs.getString(COL_SYSTEM_NAME));
					storeViewDTO.setNatType(rs.getString(COL_NAT_TYPE));
					storeViewDTO.setHardwired(COL_HARDWIRED);
					storeViewDTOs.add(storeViewDTO);
				}

				return storeViewDTOs;

			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - getStoreInteractiveTraitsInfo " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreInteractiveTraitsInfo");
		return null;	

	}


	@Override
	public void editStoreInteractiveTraits(int count, Map<String, List<InteractiveDTO>> storeIntMap, String storeId,int tenantId, String loggedInUser)throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> editStoreInteractiveTraits ---> storeId " + storeId);
		PreparedStatement pstmt = null;		
		Connection con = null;
		PreparedStatement pstmtAdd = null;		
		PreparedStatement pstmtId = null;		
		ResultSet rsId = null;
		PreparedStatement pstmtMaster = null;		
		ResultSet rs = null;
		Query queryMaster = (Query) getQueries().get("AddStoreInteractiveTraitsMasterUI");
		Query queryId = (Query) getQueries().get("getInteractiveIdPlatform");
		Query queryAdd = (Query) getQueries().get("AddStoreInteractiveTraitsUI");
		String sqlId = queryId.getQuery();
		String sqlAdd = queryAdd.getQuery();
		String sqlMaster = queryMaster.getQuery();

		String platform = "";
		String model = "";
		Query query = (Query) getQueries().get("updateStoreInteractiveTraits");

		String sql = query.getQuery();

		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			for (Entry<String, List<InteractiveDTO>> entry : storeIntMap.entrySet()) 
			{
				String key = entry.getKey();
				if(("edit").equalsIgnoreCase(key))
				{
					List<InteractiveDTO> interactiveDTOs = entry.getValue();
					ArrayList<Integer> interactiveIds = new ArrayList<Integer>();
					for(InteractiveDTO interactiveDTO : interactiveDTOs )
					{
						pstmt.setObject(1, interactiveDTO.getConsoleName());
						pstmt.setObject(2, interactiveDTO.getConsoleNo());
						pstmt.setObject(3, interactiveDTO.getFixtureNo());
						pstmt.setObject(4, interactiveDTO.getComment());
						if(interactiveDTO.getDate() != null && interactiveDTO.getDate().length() > 0)
							pstmt.setString(5, interactiveDTO.getDate());
						else
							pstmt.setNull(5, Types.DATE);
						pstmt.setObject(6, interactiveDTO.getLanguage());
						pstmt.setObject(7, interactiveDTO.getHardWired());
						pstmt.setObject(8, interactiveDTO.getSysName());
						pstmt.setObject(9,interactiveDTO.getMacAddr());
						pstmt.setObject(10, interactiveDTO.getIpAddr());
						pstmt.setObject(11, interactiveDTO.getFirmWare());
						pstmt.setObject(12,interactiveDTO.getNotes());
						pstmt.setObject(13, interactiveDTO.getNatType());
						pstmt.setInt(14,Integer.parseInt(interactiveDTO.getId()));
						pstmt.setString(15, storeId);
						pstmt.setInt(16, tenantId);
						pstmt.addBatch();
						interactiveIds.add(Integer.parseInt(interactiveDTO.getId()));

					}
					HashMap<String,StoreViewDTO> oldInteractives = getStoreInteractives( con, interactiveIds, storeId, tenantId);
					pstmt.executeBatch();
					HashMap<String,StoreViewDTO> newInteractives = getStoreInteractives(con, interactiveIds, storeId, tenantId);
					
					insertStoreInteractvRunningLogs( con,oldInteractives,newInteractives,  storeId,null,  tenantId,  loggedInUser,  "UPDATE TRAIT",  "ADMIN UI");
					
				}else if(("add").equalsIgnoreCase(key))
				{
					int interactiveId = 0;
					pstmtId = con.prepareStatement(sqlId);
					pstmtAdd = con.prepareStatement(sqlAdd, PreparedStatement.RETURN_GENERATED_KEYS);
					pstmtMaster = con.prepareStatement(sqlMaster);
					List<InteractiveDTO> interactiveDTOs = entry.getValue();
					for(InteractiveDTO interactiveDTO : interactiveDTOs )
					{
						String[] token = (interactiveDTO.getDropDownVal()).split("-",2);
						pstmtId.setString(1, token[1]);
						pstmtId.setString(2, token[0]);
						pstmtId.setInt(3, tenantId);
						pstmtId.setInt(4, tenantId);
						rsId = pstmtId.executeQuery();
						if (rsId.next()) 
						{
							interactiveId = Integer.parseInt(rsId.getString("id"));
						}

						pstmtAdd.setString(1, storeId);
						pstmtAdd.setInt(2, interactiveId);
						pstmtAdd.setObject(3, interactiveDTO.getConsoleNo());
						pstmtAdd.setObject(4, interactiveDTO.getConsoleName());
						pstmtAdd.setObject(5, interactiveDTO.getFixtureNo());
						if(interactiveDTO.getDate() != null && interactiveDTO.getDate().length() > 0)
							pstmtAdd.setString(6, interactiveDTO.getDate());
						else
							pstmtAdd.setNull(6, Types.DATE);
						pstmtAdd.setObject(7, interactiveDTO.getComment());
						pstmtAdd.setObject(8,interactiveDTO.getMacAddr());
						pstmtAdd.setObject(9, interactiveDTO.getIpAddr());
						pstmtAdd.setObject(10,interactiveDTO.getNatType());
						pstmtAdd.setObject(11, interactiveDTO.getNotes());
						pstmtAdd.setInt(12, tenantId);
						pstmtAdd.setObject(13, interactiveDTO.getLanguage());
						pstmtAdd.setObject(14, interactiveDTO.getHardWired());
						pstmtAdd.setObject(15, interactiveDTO.getSysName());
						pstmtAdd.setObject(16, interactiveDTO.getFirmWare());
						pstmtAdd.addBatch();

						pstmtMaster.setString(1, storeId);
						pstmtMaster.setInt(2, interactiveId);
						pstmtMaster.setInt(3, interactiveId);
						pstmtMaster.setString(4, storeId);
						if(interactiveDTO.getDate() != null && interactiveDTO.getDate().length() > 0)
							pstmtMaster.setString(5, interactiveDTO.getDate());
						else
							pstmtMaster.setNull(5, Types.DATE);
						pstmtMaster.setObject(6, interactiveDTO.getComment());
						pstmtMaster.setInt(7, tenantId);
						pstmtMaster.addBatch();
					}
					int result[] = pstmtAdd.executeBatch();
					boolean flag = true;
					for(int i : result){
						if( i != 1){
							flag = false;
						}
					}
					if(flag){
						pstmtMaster.executeBatch();
					}
					ArrayList<Integer> interactiveIds = new ArrayList<Integer>();
					if(result.length > 0)
					{
						rs = pstmtAdd.getGeneratedKeys();
						while(rs.next())
						{
							interactiveIds.add(rs.getInt(1));
						}
					}
					HashMap<String,StoreViewDTO> newInteractives = getStoreInteractives(con, interactiveIds, storeId, tenantId);
					insertStoreInteractvRunningLogs( con,null,newInteractives,  storeId,null,  tenantId,  loggedInUser,  "ADD TRAIT",  "ADMIN UI");
				}
			}
		}catch (SQLException e) {
			log.error(tenantId + " Unable to execute query in editStoreInteractiveTraits " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {
			ConnectionManager.instance().cleanUp(rsId, pstmt, con);
			ConnectionManager.instance().cleanUp(rs, pstmtAdd, null);
			ConnectionManager.instance().cleanUp(null, pstmtMaster, null);
			ConnectionManager.instance().cleanUp(null, pstmtId, null);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> editStoreInteractiveTraits");
}

	@Override
	public int deleteInteractive(String id,int tenantId)throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteInteractive ---> interctiveId " + id);
		int check = 0;
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("deleteStoreInteractive");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			Connection con = null;

			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, id);
				pstmt.setInt(2, tenantId);
				check = pstmt.executeUpdate();


			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - deleteStoreInteractive "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteInteractive");
		return check;

	}

	@Override
	public void updateInteractiveQuantity(String interactiveId, String storeId,int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> updateInteractiveQuantity ---> interctiveId " + interactiveId + "storeId ---> " + storeId);
		PreparedStatement pstmt = null;
		PreparedStatement pstmtQuan = null;
		PreparedStatement pstmtDel = null;
		ResultSet rs = null;
		Connection con = null;
		int count = 0;

		try {
			Query queryQuan = (Query) getQueries().get("getInteractiveQuantity");
			String sqlQueryQuan = queryQuan.getQuery();
			con = ConnectionManager.instance().getConnection();
			pstmtQuan = con.prepareStatement(sqlQueryQuan);
			pstmtQuan.setString(1, storeId);
			pstmtQuan.setString(2, interactiveId);
			pstmtQuan.setInt(3, tenantId);
			rs = pstmtQuan.executeQuery();
			while (rs.next()) 
			{
				count = Integer.parseInt(rs.getString("QUANTITY"));
			}
			if(count == 1){
				Query queryDel = (Query) getQueries().get("deleteInteractiveInMaster");
				String sqlQueryDel = queryDel.getQuery();

				pstmtDel = con.prepareStatement(sqlQueryDel);
				pstmtDel.setString(1, storeId);
				pstmtDel.setString(2, interactiveId);
				pstmtDel.setInt(3, tenantId);
				pstmtDel.executeUpdate();
			}
			else{

				Query query = (Query) getQueries().get("updateInteractiveQuantity");
				String sqlQuery = query.getQuery();

				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setString(1, interactiveId);
				pstmt.setString(2, storeId);
				pstmt.setInt(3, tenantId);
				count = pstmt.executeUpdate();	
			}
		} catch (Exception ex) {
			log.error(tenantId+"Unable to execute the query - updateInteractiveQuantity "+ ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);

		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> updateInteractiveQuantity");

	}

	@Override
	public void deleteTrait(String id, String storeId, int tenantId)throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteTrait ---> traitId " + id + "storeId ---> " + storeId);
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("deleteStoreTraitsUI");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, id);
				pstmt.setString(2, storeId);
				pstmt.setInt(3, tenantId);
				pstmt.executeUpdate();


			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - deleteStoreTraitsUI "+ e.getMessage() +" " + Calendar.getInstance().getTime());		
				e.printStackTrace();
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteTrait");

	}

	@Override
	public void deleteGeoTrait(String id, String storeId, int tenantId)	throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> deleteGeoTrait ---> traitId " + id + "storeId ---> " + storeId);
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("deleteStoreGeoTraitsUI");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, id);
				pstmt.setString(2, storeId);
				pstmt.setInt(3, tenantId);
				pstmt.executeUpdate();


			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - deleteStoreGeoTraitsUI "+ e.getMessage() +" " + Calendar.getInstance().getTime());		
				e.printStackTrace();
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> deleteGeoTrait ");
	}

	@Override
	public void insertExcelStatus(int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> insertExcelStatus ");
		int genId = 0;
		byte out[]= null;
		String processed = "";
		String storeBugs = "",profileBugs = "",transitBugs = "",interactiveBugs = "";
		StatusDTO statusDTO = null;
		if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
		{
			statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
		}else {
			statusDTO = new StatusDTO();
		}
		for(ExcelStatusDTO excelStatusDTO :statusDTO.getStoreInfoerr()){
			storeBugs = storeBugs + excelStatusDTO.getErrorStatus();
		}
		for(ExcelStatusDTO excelStatusDTO :statusDTO.getTransitGeoerr()){
			transitBugs = transitBugs + excelStatusDTO.getErrorStatus();
		}
		for(ExcelStatusDTO excelStatusDTO :statusDTO.getStoreProfErr()){
			profileBugs = profileBugs + excelStatusDTO.getErrorStatus();
		}
		for(ExcelStatusDTO excelStatusDTO :statusDTO.getInteractiveErr()){
			interactiveBugs = interactiveBugs + excelStatusDTO.getErrorStatus();
		}
		
		if(statusDTO.isStatus())
			processed = "Upload Success";
		else
			processed = "Upload failed";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		Query query = null;
		query = (Query) getQueries().get("insertUploadSummary");
		String sql = query.getQuery();
		
		try {
			con = ConnectionManager.instance().getConnection();
			if(statusDTO.getStream() != null) {
				out = new byte[statusDTO.getStream().available()];
				statusDTO.getStream().read(out);
			}
			pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1,statusDTO.getFileName());
			pstmt.setBinaryStream(2, new ByteArrayInputStream(out), out.length);
			pstmt.setString(3,statusDTO.getUploadedBy());
			pstmt.setString(4, storeBugs);
			pstmt.setString(5, transitBugs);
			pstmt.setString(6, profileBugs);
			pstmt.setString(7, interactiveBugs);
			pstmt.setInt(8, statusDTO.getInserted());
			pstmt.setInt(9, statusDTO.getUpdated());
			pstmt.setInt(10, statusDTO.getDeleted());
			pstmt.setInt(11, statusDTO.getUnprocessed());
			pstmt.setString(12, processed);
			pstmt.setInt(13, tenantId);
			int insertSummary = pstmt.executeUpdate();
			if(insertSummary > 0)
			{
				rs = pstmt.getGeneratedKeys();
				if(rs.next())
				{
					genId = rs.getInt(1);
				}
			}
		}catch (IOException e) {
			log.error(new Integer(tenantId).toString() + "Unable to create inputStream for upload excel",e);
		}catch (SQLException e) {
			log.error(tenantId + " Unable to execute query in insertExcelStatus  " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {

			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> insertExcelStatus ");
		}

	@Override
	public List<ExcelStatusDTO> getUploadStatusInfo(String startDate, String endDate,int tenantId)throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getUploadStatusInfo ");
		List<ExcelStatusDTO> excelDTOs = new ArrayList<ExcelStatusDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getUploadStatusInfo");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, startDate);
			pstmt.setString(2, endDate);
			pstmt.setInt(3, tenantId);
			rs = pstmt.executeQuery();
			ExcelStatusDTO excelDTO = null;
			while (rs.next()) 
			{
				excelDTO = new ExcelStatusDTO();
				excelDTO.setId(rs.getString(COL_UPLOAD_ID));
				excelDTO.setFileName(rs.getString(COL_FILE_NAME));
				excelDTO.setUploadedBy(rs.getString(COL_UPLOADED_BY));
				excelDTO.setUploadedOn(rs.getString(COL_UPLOADED_DATE));
				excelDTO.setStatus(rs.getString(COL_UPLOADED_STATUS));
				excelDTOs.add(excelDTO);
			}
			log.info(tenantId + " Exiting StoresDAOImpl ---> getUploadStatusInfo ");
			return excelDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getUploadStatusInfo " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
	log.info(tenantId + " Exiting StoresDAOImpl ---> getUploadStatusInfo ");
	return null;	
	
	
	}

	@Override
	public List<ExcelStatusDTO> getUploadReportInfo(String fileId,String fileName, int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getUploadReportInfo ---> fileName ---> " + fileName);
		List<ExcelStatusDTO> excelDTOs = new ArrayList<ExcelStatusDTO>();
		
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("getUploadReportInfo");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {				
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, fileId);
			pstmt.setString(2, fileName);
			pstmt.setInt(3, tenantId);
			rs = pstmt.executeQuery();
			ExcelStatusDTO excelDTO = null;
			while (rs.next()) 
			{
				excelDTO = new ExcelStatusDTO();
				excelDTO.setStoreErr(rs.getString(COL_STORE_BUGS));
				excelDTO.setTransitErr(rs.getString(COL_TRANSIT_BUGS));
				excelDTO.setProfileErr(rs.getString(COL_PROFILE_BUGS));
				excelDTO.setInteractiveErr(rs.getString(COL_INTERACTIVE_BUGS));
				excelDTO.setInserted(rs.getString(COL_INSERTED_RECORDS));
				excelDTO.setUpdated(rs.getString(COL_UPDATED_RECORDS));
				excelDTO.setDeleted(rs.getString(COL_DELETED_RECORDS));
				excelDTO.setUnprocessed(rs.getString(COL_UNPROCESSED_RECORDS));
				excelDTOs.add(excelDTO);
			}
			
			return excelDTOs;

		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - getUploadReportInfo " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getUploadReportInfo");
	return null;	
	
	
	}

	@Override
	public List<DropDownDTO> getInteractiveDropList(String field, int tenantId,int storeId) throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> getInteractiveDropList ---> storeId ---> " + storeId);
		
		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();
		if (tenantId > 0 ) 
		{
			String sql  = null;
			if("interactive".equalsIgnoreCase(field)){
				sql = "getInteractiveList";
			}
			
			if(sql != null)
			{ 
				Query query = (Query) getQueries().get(sql);
				sql = query.getQuery();
				PreparedStatement pstmt = null;
				ResultSet rs = null;
				Connection con = null;
				try {	
					con = ConnectionManager.instance().getConnection();
					pstmt = con.prepareStatement(sql);
					pstmt.setInt(1, tenantId);
					pstmt.setInt(2, storeId);
					rs = pstmt.executeQuery();
					
					DropDownDTO dropDownDTO = null;
					while (rs.next()) 
					{
						dropDownDTO = new DropDownDTO();
						dropDownDTO.setId(rs.getInt(1));
						dropDownDTO.setValue(rs.getString(2));
						dropDownDTOs.add(dropDownDTO);
					}
					return dropDownDTOs;

				} catch (SQLException e) {
					log.error(tenantId+"Unable to execute the query in getInteractiveDropList - "+sql+ " " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
				} 
				finally {
					ConnectionManager.instance().cleanUp(rs, pstmt, con);
				}			
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getInteractiveDropList");
		return null;
	}

	@Override
	public void uploadStoreGeoData(Map<String, List<StoreInfoDTO>> storeInfoMap, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering StoresDAOImpl ---> uploadStoreGeoData ---> storeNames ---> " + storeInfoMap.keySet());
		if(storeInfoMap != null && storeInfoMap.size() > 0)
		{
			Query query = (Query) getQueries().get("insertStoreGeoData");
			String insertSQL = query.getQuery();
			
			query = (Query) getQueries().get("updateStoreGeoData");
			String updateSQL = query.getQuery();
			
			query = (Query) getQueries().get("deleteStoreGeoData");
			String deleteSQL = query.getQuery();
			
			PreparedStatement pstmt = null;
			PreparedStatement pstmtUpd = null;
			PreparedStatement pstmtDel = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(insertSQL);
				pstmtUpd = con.prepareStatement(updateSQL);
				pstmtDel = con.prepareStatement(deleteSQL);
				
				for(Map.Entry<String, List<StoreInfoDTO>> entry : storeInfoMap.entrySet())
				{
					for(StoreInfoDTO dto : entry.getValue())
					{
						if(UploadStoreServlet.isAValidDouble(dto.getLatitude()) && UploadStoreServlet.isAValidDouble(dto.getLongitude()))
						{
							int storeId = checkStoreAlreadyExists(con, dto.getStoreName(), tenantId);
							if(storeId > 0)
							{
								pstmtUpd.setDouble(1, Double.parseDouble(dto.getLatitude()));
								pstmtUpd.setDouble(2, Double.parseDouble(dto.getLongitude()));
								pstmtUpd.setInt(3, storeId);
								pstmtUpd.setInt(4, tenantId);								
								pstmtUpd.addBatch();
							}else {								
								pstmt.setString(1, dto.getStoreName());
								pstmt.setInt(2, tenantId);
								pstmt.setDouble(3, Double.parseDouble(dto.getLatitude()));
								pstmt.setDouble(4, Double.parseDouble(dto.getLongitude()));
								pstmt.setInt(5, tenantId);
								pstmt.addBatch();
							}
						}else {
							pstmtDel.setString(1, dto.getStoreName());
							pstmtDel.setInt(2, tenantId);
							pstmtDel.setInt(3, tenantId);
							pstmtDel.addBatch();
						}
					}
				}
				
				pstmt.executeBatch();
				pstmtUpd.executeBatch();
				pstmtDel.executeBatch();
			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query in uploadStoreGeoData -  " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} finally {
				ConnectionManager.instance().cleanUp(null, pstmt, null);				
				ConnectionManager.instance().cleanUp(null, pstmtUpd, null);
				ConnectionManager.instance().cleanUp(null, pstmtDel, con);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> uploadStoreGeoData");
	}

	private int checkStoreAlreadyExists(Connection con, String storeName,int tenantId) throws DataAccessException
	{
		int storeId = 0;
		if(storeName != null && storeName.length() > 0)
		{
			Query query = (Query) getQueries().get("checkStoreAlreadyExists");
			String sqlQuery = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setString(1, storeName);
				pstmt.setInt(2, tenantId);
				
				rs = pstmt.executeQuery();
				if(rs.next())
				{
					storeId = rs.getInt(1);
				}
			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query in checkStoreAlreadyExists - "+sqlQuery+ " " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		return storeId;
	}
    
    @Override
    public Map<String, String> getStoreAndTerrInfo(List<String> storeIds, int tenantId)
            throws DataAccessException {
        log.info(tenantId + " Entering StoresDAOImpl ---> getStoreAndTerrInfo ---> storeIds ---> " + storeIds);
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Connection con = null;
        int count = 0;
        Map<String, String>  storeList = new HashMap<String, String>();
            
        try {
            //    if(action.equalsIgnoreCase("territoryMove") ){
                Query query = (Query) getQueries().get("getStoreAndTerrInfo");
                String sqlQuery = query.getQuery();
                con = ConnectionManager.instance().getConnection();
                sqlQuery = setList(sqlQuery, storeIds, 1);
                pstmt = con.prepareStatement(sqlQuery);
                pstmt.setInt(1, tenantId);
                rs = pstmt.executeQuery();
                
                while (rs.next()) 
                {
                    storeList.put(rs.getString("store_id"), rs.getString("territory_id"));                    
                }
                
                return storeList;
            
        } catch (Exception ex) {
            log.error(tenantId+"Unable to execute the query - getStoreAndTerrInfo",ex);
            throw new DataAccessException(ex);
        } finally {
            ConnectionManager.instance().cleanUp(rs, pstmt, con);            
        }    
    }
    
    @Override
    public Map<String, String> getStoreAndTerrInfoWithNames(List<String> storeNames, int tenantId) 
            throws DataAccessException {
        log.info(tenantId + " Entering StoresDAOImpl ---> getStoreAndTerrInfo ---> storeIds ---> " + storeNames);
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Connection con = null;
        Map<String, String>  storeList = new HashMap<String, String>();
            
        try {
            //    if(action.equalsIgnoreCase("territoryMove") ){
                Query query = (Query) getQueries().get("getStoreAndTerrInfoWithNames");
                String sqlQuery = query.getQuery();
                con = ConnectionManager.instance().getConnection();
                sqlQuery = setList(sqlQuery, storeNames, 1);
                pstmt = con.prepareStatement(sqlQuery);
                pstmt.setInt(1, tenantId);
                rs = pstmt.executeQuery();
                
                while (rs.next()) 
                {
                    storeList.put(rs.getString("store_id"), rs.getString("territory_id"));                    
                }
                
                return storeList;
            
        } catch (Exception ex) {
            log.error(tenantId+"Unable to execute the query - getStoreAndTerrInfo",ex);
            throw new DataAccessException(ex);
        } finally {
            ConnectionManager.instance().cleanUp(rs, pstmt, con);            
        }    
    }

    
    @Override
    public boolean insertTerrRunningLogs(Map<String,String> fromTerritoryIds,Map<String,String> toTerritoryIds,
            String toTerritoryId, int tenantId, String userName, String changeType, String modifiedFrom) throws DataAccessException 
    {        
    	log.info(tenantId + " Entering StoresDAOImpl ---> insertTerrRunningLogs ---> user ---> " + userName);
    	ResultSet rs = null;
    	PreparedStatement pstmt = null;    
    	Connection con = null;
    	boolean  status = true;

    	try {
    		Query query = (Query) getQueries().get("insertTerrRunningLogsForMoveStores");
    		String sqlQuery = query.getQuery();
    		con = ConnectionManager.instance().getConnection();
    		pstmt = con.prepareStatement(sqlQuery);

    		if("STORE UPLOAD".equalsIgnoreCase(modifiedFrom) && changeType ==  null){
    			for (Entry<String, String> entry : toTerritoryIds.entrySet())
    			{
    				String fromTerrId = fromTerritoryIds.get(entry.getKey());
    				String toTerrId = entry.getValue();
    				if(fromTerrId == null){
    					fromTerrId = toTerrId;
    					toTerrId = "";
    					changeType = "NEW STORE";
    				}else if(fromTerrId != null && toTerrId!= null && !toTerrId.equalsIgnoreCase(fromTerrId) ){
    					changeType = "MOVED IN STORE";                            
    				}   
    				pstmt.setString(1, fromTerrId);
    				pstmt.setString(2, toTerrId);
    				pstmt.setString(3, entry.getKey());
    				pstmt.setString(4, userName);
    				pstmt.setString(5, changeType);
    				pstmt.setInt(6, tenantId);
    				pstmt.setString(7, modifiedFrom);

    				if(changeType != null)
    					pstmt.addBatch();
    			}
    		}else{
    			for (Entry<String, String> entry : fromTerritoryIds.entrySet())
    			{
    				String fromTerrId = entry.getValue();
    				String toTerrId = toTerritoryId;	

    				pstmt.setString(1, fromTerrId);
    				pstmt.setString(2, toTerrId);
    				pstmt.setString(3, entry.getKey());
    				pstmt.setString(4, userName);
    				pstmt.setString(5, changeType);
    				pstmt.setInt(6, tenantId);
    				pstmt.setString(7, modifiedFrom);

    				if(changeType != null)
    					pstmt.addBatch();
    			}
    		}

    		if(pstmt != null)
    			pstmt.executeBatch();

    	}catch (Exception ex) {
    		status = false;
    		log.error(tenantId+"Unable to execute the query - getStoreAndTerrInfo",ex);
    		throw new DataAccessException(ex);
    	} finally {
    		ConnectionManager.instance().cleanUp(rs, pstmt, con);            
    	}    
    	return status;

    }
    @Override
	public HashMap<String,StoreViewDTO> getStoreInteractives(Connection con, ArrayList<Integer> interactiveDTOs, String storeId, int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering StoresDAOImpl ---> getStoreInteractives ---> storeId " + storeId);
		HashMap<String,StoreViewDTO> interactivesMap = new HashMap<String,StoreViewDTO>();

		if (tenantId > 0 ) {								
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {	 
				Query query = (Query) getQueries().get("getStoreInteractives");					
				String sql = query.getQuery();
				List<String> list = new ArrayList<String>();
				for (Integer s : interactiveDTOs)
				{
					list.add(s+"");
				}
				sql = setList(sql, list, 1);
				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();

				StoreViewDTO storeViewDTO = null;
				while (rs.next()) 
				{
					storeViewDTO = new StoreViewDTO();
					storeViewDTO.setId(rs.getString("push_interactive_Id") != null ? rs.getString("push_interactive_Id"): "");
					storeViewDTO.setFixSerialNum(rs.getString("fixture_serialnumber") != null ? rs.getString("fixture_serialnumber"): "");
					storeViewDTO.setConSerialNum(rs.getString("interactive_serialnumber")!= null ? rs.getString("interactive_serialnumber") : "");
					storeViewDTO.setConSerialName(rs.getString("interactive_console_name") != null ? rs.getString("interactive_console_name") : "");
					storeViewDTO.setComments(rs.getString("comments") != null ? rs.getString("comments") : "");
					storeViewDTO.setInstallDate(rs.getString("install_date") != null ? rs.getString("install_date") : "");
					storeViewDTO.setInteractiveId(rs.getString("Interactive_Id") != null ? rs.getString("Interactive_Id") : "");
					storeViewDTO.setStoreId(rs.getString("store_id") != null ? rs.getString("store_id") : "");

					interactivesMap.put(rs.getString("push_interactive_Id"), storeViewDTO);
				}
			} catch (SQLException e) {
				log.error(tenantId+"Unable to execute the query - getStoreInteractiveTraitsInfo " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting StoresDAOImpl ---> getStoreInteractives");

		return interactivesMap;	

	}
    
    public boolean insertStoreInteractvRunningLogs(Connection con,HashMap<String,StoreViewDTO> oldInteractives,
    		HashMap<String,StoreViewDTO> newInteractives, String storeIdStr,HashMap<Integer,Integer> storeInteractiveMap, int tenantId, String userName, String changeType, String logRequester) throws DataAccessException 
    {        
    	log.info(tenantId + " Entering StoresDAOImpl ---> insertStoreInteractvRunningLogs ---> storeId " + storeIdStr + "username : " + userName);
        ResultSet rs = null;
        PreparedStatement pstmt = null;
        boolean status = true;
        

        try {
            	Query query = (Query) getQueries().get("insertStoreInterctvRunningLogs");
            	String sql = query.getQuery();
            	pstmt = con.prepareStatement(sql);
            	StoreViewDTO orgInteractivesDTO = new StoreViewDTO();
            	StoreViewDTO newInteractivesDTO = new StoreViewDTO();

            	if("ADD TRAIT".equalsIgnoreCase(changeType)){
            		for(Entry<String, StoreViewDTO> entry : newInteractives.entrySet()){
            			orgInteractivesDTO = entry.getValue();

            			storeIdStr = orgInteractivesDTO.getStoreId();
            			
            			if(storeIdStr != null && storeIdStr.length() > 0)	{
            			pstmt.setString(1,storeIdStr );
            			pstmt.setString(2, orgInteractivesDTO.getId()+"");//pushInteractiveId
            			pstmt.setString(3, orgInteractivesDTO.getInteractiveId()+"");//interactiveId

            			pstmt.setString(4,"");
            			pstmt.setString(5, orgInteractivesDTO.getConSerialName());
            			
            			pstmt.setString(6,"");
            			pstmt.setString(7, orgInteractivesDTO.getConSerialNum());
            			
            			pstmt.setString(8,"");
            			pstmt.setString(9, orgInteractivesDTO.getFixSerialNum());
            			
            			pstmt.setString(10,"");
            			pstmt.setString(11, orgInteractivesDTO.getComments());
            			
            			pstmt.setString(12,"");
            			pstmt.setString(13, orgInteractivesDTO.getInstallDate());            			

            			pstmt.setString(14, userName);                        
            			pstmt.setString(15, changeType);
            			pstmt.setInt(16, tenantId);
            			pstmt.setString(17, logRequester);

            			pstmt.addBatch();                 
            			}
            		}
            	}else{
            		for(Entry<String, StoreViewDTO> entry : oldInteractives.entrySet()){
            			boolean isInteractiveUpdated = false;
            			orgInteractivesDTO = entry.getValue();
            			newInteractivesDTO = newInteractives.get(entry.getKey()) != null ? newInteractives.get(entry.getKey()) : new StoreViewDTO() ;
            			storeIdStr = orgInteractivesDTO.getStoreId();
                			
                		if(storeIdStr != null && storeIdStr.length() > 0)	{
               		    pstmt.setString(1,  storeIdStr);
                        pstmt.setString(2, orgInteractivesDTO.getId()+"");
                        pstmt.setString(3, orgInteractivesDTO.getInteractiveId()+"");
                        
                        if(!orgInteractivesDTO.getConSerialName().equalsIgnoreCase(newInteractivesDTO.getConSerialName())){
                        	pstmt.setString(4, orgInteractivesDTO.getConSerialName());
                        	pstmt.setString(5, newInteractivesDTO.getConSerialName());
                        	isInteractiveUpdated = true;
                        }else{
                        	pstmt.setString(4, "");
                        	pstmt.setString(5,"");
                        }
                        if(!orgInteractivesDTO.getConSerialNum().equalsIgnoreCase(newInteractivesDTO.getConSerialNum())){
                        	pstmt.setString(6, orgInteractivesDTO.getConSerialNum());
                        	pstmt.setString(7, newInteractivesDTO.getConSerialNum());
                        	isInteractiveUpdated = true;
                        }else{
                        	pstmt.setString(6, "");
                        	pstmt.setString(7,"");
                        }
                        if(!orgInteractivesDTO.getFixSerialNum().equalsIgnoreCase(newInteractivesDTO.getFixSerialNum())){
                        	pstmt.setString(8, orgInteractivesDTO.getFixSerialNum());
                        	pstmt.setString(9, newInteractivesDTO.getFixSerialNum());
                        	isInteractiveUpdated = true;
                        }else{
                        	pstmt.setString(8, "");
                        	pstmt.setString(9,"");
                        }
                        if(!orgInteractivesDTO.getComments().equalsIgnoreCase(newInteractivesDTO.getComments())){
                        	pstmt.setString(10, orgInteractivesDTO.getComments());
                        	pstmt.setString(11, newInteractivesDTO.getComments());
                        	isInteractiveUpdated = true;
                        }else{
                        	pstmt.setString(10, "");
                        	pstmt.setString(11,"");
                        }
                        if(!orgInteractivesDTO.getInstallDate().equalsIgnoreCase(newInteractivesDTO.getInstallDate())){
                        	pstmt.setString(12, orgInteractivesDTO.getInstallDate());
                        	pstmt.setString(13, newInteractivesDTO.getInstallDate());    
                        	isInteractiveUpdated = true;
                        }else{
                        	pstmt.setString(12, "");
                        	pstmt.setString(13,"");
                        }
                        pstmt.setString(14, userName);                        
                        pstmt.setString(15, changeType);
                        pstmt.setInt(16, tenantId);
                        pstmt.setString(17, logRequester);   
                        
                        if(isInteractiveUpdated)
                        pstmt.addBatch();
                			}
            		}
            	}
            	if(pstmt != null){
            		pstmt.executeBatch();
            	}
            
        }catch (SQLException e) {
            status = false;
            log.error(tenantId+"Unable to execute the query - insertStoreInteractvRunningLogs " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
        }finally {
            ConnectionManager.instance().cleanUp(rs, pstmt, null);
        }
    
        return status;
    }

	
*/}