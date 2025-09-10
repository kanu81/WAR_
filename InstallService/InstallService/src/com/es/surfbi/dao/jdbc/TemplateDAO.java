package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.ISurveyDAO;
import com.es.surfbi.dao.ITemplateDAO;

import com.es.surfbi.dto.QuestionDTO;
import com.es.surfbi.dto.TemplateDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;


public class TemplateDAO extends ABaseDAO implements ITemplateDAO{
	
	private static final Logger log = LoggerFactory.getLogger(TemplateDAO.class.getName());

	public static Map<Integer, Map<String, String>>  optionTypeMap = new HashMap<Integer, Map<String,String>>();
	
	public TemplateDAO() {
		if(optionTypeMap.size()==0)
		{
			try {
				loadOptionMap();
			} catch (DataAccessException e) {
				log.error(e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
	}
	
	
	public void loadOptionMap() throws DataAccessException
	{
		log.info(" Entering TemplateDAO ---> loadOptionMap");
		String sql = "select install_id, id, type from fks_question_option_type_cfg order by install_id,id ";
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			rs = pstmt.executeQuery();
			Map<String, String> optionsMap = null;
			while(rs.next())
			{
				Integer installId = rs.getInt("install_id");
				if(optionTypeMap.containsKey(installId))
				{
					optionsMap = optionTypeMap.get(installId);
				}else {
					optionsMap = new HashMap<String, String>();
				}
				optionsMap.put(rs.getString("type"), rs.getString("id"));
				optionTypeMap.put(installId, optionsMap);
			}
		} catch (SQLException e) {
			log.error("Got Exception while executing query : loadOptionMap "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : loadOptionMap "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> loadOptionMap");
	}
	
	@Override
	public List<TemplateDTO> getTemplateList(int installId, String templateName) throws DataAccessException {
		log.info(" Entering TemplateDAO ---> getTemplateList ---> templateName ---> " + templateName);
		Query query = (Query) getQueries().get("getTemplateList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		List<TemplateDTO> templateDTOs = new ArrayList<TemplateDTO>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, "%"+templateName+"%");
			pstmt.setInt(2, installId);
			rs = pstmt.executeQuery();
			TemplateDTO templateDTO = null;
			while(rs.next())
			{
				templateDTO = new TemplateDTO();
				templateDTO.setTemplateName(rs.getString("Template Name"));
				templateDTO.setUsedInSurvey(rs.getString("Used in Surveys"));
				templateDTO.setTemplateId(rs.getString("Template ID"));
				templateDTO.setPlatform(rs.getInt("USES_PLATFORM"));
				templateDTO.setProductType(rs.getInt("USES_PRODUCT_TYPE"));
				templateDTO.setTitle(rs.getInt("USES_TITLE"));
				templateDTO.setModel(rs.getInt("USES_MODEL"));
				templateDTO.setDisplayArea(rs.getInt("USES_DISPLAY_AREA"));
				templateDTO.setDisplayFeature(rs.getInt("USES_DISPLAY_FEATURE"));
				templateDTO.setItem(rs.getInt("USES_ITEM"));
				templateDTOs.add(templateDTO);
			}
		} catch (SQLException e) {
			log.error(installId+"Got Exception while executing query : getTemplateList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getTemplateList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> getTemplateList");
		return templateDTOs;
	}

	@Override
	public int insertTemplate(TemplateDTO templateDTO, int installId)
			throws DataAccessException {
		log.info(" Entering TemplateDAO ---> insertTemplate ---> templateName ---> " + templateDTO.getTemplateName());
		Query query = (Query) getQueries().get("insertTemplate");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			con.setAutoCommit(false);
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, templateDTO.getTemplateName());
			pstmt.setInt(2, templateDTO.getPlatform());
			pstmt.setInt(3, templateDTO.getProductType());
			pstmt.setInt(4, templateDTO.getTitle());
			pstmt.setInt(5, templateDTO.getModel());
			pstmt.setInt(6, templateDTO.getDisplayFeature());
			pstmt.setInt(7, templateDTO.getDisplayArea());
			pstmt.setInt(8, templateDTO.getItem());
			pstmt.setInt(9, installId);
			int result = pstmt.executeUpdate();
			rs = pstmt.getGeneratedKeys();
			if(rs.next())
				templateDTO.setTemplateId(rs.getString(1));
			con.setAutoCommit(true);
			return result;
			
		} catch (SQLException e) {
			log.error("Got Exception while executing query : insertTemplate "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : insertTemplate "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> insertTemplate ");
		return 0;
	}

	@Override
	public void  insertQuestions(Connection con, String surveyId, TemplateDTO templateDTO, int installId, String operation) throws DataAccessException 
	{
		log.info(" Entering TemplateDAO ---> insertQuestions ---> surveyId ---> " + surveyId);
		Query query = (Query) getQueries().get("insertQuestions");
		String sql = query.getQuery();
		String sql1 = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs = null;
		try {
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			query = (Query) getQueries().get("insertQuestions1");
			sql1 = query.getQuery();
			sql1 = sql1.replace(":INSTALLID", ""+installId);
			pstmt1 = con.prepareStatement(sql1);
			List<QuestionDTO> questionDTOs = templateDTO.getQuestionList();
			ISurveyDAO surveyDAO = DataAccessFactory.instance().getSurveyDAO();
			for(QuestionDTO questionDTO : questionDTOs)
			{
				surveyDAO.updateQuestion(questionDTO, operation,null,null,installId);
				if(questionDTO.getQuestionId()!=0)
				{
					templateDTO.setQuestionIds(questionDTO.getId(),questionDTO.getQuestionId());
					pstmt1.setString(1, questionDTO.getPlatformId());
					pstmt1.setString(2, questionDTO.getProductId());
					pstmt1.setString(3, questionDTO.getModelId());
					pstmt1.setString(4, questionDTO.getDisplayFeatureId());
					pstmt1.setString(5, questionDTO.getDisplayAreaId());
					pstmt1.setString(6, questionDTO.getItemId());
					pstmt1.setInt(7, questionDTO.getQuestionId());
					pstmt1.executeUpdate();
					
					DataAccessFactory.instance().getSurveyDAO().updateSurveyOptionEntry(questionDTO.getQuestionId(),con, surveyId,installId);
                    
				}
			}
			if(templateDTO.getTemplateId()!=null)
			{
				questionDTOs = updateDependentQuestion(con, questionDTOs,templateDTO.getTemplateId());
			}
				
		} catch (SQLException e) {
			e.printStackTrace();
			log.error("Got Exception while executing query : insertQuestions1 "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
				ConnectionManager.instance().cleanUp(rs, pstmt1,null);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : insertQuestions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> insertQuestions");
	}

	private List<QuestionDTO> updateDependentQuestion(
			Connection con, List<QuestionDTO> questionDTOs, String templateId) {
		log.info(" Entering TemplateDAO ---> updateDependentQuestion ---> templateId ---> " + templateId);
		Query query = (Query) getQueries().get("updateDependentQuestion");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		PreparedStatement pstmt1 = null;
		ResultSet rs = null;
		Map<Integer,String > templateQuestionMap = new HashMap<Integer , String>();
		Map<String, Integer > templateQuestionMap1 = new HashMap<String, Integer>();
		Map<Integer, Integer > childParentMap = new HashMap<Integer, Integer>();
		Map<Integer, Integer> templateDependentQuestionMap = new HashMap<Integer, Integer>();
		try {
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, templateId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				templateQuestionMap.put(rs.getInt(2), rs.getString(1));
				templateQuestionMap1.put(rs.getString(1), rs.getInt(2));
				if(rs.getInt(3)!=0)
					templateDependentQuestionMap.put(rs.getInt(2), rs.getInt(3));
			}
			
			for(QuestionDTO questionDTO : questionDTOs)
			{
				for(Integer questionId :  templateDependentQuestionMap.keySet())
				{
					String childQuestion = templateQuestionMap.get(questionId);
					String parentQuestion = templateQuestionMap.get(templateDependentQuestionMap.get(questionId));
					if(questionDTO.getPlatformId()!=null && !questionDTO.getPlatformId().equals(""))
					{
						childQuestion = childQuestion.replace(":platform", questionDTO.getPlatformId());
						parentQuestion = parentQuestion.replace(":platform", questionDTO.getPlatformId());
					}
					if(questionDTO.getProductId()!=null && !questionDTO.getProductId().equals(""))
					{
						childQuestion = childQuestion.replace(":productType", questionDTO.getProductId());
						parentQuestion = parentQuestion.replace(":productType", questionDTO.getProductId());
					}
					
					if(questionDTO.getModelId()!=null && !questionDTO.getModelId().equals(""))
					{
						childQuestion = childQuestion.replace(":model", questionDTO.getModelId());
						parentQuestion = parentQuestion.replace(":model", questionDTO.getModelId());
					}
					
					
					if(questionDTO.getDisplayFeatureId()!=null && !questionDTO.getDisplayFeatureId().equals(""))
					{
						childQuestion = childQuestion.replace(":displayFeature", questionDTO.getDisplayFeatureId());
						parentQuestion = parentQuestion.replace(":displayFeature", questionDTO.getDisplayFeatureId());
					}
					
					
					if(questionDTO.getItemId()!=null && !questionDTO.getItemId().equals(""))
					{
						childQuestion = childQuestion.replace(":parts", questionDTO.getItemId());
						parentQuestion = parentQuestion.replace(":parts", questionDTO.getItemId());
						childQuestion = childQuestion.replace(":promo", questionDTO.getItemId());
						parentQuestion = parentQuestion.replace(":promo", questionDTO.getItemId());
						childQuestion = childQuestion.replace(":product", questionDTO.getItemId());
						parentQuestion = parentQuestion.replace(":product", questionDTO.getItemId());
					}
					
					if(questionDTO.getDisplayAreaId()!=null && !questionDTO.getDisplayAreaId().equals(""))
					{
						childQuestion = childQuestion.replace(":displayArea", questionDTO.getDisplayAreaId());
						parentQuestion = parentQuestion.replace(":displayArea", questionDTO.getDisplayAreaId());
					}
					int childQuestionId = 0;
					int parentQuestionId = 0;
					for(QuestionDTO questionDTO1 : questionDTOs)
					{
						if(parentQuestionId!=0 && childQuestionId!=0)
							break;
						if(questionDTO1.getQuestion().equalsIgnoreCase(childQuestion))
							childQuestionId = questionDTO1.getQuestionId();
						else if(questionDTO1.getQuestion().equalsIgnoreCase(parentQuestion))
							parentQuestionId = questionDTO1.getQuestionId();
					}
					if(parentQuestionId!=0 && childQuestionId!=0)
					{
						pstmt = con.prepareStatement("update fks_question set parent_question_id = ? where id = ?");
						pstmt.setInt(1, parentQuestionId);
						pstmt.setInt(2, childQuestionId);
						pstmt.addBatch();
					}
				}
				
			}
			pstmt.executeBatch();
			
		} catch (SQLException e) {
			e.printStackTrace();
			log.error("Got Exception while executing query : insertQuestions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
				ConnectionManager.instance().cleanUp(rs, pstmt1,null);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : insertQuestions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
	 log.info(" Exiting TemplateDAO ---> updateDependentQuestion");	
	 return questionDTOs;
	}


	@Override
	public void insertOptions(Connection con, QuestionDTO questionDTO, int installId)
			throws DataAccessException {
		log.info(" Entering TemplateDAO ---> insertOptions  ");
		Query query = (Query) getQueries().get("insertOptions");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			if(questionDTO.getResponseType()!=null && (questionDTO.getResponseType().equalsIgnoreCase("SINGLE") || questionDTO.getResponseType().equalsIgnoreCase("MULTIPLE")))
			{
				pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
				pstmt.setString(1, questionDTO.getLov());
				pstmt.setInt(2, installId);
				pstmt.executeUpdate();
				rs = pstmt.getGeneratedKeys();
				if(rs.next())
				{
					questionDTO.setOptionId(rs.getInt(1));
				}
			}
			insertQuestionOptions(con, questionDTO, installId);
		} catch (SQLException e) {
			log.error("Got Exception while executing query : insertOptions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : insertOptions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> insertOptions  ");
	}

	@Override
	public void insertQuestionOptions(Connection con, QuestionDTO questionDTO, Integer installId) throws DataAccessException 
	{
		log.info(" Entering TemplateDAO ---> insertQuestionOptions ---> questionId --->  " + questionDTO.getQuestionId());
		Query query = (Query) getQueries().get("insertQuestionOptions");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Map<String, String> optionsMap = optionTypeMap.get(installId);
		try {
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setInt(1, questionDTO.getQuestionId());
			if(questionDTO.getOptionId()!=0)
				pstmt.setInt(2, questionDTO.getOptionId());
			else
				pstmt.setNull(2, java.sql.Types.INTEGER);
			pstmt.setInt(3, Integer.parseInt(optionsMap.get(questionDTO.getResponseType())));
			pstmt.executeUpdate();
			rs= pstmt.getGeneratedKeys();
			if(rs.next())
				questionDTO.setQuestion_option_id(rs.getInt(1));
		} catch (SQLException e) {
			log.error("Got Exception while executing query : insertQuestionOptions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : insertQuestionOptions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> insertQuestionOptions");
	}

	@Override
	public void insertTemplateQuestions(String ids, String templateId, int installId)
			throws DataAccessException {
		log.info(" Entering TemplateDAO ---> insertTemplateQuestions ---> templateId ---> " + templateId);
		Query query = (Query) getQueries().get("selectQuestionOptionIds");
		String sql = query.getQuery();
		sql  = sql.replace(":ids", ids);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, Integer.parseInt(templateId));
			rs = pstmt.executeQuery();
			query = (Query) getQueries().get("insertTemplateQuestions");
			sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			while(rs.next())
			{
				pstmt.setInt(1,Integer.parseInt(templateId));
				pstmt.setInt(2, rs.getInt(1));
				pstmt.setInt(3, installId);
				pstmt.executeUpdate();
			}
		} catch (SQLException e) {
			log.error("Got Exception while executing query : insertTemplateQuestions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : insertTemplateQuestions "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> insertTemplateQuestions ");
	
	}


	@Override
	public void updateParentQuestion(Connection con, TemplateDTO templateDTO)
			throws DataAccessException {
		log.info(" Entering TemplateDAO ---> updateParentQuestion ---> quetionIds ---> "+ templateDTO.getQuestionIds() );
 		Query query = (Query) getQueries().get("updateParentQuestion");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			pstmt = con.prepareStatement(sql);
			for(QuestionDTO questionDTO: templateDTO.getQuestionList())
			{
				if(questionDTO.getParentQuestion()!=null && !questionDTO.getParentQuestion().equals("") && questionDTO.getVisiblity().equalsIgnoreCase("Hide If"))
				{
					pstmt.setInt(1,templateDTO.getQuestionIds().get(questionDTO.getParentQuestion()));
					pstmt.setString(2, questionDTO.getParentQuestionValue());
					pstmt.setInt(3, questionDTO.getQuestionId());
					pstmt.executeUpdate();
				}
				
			}
			
			
		} catch (SQLException e) {
			log.error("Got Exception while executing query : updateParentQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,null);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : updateParentQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> updateParentQuestion ");
	
	}


	@Override
	public TemplateDTO getTemplateDetails(int templateId, Integer installId) throws DataAccessException 
	{
		log.info(" Entering TemplateDAO ---> getTemplateDetails ---> templateId ---> "+ templateId );
		Query query = (Query) getQueries().get("getTemplateDetails");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		TemplateDTO templateDTO = new TemplateDTO();
		List<QuestionDTO> questionDTOs = new ArrayList<QuestionDTO>();
		Map<Integer, Integer> duplicateMap = new HashMap<Integer, Integer>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, templateId);
			pstmt.setInt(2, installId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				if(!duplicateMap.containsKey(rs.getInt("QUESTION_ID")))
				{
					QuestionDTO questionDTO = new QuestionDTO();
					questionDTO.setResponseType(getTypeId(rs.getInt("TYPE_ID"), installId));
					questionDTO.setQuestion(rs.getString("DESCRIPTION"));
					questionDTO.setIsMandatory(rs.getString("IS_MANDATORY"));
					questionDTO.setVisiblity(rs.getString("IS_VISIBLE"));
					questionDTO.setParentQuestion(rs.getString("PARENT_QUESTION_ID"));
					questionDTO.setParentQuestionValue(rs.getString("PARENT_QUESTION_VALUE"));
					questionDTO.setPlacements(rs.getString("TAG_PLACEMENT"));
					questionDTO.setEngaged(rs.getString("TAG_ASSOCIATES_ENGAGED"));
					questionDTO.setContent(rs.getString("TAG_CONTENT_REFRESHED"));
					questionDTO.setFunded(rs.getString("TAG_FUNDED_DISPLAY"));
					questionDTO.setTrained(rs.getString("TAG_ASSOCIATES_TRAINED"));
					questionDTO.setDemos(rs.getString("TAG_CUSTOMER_DEMOS"));
					questionDTO.setItems(rs.getString("TAG_ITEMS_PLACED"));
					questionDTO.setLov(rs.getString("DESC"));

					questionDTO.setQuestion_option_id(rs.getInt("QUESTION_OPTION_ID"));
					questionDTO.setOptionId(rs.getInt("OPTION_ID"));
					questionDTO.setQuestionId(rs.getInt("QUESTION_ID"));
					//questionidsMap.put(questionDTO.getQuestionId()+"", questionDTO.getId());
					questionDTOs.add(questionDTO);
					duplicateMap.put(rs.getInt("QUESTION_ID"), rs.getInt("QUESTION_ID"));
				}
				else
				{
					for(QuestionDTO questionDTO: questionDTOs)
						if(questionDTO.getQuestionId()==rs.getInt("QUESTION_ID"))
						{
							if(questionDTO.getLov()==null || questionDTO.getLov().equals(""))
								questionDTO.setLov(rs.getString("DESC"));
							else
								questionDTO.setLov(questionDTO.getLov()+";"+rs.getString("DESC"));	

							break;
						}
				}

			}
			templateDTO.setQuestionList(questionDTOs);
			return templateDTO;
		} catch (SQLException e) {
			log.error("Got Exception while executing query : getTemplateDetails "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : getTemplateDetails "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> getTemplateDetails");
		return null;
	}
	
	public static String getTypeId(int typeId, Integer installId)
	{
		log.info(" Entering TemplateDAO ---> getTypeId ---> typeId ---> " + typeId);
		Map<String, String> optionsMap = optionTypeMap.get(installId);
		for(String key : optionsMap.keySet())
		{
			if(optionsMap.get(key).equals(typeId+""))
				return key;
		}
		log.info(" Exiting TemplateDAO ---> getTypeId ");
		return null;
	}


	@Override
	public QuestionDTO getQuestionDetails(int questionId, Integer installId) throws DataAccessException 
	{
		log.info(" Entering TemplateDAO ---> getQuestionDetails ---> questionId ---> "+ questionId );
		Query query = (Query) getQueries().get("getQuestionDetails");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			pstmt.setInt(2, questionId);
			pstmt.setInt(3, installId);
			rs = pstmt.executeQuery();
			QuestionDTO questionDTO = new QuestionDTO();
			if(rs.next())
			{
				questionDTO.setResponseType(getTypeId(rs.getInt("TYPE_ID"), installId));
				questionDTO.setQuestion(rs.getString("DESCRIPTION"));
				questionDTO.setIsMandatory(rs.getString("IS_MANDATORY"));
				questionDTO.setVisiblity(rs.getString("IS_VISIBLE"));
				questionDTO.setParentQuestion(rs.getString("PARENT_QUESTION_ID"));
				questionDTO.setParentQuestionValue(rs.getString("PARENT_QUESTION_VALUE"));
				/*questionDTO.setPlacements(rs.getString("TAG_PLACEMENT"));
				questionDTO.setEngaged(rs.getString("TAG_ASSOCIATES_ENGAGED"));
				questionDTO.setShare(rs.getString("TAG_SHARE_SELF"));
				questionDTO.setContent(rs.getString("TAG_CONTENT_REFRESHED"));
				questionDTO.setFunded(rs.getString("TAG_FUNDED_DISPLAY"));
				questionDTO.setTrained(rs.getString("TAG_ASSOCIATES_TRAINED"));
				questionDTO.setDemos(rs.getString("TAG_CUSTOMER_DEMOS"));
				questionDTO.setItems(rs.getString("TAG_ITEMS_PLACED"));
				// New Tags added
				questionDTO.setProdPlacements(rs.getString("TAG_PROD_PLACEMENT"));
				questionDTO.setPopPlacements(rs.getString("TAG_POP_PLACEMENT"));
				questionDTO.setPopCount(rs.getString("TAG_POP_COUNT"));
				questionDTO.setRefGraphics(rs.getString("TAG_RERESH_GRAPHICS"));
				questionDTO.setRefContent(rs.getString("TAG_REFRESH_CONTENT"));
				questionDTO.setPartsReplaced(rs.getString("TAG_PARTS_REPLACED"));
				questionDTO.setConsumerEngaged(rs.getString("TAG_CONSUMERS_ENGAGED"));
				questionDTO.setConsumerDemoed(rs.getString("TAG_CONSUMERS_DEMOED"));
				questionDTO.setFocalSigns(rs.getString("TAG_FOCAL_SIGNS"));
				questionDTO.setDigitalDisp(rs.getString("TAG_DIGITAL_DISPLAYS"));
				questionDTO.setProdGaming201(rs.getString("TAG_PROD_GAMING_201"));
				questionDTO.setPreCards(rs.getString("TAG_PRE_CARDS"));
				questionDTO.setSign(rs.getString("TAG_5_12_SIGN"));
				questionDTO.setNreSignage(rs.getString("TAG_NRE_SIGNAGE"));
				questionDTO.setShipper(rs.getString("TAG_SHIPPER"));
				questionDTO.setSreGraphic(rs.getString("TAG_SRE_GRAPHIC"));
				questionDTO.setAwTakeOver(rs.getString("TAG_AW_TAKEOVER"));
				questionDTO.setDvd(rs.getString("TAG_16_DVD"));
				questionDTO.setEndGondola(rs.getString("TAG_ENDCAP_GONDOLA"));
				questionDTO.setRelPoster(rs.getString("TAG_RELEASE_POSTER"));
				questionDTO.setFloorSign(rs.getString("TAG_FLOOR_SIGN"));
				questionDTO.setPostSec(rs.getString("TAG_POSTER_SECTION"));
				questionDTO.setCountDisp(rs.getString("TAG_COUNTER_DISPLAY"));
				questionDTO.setCashwrap(rs.getString("TAG_CASHWRAP_SIGN"));
				questionDTO.setBoxPlacement(rs.getString("TAG_DISPLAY_BOXES_PLACEMENT"));
				questionDTO.setBoxCount(rs.getString("TAG_DISPLAY_BOXES_COUNT"));
				questionDTO.setBanner(rs.getString("TAG_BANNER"));
				questionDTO.setLpHeader(rs.getString("TAG_LP_HEADER"));
				questionDTO.setLpProd(rs.getString("TAG_LP_PROD_PLACEMENT"));
				questionDTO.setBlades(rs.getString("TAG_INLINE_BLADES"));
				questionDTO.setShrouds(rs.getString("TAG_SECURITY_SHROUDS"));
				questionDTO.setEndGraphics(rs.getString("TAG_ENDCAP_GRAPHICS"));*/
				
				questionDTO.setAllowedImages(rs.getString("MAX_ALLOWED_IMAGES"));
				questionDTO.setResolutionType(rs.getString("CAMERA_RESOLUTION"));				
				questionDTO.setLov(rs.getString("DESC"));
				questionDTO.setOptionId(rs.getInt("OPTION_ID"));
				questionDTO.setQuestionId(rs.getInt("QUESTION_ID"));
				questionDTO.setIsNewQuestion(rs.getInt("Newquestion"));
				questionDTO.setOperationName(rs.getString("OPERATION_NAME"));

				questionDTO.setReportingTag(rs.getString("REPORTING_TAG"));
				questionDTO.setProductTag(rs.getString("PRODUCT_TAG"));
		
				//Newly added tags
				/*questionDTO.setTotemSigns(rs.getString("TAG_TOTEM_SIGNS"));
				questionDTO.setBPTP(rs.getString("TAG_BPTP"));
				questionDTO.setPDQ(rs.getString("TAG_PDQ"));
				questionDTO.setRemovals(rs.getString("TAG_REMOVALS"));
				questionDTO.setPSNCards(rs.getString("TAG_PSN_CARDS"));
				questionDTO.setWindowDISP(rs.getString("TAG_WINDOW_DISP"));
				questionDTO.setMiscBranding(rs.getString("TAG_MISC_BRANDING"));
				questionDTO.setVRCase(rs.getString("TAG_VR_CASE"));
				questionDTO.setFixtureInstall(rs.getString("TAG_FIXTURE_INSTALL"));*/

			}
			while(rs.next())
			{
				if(questionDTO!=null && !questionDTO.equals(""))
					questionDTO.setLov(questionDTO.getLov()+";"+rs.getString("DESC"));
				else
					questionDTO.setLov(rs.getString("DESC"));
			}
			return questionDTO;
		} catch (SQLException e) {
			log.error("Got Exception while executing query : getQuestionDetails "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : getQuestionDetails "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> getQuestionDetails  ");
		return null;

	}


	@Override
	public void deleteQuestion(int questionId) throws DataAccessException {
		log.info(" Entering TemplateDAO ---> deleteQuestion ---> questionId ---> "+ questionId );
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
				int optionId = rs.getInt("option_id");
				int questionOptionId = rs.getInt("id");
				int result = 0;
				
				 sql = "SET FOREIGN_KEY_CHECKS=0";
				 pstmt = con.prepareStatement(sql);
				 result = pstmt.executeUpdate();
				
				
				query = (Query) getQueries().get("deleteQuestion3");
				 sql = query.getQuery();
				 pstmt = con.prepareStatement(sql);
				 pstmt.setInt(1, questionOptionId);
				 result = pstmt.executeUpdate();
				 
				 query = (Query) getQueries().get("deleteQuestion4");
				 sql = query.getQuery();
				// System.out.println("SQL Query: "+sql);
				 pstmt = con.prepareStatement(sql);
				 pstmt.setInt(1, questionId);
				 result = pstmt.executeUpdate();
				 
				 query = (Query) getQueries().get("deleteQuestion2");
				 sql = query.getQuery();
				 //System.out.println("SQL Query: "+sql);
				 pstmt = con.prepareStatement(sql);
				 pstmt.setInt(1, optionId);
				 result = pstmt.executeUpdate();
				 
				 query = (Query) getQueries().get("deleteQuestion5");
				 sql = query.getQuery();
				// System.out.println("SQL Query: "+sql);
				 pstmt = con.prepareStatement(sql);
				 pstmt.setInt(1, questionId);
				 result = pstmt.executeUpdate();
				 
				 sql = "SET FOREIGN_KEY_CHECKS=1";
				 //System.out.println("SQL Query: "+sql);
				 pstmt = con.prepareStatement(sql);
				 result =  pstmt.executeUpdate();
			}
			
			
		} catch (SQLException e) {
			log.error("Got Exception while executing query : deleteQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : deleteQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> deleteQuestion ");
	}


	@Override
	public void addQuestion(String surveyId,int templateId, QuestionDTO questionDTO, String type,int installId) throws DataAccessException 
	{
		log.info(" Entering TemplateDAO ---> addQuestion ---> surveyId ---> "+ surveyId + " templateId ---> " + templateId );
		Query query = (Query) getQueries().get("deleteQuestion1");
		String sql = query.getQuery();
		System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			TemplateDTO templateDTO = new TemplateDTO();
			templateDTO.setTemplateId(templateId+"");
			List<QuestionDTO> questionDTOs = new ArrayList<QuestionDTO>();
			questionDTOs.add(questionDTO);
			templateDTO.setQuestionList(questionDTOs);
			insertQuestions(con,surveyId, templateDTO,installId, "insert");
			
		} catch (Exception e) {
			log.error("Got Exception while executing query : addQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.info("Got Exception while closing the connection in : addQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
	
		log.info(" Exiting TemplateDAO ---> addQuestion ");	
	}


	@Override
	public void deleteunsavedQuestion(String unsavedQuestionIds, int templateId)
			throws DataAccessException {

		log.info(" Entering TemplateDAO ---> deleteunsavedQuestion ---> unsavedQuestionIds ---> "+ unsavedQuestionIds + " templateId ---> " + templateId );

		Query query = (Query) getQueries().get("deleteunsavedQuestion");
		String sql = query.getQuery();
		sql = sql.replace(":ids", unsavedQuestionIds);
	//	System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, templateId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				deleteQuestion(rs.getInt(1));
				
			}
		} catch (Exception e) {
			log.error("Got Exception while executing query : deleteunsavedQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : deleteunsavedQuestion "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> deleteunsavedQuestion ");
	}


	@Override
	public void updateTemplate(TemplateDTO templateDTO)
			throws DataAccessException {
		log.info(" Entering TemplateDAO ---> updateTemplate ---> Template ---> "+ templateDTO.getTemplateName());
		Query query = (Query) getQueries().get("updateTemplate");
		String sql = query.getQuery();
	//	System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, templateDTO.getTemplateName());
			pstmt.setInt(2, templateDTO.getPlatform());
			pstmt.setInt(3, templateDTO.getProductType());
			pstmt.setInt(4, templateDTO.getTitle());
			pstmt.setInt(5, templateDTO.getModel());
			pstmt.setInt(6, templateDTO.getDisplayFeature());
			pstmt.setInt(7, templateDTO.getDisplayArea());
			pstmt.setInt(8, templateDTO.getItem());
			pstmt.setInt(9, Integer.parseInt(templateDTO.getTemplateId()));
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			log.error("Got Exception while executing query : updateTemplate "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : updateTemplate "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> updateTemplate ");
	}


	@Override
	public void deleteTemplate(String templateIds) throws DataAccessException {
		log.info(" Entering TemplateDAO ---> deleteTemplate ---> templateIds ---> "+ templateIds);
		Query query = (Query) getQueries().get("deleteTemplate");
		String sql = query.getQuery();
		
		sql = sql.replace(":ids", templateIds);
	//	System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			if(templateIds!=null && !templateIds.equals(""))
			{
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				if(pstmt.executeUpdate()>0)
				{
					query = (Query) getQueries().get("deleteTemplate1");
					sql = query.getQuery();
					sql = sql.replace(":ids", templateIds);
					//System.out.println("SQL Query: "+sql);
					pstmt = con.prepareStatement(sql);
					pstmt.executeUpdate();
				}
			}
		} catch (SQLException e) {
			log.error("Got Exception while executing query : deleteTemplate "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : deleteTemplate "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> deleteTemplate ");
		
	}


	@Override
	public void updateQuestionOrder(String questionOrder, String type)
			throws DataAccessException {
		log.info(" Entering TemplateDAO ---> updateQuestionOrder ");
		String tableName = "";
		if(type.equals("survey"))
			tableName = "fks_survey_question_option";
		else
			tableName = "scea_es_template_question_option";
		Query query = (Query) getQueries().get("updateQuestionOrder");
		String sql = query.getQuery();
		//	System.out.println("SQL Query: now calling>>>>>>"+sql);
		sql = sql.replace(":table", tableName);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			if(questionOrder !=null && !questionOrder.equals(""))
			{
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				String question[] = questionOrder.split(",");
				for(String s : question)
				{
					StringTokenizer ss = new StringTokenizer(s,"_");
					pstmt.setInt(2, Integer.parseInt(ss.nextToken()));
					pstmt.setInt(1, Integer.parseInt(ss.nextToken()));
					pstmt.addBatch();
				}
				pstmt.executeBatch();
			}
		} catch (SQLException e) {
			log.error("Got Exception while executing query : updateQuestionOrder "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : updateQuestionOrder "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Exiting TemplateDAO ---> updateQuestionOrder ");

	}
	
	public List<String> getUsedSurveyName(int templateId) throws DataAccessException
	{
		log.info(" Entering TemplateDAO ---> getUsedSurveyName ---> templateIds ---> "+ templateId);
		Query query = (Query) getQueries().get("getUsedSurveyName");
		String sql = query.getQuery();
	//	System.out.println("SQL Query: "+sql);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		List<String> surveyList = new ArrayList<String>();
		try {

			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, templateId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				surveyList.add(rs.getString(1));
			}
		
		} catch (SQLException e) {
			log.error("Got Exception while executing query : getUsedSurveyName "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error("Got Exception while closing the connection in : getUsedSurveyName "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(" Entering TemplateDAO ---> getUsedSurveyName ");
		return surveyList;
	}
	

}
