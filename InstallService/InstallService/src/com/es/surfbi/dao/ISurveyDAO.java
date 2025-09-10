package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

import com.es.surfbi.dto.ContentDTO;
import com.es.surfbi.dto.QuestionDTO;
import com.es.surfbi.dto.SurveyDTO;
import com.es.surfbi.exception.DataAccessException;

public interface ISurveyDAO {
	
	public List<SurveyDTO> getSurveyList(int installId, String surveyName, String activeStartDate, String activeEndDate,String status, String currentlyUsed, String questionLike, String createdStartDate, String createdEndDate,Integer projectId, String flag) throws DataAccessException;
	public List<String> getPlatforms(int installId) throws DataAccessException;
	public  Map<String, ContentDTO> getSurveyContent(int installId) throws DataAccessException;
	public  SurveyDTO getSurveyDetails(int surveyId) throws DataAccessException;
	public  int copySurvey(int surveyId,String createdBy, int installId) throws DataAccessException;
	public void deleteQuestion(int questionId) throws DataAccessException;
	public void deleteAllQuestion(String questionIds) throws DataAccessException;
	public void updateQuestion(QuestionDTO questionDTO, String type , String surveyId, String templateId, int installId) throws DataAccessException;
	public int insertSurvey(String surveyName, String surveyStartDate , String survetEndDate, String comments, String questionIds, String templateId,String dmCheck ,String createdBy, int installId) throws DataAccessException;
	public void updateSurvey(String surveyName, String status, String surveyStartDate , String survetEndDate, String comments, String questionIds, String templateId,String dmCheck, String createdBy, int installId, boolean checkStatus) throws DataAccessException;
	public String getSurveyQuestionIds(int surveyId) throws DataAccessException;
	public List<QuestionDTO> getQuestionDetails(String questionIds, Integer installId) throws DataAccessException ;
	public void deleteSurvey(String templateIds, int tenantId) throws DataAccessException;
	public void updateSurveyOptionEntry(int questionId, Connection con, String surveyId, int installId);
	
}
