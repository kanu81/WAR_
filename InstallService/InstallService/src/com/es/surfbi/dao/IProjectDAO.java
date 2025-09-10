package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dto.CreateProjectDTO;
import com.es.surfbi.dto.DropDownDTO;
import com.es.surfbi.dto.MerchandiserDTO;
import com.es.surfbi.dto.MerchantDTO;
import com.es.surfbi.dto.ProjectDTO;
import com.es.surfbi.dto.ProjectStatisticsDTO;
import com.es.surfbi.dto.ProjectTypeDTO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.dto.StoreSearchParamDTO;
import com.es.surfbi.dto.SurveyDTO;
import com.es.surfbi.exception.DataAccessException;

public interface IProjectDAO {
	
	public List<ProjectDTO> getProjectList(String merchandiser, String merchant, List<String> projectType, String projectCreationStartDate, String projectCreationEndDate, String searchType, String searchFilter, List<String> status, String keywords, int tenantId, Connection con) throws DataAccessException;
	
	public List<MerchantDTO> getMerchantList(int tenantId, Connection con) throws DataAccessException;
	
	public List<MerchandiserDTO> getMerchandiserList(int tenantId, Connection con) throws DataAccessException;
	
	public ProjectStatisticsDTO getProjectStatistics(int tenantId, Connection con) throws DataAccessException;	

	public XSSFWorkbook getStoreListOfProject(int projectId, int tenantId) throws DataAccessException;
	
	public List<ProjectTypeDTO> getProjectTypes(int tenantId) throws DataAccessException;
	
	public int createProject(CreateProjectDTO createProjectDTO,int tenantId) throws DataAccessException;
	
	public int updateProject(CreateProjectDTO createProjectDTO,int tenantId) throws DataAccessException;
	
	public CreateProjectDTO getSelectedProjectDetails (Integer projectId, int tenantId) throws DataAccessException;
	
	public List<DropDownDTO> getDropList(String field, int tenantId, Connection con) throws DataAccessException;
	
	public List<StoreListDTO> getStoreList(StoreSearchParamDTO storeSearchParams, int tenantId) throws DataAccessException;
	
	public List<StoreListDTO> getStoreListForGivenNames(List<String> storeNames, int tenantId) throws DataAccessException;
	
	public int insertCycleStoreRes(Integer projectId, List<Integer> storeIds, int tenantId) throws DataAccessException;
	
	public List<Integer> getCycleStoreRes(Integer projectId, int tenantId, Connection con) throws DataAccessException;
	
	public int insertCycleStoreSurvey(Integer projectId,Integer storeId, List<Integer> surveyIds, int tenantId) throws DataAccessException;
	
	public List<StoreListDTO> getAssignedStoreList(Integer projectId, StoreSearchParamDTO storeSearchParams,int tenantId) throws DataAccessException;
	
	public int removeAssignedStores(Integer projectId,List<Integer> storeIds, int tenantId) throws DataAccessException;
	
	public List<SurveyDTO> getAssignedSurveys(Integer projectId,int tenantId) throws DataAccessException;
	
	public int removeAssignedSurveys(Integer projectId,List<Integer> surveyId, int tenantId) throws DataAccessException;
	
	public ProjectDTO getCreatedProjectDetails (Integer projectId, int tenantId) throws DataAccessException;
	
	public int publishProject(Integer projectId, int tenantId) throws DataAccessException;
	
	public int copyProject(Integer projectId, String loggedInUser, int tenantId, Connection con) throws DataAccessException;
	
	public void updateVisibility(Integer projectId, Integer surveyId, Integer value, int tenantId, Connection con) throws DataAccessException;
	
	public int deleteProject(Integer projectId, int tenantId, String loggedInUser) throws DataAccessException;
	
	public List<Integer> getSurveyIds(Integer projectId, int tenantId) throws DataAccessException;
	  
}
