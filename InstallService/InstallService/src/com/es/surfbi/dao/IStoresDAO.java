package com.es.surfbi.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dto.CreateStoreDTO;
import com.es.surfbi.dto.DropDownDTO;
import com.es.surfbi.dto.ExcelStatusDTO;
import com.es.surfbi.dto.InteractiveChangesDTO;
import com.es.surfbi.dto.InteractiveDTO;
import com.es.surfbi.dto.ProjectDTO;
import com.es.surfbi.dto.StoreInfoDTO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.dto.StoreProfileDTO;
import com.es.surfbi.dto.StoreProjectSurveyDTO;
import com.es.surfbi.dto.StoreSearchParamDTO;
import com.es.surfbi.dto.StoreViewDTO;
import com.es.surfbi.dto.TransitGeographyDTO;
import com.es.surfbi.exception.DataAccessException;


public interface IStoresDAO {
	
	public List<StoreListDTO> getStoreList(StoreSearchParamDTO storeSearchParams, int tenantId) throws DataAccessException;

	public int createStore(CreateStoreDTO createStoreDTO,int tenantId) throws DataAccessException;
    public int createStoreInfoExcel(Map<String, List<StoreInfoDTO>> storeInfoMap,int tenantId, String loggedInUser) throws DataAccessException;
	public int createStoreTransitExcel(Map<String, List<TransitGeographyDTO>> transitGeoMap,int tenantId) throws DataAccessException;
	public int createStoreProfileExcel(Map<String, List<StoreProfileDTO>> storeProfileMap,int tenantId) throws DataAccessException;
	public int createStoreInteractiveExcel(Map<String, List<InteractiveChangesDTO>> interactiveMap,int tenantId) throws DataAccessException;
	public int updateStoreInteractiveExcel(Map<String, List<InteractiveChangesDTO>> interactiveMap,int tenantId) throws DataAccessException;
	public int deleteStoreInteractiveExcel(Map<String, List<InteractiveChangesDTO>> interactiveDeleteMap,int tenantId) throws DataAccessException;
    public int deleteStoreInfoExcel(Map<String, List<StoreInfoDTO>> storeInfodeleteMap,int tenantId, String loggedInUser) throws DataAccessException;  
	public int deleteStoreProfileExcel(Map<String, List<StoreProfileDTO>> storeProfileDeleteMap,int tenantId) throws DataAccessException; 
	public int deleteStoreTransitExcel(Map<String, List<TransitGeographyDTO>> transitGeoDeleteMap,int tenantId) throws DataAccessException;
	public void deleteStore(Connection con,String storeId,String status, int tenantId) throws DataAccessException;
	public void deleteStoreTraits(String storeId,int tenantId) throws DataAccessException;
	public void updateStore(String editStoreId, CreateStoreDTO createStoreDTO,int tenantId) throws DataAccessException;
	public CreateStoreDTO getselectedStoreDetails(int tenantId,String storeID) throws DataAccessException;
	public List<DropDownDTO> getDropList(String field, int tenantId, Connection con) throws DataAccessException ;
	public int moveStore(List<String> storeIds, String targetRepId, int tenantId) throws DataAccessException;
	public XSSFWorkbook getStoreListExport(List<String> storeIds, int tenantId) throws DataAccessException;
	public XSSFWorkbook getStoreProjectListExport(List<Integer> storeIds, int tenantId,String storeId) throws DataAccessException;
	public List<ProjectDTO> getProjectStoreList(String merchandiserId, int tenantId) throws DataAccessException;
	public int checkProjectStoreList(String merchandiserId, int tenantId) throws DataAccessException;
	public List<ProjectDTO> getStoreProjectList(String storeId, String startDate, String endDate, int tenantId) throws DataAccessException;
	public StoreViewDTO getStoreInfo(String storeId, int tenantId) throws DataAccessException;
	public void assignProjectsToStore(List<String> projectIds, int storeId, int tenantId) throws DataAccessException;
	public List<StoreViewDTO> getStoreInteractiveInfo(String storeId, int tenantId) throws DataAccessException;
	public List<StoreViewDTO> getStoreTraitsInfo(String storeId, int tenantId) throws DataAccessException;
	public List<StoreViewDTO> getStoreCommentInfo(String storeId, int tenantId) throws DataAccessException;
	public List<StoreViewDTO> getStoreCompletedVisitsInfo(String storeId,String startDate,String endDate, int tenantId) throws DataAccessException;
	public List<StoreViewDTO> getStoreUpcomingVisitsInfo(String storeId,String startDate,String endDate, int tenantId) throws DataAccessException;
	public List<DropDownDTO> getModelDropList(List<String> platformValueList, int tenantId) throws DataAccessException;
	public List<DropDownDTO> getStateDropList(List<String> platformValueList, int tenantId) throws DataAccessException;
	public List<StoreProjectSurveyDTO> getStoreProjectSurvey(String storeId, String projectId, int tenantId) throws DataAccessException;
	public List<StoreListDTO> getStoreIdsForArchway(Set<String> storeNames, int tenantId) throws DataAccessException;
	public void deleteStoreGeoTraits(String storeId,int tenantId) throws DataAccessException;
	public void insertStoreTraits(int count, String[] catArray,String[] valArray, String storeId, int tenantId) throws DataAccessException;
	public void insertStoreGeoTraits(int count, String[] catGArray,String[] valGArray, String storeId, int tenantId) throws DataAccessException;
	public List<StoreViewDTO> getStoreTraitsGeoInfo(String storeId, int tenantId) throws DataAccessException;
	public List<StoreViewDTO> getStoreInteractiveTraitsInfo(String storeId, int tenantId) throws DataAccessException;
	public int deleteInteractive(String id,int tenantId)throws DataAccessException;
	public void updateInteractiveQuantity(String interactiveId, String storeId,int tenantId)throws DataAccessException;
	public void deleteTrait(String id, String storeId, int tenantId)throws DataAccessException;
	public void deleteGeoTrait(String id, String storeId, int tenantId)throws DataAccessException;
	public void editStoreInteractiveTraits(int count,Map<String, List<InteractiveDTO>> storeIntMap, String storeId,int tenantId, String loggedInUser)  throws DataAccessException;
	public void insertExcelStatus(int tenantId)throws DataAccessException;
	public List<ExcelStatusDTO> getUploadStatusInfo(String startDate, String endDate, int tenantId)throws DataAccessException;
	public List<ExcelStatusDTO> getUploadReportInfo(String fileId,String fileName, int tenantId)throws DataAccessException;
	public List<DropDownDTO> getInteractiveDropList(String field,int tenantId, int storeId)throws DataAccessException;

	public void uploadStoreGeoData(Map<String, List<StoreInfoDTO>> storeInfoMap, int tenantId) throws DataAccessException;	
    public Map<String, String> getStoreAndTerrInfo(List<String> storeIds, int tenantId) throws DataAccessException;
    public boolean insertTerrRunningLogs(Map<String,String> fromTerritoryIds,Map<String,String> toTerritoryIds, String toTerritoryId,
            int tenantId, String userName, String changeType, String modifiedFrom) throws DataAccessException;
    Map<String, String> getStoreAndTerrInfoWithNames(List<String> storeNames, int tenantId) throws DataAccessException;

	public HashMap<String, StoreViewDTO> getStoreInteractives(Connection con,ArrayList<Integer> interactiveIds, String storeId, int tenantId) throws DataAccessException;

	public boolean insertStoreInteractvRunningLogs(Connection con, HashMap<String, StoreViewDTO> oldInteractives,HashMap<String, StoreViewDTO> hashMap, 
			String storeId,HashMap<Integer, Integer> storeInteractiveMap, int tenantId, String loggedInUser, String string,String string2) throws DataAccessException;

}
