package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.commons.collections.map.LinkedMap;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.ISurveyDAO;
import com.es.surfbi.dto.ContentDTO;
import com.es.surfbi.dto.QuestionDTO;
import com.es.surfbi.dto.SurveyDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;




public class SurveyDAO extends ABaseDAO implements ISurveyDAO{
	
	private static final Logger log = LoggerFactory.getLogger(SurveyDAO.class.getName());

	public static final String DELIMITER = ":`:";
	@Override
	public List<SurveyDTO> getSurveyList(int installId, String surveyName,String activeStartDate, String activeEndDate, String status,
			String currentlyUsed, String questionLike, String createdStartDate,String createdEndDate,Integer projectId, String flag) 
					throws DataAccessException
					{
		log.info("Entering SurveyDAO ---> getSurveyList");
		Query query = (Query) getQueries().get("getPublishedCount");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		String createedCount = "0";
		String publishedCount = "0";

		boolean apply90DaysLimit = false;
		boolean apply120DaysLimit = false;
		if(projectId == 0)
		{
			//apply90DaysLimit = true;
			apply120DaysLimit = true;
		}else if(surveyName == null && activeStartDate == null && activeEndDate == null && questionLike == null && createdStartDate == null && createdEndDate == null)
		{
			//apply90DaysLimit = true;
			apply120DaysLimit = true;
		}else if("".equals(surveyName) && "".equals(activeStartDate) && "".equals(activeEndDate) && "".equals(questionLike) && "".equals(createdStartDate) && "".equals(createdEndDate))
		{
			//apply90DaysLimit = true;
			apply120DaysLimit = true;
		}

		List<SurveyDTO> surveyDTOs = new ArrayList<SurveyDTO>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				createedCount = rs.getString("DRAFT");
				publishedCount = rs.getString("PUBLISHED");
			}
			query = (Query) getQueries().get("getSurveyList");
			sql = query.getQuery();		
			sql = sql.replace(":status", status);
			sql = sql.replace(":install_id", installId+"");
			if(projectId > 0)
			{
				sql = sql.replace("&filter_condition", "               AND FS.ID NOT IN (SELECT DISTINCT SURVEY_ID from scea_mats_cycle_str_res_survey where cycle_store_res_id in (select id from scea_mats_cycle_store_res where cycle_id = ? )) &filter_condition ");
			}else
			{
				sql = sql.replace("&filter_condition", " ");
			}

			/*if(apply90DaysLimit)*/if(apply120DaysLimit)
			{
				//	sql = sql.replace(":APPLY_LIMIT", " AND DATE(FS.CREATED_ON) BETWEEN DATE_SUB(NOW(),INTERVAL 90 DAY) AND NOW() ");
                sql = sql.replace(":APPLY_LIMIT", " AND DATE(FS.CREATED_ON) BETWEEN DATE_SUB(NOW(),INTERVAL 365 DAY) AND NOW() ");
			}else {
				sql = sql.replace(":APPLY_LIMIT", " ");
			}

			if("assignSurvey2".equalsIgnoreCase(flag) && apply90DaysLimit)
			{
				sql = sql.replace("&filter_condition", " AND DATE(FS.CREATED_ON) BETWEEN DATE_SUB(NOW(),INTERVAL 15 DAY) AND NOW()");
			}else if("assignSurvey".equalsIgnoreCase(flag))
			{
				sql = sql.replace("&filter_condition", " AND DATE(FS.CREATED_ON) BETWEEN DATE_SUB(NOW(),INTERVAL 15 DAY) AND NOW()");
				sql = sql.replace("&dm_condition", " AND FS.DM_ENABLED = 'N' ");
			}else {
				sql = sql.replace("&filter_condition", " ");
				sql = sql.replace("&dm_condition", " ");
			}

			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, "%"+questionLike+"%");
			pstmt.setString(2, currentlyUsed);
			String question = "N";
			if(questionLike!=null && !questionLike.equalsIgnoreCase(""))
				question = "Y";
			pstmt.setString(3, question);
			pstmt.setString(4, "%"+surveyName+"%");

			if(createdStartDate==null || createdStartDate.equalsIgnoreCase(""))
				pstmt.setNull(5, java.sql.Types.VARCHAR);
			else
				pstmt.setString(5, createdStartDate);

			if(createdEndDate==null || createdEndDate.equalsIgnoreCase(""))
				pstmt.setNull(6, java.sql.Types.VARCHAR);
			else
				pstmt.setString(6, createdEndDate);

			if(activeStartDate==null || activeStartDate.equalsIgnoreCase(""))
				pstmt.setNull(7, java.sql.Types.VARCHAR);
			else
				pstmt.setString(7, activeStartDate);

			if(activeEndDate==null || activeEndDate.equalsIgnoreCase(""))
				pstmt.setNull(8, java.sql.Types.VARCHAR);
			else
				pstmt.setString(8, activeEndDate);

			if(activeStartDate==null || activeStartDate.equalsIgnoreCase(""))
				pstmt.setNull(9, java.sql.Types.VARCHAR);
			else
				pstmt.setString(9, activeStartDate);

			if(activeEndDate==null || activeEndDate.equalsIgnoreCase(""))
				pstmt.setNull(10, java.sql.Types.VARCHAR);
			else
				pstmt.setString(10, activeEndDate);

			if(projectId > 0)
			{
				pstmt.setInt(11, projectId);
			}

			rs = pstmt.executeQuery();
			SurveyDTO surveyDTO = null;
			while(rs.next())
			{
				surveyDTO = new SurveyDTO();
				surveyDTO.setName(rs.getString("NAME"));
				surveyDTO.setActiveUntilDate(rs.getString("AVAILABLE_TO"));
				surveyDTO.setCreatedDate(rs.getString("CREATED_ON"));
				surveyDTO.setStartDate(rs.getString("PUBLISHED_ON"));
				if(surveyDTO.getActiveUntilDate()!=null)
				{
					String[] s = surveyDTO.getActiveUntilDate().split(" ");
					surveyDTO.setActiveUntilDate(s[0]);
				}
				if(surveyDTO.getCreatedDate()!=null)
				{
					String[] s = surveyDTO.getCreatedDate().split(" ");
					surveyDTO.setCreatedDate(s[0]);
				}
				//	surveyDTO.setResponses(rs.getString("responses"));
				surveyDTO.setStatus(rs.getString("STATUS_ID"));
				if(surveyDTO.getStatus().equals("1"))
					surveyDTO.setStatus("Draft");
				else if(surveyDTO.getStatus().equals("2"))
					surveyDTO.setStatus("Published");
				else
					surveyDTO.setStatus("closed");
				surveyDTO.setId(rs.getString("ID"));
				surveyDTO.setSurveyPublishCount(createedCount);
				surveyDTO.setSurvyeActiveCount(publishedCount);
				surveyDTO.setUsedInProjectCount(rs.getString("project_used_count"));
				surveyDTO.setModifiedBy(rs.getString("modified_by"));
				surveyDTOs.add(surveyDTO);
			}
		} catch (Exception e) {
			log.debug(installId+"Got Exception while executing query : getSurveyList "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug(installId+"Got Exception while closing the connection in : getSurveyList "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> getSurveyList");
		return surveyDTOs;
					}

	@Override
	public List<String> getPlatforms(int installId) throws DataAccessException 
	{
		log.info("Entering SurveyDAO ---> getPlatforms");
		Query query = (Query) getQueries().get("getPlatforms");
//		Query query = new Query();
		String sql = query.getQuery();
		sql = sql.replace(":INSTALLID", ""+installId);
		System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		ArrayList<String> platforms = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				platforms.add(rs.getString(1));
			}
		} catch (Exception e) {
			log.debug(installId+"Got Exception while executing query : getPlatforms "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug(installId+"Got Exception while closing the connection in : getPlatforms "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> getSurveyList");
		return platforms;
	}

	//@Override
	public Map<String, ContentDTO> getSurveyContent1(int installId) throws DataAccessException {
		log.info("Entering SurveyDAO ---> getSurveyContent1");
		Query query = (Query) getQueries().get("getPlatforms");
//		Query query = new Query();
		String sql = query.getQuery();
		sql = sql.replace(":INSTALLID", ""+installId);
		System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		ArrayList<String> platforms = new ArrayList<String>();
		Map<String, ContentDTO> contentMaps = new LinkedHashMap<String, ContentDTO>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			
			ArrayList<String> typeList = new ArrayList<String>();
			typeList.add("Destiny Game");
			ContentDTO contentDTO = new ContentDTO();
			contentDTO.addType("Software", typeList);
			contentDTO.addType("Hardware", new ArrayList<String>());
			contentDTO.addType("Peripherals", new ArrayList<String>());
			ArrayList<String> typeList1 = new ArrayList<String>();
			typeList1.add("Destiny Poster 30X40");
			typeList1.add("Destiny Poster 15X40");
			typeList1.add("NBA 2K 15 Focal Sign");
			contentDTO.addType("POP", typeList1);
			
			
			ArrayList<String> list30 = new ArrayList<String>();
			list30.add("Headset Graphics");
			list30.add("4.11 CD");
			list30.add("Vita IDU");
			
			ArrayList<String> list39 = new ArrayList<String>();
			list39.add("DS4 Controller");
			
			ArrayList<String> list40 = new ArrayList<String>();
			list40.add("PS4 IDU");
			
			ArrayList<String> list41 = new ArrayList<String>();
			list41.add("PSRN Content");
			
			ArrayList<String> list42 = new ArrayList<String>();
			list42.add("PS4 IDU");
			list42.add("Front Bumper");
			
			
			Map<String, List<String>> displayFea1 = new LinkedHashMap<String, List<String>>();
			displayFea1.put("Graphics", list30);
			displayFea1.put("Content", list39);
			Map<String, List<String>> displayFea2 = new LinkedHashMap<String, List<String>>();
			displayFea2.put("Parts", list42);
			displayFea2.put("Content", list41);
			contentDTO.addInterActive("PS4 72T", displayFea1);
			contentDTO.addInterActive("PS4 73T", displayFea2);
			
			
			
			ArrayList<String> list4 = new ArrayList<String>();
			list4.add("Destiny wave 1");
			list4.add("Destiny wave 2");
			contentDTO.addDisplay("Endcap",list4);
			
			ArrayList<String> list5 = new ArrayList<String>();
			list5.add("Destiny");
			contentDTO.addDisplay("Gondola",list5);
			contentMaps.put("PS4", contentDTO);
			
			/**************************************************************************************/
			ArrayList<String> typeList111 = new ArrayList<String>();
			typeList111.add("Destiny Game1");
			ContentDTO contentDTO1 = new ContentDTO();
			contentDTO1.addType("Software1", typeList111);
			contentDTO1.addType("Hardware1", new ArrayList<String>());
			contentDTO1.addType("Peripherals1", new ArrayList<String>());
			ArrayList<String> typeList11 = new ArrayList<String>();
			typeList11.add("Destiny Poster 30X401");
			typeList11.add("Destiny Poster 15X401");
			typeList11.add("NBA 2K 15 Focal Sign1");
			contentDTO1.addType("POP1", typeList11);
			
			
			ArrayList<String> list301 = new ArrayList<String>();
			list301.add("Headset Graphics1");
			list301.add("4.11 CD1");
			list301.add("Vita IDU1");
			
			ArrayList<String> list391 = new ArrayList<String>();
			list391.add("DS4 Controller1");
			
			ArrayList<String> list401 = new ArrayList<String>();
			list401.add("PS4 IDU1");
			
			ArrayList<String> list411 = new ArrayList<String>();
			list411.add("PSRN Content1");
			
			ArrayList<String> list421 = new ArrayList<String>();
			list421.add("PS4 IDU1");
			list421.add("Front Bumper1");
			
			
			Map<String, List<String>> displayFea11 = new LinkedHashMap<String, List<String>>();
			displayFea11.put("Graphics1", list301);
			displayFea11.put("Content1", list391);
			Map<String, List<String>> displayFea21 = new LinkedHashMap<String, List<String>>();
			displayFea21.put("Parts1", list421);
			displayFea21.put("Content1", list411);
			contentDTO1.addInterActive("PS4 72T1", displayFea11);
			contentDTO1.addInterActive("PS4 73T1", displayFea21);
			
			
			
			ArrayList<String> list413 = new ArrayList<String>();
			list413.add("Destiny wave 11");
			list413.add("Destiny wave 21");
			contentDTO1.addDisplay("Endcap1",list413);
			
			ArrayList<String> list51 = new ArrayList<String>();
			list51.add("Destiny1");
			contentDTO1.addDisplay("Gondola1",list51);
			contentMaps.put("PS3", contentDTO1);
			return contentMaps;
		} catch (Exception e) {
			log.debug(installId+"Got Exception while executing query :getSurveyContent1 "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug(installId+"Got Exception while closing the connection in : getSurveyContent1 "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> getSurveyContent1");
		return null;
	}

	
	@Override
	public Map<String, ContentDTO> getSurveyContent(int installId) throws DataAccessException {
		log.info("Entering SurveyDAO ---> getSurveyContent");
		Query query = (Query) getQueries().get("getPlatforms");
//		Query query = new Query();
		String sql = query.getQuery();
		sql = sql.replace(":INSTALLID", ""+installId);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		Map<String, ContentDTO> contentMaps = new LinkedHashMap<String, ContentDTO>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				ContentDTO contentDTO = null;
				if(contentMaps.containsKey(rs.getString("PLATFORM")))
				{
					contentDTO = contentMaps.get(rs.getString("PLATFORM"));
					Map<String, List<String>> typeMap = null;
					List<String> itemList = null;
					if(contentDTO.getTypeMap()!=null)
					{
						typeMap = contentDTO.getTypeMap();
						
						if(typeMap.containsKey(rs.getString("PRODUCT TYPE")))
						{
							itemList = typeMap.get(rs.getString("PRODUCT TYPE"));
							if(itemList != null && rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
								itemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
							else
							{
								if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
								{
									itemList = new ArrayList<String>();
									itemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
									typeMap.put(rs.getString("PRODUCT TYPE"), itemList);
								}
							}
						}
						else
						{
							if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
							{
								itemList = new ArrayList<String>();
								itemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
								if(rs.getString("PRODUCT TYPE")!= null && !rs.getString("PRODUCT TYPE").equals(""))
									typeMap.put(rs.getString("PRODUCT TYPE"), itemList);
							}
						}
					}
					else
					{
						if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
						{
							typeMap = new HashMap<String, List<String>>();
							itemList = new ArrayList<String>();
							itemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
							if(rs.getString("PRODUCT TYPE")!= null && !rs.getString("PRODUCT TYPE").equals(""))
							{
								typeMap.put(rs.getString("PRODUCT TYPE"), itemList);
								contentDTO.setTypeMap(typeMap);
							}
						}
					}
					
					/******/
					Map<String, List<String>> displayMap = null;
					List<String> displayItemList = null;
					if(contentDTO.getInterDisplayMap()!=null)
					{
						displayMap = contentDTO.getInterDisplayMap();
						
						if(displayMap.containsKey(rs.getString("DISPLAY AREA")))
						{
							displayItemList = displayMap.get(rs.getString("DISPLAY AREA"));
							if(displayItemList != null && rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
								displayItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
							else
							{
								if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
								{
									displayItemList = new ArrayList<String>();
									displayItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
									if(rs.getString("DISPLAY AREA") !=null && !rs.getString("DISPLAY AREA").equals(""))
										displayMap.put(rs.getString("DISPLAY AREA"), displayItemList);
								}
							}
						}
						else
						{
							if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
							{
								displayItemList = new ArrayList<String>();
								displayItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
								if(rs.getString("DISPLAY AREA") !=null && !rs.getString("DISPLAY AREA").equals(""))
									displayMap.put(rs.getString("DISPLAY AREA"), displayItemList);
							}
						}
					}
					else
					{
						if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
						{
							displayMap = new HashMap<String, List<String>>();
							displayItemList = new ArrayList<String>();
							displayItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
							if(rs.getString("DISPLAY AREA") !=null && !rs.getString("DISPLAY AREA").equals(""))
							{
								displayMap.put(rs.getString("DISPLAY AREA"), displayItemList);
								contentDTO.setInterDisplayMap(displayMap);
							}
						}
					}
					/************/
					
					Map<String,Map<String, List<String>>> modelMap = null;
					Map<String, List<String>> displayFeatureMap = null;
					List<String> modelItemList = null;
					if(contentDTO.getInterActiveMap()!=null)
					{
						modelMap = contentDTO.getInterActiveMap();
						
						if(modelMap.containsKey(rs.getString("MODEL")))
						{
							displayFeatureMap = modelMap.get(rs.getString("MODEL"));
							if(displayFeatureMap.containsKey(rs.getString("DISPLAY FEATURE")))
							{
								modelItemList = displayFeatureMap.get(rs.getString("DISPLAY FEATURE"));
								if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
									modelItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
							}
							else
							{
								if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
								{
									modelItemList = new ArrayList<String>();
									modelItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
									if(rs.getString("DISPLAY FEATURE")!=null && !rs.getString("DISPLAY FEATURE").equals(""))
										displayFeatureMap.put(rs.getString("DISPLAY FEATURE"), modelItemList);
								}
							}
						}
						else
						{
							if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
							{
								displayFeatureMap = new HashMap<String, List<String>>();
								modelItemList = new ArrayList<String>();
								modelItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
								if(rs.getString("DISPLAY FEATURE")!=null && !rs.getString("DISPLAY FEATURE").equals(""))
								{
									displayFeatureMap.put(rs.getString("DISPLAY FEATURE"), modelItemList);
									modelMap.put(rs.getString("MODEL"), displayFeatureMap);
								}
							}
						}
					}
					else
					{
						if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
						{
							modelMap = new HashMap<String, Map<String,List<String>>>();
							displayFeatureMap = new HashMap<String, List<String>>();
							modelItemList = new ArrayList<String>();
							modelItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
							if(rs.getString("DISPLAY FEATURE")!=null && !rs.getString("DISPLAY FEATURE").equals(""))
							{
								displayFeatureMap.put(rs.getString("DISPLAY FEATURE"), modelItemList);
								modelMap.put(rs.getString("MODEL"), displayFeatureMap);
							}
						}
					}
					
					/*************************/
					
					
				}
				else
				{
					contentDTO = new ContentDTO();
					Map<String, List<String>> typeMap = new HashMap<String, List<String>>();
					if(rs.getString("ITEM")!=null &&  !rs.getString("ITEM").equals(""))
					{
						List<String> itemList = new ArrayList<String>();
						itemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
						if(rs.getString("PRODUCT TYPE") !=null && !rs.getString("PRODUCT TYPE").equals(""))
						{
							typeMap.put(rs.getString("PRODUCT TYPE"), itemList);
							contentDTO.setTypeMap(typeMap);
						}
						Map<String, List<String>> displayMap = new HashMap<String, List<String>>();
						List<String> displayItemList = new ArrayList<String>();
						displayItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
						if(rs.getString("DISPLAY AREA")!=null && !rs.getString("DISPLAY AREA").equals(""))
						{
							displayMap.put(rs.getString("DISPLAY AREA"), displayItemList);
							contentDTO.setInterDisplayMap(displayMap);
						}
						HashMap<String, Map<String,List<String>>> modelMap = new HashMap<String, Map<String,List<String>>>();
						HashMap<String, List<String>> displayFeatureMap = new HashMap<String, List<String>>();
						List<String>modelItemList = new ArrayList<String>();
						modelItemList.add(rs.getString("ITEM")+DELIMITER+rs.getString("TITLE"));
						if(rs.getString("DISPLAY FEATURE")!=null && !rs.getString("DISPLAY FEATURE").equals(""))
						{
							displayFeatureMap.put(rs.getString("DISPLAY FEATURE"), modelItemList);
							if(rs.getString("MODEL")!=null && !rs.getString("MODEL").equals(""))
							{
								modelMap.put(rs.getString("MODEL"), displayFeatureMap);
								contentDTO.setInterActiveMap(modelMap);
							}
						}
						
						
						
						contentMaps.put(rs.getString("PLATFORM"), contentDTO);
					}
					
				}
			}
			return contentMaps;
		} catch (Exception e) {
			log.debug(installId+"Got Exception while executing query in : getSurveyContent "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug(installId+"Got Exception while closing the connection in : getSurveyContent "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> getSurveyContent");
		return null;
	}
	
	@Override
	public void deleteQuestion(int questionId) throws DataAccessException {
		log.info("Entering SurveyDAO ---> deleteQuestion");
		Query query = (Query) getQueries().get("deleteQuestion1");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, questionId);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				int result = 0;
				
				 sql = "SET FOREIGN_KEY_CHECKS=0";
				 System.out.println("SQL Query: "+sql);
				 pstmt = con.prepareStatement(sql);
				 result = pstmt.executeUpdate();
				 query = (Query) getQueries().get("deleteQuestion4");
				 sql = query.getQuery();
				 pstmt = con.prepareStatement(sql);
				 pstmt.setInt(1, questionId);
				 result = pstmt.executeUpdate();
				 query = (Query) getQueries().get("deleteQuestion5");
				 sql = query.getQuery();
				 pstmt = con.prepareStatement(sql);
				 pstmt.setInt(1, questionId);
				 result = pstmt.executeUpdate();
				 
				 sql = "SET FOREIGN_KEY_CHECKS=1";
				 pstmt = con.prepareStatement(sql);
				 result =  pstmt.executeUpdate();
			}
			
			
		} catch (SQLException e) {
			log.debug("Got Exception while while executing query in : deleteQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : deleteQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> deleteQuestion");
	}

	
	@Override
	public void deleteAllQuestion(String questionIds) throws DataAccessException {
		log.info("Entering SurveyDAO ---> deleteAllQuestion");
		Query query = null;
		String sql = "";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();

			int result = 0;
			
			 sql = "SET FOREIGN_KEY_CHECKS=0";
			 pstmt = con.prepareStatement(sql);
			 result = pstmt.executeUpdate();
			 query = (Query) getQueries().get("deleteAllQuestion4");
			 sql = query.getQuery();
			 sql = sql.replace(":ids", questionIds);
			 pstmt = con.prepareStatement(sql);
			 result = pstmt.executeUpdate();
			 query = (Query) getQueries().get("deleteAllQuestion5");
			 sql = query.getQuery();
			 sql = sql.replace(":ids", questionIds);
			 pstmt = con.prepareStatement(sql);
			 result = pstmt.executeUpdate();
			 sql = "SET FOREIGN_KEY_CHECKS=1";
			 pstmt = con.prepareStatement(sql);
			 result =  pstmt.executeUpdate();
		} catch (SQLException e) {
			log.debug("Got Exception while executing query in : deleteAllQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : deleteAllQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> deleteAllQuestion");
	}

	@Override
	public void updateQuestion(QuestionDTO questionDTO, String type , String surveyId, String templateId, int installId)
			throws DataAccessException {
		log.info("Entering SurveyDAO ---> updateQuestion");
		Query query = null;
		if(type.equalsIgnoreCase("update"))
			query = (Query) getQueries().get("updateQuestionUpdate");
		else
			query = (Query) getQueries().get("updateQuestionInsert");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, questionDTO.getQuestion());
			if(questionDTO.getIsMandatory()!= null && (questionDTO.getIsMandatory().equalsIgnoreCase("Y") || questionDTO.getIsMandatory().equalsIgnoreCase("0")))
				pstmt.setInt(2,0);
			else
				pstmt.setInt(2,1);
			if(questionDTO.getVisiblity()!= null && (questionDTO.getVisiblity().equalsIgnoreCase("Show Always") || questionDTO.getVisiblity().equalsIgnoreCase("0")))
			{
				pstmt.setInt(3,0);
			}
			else if(questionDTO.getVisiblity()!= null && (questionDTO.getVisiblity().equalsIgnoreCase("Hidden") || questionDTO.getVisiblity().equalsIgnoreCase("1")))
			{
				pstmt.setInt(3,1);
			}
			else 
			{
				pstmt.setInt(3,2);
			}
			
			if(questionDTO.getParentQuestion()!=null && !questionDTO.getParentQuestion().equals(""))
				pstmt.setString(4, questionDTO.getParentQuestion());
			else
				pstmt.setNull(4, java.sql.Types.INTEGER);
			if(questionDTO.getParentQuestionValue()!=null && !questionDTO.getParentQuestionValue().equals(""))
				
				pstmt.setString(5, questionDTO.getParentQuestionValue().replace(",", ";"));
			else
			{
				pstmt.setNull(5, java.sql.Types.VARCHAR);
				pstmt.setNull(4, java.sql.Types.INTEGER);
			}
			
		
			if(questionDTO.getAllowedImages()!=null && !questionDTO.getAllowedImages().equals(""))
				pstmt.setString(6, questionDTO.getAllowedImages());
			else
				pstmt.setNull(6, java.sql.Types.INTEGER);
			
			if(questionDTO.getResolutionType()!= null && !questionDTO.getResolutionType().equals(""))
				pstmt.setString(7,questionDTO.getResolutionType());
			else
				pstmt.setNull(7, java.sql.Types.INTEGER);
			
			if(questionDTO.getOperationName()!= null && !questionDTO.getOperationName().equals(""))
				pstmt.setString(8,questionDTO.getOperationName());
			else
				pstmt.setString(8, "in");
			

			pstmt.setInt(9,installId);
			if(type.equalsIgnoreCase("update"))
				pstmt.setInt(10, questionDTO.getQuestionId());
				
			if(pstmt.executeUpdate() > 0)
			{
				if(type.equalsIgnoreCase("insert"))
				{
					rs = pstmt.getGeneratedKeys();
					if(rs.next())
					{
						questionDTO.setQuestionId(rs.getInt(1));
					}
					insertQuestionTags(questionDTO,con,installId);
				}
				else if("update".equalsIgnoreCase(type)){
					query = (Query) getQueries().get("deleteQuestionTags");
					sql = query.getQuery();
					pstmt = con.prepareStatement(sql);
					pstmt.setInt(1, questionDTO.getQuestionId());
					pstmt.setInt(2, installId);
					pstmt.executeUpdate();
					insertQuestionTags(questionDTO, con, installId);
				}
				if(questionDTO.getLov()!=null && !questionDTO.getLov().equals("") && questionDTO.getResponseType()!=null && (questionDTO.getResponseType().equalsIgnoreCase("SINGLE") || questionDTO.getResponseType().equalsIgnoreCase("MULTIPLE")))
				{
					//query = (Query) getQueries().get("updateQuestion");
					String[] lovArray = questionDTO.getLov().split(";");
					String lovs = "";
					Map<String, Integer> lovOptionMap = new LinkedHashMap<String, Integer>();
					for(int i =0; i< lovArray.length; i++)
					{	
						if(lovs.equals(""))
						{	
							lovs = "description like binary "+"'"+lovArray[i].replace("'", "''")+"'";
						}else {
							lovs += " or description like binary "+"'"+lovArray[i].replace("'", "''")+"'";
						}
						
						lovOptionMap.put(lovArray[i], null);
					}
					
					query = (Query) getQueries().get("updateQuestionselect");
					sql = query.getQuery();
					sql = sql.replace(":lovs", lovs);
					pstmt = con.prepareStatement(sql);
					pstmt.setInt(1, installId);
					rs = pstmt.executeQuery();
					boolean hasOptions = false;
					while(rs.next())
					{	
						hasOptions = true;
						lovOptionMap.put(rs.getString("description"), rs.getInt("id"));
					}
					
					Map<String, Integer> optionValueIdMap = null;
					if(hasOptions)
					{
						optionValueIdMap = lovOptionMap;
					}else {
						optionValueIdMap = new LinkedHashMap<String, Integer>();
					}
					
					for(int i =0; i< lovArray.length; i++)
					{
						boolean optionExist = false;
						if(optionValueIdMap.containsKey(lovArray[i]) && optionValueIdMap.get(lovArray[i]) != null)
						{
							optionExist = true;
						}
						
						if(!optionExist)
						{
							int newOptionId = insertNewOption(lovArray[i],con,installId);
							if(newOptionId!=0)
								optionValueIdMap.put(lovArray[i], newOptionId);
						}
					}
					updateQuestionOptions(optionValueIdMap, questionDTO, con,installId);
				}
				else
				{
					updateQuestionOptions(null, questionDTO, con, installId);
				}
				
				//if(type.equalsIgnoreCase("update"))
				{
					updateSurveyOptionEntry(questionDTO.getQuestionId(),con, surveyId,installId);
					updateTemplateOptionEntry(questionDTO.getQuestionId(),con, templateId, installId);
				}
				//update options
			}
		} catch (Exception e) {
			log.debug("Got Exception while executing query in : updateQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : updateQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> updateQuestion");
	}
	
	
	private void insertQuestionTags(QuestionDTO questionDTO, Connection con, int installId) {
		PreparedStatement pstmt = null;
		System.out.println((Query) getQueries().get("insertQuestionTags"));
		Query query = (Query) getQueries().get("insertQuestionTags");
		String 	sql = query.getQuery();
		try {
			pstmt = con.prepareStatement(sql);
			
			if(questionDTO.getReportingTag() != null && questionDTO.getReportingTag().trim().length() > 0 ){
				pstmt.setInt(1, questionDTO.getQuestionId());
				pstmt.setString(2, questionDTO.getReportingTag());
				pstmt.setString(3, "Reporting_Tag");
				pstmt.setInt(4, installId);
				pstmt.addBatch();
			}
			if(questionDTO.getProductTag() != null && questionDTO.getProductTag().trim().length() > 0){
				pstmt.setInt(1, questionDTO.getQuestionId());
				pstmt.setString(2, questionDTO.getProductTag());
				pstmt.setString(3, "Product_Tag");
				pstmt.setInt(4, installId);
				pstmt.addBatch();
			}
			
			pstmt.executeBatch();
		} catch (SQLException e) {
			log.debug("Got Exception while executing query in : insertQuestionTags "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(null,pstmt,null);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : insertQuestionTags "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
	}

	private void updateQuestionTags(QuestionDTO questionDTO, Connection con, int installId) {
		Query query = (Query) getQueries().get("updateQuestionTags");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = con.prepareStatement(sql);
			if(!StringUtils.isEmpty(questionDTO.getReportingTag())){
				pstmt.setString(1, questionDTO.getReportingTag());
				pstmt.setString(2, "Reporting_Tag");
				pstmt.setInt(3, questionDTO.getQuestionId());
				pstmt.setInt(4, installId);
				pstmt.addBatch();
			}
			if(!StringUtils.isEmpty(questionDTO.getProductTag())){
				pstmt.setString(1, questionDTO.getProductTag());
				pstmt.setString(2, "Product_Tag");
				pstmt.setInt(3, questionDTO.getQuestionId());
				pstmt.setInt(4, installId);
				pstmt.addBatch();
			}
			pstmt.executeBatch();
		} catch (SQLException e) {
			log.debug("Got Exception while executing query in : updateQuestionTags "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : updateQuestionTags "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
	}

	@Override
	public void updateSurveyOptionEntry(int questionId, Connection con, String surveyId, int installId) {
		log.info("Entering SurveyDAO ---> updateSurveyOptionEntry");
		Query query = (Query) getQueries().get("updateSurvey");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			if(surveyId!=null && !surveyId.equals("") && !surveyId.equals("0"))
			{

				query = (Query) getQueries().get("updateSurvey1");
				sql = query.getQuery();
				sql = sql.replace(":ids", questionId+"");
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, installId);
				rs = pstmt.executeQuery();
				query = (Query) getQueries().get("updateSurvey2");
				sql = query.getQuery();
				String deleteIds = "";
				Map<Integer, Integer> orderMap = new HashMap<Integer, Integer>();
				while(rs.next())
				{
					if(deleteIds.equals(""))
						deleteIds = rs.getString(1);
					else
						deleteIds = deleteIds+","+rs.getString(1);
					orderMap.put(rs.getInt(1), rs.getInt(2));
				}
				if(!deleteIds.equals(""))
				{
					pstmt = con.prepareStatement(sql);
					pstmt.setInt(1, Integer.parseInt(surveyId));
					pstmt.setInt(2, installId);
					query = (Query) getQueries().get("updateSurvey3");
					sql = query.getQuery();
					pstmt = con.prepareStatement(sql);
					for(String s : deleteIds.split(","))
					{
						pstmt.setInt(1, Integer.parseInt(surveyId));
						pstmt.setInt(2, Integer.parseInt(s));
						pstmt.setInt(3, orderMap.get(Integer.parseInt(s)));
						pstmt.setInt(4, installId);
						pstmt.addBatch();
					}
					pstmt.executeBatch();
				}
			}
		
		} catch (Exception e) {
				log.debug("Got Exception while executing query : updateSurveyOptionEntry "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : updateSurveyOptionEntry "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> updateSurveyOptionEntry");
		
	}
	
	private void updateTemplateOptionEntry(int questionId, Connection con, String templateId, int installId) {
		log.info("Entering SurveyDAO ---> updateTemplateOptionEntry");
		Query query = null;
		String sql = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			if(templateId!=null && !templateId.equals("") && !templateId.equals("0"))
			{
				query = (Query) getQueries().get("updateTemplate1");
				sql = query.getQuery();
				sql = sql.replace(":ids", questionId+"");
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, installId);
				rs = pstmt.executeQuery();
				String deleteIds = "";
				Map<Integer, Integer> orderMap = new HashMap<Integer, Integer>();
				while(rs.next())
				{
					if(deleteIds.equals(""))
						deleteIds = rs.getString(1);
					else
						deleteIds = deleteIds+","+rs.getString(1);
					orderMap.put(rs.getInt(1), rs.getInt(2));
				}
				if(!deleteIds.equals(""))
				{
					query = (Query) getQueries().get("updateTemplate3");
					sql = query.getQuery();
					pstmt = con.prepareStatement(sql);
					for(String s : deleteIds.split(","))
					{
						pstmt.setInt(1, Integer.parseInt(templateId));
						pstmt.setInt(2, Integer.parseInt(s));
						pstmt.setInt(3, orderMap.get(Integer.parseInt(s)));
						pstmt.setInt(4,installId);
						pstmt.addBatch();
					}
					pstmt.executeBatch();
				}
				
					
			}
			
			
		} catch (Exception e) {
				log.debug("Got Exception while executing query in : updateTemplateOptionEntry "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : updateTemplateOptionEntry "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
	
		log.info("Exiting SurveyDAO ---> updateTemplateOptionEntry");
	}

	private void updateQuestionOptions(Map<String, Integer> optiopnIds,	QuestionDTO questionDTO, Connection con, int installId)
	{

		log.info("Entering SurveyDAO ---> updateQuestionOptions");
		Query query = (Query) getQueries().get("updateQuestionOptionsdelete");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		// dont remove  this line as this is initalizing a static map
		DataAccessFactory.instance().getTemplateDAO();
		try {

			sql = "SET FOREIGN_KEY_CHECKS=0";
			pstmt = con.prepareStatement(sql);
			pstmt.executeUpdate();
			sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, questionDTO.getQuestionId());
			pstmt.setInt(2, installId);
			pstmt.executeUpdate() ;
			query = (Query) getQueries().get("updateQuestionOptionsinsert");
			sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			Map<String, String> optionsMap = TemplateDAO.optionTypeMap.get(installId);
			if(optiopnIds==null)
			{
				pstmt.setInt(1, questionDTO.getQuestionId());
				pstmt.setNull(2, java.sql.Types.INTEGER);
				pstmt.setNull(3, java.sql.Types.INTEGER);
				pstmt.setInt(4, Integer.parseInt(optionsMap.get(questionDTO.getResponseType())));
				pstmt.setInt(5, installId);
				pstmt.addBatch();
			}
			else
			{
				int count = 0;
				for(String key : optiopnIds.keySet())
				{
					pstmt.setInt(1, questionDTO.getQuestionId());
					pstmt.setInt(2, optiopnIds.get(key));
					pstmt.setInt(3, count++);
					pstmt.setInt(4, Integer.parseInt(optionsMap.get(questionDTO.getResponseType())));
					pstmt.setInt(5, installId);
					pstmt.addBatch();
				}
			}
			pstmt.executeBatch();
			sql = "SET FOREIGN_KEY_CHECKS=1";
			pstmt = con.prepareStatement(sql);
			pstmt.executeUpdate();

		} catch (Exception e) {
			log.debug("Got Exception while executing query in : updateQuestionOptions "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : updateQuestionOptions "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> updateQuestionOptions");
	}

	private Integer insertNewOption(String optionValue, Connection con,int installId)
	{
		log.info("Entering SurveyDAO ---> insertNewOption");
		Query query = (Query) getQueries().get("insertNewOption");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, optionValue);
			pstmt.setInt(2, installId);
			pstmt.executeUpdate() ;
			rs = pstmt.getGeneratedKeys();
			if(rs.next())
			{
				return rs.getInt(1);
			}
		} catch (Exception e) {
			log.debug("Got Exception while executing query in : insertNewOption "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : insertNewOption "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> insertNewOption");
		return 0;
	}
	
	@Override
	public int insertSurvey(String surveyName, String surveyStartDate , String survetEndDate, String comments, String questionIds, String templateId,String dmCheck , String createdBy, int installId) throws DataAccessException
	{
		log.info("Entering SurveyDAO ---> insertSurvey");
		Query query = (Query) getQueries().get("insertSurvey");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		int surveyId = 0;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, surveyName);
			pstmt.setDate(2, getStringAsDate(surveyStartDate));
			pstmt.setDate(3, getStringAsDate(survetEndDate));
			if(templateId == null || templateId.equals("select00"))
				pstmt.setNull(4, java.sql.Types.NUMERIC);
			else
				pstmt.setInt(4, Integer.parseInt(templateId));
			pstmt.setString(5, comments);
			pstmt.setString(6, createdBy);
			pstmt.setInt(7, installId);
			pstmt.setString(8, dmCheck);
			pstmt.executeUpdate() ;
			rs = pstmt.getGeneratedKeys();
			
			if(rs.next())
			{
				surveyId =  rs.getInt(1);
				if(questionIds!=null && !questionIds.equals(""))
				{
					query = (Query) getQueries().get("insertSurvey1");
					sql = query.getQuery();
					sql = sql.replace(":ids", questionIds);
					pstmt = con.prepareStatement(sql);
					rs = pstmt.executeQuery();
					query = (Query) getQueries().get("insertSurvey2");
					sql = query.getQuery();
					
					pstmt = con.prepareStatement(sql);
					while(rs.next())
					{
						pstmt.setInt(1, surveyId);
						pstmt.setInt(2, rs.getInt(1));
						pstmt.setInt(3, installId);
						pstmt.addBatch();
					}
					pstmt.executeBatch();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.debug("Got Exception executing query in : insertSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : insertSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> insertSurvey");
		return surveyId;
	}
	
	protected Date getStringAsDate(String date) {
		if (date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
			try {
				return new java.sql.Date(formatter.parse(date).getTime()); 
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return null;
	}

	@Override
	public SurveyDTO getSurveyDetails(int surveyId) throws DataAccessException 
	{
		log.info("Entering SurveyDAO ---> getSurveyDetails");
		Query query = (Query) getQueries().get("getSurveyDetails");
		String sql = query.getQuery();
		System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setInt(1, surveyId);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				SurveyDTO surveyDTO = new SurveyDTO();
				surveyDTO.setId(rs.getString("id"));
				surveyDTO.setName(rs.getString("name"));
				surveyDTO.setActiveUntilDate(new StringTokenizer(rs.getString("available_to")).nextToken());
				surveyDTO.setCreatedDate(new StringTokenizer(rs.getString("created_on")).nextToken());
				surveyDTO.setStartDate(new StringTokenizer(rs.getString("published_on")).nextToken());
				surveyDTO.setTemplateName(rs.getString("template_name"));
				surveyDTO.setComments(rs.getString("comments"));
				surveyDTO.setTemplateId(rs.getString("template_id"));
				surveyDTO.setDmCheck(rs.getString("DM_ENABLED"));
				return surveyDTO;
			}
		} catch (Exception e) {
			log.debug("Got Exception while executing query in : getSurveyDetails "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : getSurveyDetails "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
	log.info("Exiting SurveyDAO ---> getSurveyDetails");
	return null;
	}

	@Override
	public String getSurveyQuestionIds(int surveyId) throws DataAccessException 
	{
		log.info("Entering SurveyDAO ---> getSurveyQuestionIds");
		Query query = (Query) getQueries().get("getSurveyQuestionIds");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		String questionIds = "";
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setInt(1, surveyId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				if(questionIds.equalsIgnoreCase(""))
					questionIds = rs.getInt("question_id")+"";
				else
					questionIds = questionIds+","+rs.getInt("question_id")+"";
			}
			return questionIds;
		} catch (Exception e) {
			log.debug("Got Exception while executing query in : getSurveyQuestionIds "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : getSurveyQuestionIds "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> getSurveyQuestionIds");
		return null;
	
		
	}

	@Override
	public void updateSurvey(String surveyName, String status, String surveyStartDate,
			String survetEndDate, String comments, String questionIds,
			String surveyId,String dmCheck, String createdBy, int installId, boolean checkStatus) throws DataAccessException {
		log.info("Entering SurveyDAO ---> updateSurvey");
		Query query = (Query) getQueries().get("updateSurvey");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			if(surveyId != null && !surveyId.equals("0") )
			{	
				con = ConnectionManager.instance().getConnection();
				if("1".equals(status))
				{
					status = "2"; // publishing the survey
					checkStatus = false;
				}
				
				if(checkStatus)
				{
					status = getSurveyStatus(con, surveyId, installId);
				}
				
				pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
				pstmt.setString(1, surveyName);
				pstmt.setDate(2, getStringAsDate(surveyStartDate));
				pstmt.setDate(3, getStringAsDate(survetEndDate));
				pstmt.setString(4, comments);				
				pstmt.setInt(5, ("0".equals(status)) ? 1 : Integer.parseInt(status));
				pstmt.setString(6, createdBy);
				pstmt.setString(7, dmCheck);
				pstmt.setInt(8, Integer.parseInt(surveyId));
				pstmt.setInt(9, installId);
				pstmt.executeUpdate() ;

				if(questionIds!=null && !questionIds.equals(""))
				{
					query = (Query) getQueries().get("updateSurvey1");
					sql = query.getQuery();
					sql = sql.replace(":ids", questionIds);
					pstmt = con.prepareStatement(sql);
					pstmt.setInt(1, installId);
					rs = pstmt.executeQuery();
					query = (Query) getQueries().get("updateSurvey2");
					sql = query.getQuery();
					String deleteIds = "";
					Map<Integer, Integer> orderMap = new HashMap<Integer, Integer>();
					while(rs.next())
					{
						if(deleteIds.equals(""))
							deleteIds = rs.getString(1);
						else
							deleteIds = deleteIds+","+rs.getString(1);
						orderMap.put(rs.getInt(1), rs.getInt(2));
					}
					if(!deleteIds.equals(""))
					{
						pstmt = con.prepareStatement(sql);
						pstmt.setInt(1, Integer.parseInt(surveyId));
						pstmt.setInt(2, installId);
						pstmt.executeUpdate();
						query = (Query) getQueries().get("updateSurvey3");
						sql = query.getQuery();
						pstmt = con.prepareStatement(sql);
						for(String s : deleteIds.split(","))
						{
							pstmt.setInt(1, Integer.parseInt(surveyId));
							pstmt.setInt(2, Integer.parseInt(s));
							pstmt.setInt(3, orderMap.get(Integer.parseInt(s)));
							pstmt.setInt(4, installId);
							pstmt.addBatch();
						}
						pstmt.executeBatch();
					}
					
				}
			
			
			}
			
		} catch (Exception e) {
			log.debug("Got Exception while executing query in : updateSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.debug("Got Exception while closing the connection in : updateSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> updateSurvey");
	}

	private String getSurveyStatus(Connection con, String surveyId, int installId) throws DataAccessException 
	{
		log.info("Entering SurveyDAO ---> getSurveyStatus");
		String status = "0";
		if(surveyId != null && installId > 0)
		{
			Query query = (Query) getQueries().get("getSurveyStatus");
			String sql = query.getQuery();
			System.out.println("SQL Query: "+sql);
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, Integer.parseInt(surveyId));
				pstmt.setInt(2, installId);
				rs = pstmt.executeQuery();
				
				if(rs.next())
				{
					status = rs.getString(1);
				}
			}catch (Exception e) {
				log.error("Got Exception while executing query : getSurveyStatus "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}finally {			
				ConnectionManager.instance().cleanUp(rs, pstmt,null);				
			}
		}
		log.info("Exiting SurveyDAO ---> getSurveyStatus");
		return status;
	}

	@Override
	public int copySurvey(int surveyId, String createdBy, int installId) throws DataAccessException {
		log.info("Entering SurveyDAO ---> copySurvey");
		Query query = (Query) getQueries().get("updateSurvey");
		String sql = query.getQuery();
		System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		Map<Integer, QuestionDTO> questionOrder = new HashMap<Integer, QuestionDTO>();
		try {
			SurveyDTO surveyDTO = getSurveyDetails(surveyId);
			int newSurveyId = insertSurvey(surveyDTO.getName(), surveyDTO.getStartDate(), surveyDTO.getActiveUntilDate(), surveyDTO.getComments(), null, surveyDTO.getTemplateId(),surveyDTO.getDmCheck(),createdBy,installId);
			String questionIds = getSurveyQuestionIds(surveyId);
			if(questionIds!=null && !questionIds.equals(""))
			{
				List<QuestionDTO> questionDTOs = getQuestionDetails(questionIds, installId);
				for(QuestionDTO questionDTO : questionDTOs)
				{
					questionDTO.setOldQuestionId(questionDTO.getQuestionId());
					updateQuestion(questionDTO, "insert","",null,installId);
				}
				questionIds = "";
				System.out.println("value "+questionIds.equals(""));
				for(QuestionDTO questionDTO : questionDTOs)
				{
					if(questionIds.equals(""))
						questionIds = questionDTO.getQuestionId()+"";
					else
						questionIds = questionIds+","+questionDTO.getQuestionId();
				}
				//questionIds = getSurveyQuestionIds(newSurveyId);
				if(questionIds!=null && !questionIds.equals(""))
				{
					updateSurvey(surveyDTO.getName(), ""+0, surveyDTO.getStartDate(), surveyDTO.getActiveUntilDate(), surveyDTO.getComments(), questionIds, newSurveyId+"",surveyDTO.getDmCheck(),createdBy,installId, false);
					updateDependentQuestionInCopy(questionIds,questionDTOs);
				}
				
			}
			return newSurveyId;
		} catch (Exception e) {
			log.error("Got Exception while executing query : updateSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : updateSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> copySurvey");
		return 0;
	}
	
	private void updateDependentQuestionInCopy(String questionIds,
			List<QuestionDTO> questionDTOs) {

		log.info("Entering SurveyDAO ---> updateDependentQuestionInCopy");
		Query query = (Query) getQueries().get("updateDependentQuestionInCopy");
		String sql = query.getQuery();
		Query query1 = (Query) getQueries().get("updateDependentQuestionInCopy1");
		String sql1 = query1.getQuery();
		sql = sql.replace(":ids", questionIds);
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			if(questionIds!=null && !questionIds.equals(""))
			{
				pstmt1 = con.prepareStatement(sql1);
				for(QuestionDTO questionDTO : questionDTOs)
				{
					if(questionDTO.getParentQuestion()!=null && !questionDTO.getParentQuestion().equals(""))
					{
						for(QuestionDTO questionDTO2 : questionDTOs)
						{
							if(questionDTO2.getOldQuestionId() == Integer.parseInt(questionDTO.getParentQuestion()))
							{
								pstmt.setInt(1, questionDTO2.getQuestionId());
								pstmt.setInt(2, questionDTO2.getOldQuestionId());
								pstmt.addBatch();
								break;
							}
						}
					}
					pstmt1.setInt(1, questionDTO.getQuestionOrder());
					pstmt1.setInt(2, questionDTO.getQuestionId());
					pstmt1.addBatch();
				}
				pstmt.executeBatch();
				pstmt1.executeBatch();
			}
		} catch (Exception e) {
			log.error("Got Exception while executing query : updateDependentQuestionInCopy "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : updateDependentQuestionInCopy "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> updateDependentQuestionInCopy");
	}

	public List<QuestionDTO> getQuestionDetails(String questionIds, Integer installId) throws DataAccessException 
	{
		log.info("Entering SurveyDAO ---> getQuestionDetails");
		Query query = (Query) getQueries().get("getQuestionDetails");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			sql = sql.replace(":qids", questionIds);
			pstmt = con.prepareStatement(sql);
			
			rs = pstmt.executeQuery();
			Map<Integer, QuestionDTO> questionMap = new HashMap<Integer, QuestionDTO>();
			DataAccessFactory.instance().getTemplateDAO();
			while(rs.next())
			{
				
				if(!questionMap.containsKey(rs.getInt("QUESTION_ID")))
				{
					QuestionDTO questionDTO = new QuestionDTO();
					
					questionDTO.setResponseType(TemplateDAO.getTypeId(rs.getInt("TYPE_ID"), installId));
					questionDTO.setQuestion(rs.getString("DESCRIPTION"));
					questionDTO.setIsMandatory(rs.getString("IS_MANDATORY"));
					questionDTO.setVisiblity(rs.getString("IS_VISIBLE"));
					questionDTO.setParentQuestion(rs.getString("PARENT_QUESTION_ID"));
					questionDTO.setParentQuestionValue(rs.getString("PARENT_QUESTION_VALUE"));
					if(questionDTO.getParentQuestionValue() != null)
						questionDTO.setParentQuestionValue(questionDTO.getParentQuestionValue().replace(";", ","));
					questionDTO.setLov(rs.getString("DESC"));
					questionDTO.setOptionId(rs.getInt("OPTION_ID"));
					questionDTO.setQuestionId(rs.getInt("QUESTION_ID"));
					questionDTO.setQuestionOrder(rs.getInt("question_display_order"));
					questionDTO.setAllowedImages(rs.getString("MAX_ALLOWED_IMAGES"));
					questionDTO.setResolutionType(rs.getString("CAMERA_RESOLUTION"));
					questionDTO.setOperationName(rs.getString("OPERATION_NAME"));
					questionMap.put(rs.getInt("QUESTION_ID"), questionDTO);
				}
				else
				{
					QuestionDTO questionDTO2 = questionMap.get(rs.getInt("QUESTION_ID"));
					if(questionDTO2!=null && !questionDTO2.equals(""))
						questionDTO2.setLov(questionDTO2.getLov()+";"+rs.getString("DESC"));
					else
						questionDTO2.setLov(rs.getString("DESC"));
				}
			}
			if(questionMap.size() > 0)
			{
				List<QuestionDTO> liQuestionDTOs = new ArrayList<QuestionDTO>();
				for(Integer key : questionMap.keySet())
					liQuestionDTOs.add(questionMap.get(key));
				return liQuestionDTOs;
			}
			
		} catch (SQLException e) {
			log.error("Got Exception while executing query : getQuestionDetails "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : getQuestionDetails "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info("Exiting SurveyDAO ---> getQuestionDetails");
		return null;
	}
	
	
	@Override
	public void deleteSurvey(String surveyIds,int tenantId) throws DataAccessException 
	{
		log.info("Entering SurveyDAO ---> deleteSurvey");
		Map<String, String> surveyTypeSurveyIdsMap = identifySurveys(surveyIds, tenantId);
		if(surveyTypeSurveyIdsMap != null && surveyTypeSurveyIdsMap.size() > 0)
		{
			for(Map.Entry<String, String> entry : surveyTypeSurveyIdsMap.entrySet())
			{
				if("Normal".equalsIgnoreCase(entry.getKey()))
				{
					deleteNormalSurveys(entry.getValue(), tenantId);
				}else {
					deleteReviewSurveys(entry.getValue(), tenantId);
				}
			}
		}	
		log.info("Exiting SurveyDAO ---> deleteSurvey");
	}

	private void deleteReviewSurveys(String surveyIds, int tenantId) throws DataAccessException
	{	
		log.info("Entering SurveyDAO ---> deleteReviewSurveys");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			if(surveyIds!=null && !surveyIds.equals(""))
			{
				con = ConnectionManager.instance().getConnection();
				Query query = (Query) getQueries().get("deleteReviewSurvey");
				String sql = query.getQuery();
				sql = sql.replace(":ids", surveyIds);
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				pstmt.executeUpdate();
			}
		} catch (SQLException e) {
			log.error("Got Exception while executing query : deleteReviewSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			ConnectionManager.instance().cleanUp(rs, pstmt,con);
		}
		log.info("Exiting SurveyDAO ---> deleteReviewSurveys");
	}

	private void deleteNormalSurveys(String surveyIds, int tenantId) throws DataAccessException
	{		
		log.info("Entering SurveyDAO ---> deleteNormalSurveys");
		Query query = (Query) getQueries().get("deleteSurvey");
		String sql = query.getQuery();
		sql = sql.replace(":ids", surveyIds);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			if(surveyIds!=null && !surveyIds.equals(""))
			{
				con = ConnectionManager.instance().getConnection();
				 sql = "SET FOREIGN_KEY_CHECKS=0";
				 pstmt = con.prepareStatement(sql);
				 pstmt.executeUpdate();
				
				 query = (Query) getQueries().get("deleteSurvey");
				 sql = query.getQuery();
				 sql = sql.replace(":ids", surveyIds);
					
				pstmt = con.prepareStatement(sql);
				if(pstmt.executeUpdate()>0)
				{
					query = (Query) getQueries().get("deleteSurvey1");
					sql = query.getQuery();
					sql = sql.replace(":ids", surveyIds);
					pstmt = con.prepareStatement(sql);
					pstmt.executeUpdate();
				}
				sql = "SET FOREIGN_KEY_CHECKS=1";
				 pstmt = con.prepareStatement(sql);
				 pstmt.executeUpdate();
				
			}
		} catch (SQLException e) {
			log.error("Got Exception while executing query : deleteSurvey "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			ConnectionManager.instance().cleanUp(rs, pstmt,con);
		}
		log.info("Exiting SurveyDAO ---> deleteNormalSurveys");
	}

	private Map<String,String> identifySurveys(String surveyIds, int tenantId) throws DataAccessException
	{
		log.info("Entering SurveyDAO ---> identifySurveys");
		Map<String,String> surveyTypeSurveyIdsMap = new HashMap<String, String>();		
		Query query = (Query) getQueries().get("identifySurveys");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try{
			con = ConnectionManager.instance().getConnection();
			sql = sql.replace(":ids", surveyIds);
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, tenantId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				String surveyType = rs.getString("SurveyType");
				String surveyId = rs.getString("id");
				if(surveyTypeSurveyIdsMap.containsKey(surveyType))
				{
					surveyId = surveyTypeSurveyIdsMap.get(surveyType)+","+surveyId;
				}
				surveyTypeSurveyIdsMap.put(surveyType, surveyId);
			}
		} catch (SQLException e) {
			log.error("Got Exception while executing query : populateSurveysDeletionMap "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			ConnectionManager.instance().cleanUp(rs, pstmt,con);
		}
		log.info("Exiting SurveyDAO ---> identifySurveys");
		return surveyTypeSurveyIdsMap;
	}
	
}
	
	
