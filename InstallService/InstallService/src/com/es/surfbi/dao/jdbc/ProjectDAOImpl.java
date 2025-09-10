package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.IProjectDAO;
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
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;

public class ProjectDAOImpl extends ABaseDAO implements IProjectDAO{
	
	private static final Logger log = LoggerFactory.getLogger(ProjectDAOImpl.class.getName());
	
	protected static final String COL_PROJECT_ID = "Project Number";
	protected static final String COL_PROJECT_NAME = "Project Name";
	protected static final String COL_NO_OF_STORES = "Number of Stores";
	protected static final String COL_COMPLETION_PERCENTAGE = "Completion%";
	protected static final String COL_CREATED_ON = "Created On";
	protected static final String COL_CREATED_BY = "Created By";
	protected static final String COL_START_DATE = "Start Date";
	protected static final String COL_END_DATE = "End Date";
	protected static final String COL_STATUS = "Status";
	protected static final String COL_MODIFIED_BY = "Modified By";
	

	@Override
	public List<ProjectDTO> getProjectList(String merchandiser, String merchant, List<String> projectType, String projectCreationStartDate, String projectCreationEndDate,
	String searchType, String searchFilter, List<String> status, String keywords, int tenantId, Connection con)	throws DataAccessException 
	{
		log.info( tenantId + " Entering ProjectDAOImpl ---> getProjectList ---> searchType ---> " + searchType);
		List<ProjectDTO> projectDTOs = new ArrayList<ProjectDTO>();
		if (tenantId > 0 ) 
		{	
			Query query = (Query) getQueries().get("getProjects");
			String sql = query.getQuery();
			sql = sql.replace(":INSTALLID", ""+tenantId);
			Map<Integer,Map<String,String>> parameterMap = new HashMap<Integer,Map<String,String>>();
			int i = 2;
			if(merchant != null && merchant.trim().length() > 0)
			{
				/*if(merchandiser != null && merchandiser.trim().length() > 0){
					sql=sql.replace("LEFT OUTER JOIN SCEA_MATS_STORE SMS ON SMCSR.STORE_ID=SMS.ID "+
									" LEFT OUTER JOIN SCEA_MATS_TERRITORY SMT ON SMS.TERRITORY_ID=SMT.ID "+
										"LEFT OUTER JOIN SCEA_MATS_MERCHANDISER SMME ON SMT.MERCHANDISER_ID=SMME.ID &join_condition ","");	
				}*/
				
				// sql=sql.replace("&join_condition", " LEFT OUTER JOIN SCEA_MATS_STORE SMS ON SMCSR.STORE_ID=SMS.ID &join_condition ");
				sql = sql.replace("&filter_condition", " AND SMS.NAME LIKE ? &filter_condition ");
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("String", merchant);
				parameterMap.put(i, paramType);
				i++;
			}
			if(merchandiser != null && merchandiser.trim().length() > 0)
			{
				if(merchant != null && merchant.trim().length() > 0){
					sql = sql.replace("&join_condition", " LEFT OUTER JOIN SCEA_MATS_TERRITORY SMT ON SMS.TERRITORY_ID=SMT.ID "+
							"LEFT OUTER JOIN SCEA_MATS_MERCHANDISER SMME ON SMT.MERCHANDISER_ID=SMME.ID &join_condition ");	
				}else{
				sql = sql.replace("&join_condition", "LEFT OUTER JOIN SCEA_MATS_STORE SMS ON SMCSR.STORE_ID=SMS.ID "+
						" LEFT OUTER JOIN SCEA_MATS_TERRITORY SMT ON SMS.TERRITORY_ID=SMT.ID "+
						"LEFT OUTER JOIN SCEA_MATS_MERCHANDISER SMME ON SMT.MERCHANDISER_ID=SMME.ID &join_condition ");
				}
				sql = sql.replace("&filter_condition", " AND CONCAT(SMME.FIRST_NAME,' ',SMME.LAST_NAME) LIKE ? &filter_condition ");
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("String", merchandiser);
				parameterMap.put(i, paramType);
				i++;
			}
			
			
			
			if(keywords != null && keywords.trim().length() > 0)
			{
				sql = sql.replace("&filter_condition", " AND SMC.NAME LIKE ? &filter_condition ");
				
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("String", keywords);
				parameterMap.put(i, paramType);
				i++;
			}
			
			if(searchType != null && searchType.equalsIgnoreCase("initial"))
			{				
				sql = sql.replace("&filter_condition", " AND (SMC.END_DATE IS NULL OR SMC.END_DATE >= NOW()) " +
						" AND SMC.PARENT_CYCLE_ID is  null &filter_condition ");
				/*
				sql=sql.replace("&filter_condition", " AND IFNULL(DATE(SMC.CREATED_ON),NOW()) BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,NOW()+1) &filter_condition ");
				
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("Date1", projectCreationStartDate);
				parameterMap.put(i, paramType);
				i=i+2;
			*/}else if(searchType != null && searchType.equalsIgnoreCase("scheduled"))
			{
				//sql = sql.replace("&filter_condition", " AND smc.start_date >= NOW() &filter_condition ");
				
			}else if(searchType != null && searchType.equalsIgnoreCase("active"))
			{
				//sql = sql.replace("&filter_condition", " AND NOW() between smc.start_date and smc.end_date  &filter_condition ");
				
			}else if(searchType != null && searchType.equalsIgnoreCase("closed"))
			{
				sql = sql.replace("&filter_condition", " AND smc.end_date < NOW() and smc.created_on between date_sub(NOW(),INTERVAL 90 DAY) AND NOW() &filter_condition ");
			}
			else
			{
				if(searchFilter != null && searchFilter.equalsIgnoreCase("active"))
				{
					
					sql=sql.replace("&filter_condition", " AND (SMC.END_DATE BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,NOW()+1) OR SMC.START_DATE BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,NOW()+1)) &filter_condition ");
					Map<String,String> paramType = new HashMap<String, String>();
					paramType.put("Date", projectCreationStartDate);
					parameterMap.put(i, paramType);
					i=i+4;
					
				}else if(searchFilter != null && searchFilter.equalsIgnoreCase("created"))
				{
					
					sql=sql.replace("&filter_condition", " AND IFNULL(SMC.CREATED_ON,NOW()) BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,NOW()+1) &filter_condition ");
					Map<String,String> paramType = new HashMap<String, String>();
					paramType.put("Date1", projectCreationStartDate);
					parameterMap.put(i, paramType);
					i=i+2;

				
				}
			}
			
			
			/*if((projectActiveStartDate != null && projectActiveStartDate.trim().length() >0) || (projectActiveEndDate != null && projectActiveEndDate.trim().length() >0))
			{
				sql=sql.replace("&filter_condition", " AND (SMC.END_DATE BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,SYSDATE()+1) OR SMC.START_DATE BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,SYSDATE()+1)) &filter_condition ");
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("Date", projectActiveStartDate);
				parameterMap.put(i, paramType);
				i=i+4;
				active = true;
			}
			if(active)
			{
				sql=sql.replace("&filter_condition", " OR IFNULL(SMC.CREATED_ON,SYSDATE()) BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,SYSDATE()+1) &filter_condition ");
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("Date1", projectCreationStartDate);
				parameterMap.put(i, paramType);
				i=i+2;

			}else
			{
				sql=sql.replace("&filter_condition", " AND IFNULL(SMC.CREATED_ON,SYSDATE()) BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,SYSDATE()+1) &filter_condition ");
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("Date1", projectCreationStartDate);
				parameterMap.put(i, paramType);
				i=i+2;

			}*/
			
			if(projectType.size() > 0 )
			{
				
				sql = sql.replace("&filter_condition", " AND SMCT.CYCLE_TYPE IN (?) &filter_condition ");
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("List", "projectType");
				parameterMap.put(i, paramType);
				sql = setList(sql, projectType, i);
			}
			
			if(status.size() > 0 )
			{
				
				sql = sql.replace("&filter_condition", " AND 	CASE WHEN SMC.STATUS = 'PUBLISHED' AND SMC.END_DATE < NOW() AND (SMC.created_on between date_sub(NOW(),INTERVAL 90 DAY) AND NOW()) THEN 'Closed'  WHEN SMC.STATUS = 'PUBLISHED' AND NOW() BETWEEN SMC.START_DATE AND IFNULL(SMC.END_DATE,NOW())  THEN 'Active'							WHEN (SMC.STATUS = 'PUBLISHED' AND NOW() < SMC.START_DATE) OR (SMC.STATUS = 'PUBLISHED' AND SMC.START_DATE IS NULL AND SMC.END_DATE IS NULL)  THEN 'Scheduled'							WHEN SMC.STATUS = 'DRAFT' THEN 'Draft'							END IN (?) ");
				Map<String,String> paramType = new HashMap<String, String>();
				paramType.put("List", "status");
				parameterMap.put(i, paramType);
				sql =setList(sql, status, i);
			}
			
			sql = sql.replace("&filter_condition", " ");
			sql = sql.replace("&join_condition", " ");
			
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {				
				pstmt = con.prepareStatement(sql);
				
				/*if(projectCreationStartDate != null)
				{
					pstmt.setDate(1, getStringAsDate(projectCreationStartDate));
				}else
				{
					pstmt.setDate(1, new java.sql.Date(getCurrentQuarterStartDate()));	
				}
				
				if(projectCreationEndDate != null)
				{
					pstmt.setDate(2, getStringAsDate(projectCreationEndDate));
				}else
				{
					pstmt.setDate(2, new java.sql.Date(getCurrentQuarterEndDate()));	
				}*/
				
				pstmt.setInt(1, tenantId);
				
				if(parameterMap.size() > 0)
				{
					for(Map.Entry<Integer, Map<String,String>> entry : parameterMap.entrySet())
					{
						int paramIndex = entry.getKey();
						Map<String,String> paramType = entry.getValue();
						
						for(Map.Entry<String, String> innerEntry : paramType.entrySet())
						{
							if("String".equalsIgnoreCase(innerEntry.getKey()))
							{
								pstmt.setString(paramIndex,"%"+ innerEntry.getValue()+"%");
							}else if("Date".equalsIgnoreCase(innerEntry.getKey()))
							{
								pstmt.setDate(paramIndex, getStringAsDate(projectCreationStartDate));
								pstmt.setDate(paramIndex+1, getStringAsDate(projectCreationEndDate));
								pstmt.setDate(paramIndex+2, getStringAsDate(projectCreationStartDate));
								pstmt.setDate(paramIndex+3, getStringAsDate(projectCreationEndDate));
							}
							else if("Date1".equalsIgnoreCase(innerEntry.getKey()))
							{
								if(projectCreationStartDate != null)
								{
									pstmt.setDate(paramIndex, getStringAsDate(projectCreationStartDate));
								}else
								{
									pstmt.setDate(paramIndex, new java.sql.Date(last90Days()));	
								}
								
								if(projectCreationEndDate != null)
								{
									pstmt.setDate(paramIndex+1, getStringAsDate(projectCreationEndDate));
								}else
								{
									pstmt.setDate(paramIndex+1, new java.sql.Date(System.currentTimeMillis()));	
								}
								
								//pstmt.setDate(paramIndex, getStringAsDate(projectActiveStartDate));
								//pstmt.setDate(paramIndex+1, getStringAsDate(projectActiveEndDate));
								/*pstmt.setDate(paramIndex+2, getStringAsDate(projectActiveStartDate));
								pstmt.setDate(paramIndex+3, getStringAsDate(projectActiveEndDate));*/
							}
						}
						
					}
				}
				
				/*pstmt.setDate(4, getStringAsDate(projectCreationEndDate));
				pstmt.setString(5, "%"+keywords+ "%");
				pstmt.setDate(6, getStringAsDate(projectActiveStartDate));
				pstmt.setDate(7, getStringAsDate(projectActiveEndDate));
				pstmt.setDate(8, getStringAsDate(projectActiveStartDate));
				pstmt.setDate(9, getStringAsDate(projectActiveEndDate));*/
				rs = pstmt.executeQuery();
			
				ProjectDTO projectDTO = null;
				while (rs.next()) 
				{
					projectDTO = new ProjectDTO();
					projectDTO.setCompletionPercentage(rs.getString(COL_COMPLETION_PERCENTAGE));
					projectDTO.setCreatedBy(rs.getString(COL_CREATED_BY));
					projectDTO.setCreatedOn(rs.getString(COL_CREATED_ON));
					projectDTO.setModifiedBy(rs.getString(COL_MODIFIED_BY));
					projectDTO.setEndDate(rs.getString(COL_END_DATE));
					projectDTO.setNumberOfStores(rs.getInt(COL_NO_OF_STORES));
					projectDTO.setProjectName(rs.getString(COL_PROJECT_NAME));
					projectDTO.setProjectNumber(rs.getInt(COL_PROJECT_ID));
					projectDTO.setStartDate(rs.getString(COL_START_DATE));
					projectDTO.setStatus(rs.getString(COL_STATUS));
					String cycleType = rs.getString("Cycle Type");
					if(cycleType != null)
					{
						projectDTO.setCycleType(toCamelCase(cycleType.split("_")[0]));
					}
					projectDTOs.add(projectDTO);
				}
				log.info( tenantId + " Exiting ProjectDAOImpl ---> getProjectList");
				return projectDTOs;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getProjectList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info( tenantId + " Exiting ProjectDAOImpl ---> getProjectList");
		return null;	
	}
	
	 public static String toCamelCase(String inputString) {
		 log.info(" Entering ProjectDAOImpl ---> getMerchantList ---> inputString " + inputString);
	       String result = "";
	       if (inputString.length() == 0) {
	           return result;
	       }
	       char firstChar = inputString.charAt(0);
	       char firstCharToUpperCase = Character.toUpperCase(firstChar);
	       result = result + firstCharToUpperCase;
	       for (int i = 1; i < inputString.length(); i++) {
	           char currentChar = inputString.charAt(i);
	           char previousChar = inputString.charAt(i - 1);
	           if (previousChar == ' ') {
	               char currentCharToUpperCase = Character.toUpperCase(currentChar);
	               result = result + currentCharToUpperCase;
	           } else {
	               char currentCharToLowerCase = Character.toLowerCase(currentChar);
	               result = result + currentCharToLowerCase;
	           }
	       }
	       log.info(" Exiting ProjectDAOImpl ---> getMerchantList ");
	       return result;
	   }
	
	public static String convert(String[] name) { 
		log.info(" Entering ProjectDAOImpl ---> convert ---> name " + name);
	    StringBuilder sb = new StringBuilder();
	    for (String st : name) { 
	        sb.append('\'').append(st).append('\'').append(',');
	    }
	    if (name.length != 0) sb.deleteCharAt(sb.length()-1);
	    log.info(" Exiting ProjectDAOImpl ---> convert ");
	    return sb.toString();
	}
	
	public static String getCommaSeperated(List<String> abc)
	{
		log.info(" Entering ProjectDAOImpl ---> getCommaSeperated ");
		String result = "%";
		if(abc.size() > 0)
		{
			String separator = ", ";
			int total = abc.size() * separator.length();
			for (String s : abc) {
			    total += s.length();
			}

			StringBuilder sb = new StringBuilder(total);
			for (String s : abc) {
			    sb.append(separator).append("'"+s+"'");
			}

			result = sb.substring(separator.length());	
		}
		log.info(" Exiting ProjectDAOImpl ---> getCommaSeperated ");
		return result;
	}

	@Override
	public List<MerchantDTO> getMerchantList(int tenantId, Connection con) throws DataAccessException {
		log.info(tenantId + " Entering ProjectDAOImpl ---> getMerchantList ");
		List<MerchantDTO> merchantDTOs = new ArrayList<MerchantDTO>();

		if (tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getMerchantList");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
				
				MerchantDTO merchantDTO = null;
				while (rs.next()) 
				{
					merchantDTO = new MerchantDTO();
					merchantDTO.setMerchantId(rs.getInt(1));
					merchantDTO.setMerchantName(rs.getString(2));
					merchantDTOs.add(merchantDTO);
				}
				log.info(tenantId +" Exiting ProjectDAOImpl ---> getMerchantList ");
				return merchantDTOs;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getMerchantList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId +" Exiting ProjectDAOImpl ---> getMerchantList ");
		return null;	
	}

	@Override
	public List<MerchandiserDTO> getMerchandiserList(int tenantId, Connection con) throws DataAccessException {
		log.info(tenantId + " Entering ProjectDAOImpl ---> getMerchandiserList ");
		List<MerchandiserDTO> merchantDTOs = new ArrayList<MerchandiserDTO>();

		if (tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getMerchandiserList");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();
				
				MerchandiserDTO merchantDTO = null;
				while (rs.next()) 
				{
					merchantDTO = new MerchandiserDTO();
					merchantDTO.setMerchandiserId(rs.getInt(1));
					merchantDTO.setMerchandiserName(rs.getString(2));
					merchantDTOs.add(merchantDTO);
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getMerchandiserList ");
				return merchantDTOs;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getMerchandiserList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getMerchandiserList ");
		return null;	
	}

	@Override
	public ProjectStatisticsDTO getProjectStatistics(int tenantId, Connection con) throws DataAccessException {
		log.info(tenantId + " Entering ProjectDAOImpl ---> getProjectStatistics ");
		if (tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getProjectStatistics");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				//pstmt.setInt(2, tenantId);
				//pstmt.setInt(3, tenantId);
				rs = pstmt.executeQuery();
				
				ProjectStatisticsDTO projectStatisticsDTO = new ProjectStatisticsDTO();
				while (rs.next()) 
				{
					projectStatisticsDTO.setScheduledToRun(rs.getInt("Projects Scheduled"));
					projectStatisticsDTO.setInProgress(rs.getInt("Projects in Progress"));
					projectStatisticsDTO.setClosed(rs.getInt("Projects Closed"));
					
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getProjectStatistics ");
				return projectStatisticsDTO;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getProjectStatistics "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getProjectStatistics ");
		return null;	
	}

	@Override
	public XSSFWorkbook getStoreListOfProject(int projectId, int tenantId) throws DataAccessException 
	{	
		log.info(tenantId + " Entering ProjectDAOImpl ---> getStoreListOfProject ---> projectId ---> "+ projectId);
		Query query = (Query) getQueries().get("getStoreListOfProject");
		String sql = query.getQuery();
		
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {		
			con = ConnectionManager.instance().getConnection();
			
			XSSFWorkbook workbook = new XSSFWorkbook();
		    //Create a blank sheet
		    XSSFSheet sheet = workbook.createSheet("Store List");
		    sql = sql.replace(":INSTALLID", ""+tenantId);
		    
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, projectId);			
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
	        log.info(tenantId + " Exiting ProjectDAOImpl ---> getStoreListOfProject");
	        return workbook;

		} catch (SQLException e) {
			log.error("Got Exception while executing query : getStoreListOfProject "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} 
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getStoreListOfProject");
		return null;	
	}

	@Override
	public List<ProjectTypeDTO> getProjectTypes(int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering ProjectDAOImpl ---> getProjectTypes");
		List<ProjectTypeDTO> merchantDTOs = new ArrayList<ProjectTypeDTO>();

		if (tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getProjectTypes");
			String sql = query.getQuery();
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {	
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
				
				ProjectTypeDTO merchantDTO = null;
				while (rs.next()) 
				{
					merchantDTO = new ProjectTypeDTO();
					merchantDTO.setProjectTypeId(rs.getInt(1));
					merchantDTO.setProjctType(rs.getString(2));
					merchantDTOs.add(merchantDTO);
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getProjectTypes");
				return merchantDTOs;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getProjectTypes "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getProjectTypes");
		return null;	
	}

	@Override
	public int createProject(CreateProjectDTO createProjectDTO, int tenantId)
			throws DataAccessException {
		log.info(tenantId + " Entering ProjectDAOImpl ---> createProject ---> Project ---> " + createProjectDTO.getProjectName());

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		int projectId= -1;
		try {
			
				Query query = (Query) getQueries().get("insertCycle");
				String sqlQuery = query.getQuery();
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				pstmt.setString(1, createProjectDTO.getProjectName());
				if(createProjectDTO.getStartDate() != null && createProjectDTO.getStartDate().trim().length() > 0)
				{
					pstmt.setTimestamp(2, new Timestamp(getStringAsDateWithAppend2AM(createProjectDTO.getStartDate())));	
				}else
				{
					pstmt.setObject(2, null);
				}
				if(createProjectDTO.getEndDate() != null && createProjectDTO.getEndDate().trim().length() > 0)
				{
					pstmt.setTimestamp(3, new Timestamp(getStringAsDateWithAppend1159PM(createProjectDTO.getEndDate())));	
				}else
				{
					pstmt.setObject(3, null);
				}
				
				pstmt.setString(4, createProjectDTO.getInstructions());
				pstmt.setString(5, createProjectDTO.getCreatedBy());
				pstmt.setInt(6, createProjectDTO.getProjectTypeId());
				pstmt.setInt(7, createProjectDTO.getEstimatedTimeCompleted());
				pstmt.setString(8, createProjectDTO.getRegenerated());
				pstmt.setInt(9, createProjectDTO.getRegeneratedTimes());
				pstmt.setString(10, createProjectDTO.getBoxUrl());
				pstmt.setInt(11, createProjectDTO.getInstallId());
				pstmt.setString(12, createProjectDTO.getPublicAccess());
				pstmt.setString(13, createProjectDTO.getCreatedBy());
				int inserted = pstmt.executeUpdate();
				if(inserted > 0)
				{
					rs = pstmt.getGeneratedKeys();
					if(rs.next())
					{
						projectId = rs.getInt(1);
					}
				}
			log.info(tenantId + " Exiting ProjectDAOImpl ---> createProject");		
			return projectId;
			
		} catch (Exception ex) {
			log.error("Got Exception while executing query : getProjectTypes "+ex.getMessage() +" " + Calendar.getInstance().getTime(), ex);
			throw new DataAccessException(ex);
			
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			
		}
		
	}

	@Override
	public int updateProject(CreateProjectDTO createProjectDTO,int tenantId)
			throws DataAccessException {
		
		log.info(tenantId + " Entering ProjectDAOImpl ---> updateProject ---> Project ---> " + createProjectDTO.getProjectName());
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			
				Query query = (Query) getQueries().get("updateCycle");
				String sqlQuery = query.getQuery();
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setString(1, createProjectDTO.getProjectName());
				if(createProjectDTO.getEndDate() != null && createProjectDTO.getEndDate().trim().length() > 0)
				{
					pstmt.setTimestamp(2, new Timestamp(getStringAsDateWithAppend1159PM(createProjectDTO.getEndDate())));	
				}else
				{
					pstmt.setObject(2, null);
				}
				pstmt.setString(3,  createProjectDTO.getInstructions());
				pstmt.setString(4, createProjectDTO.getCreatedBy());
				pstmt.setInt(5, createProjectDTO.getProjectTypeId());
				pstmt.setInt(6, createProjectDTO.getEstimatedTimeCompleted());
				pstmt.setString(7, createProjectDTO.getBoxUrl());
				if(createProjectDTO.getStartDate() != null && createProjectDTO.getStartDate().trim().length() > 0)
				{
					pstmt.setTimestamp(8, new Timestamp(getStringAsDateWithAppend2AM(createProjectDTO.getStartDate())));	
				}else
				{
					pstmt.setObject(8, null);
				}
				pstmt.setString(9, createProjectDTO.getPublicAccess());
				pstmt.setString(10, createProjectDTO.getRegenerated());
				if(createProjectDTO.getRegeneratedTimes() == -1)
				{
					pstmt.setObject(11, null);	
				}else
				{
					pstmt.setInt(11, createProjectDTO.getRegeneratedTimes());
				}
				pstmt.setInt(12, createProjectDTO.getProjectId());
				
				int inserted = pstmt.executeUpdate();
			log.info(tenantId + " Exiting ProjectDAOImpl ---> updateProject");	
			return inserted;
			
		} catch (Exception ex) {
			log.error("Got Exception while executing query : updateProject "+ex.getMessage() +" " + Calendar.getInstance().getTime(), ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			
		}
	}

	@Override
	public CreateProjectDTO getSelectedProjectDetails(Integer projectId, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getSelectedProjectDetails ---> projectId ---> " + projectId);
		if (tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getCycleInfo");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, projectId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();
				
				CreateProjectDTO createProjectDTO = new CreateProjectDTO();
				while (rs.next()) 
				{
					createProjectDTO.setProjectId(rs.getInt("ID"));
					createProjectDTO.setProjectName(rs.getString("NAME"));
					createProjectDTO.setProjectTypeId(rs.getInt("CYCLE_TYPE_ID"));
					createProjectDTO.setStartDate(rs.getString("START_DATE"));
					createProjectDTO.setEndDate(rs.getString("END_DATE"));
					createProjectDTO.setEstimatedTimeCompleted(rs.getInt("EST_COMP_MINS"));
					createProjectDTO.setRegenerated(rs.getString("REGENERATE_YN"));
					createProjectDTO.setRegeneratedTimes(rs.getInt("REGENERATE_FOR"));
					createProjectDTO.setBoxUrl(rs.getString("BOX_URL"));
					createProjectDTO.setInstructions(rs.getString("INSTRUCTIONS"));
					createProjectDTO.setPublicAccess(rs.getString("IS_BOX_URL_PUBLIC"));
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getSelectedProjectDetails");
				return createProjectDTO;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getSelectedProjectDetails "+e.getMessage() +" " + Calendar.getInstance().getTime(), e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getSelectedProjectDetails");
		return null;	
	}

	@Override
	public List<DropDownDTO> getDropList(String field, int tenantId, Connection con) throws DataAccessException {
		log.info(tenantId + " Entering ProjectDAOImpl ---> getDropList ---> field ---> " + field );
		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();

		if (tenantId > 0 ) 
		{	
			String sql  = null;
			if("merchant".equalsIgnoreCase(field))
			{
				sql = "getMerchantList";
			}
			else if("state".equalsIgnoreCase(field))
			{
				sql = "getStateList";
			}
			else if("territory".equalsIgnoreCase(field))
			{
				sql = "getTerritoryList";
			}
			else if("merchandiser".equalsIgnoreCase(field))
			{
				sql = "getMerchandiserList";
			}
			else if("territoryStatus".equalsIgnoreCase(field))
			{
				sql = "getTerritoryStatusList";
			}
			else if("platform".equalsIgnoreCase(field))
			{
				sql = "getPlatformList";
			}
			else if("model".equalsIgnoreCase(field))
			{
				sql = "getModelList";
			}
			else if("spaceDesc".equalsIgnoreCase(field))
			{
				sql = "getSpaceDescList";
			}
			else if("customerType".equalsIgnoreCase(field))
			{
				sql = "getCustomerTypeList";
			}
			else if("endCapSize".equalsIgnoreCase(field))
			{
				sql = "getEndCapSizeList";
			}
			else if("endCapDesc".equalsIgnoreCase(field))
			{
				sql = "getEndCapDescList";
			}
			else if("storeType".equalsIgnoreCase(field))
			{
				sql = "getStoreTypeList";
			}else if("city".equalsIgnoreCase(field))
			{
				sql = "getCityList";
			}else if("displayArea".equalsIgnoreCase(field))
			{
				sql = "getdisplayArea";
			}else if("promoList".equalsIgnoreCase(field))
			{
				sql = "getpromolist";
			}else if("productList".equalsIgnoreCase(field))
			{
				sql = "getproductlist";
			}else if("typeList".equalsIgnoreCase(field))
			{
				sql = "gettypelist";
			}else if("titleList".equalsIgnoreCase(field))
			{
				sql = "gettitlelist";
			}else if("displayFeatureList".equalsIgnoreCase(field))
			{
				sql = "getdisplayfeaturelist";
			}else if("partList".equalsIgnoreCase(field))
			{
				sql = "getpartslist";
			}else if("dm".equalsIgnoreCase(field))
			{
				sql = "getdmlist";
			}else if("stateabbr".equalsIgnoreCase(field))
			{
				sql = "getstateabbrlist";
			}
			
			
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				if("merchandiser".equalsIgnoreCase(field))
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
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getDropList");
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getDropList "+e.getMessage() +" " + Calendar.getInstance().getTime(), e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getDropList");
		return null;	
	}

	@Override
	public List<StoreListDTO> getStoreList(StoreSearchParamDTO storeSearchParams, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getStoreList ---> Store ---> " + storeSearchParams.getStoreName());
		List<StoreListDTO> storeListDTOs = new ArrayList<StoreListDTO>();
		if (tenantId > 0 ) 
		{			
			Query query = (Query) getQueries().get("getStoreList");
			String sql = query.getQuery();
			
			if(storeSearchParams.getMerchant().size() > 0)
			{
				sql = sql.concat(" AND SMMT.NAME IN (?) ");
				sql = setList(sql, storeSearchParams.getMerchant(), 5);				
			}
			if(storeSearchParams.getState().size() > 0)
			{
				sql = sql.concat(" AND STT.ABBREVIATION IN (?) ");
				sql = setList(sql, storeSearchParams.getState(), 5);				
			}
			if(storeSearchParams.getTerritory().size() > 0)
			{
				sql = sql.concat(" AND SMT.NAME IN (?) ");
				sql = setList(sql, storeSearchParams.getTerritory(), 5);				
			}
			if(storeSearchParams.getMerchandiser().size() > 0)
			{
				sql = sql.concat(" AND CONCAT(SMM.FIRST_NAME,' ',SMM.LAST_NAME) IN (?) ");
				sql = setList(sql, storeSearchParams.getMerchandiser(), 5);				
			}
			if(storeSearchParams.getTerritoryStatus().size() > 0)
			{
				sql = sql.concat(" AND STTY.DESCRIPTION IN (?) ");
				sql = setList(sql, storeSearchParams.getTerritoryStatus(), 5);				
			}
			/*if((storeSearchParams.getStartDate() != null && storeSearchParams.getStartDate().trim().length()>0) || (storeSearchParams.getEndDate() != null && storeSearchParams.getEndDate().trim().length()>0))
			{
				sql = sql.concat(" AND IFNULL(SMS.CREATED_ON,SYSDATE()) BETWEEN IFNULL(?,'01-JAN-1990') AND IFNULL(?,SYSDATE()+1) ");
			}*/
			
			/*if(storeSearchParams.getStoreName() != null && storeSearchParams.getStoreName().trim().length()>0)
			{
				sql = sql.concat(" AND SMS.NAME LIKE ? ");
			}*/
			if(storeSearchParams.getPlatform().size() > 0)
			{
				sql = sql.concat(" AND PLATFORM.NAME IN (?) ");
				sql = setList(sql, storeSearchParams.getPlatform(), 5);				
			}
			if(storeSearchParams.getModel().size() > 0)
			{
				sql = sql.concat(" AND MODEL.MODEL IN (?) ");
				sql = setList(sql, storeSearchParams.getModel(), 5);				
			}
			/*if(storeSearchParams.getAcv() != null && storeSearchParams.getAcv().trim().length()>0)
			{
				sql = sql.concat(" AND ACV.VALUE LIKE ? ");
			}*/
			if(storeSearchParams.getSpaceDesc().size() > 0)
			{
				sql = sql.concat(" AND SD.VALUE IN (?) ");
				sql = setList(sql, storeSearchParams.getSpaceDesc(), 5);			
			}
			if(storeSearchParams.getCustomerType().size() > 0)
			{
				sql = sql.concat(" AND CT.VALUE IN (?) ");
				sql = setList(sql, storeSearchParams.getCustomerType(), 5);				
			}
			if(storeSearchParams.getEndCapSize().size() > 0)
			{
				sql = sql.concat(" AND ECS.VALUE IN (?) ");
				sql = setList(sql, storeSearchParams.getEndCapSize(), 5);				
			}
			if(storeSearchParams.getEndCapDesc().size() > 0)
			{
				sql = sql.concat(" AND ECD.VALUE IN (?) ");
				sql = setList(sql, storeSearchParams.getEndCapDesc(), 5);				
			}
			if(storeSearchParams.getStoreType().size() > 0)
			{
				sql = sql.concat(" AND ST.VALUE IN (?) ");
				sql = setList(sql, storeSearchParams.getStoreType(), 5);				
			}
			
			sql = sql.concat(" AND SMS.ID NOT IN (SELECT STORE_ID FROM SCEA_MATS_CYCLE_STORE_RES WHERE CYCLE_ID = ? AND INSTALL_ID = :INSTALLID)");			

			if(storeSearchParams.getAcv().trim().length() > 0)
			{
				sql = sql.concat("  AND ACV.VALUE LIKE ? ");
				//sql = setList(sql, storeSearchParams.getStoreType(), 6);
			}
			
			if(storeSearchParams.getRemoteStores() != null && storeSearchParams.getRemoteStores().length() > 0 && storeSearchParams.getRemoteStores().equalsIgnoreCase("Yes")){
				sql = sql.concat("  AND UPPER(SMS.store_type) = 'REMOTE' ");
			}
			if(storeSearchParams.getMerchandisedStores() != null && storeSearchParams.getMerchandisedStores().length() > 0 && storeSearchParams.getMerchandisedStores().equalsIgnoreCase("Yes")){
				sql = sql.concat("  AND UPPER(SMS.store_type) = 'MERCHANDISED' ");
			}
            if(storeSearchParams.getNonMerchandisedStores() != null && storeSearchParams.getNonMerchandisedStores().length() > 0 && storeSearchParams.getNonMerchandisedStores().equalsIgnoreCase("Yes")){
                sql = sql.concat("  AND UPPER(SMS.store_type) = 'NON-MERCH' ");
            }

			
			sql = sql.replace(":INSTALLID", ""+tenantId);
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {		
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, "%"+storeSearchParams.getStoreName()+ "%");
				pstmt.setDate(2,  getStringAsDate(storeSearchParams.getStartDate()));
				pstmt.setDate(3,  getStringAsDate(storeSearchParams.getEndDate()));
				pstmt.setInt(4, tenantId);
				pstmt.setInt(5, storeSearchParams.getProjectId());
				if(storeSearchParams.getAcv().trim().length() > 0)
				{
					pstmt.setString(6,"%"+storeSearchParams.getAcv()+"%");
				}
				
				System.out.println(pstmt.toString());
				rs = pstmt.executeQuery();
			
				StoreListDTO storeListDTO = null;
				while (rs.next()) 
				{
					storeListDTO = new StoreListDTO();
					storeListDTO.setAddress(rs.getString("Address"));;
					storeListDTO.setCity(rs.getString("City"));
					storeListDTO.setPhone(rs.getString("Phone"));
					storeListDTO.setRepName(rs.getString("Playstation Rep"));
					storeListDTO.setState(rs.getString("State"));
					storeListDTO.setStoreId(rs.getInt("Store ID"));
					storeListDTO.setStoreName(rs.getString("Store"));
					storeListDTO.setTerritory(rs.getString("Territory"));
					storeListDTO.setZip(rs.getString("Zip"));
					
					storeListDTOs.add(storeListDTO);
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getStoreList");
				return storeListDTOs;

			} catch (SQLException e) {
				log.error("Got Exception while executing query : getStoreList "+e.getMessage() +" " + Calendar.getInstance().getTime(), e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getStoreList");
		return null;	
	}
	
	
	@Override
	public int insertCycleStoreRes(Integer projectId, List<Integer> storeIds, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> insertCycleStoreRes ---> projectId ---> "+ projectId );
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		//Set<Integer> storeIdset = new HashSet<Integer>(storeIds);
		
		try {
			Query query = (Query) getQueries().get("insertCycleStoreRes");
			String sqlQuery = query.getQuery();
			con = ConnectionManager.instance().getConnection();
			List<Integer> storeIdList =checkStoreCycleMapping(con,projectId,storeIds,tenantId);
			if(!(storeIdList.isEmpty()))
			{
				storeIds.removeAll(storeIdList);
			}			
			pstmt = con.prepareStatement(sqlQuery);
			for (Integer storeId: storeIds) 
			{
				pstmt.setInt(1, projectId);
				pstmt.setInt(2, storeId);
				pstmt.setInt(3, storeId);
				pstmt.setInt(4, tenantId);
				pstmt.addBatch();
			}
			
			int[] inserted = pstmt.executeBatch();
			
			return inserted.length;
		} catch (Exception ex) {
			log.error(" Got Exception while executing query : insertCycleStoreRes - Message " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			log.info(tenantId + " Exiting ProjectDAOImpl ---> insertCycleStoreRes ");
			ConnectionManager.instance().cleanUp(rs, pstmt, con);			
		}
		
	}

	private List<Integer> checkStoreCycleMapping(Connection con, Integer projectId, List<Integer> storeIds, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> checkStoreCycleMapping ---> projectID --->  " + projectId + "---> storeIds ---> " + storeIds);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Query query = (Query) getQueries().get("checkStoreCycleMapping");
		String sqlQuery = query.getQuery();
		List<String> storeIdsString =  new ArrayList<String>(storeIds.size()) ;
		for (Integer storeId : storeIds) { 
			storeIdsString.add(String.valueOf(storeId)); 
			}
		List<Integer> storeIdsInteger = new ArrayList<Integer>();
		sqlQuery = setList(sqlQuery, storeIdsString, 3);
		try {
			pstmt = con.prepareStatement(sqlQuery);
			pstmt.setInt(1, tenantId);
			pstmt.setInt(2, projectId);
			rs = pstmt.executeQuery();
			while (rs.next()) 
			{
				storeIdsInteger.add(rs.getInt("STORE_ID"));
			}
		} catch (Exception e) {
			log.error(" Got Exception while executing query : checkStoreCycleMapping - Message " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			e.printStackTrace();
		}finally {
			log.info(tenantId + " Exiting ProjectDAOImpl ---> checkStoreCycleMapping ");
			ConnectionManager.instance().cleanUp(rs, pstmt, null);			
		}
		return storeIdsInteger;
	}

	@Override
	public int insertCycleStoreSurvey(Integer projectId,Integer storeId, List<Integer> surveyIds, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> insertCycleStoreSurvey ---> projectId ---> "+ projectId + "storeId ---> " + storeId  );
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;		
		int count = 0;
		
		try {
			con = ConnectionManager.instance().getConnection();
			con.setAutoCommit(false);
			List<Integer> cycleStoreResIds = null;
			if(storeId != null)
			{
				cycleStoreResIds = getCycleStoreResForStore(projectId,storeId,tenantId,con);
			}else
			{
				cycleStoreResIds = getCycleStoreRes(projectId,tenantId,con);
			}

			Query query = (Query) getQueries().get("insertCycleStoreResSurvey");
			String sqlQuery = query.getQuery();
			if(cycleStoreResIds.size() > 0)
			{
				for(Integer id : cycleStoreResIds)
				{
					pstmt = con.prepareStatement(sqlQuery);
					for (Integer surveyId: surveyIds) 
					{
						pstmt.setInt(1, id);
						pstmt.setInt(2, surveyId);
						pstmt.setInt(3, tenantId);
						pstmt.addBatch();
					}
					
					int[] inserted = pstmt.executeBatch();
					count =  inserted.length;	
				}
			}
			con.commit();
			log.info(tenantId + " Exiting ProjectDAOImpl ---> insertCycleStoreSurvey");
			return count;

		} catch (Exception ex) {
			if(con != null)
			{
				try {
					con.rollback();
				} catch (SQLException e) {
					log.error( " Got Exception while executing query : insertCycleStoreSurvey - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
				}
			}
			throw new DataAccessException(ex);
		} finally {

			try {
				con.setAutoCommit(true);
			} catch (SQLException e) {
				log.error(e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}

			ConnectionManager.instance().cleanUp(rs, pstmt, con);

		}
	}
	
	
	
	@Override
	public List<Integer> getCycleStoreRes(Integer projectId, int tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getCycleStoreRes ---> projectId ---> "+ projectId  );
		List<Integer> cycleStoreResId = new ArrayList<Integer>();
		if (tenantId > 0 ) 
		{	
			Query query = (Query) getQueries().get("getCycleStoreRes");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, projectId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();
			
				while (rs.next()) 
				{
					cycleStoreResId.add(rs.getInt(1));
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getCycleStoreRes ");
				return cycleStoreResId;

			} catch (SQLException e) {
				log.error( " Got Exception while executing query : getCycleStoreRes - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getCycleStoreRes "); 
		return null;	
	}
	
	
	private List<Integer> getCycleStoreResForStore(Integer projectId, Integer storeId, int tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getCycleStoreResForStore ---> projectId ---> "+ projectId + " storeId ---> "+storeId  );
		List<Integer> cycleStoreResId = new ArrayList<Integer>();
		if (tenantId > 0 ) 
		{			
			Query query = (Query) getQueries().get("getCycleStoreResForStore");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, projectId);
				pstmt.setInt(2, storeId);
				pstmt.setInt(3, tenantId);
				rs = pstmt.executeQuery();
			
				while (rs.next()) 
				{
					cycleStoreResId.add(rs.getInt(1));
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getCycleStoreResForStore");
				return cycleStoreResId;

			} catch (SQLException e) {
				log.error( " Got Exception while executing query : getCycleStoreResForStore - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getCycleStoreResForStore");
		return null;	
	}

	@Override
	public List<StoreListDTO> getAssignedStoreList(Integer projectId, StoreSearchParamDTO storeSearchParams, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getAssignedStoreList ---> projectId ---> "+ projectId);
		List<StoreListDTO> storeListDTOs = new ArrayList<StoreListDTO>();
		if (tenantId > 0 ) 
		{			
			Query query = (Query) getQueries().get("getAssignedStoreList");
			String sql = query.getQuery();
			
			if(storeSearchParams.getMerchant().size() > 0)
			{				
				sql = sql.replace("&filter_condition", " AND SMMT.NAME IN (?) &filter_condition ");
				sql = setList(sql, storeSearchParams.getMerchant(), 4);
			}
			if(storeSearchParams.getCity().size() > 0)
			{
				sql = sql.replace("&filter_condition", " AND SMS.CITY IN (?) &filter_condition ");
				sql = setList(sql, storeSearchParams.getCity(), 4);
			}
			if(storeSearchParams.getTerritory().size() > 0)
			{
				sql = sql.replace("&filter_condition", " AND SMT.NAME IN (?) ");
				sql = setList(sql, storeSearchParams.getTerritory(), 4);
			}
			if(storeSearchParams.getRemoteStores() != null && storeSearchParams.getRemoteStores().length()>0 && "Yes".equalsIgnoreCase(storeSearchParams.getRemoteStores()))
			{
				sql = sql.replace("&filter_condition", " AND Upper(SMS.store_type) = 'REMOTE'  ");
			} 
			if(storeSearchParams.getMerchandisedStores() != null && storeSearchParams.getMerchandisedStores().length()>0 && "Yes".equalsIgnoreCase(storeSearchParams.getMerchandisedStores()))
			{
				sql = sql.replace("&filter_condition", " AND Upper(SMS.store_type) = 'MERCHANDISED'  ");
			}
            if(storeSearchParams.getNonMerchandisedStores() != null && storeSearchParams.getNonMerchandisedStores().length()>0 && "Yes".equalsIgnoreCase(storeSearchParams.getNonMerchandisedStores()))
            {
                sql = sql.replace("&filter_condition", " AND Upper(SMS.store_type) = 'NON-MERCH'  ");
            }

			sql = sql.replace("&filter_condition", " ");
			sql = sql.replace(":INSTALLID", ""+tenantId);
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {		
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, projectId);
				pstmt.setString(2, "%"+storeSearchParams.getStoreName()+ "%");
				pstmt.setString(3, "%"+storeSearchParams.getCode()+ "%");
				rs = pstmt.executeQuery();
			
				StoreListDTO storeListDTO = null;
				while (rs.next()) 
				{
					storeListDTO = new StoreListDTO();
					storeListDTO.setAddress(rs.getString("Address"));;
					storeListDTO.setCity(rs.getString("City"));
					storeListDTO.setPhone(rs.getString("Phone"));
					storeListDTO.setRepName(rs.getString("Playstation Rep"));
					storeListDTO.setState(rs.getString("State"));
					storeListDTO.setStoreId(rs.getInt("Store ID"));
					storeListDTO.setStoreName(rs.getString("Store"));
					storeListDTO.setTerritory(rs.getString("Territory"));
					storeListDTO.setZip(rs.getString("Zip"));
					storeListDTO.setIsVisits(rs.getInt("Is Visits"));
					storeListDTOs.add(storeListDTO);
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getAssignedStoreList");
				return storeListDTOs;

			} catch (SQLException e) {
				log.error( " Got Exception while executing query : getAssignedStoreList - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getAssignedStoreList");
		return null;	
	}

	@Override
	public int removeAssignedStores(Integer projectId, List<Integer> storeIds, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> removeAssignedStores ---> projectId ---> "+ projectId + " storeIds ---> " + storeIds);
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;		
		int count = 0;
		
		try {
			con = ConnectionManager.instance().getConnection();
			con.setAutoCommit(false);

			Query query = (Query) getQueries().get("deleteCycleStoreRes");
			String sqlQuery = query.getQuery();
			pstmt = con.prepareStatement(sqlQuery);

			for (Integer storeId: storeIds) 
			{
				pstmt.setInt(1, projectId);
				pstmt.setInt(2, storeId);
				pstmt.setInt(3, tenantId);
				pstmt.addBatch();
			}
			
			int[] inserted = pstmt.executeBatch();
			count =  inserted.length;
			con.commit();
			log.info(tenantId + " Exiting ProjectDAOImpl ---> removeAssignedStores ");
			return count;

		} catch (Exception ex) {
			if(con != null)
			{
				try {
					con.rollback();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					log.error( " Got Exception while executing query : removeAssignedStores - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
				}
			}
			throw new DataAccessException(ex);
		} finally {
			
			try {
				con.setAutoCommit(true);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				log.error(e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
			
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			
		}
	}

	@Override
	public List<SurveyDTO> getAssignedSurveys(Integer projectId, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getAssignedSurveys ---> projectId ---> "+ projectId );
		List<SurveyDTO> surveyDTOs = new ArrayList<SurveyDTO>();

		if (tenantId > 0 ) 
		{	
			Query query = (Query) getQueries().get("getAssignedSurveys");
			String sql = query.getQuery();		
			sql = sql.replace(":INSTALLID", ""+tenantId);
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {		
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, projectId);
				pstmt.setInt(2, projectId);
				pstmt.setInt(3, tenantId);
				rs = pstmt.executeQuery();
			
				SurveyDTO surveyDTO = null;
				while (rs.next()) 
				{
					surveyDTO = new SurveyDTO();
					surveyDTO.setId(rs.getString("Survey ID"));
					surveyDTO.setName(rs.getString("Survey Name"));
					surveyDTO.setActiveUntilDate(rs.getString("Available To"));
					surveyDTO.setCreatedDate(rs.getString("Published On"));
					surveyDTO.setStatus(rs.getString("Visible"));
					surveyDTO.setResponses(rs.getString("Has Responses"));
					surveyDTOs.add(surveyDTO);
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getAssignedSurveys " );
				return surveyDTOs;

			} catch (SQLException e) {
				log.error( " Got Exception while executing query : getAssignedSurveys - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getAssignedSurveys " );
		return null;	
	}
	
	@Override
	public List<StoreListDTO> getStoreListForGivenNames(List<String> storeNames, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getStoreListForGivenNames ---> storeNames ---> "+ storeNames );
		List<StoreListDTO> storeListDTOs = new ArrayList<StoreListDTO>();
		if (tenantId > 0 && storeNames != null && storeNames.size() > 0) 
		{	
			Query query = (Query) getQueries().get("getStoreListForGivenNames");
			String sql = query.getQuery();
			sql = setList(sql, storeNames, 1);
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			
			try {		
				con = ConnectionManager.instance().getConnection();				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
			
				StoreListDTO storeListDTO = null;
				while (rs.next()) 
				{
					storeListDTO = new StoreListDTO();
					storeListDTO.setAddress(rs.getString("Address"));;
					storeListDTO.setCity(rs.getString("City"));
					storeListDTO.setPhone(rs.getString("Phone"));
					storeListDTO.setRepName(rs.getString("Playstation Rep"));
					storeListDTO.setState(rs.getString("State"));
					storeListDTO.setStoreId(rs.getInt("Store ID"));
					storeListDTO.setStoreName(rs.getString("Store"));
					storeListDTO.setTerritory(rs.getString("Territory"));
					storeListDTO.setZip(rs.getString("Zip"));
					
					storeListDTOs.add(storeListDTO);
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getStoreListForGivenNames");
				return storeListDTOs;

			} catch (SQLException e) {
				log.error( " Got Exception while executing query : getStoreListForGivenNames - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getStoreListForGivenNames");
		return null;	
	}

	@Override
	public int removeAssignedSurveys(Integer projectId, List<Integer> surveyId,	int tenantId) throws DataAccessException 
	{	
		log.info(tenantId + " Entering ProjectDAOImpl ---> removeAssignedSurveys ---> projectId ---> "+ projectId + " surveyId ---> " + surveyId);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		int count = 0;
		try {
			con = ConnectionManager.instance().getConnection();
			con.setAutoCommit(false);

			Query query = (Query) getQueries().get("removeAssignedSurveys");
			String sqlQuery = query.getQuery();
			sqlQuery = sqlQuery.replace(":INSTALLID", ""+tenantId);
			pstmt = con.prepareStatement(sqlQuery);

			for(Integer storeId: surveyId) 
			{
				pstmt.setInt(1, projectId);
				pstmt.setInt(2, storeId);
				pstmt.addBatch();
			}
			int[] inserted = pstmt.executeBatch();
			count =  inserted.length;
			con.commit();
			log.info(tenantId + " Exitng ProjectDAOImpl ---> removeAssignedSurveys");
			return count;
		} catch (Exception ex) {
			if(con != null)
			{
				try {
					con.rollback();
				} catch (SQLException e) {
					log.error( " Got Exception while executing query : removeAssignedSurveys - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
				}
			}
			throw new DataAccessException(ex);
		} finally {

			try {
				con.setAutoCommit(true);
			} catch (SQLException e) {
				log.error(e.getMessage() +" " + Calendar.getInstance().getTime());
			}

			ConnectionManager.instance().cleanUp(rs, pstmt, con);

		}
	}

	@Override
	public ProjectDTO getCreatedProjectDetails(Integer projectId, int tenantId)	throws DataAccessException 
	{	
		log.info(tenantId + " Entering ProjectDAOImpl ---> getCreatedProjectDetails ---> projectId ---> "+ projectId );
		if (tenantId > 0 ) 
		{	
			Query query = (Query) getQueries().get("getProjectInfoOnPPublish");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			
			try {				
				con = ConnectionManager.instance().getConnection();
				sql = sql.replace(":INSTALLID", ""+tenantId);
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, projectId);
				rs = pstmt.executeQuery();
				
				ProjectDTO projectDTO = new ProjectDTO();
				while (rs.next()) 
				{	
					projectDTO.setEndDate(rs.getString("Project End Date"));
					projectDTO.setNumberOfStores(rs.getInt("Total Stores"));
					projectDTO.setProjectName(rs.getString("Project Name"));
					projectDTO.setProjectNumber(projectId);
					projectDTO.setStartDate(rs.getString("Project Start Date"));
					projectDTO.setStatus(rs.getString("Status"));
					projectDTO.setInstructions(rs.getString("Instructions"));
					projectDTO.setBoxUrl(rs.getString("boxUrl"));
					projectDTO.setBoxPublicAccess(rs.getString("boxUrlPublicAccess"));
					
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getCreatedProjectDetails ");
				return projectDTO;

			} catch (SQLException e) {
				log.error( " Got Exception while executing query : getCreatedProjectDetails - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getCreatedProjectDetails ");
		return null;	
	}

	@Override
	public int publishProject(Integer projectId, int tenantId) throws DataAccessException 
	{	
		log.info(tenantId + " Entering ProjectDAOImpl ---> publishProject ---> projectId ---> "+ projectId );
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			Query query = (Query) getQueries().get("publishProject");
			String sqlQuery = query.getQuery();
			pstmt = con.prepareStatement(sqlQuery);
			pstmt.setInt(1, projectId);
			pstmt.setInt(2, tenantId);
			log.info(tenantId + " Exiting ProjectDAOImpl ---> publishProject");
			return pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error( " Got Exception while executing query : getCreatedProjectDetails - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		} finally {			
			ConnectionManager.instance().cleanUp(rs, pstmt, con);			
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> publishProject");
		return 0;
	}

	@Override
	public int copyProject(Integer projectId,String loggedInUser, int tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> copyProject ---> projectId ---> "+ projectId + " loggedInUser --->" + loggedInUser);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		int newProjectId = 0;
		try {
			Query query = (Query) getQueries().get("copyProject");
			String sqlQuery = query.getQuery();

			pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, loggedInUser);
			pstmt.setInt(2, projectId);
			pstmt.setInt(3, tenantId);
			int inserted = pstmt.executeUpdate();
			if(inserted > 0)
			{
				rs = pstmt.getGeneratedKeys();
				if(rs.next())
				{
					newProjectId = rs.getInt(1);
					copyAssignedStores(newProjectId,projectId,tenantId,con);
					copyCycleStoreSurveyMapping(newProjectId,projectId,tenantId,con);
				}
			}
			log.info(tenantId + " Exiting ProjectDAOImpl ---> copyProject");
			return newProjectId;

		} catch (Exception ex) {
			log.error( " Got Exception while executing query : copyProject - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
			
		}
	}
	
	private void copyAssignedStores(Integer newProjId,Integer oldProjId,int tenantId,Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> copyAssignedStores ---> newProjId ---> "+ newProjId + " oldProjId --->" + oldProjId);
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Query query = (Query) getQueries().get("copyCycleStoreMapping");
			String sqlQuery = query.getQuery();
			
			pstmt = con.prepareStatement(sqlQuery);
			pstmt.setInt(1, newProjId);
			pstmt.setInt(2, oldProjId);
			pstmt.setInt(3, tenantId);
			pstmt.executeUpdate();
		} catch (Exception ex) {
			log.error( " Got Exception while executing query : copyAssignedStores - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> copyAssignedStores");
	}
	
	private void copyCycleStoreSurveyMapping(Integer newProjId,Integer oldProjId,int tenantId,Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> copyCycleStoreSurveyMapping ---> newProjId ---> "+ newProjId + " oldProjId --->" + oldProjId);
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Query query = (Query) getQueries().get("copyCycleStoreSurveyMapping");
			String sqlQuery = query.getQuery();
			sqlQuery = sqlQuery.replace(":INSTALLID", ""+tenantId);
			pstmt = con.prepareStatement(sqlQuery);
			pstmt.setInt(1, newProjId);
			pstmt.setInt(2, oldProjId);
			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error( " Got Exception while executing query : copyCycleStoreSurveyMapping - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);

		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> copyCycleStoreSurveyMapping");
	}

	@Override
	public void updateVisibility(Integer projectId, Integer surveyId, Integer value, int tenantId, Connection con) throws DataAccessException 
	{	
		log.info(tenantId + " Entering ProjectDAOImpl ---> updateVisibility ---> projectId ---> "+ projectId + " surveyId --->" + surveyId + " value ---> " + value);
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Query query = (Query) getQueries().get("updateVisibility");
			String sqlQuery = query.getQuery();
			sqlQuery = sqlQuery.replace(":INSTALLID", ""+tenantId);
			pstmt = con.prepareStatement(sqlQuery);
			pstmt.setInt(1, value);
			pstmt.setInt(2, projectId);
			pstmt.setInt(3, surveyId);
			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error( " Got Exception while executing query : updateVisibility - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);

		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> updateVisibility");
	}

	@Override
	public int deleteProject(Integer projectId, int tenantId, String loggedInUser) throws DataAccessException 
	{	
		log.info(tenantId + " Entering ProjectDAOImpl ---> deleteProject ---> projectId ---> "+ projectId );
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			Query query = (Query) getQueries().get("deleteProject");
			String sqlQuery = query.getQuery();
			sqlQuery = sqlQuery.replaceAll(":LOGGEDINUSER","'"+ loggedInUser + "'");
			pstmt = con.prepareStatement(sqlQuery);
			pstmt.setInt(1, projectId);
			pstmt.setInt(2, tenantId);
			log.info(tenantId + " Exiting ProjectDAOImpl ---> deleteProject");
			return pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error( " Got Exception while executing query : deleteProject - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> deleteProject");
		return 0;
	}

	@Override
	public List<Integer> getSurveyIds(Integer projectId, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProjectDAOImpl ---> getSurveyIds ---> projectId ---> "+ projectId );
		List<Integer> cycleStoreResId = new ArrayList<Integer>();
		if (tenantId > 0 ) 
		{	
			Query query = (Query) getQueries().get("getSurevyIds");
			String sql = query.getQuery();
			sql = sql.replace(":INSTALLID", ""+tenantId);
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {		
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, projectId);
				
				rs = pstmt.executeQuery();			
				while (rs.next()) 
				{
					cycleStoreResId.add(rs.getInt(1));
				}
				log.info(tenantId + " Exiting ProjectDAOImpl ---> getSurveyIds ");
				return cycleStoreResId;

			} catch (SQLException e) {
				log.error( " Got Exception while executing query : getSurevyIds - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProjectDAOImpl ---> getSurveyIds "); 
		return null;	
	}

}
