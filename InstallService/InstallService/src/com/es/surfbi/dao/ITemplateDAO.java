package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;

import com.es.surfbi.dto.QuestionDTO;
import com.es.surfbi.dto.TemplateDTO;
import com.es.surfbi.exception.DataAccessException;

public interface ITemplateDAO {
	
	public List<TemplateDTO> getTemplateList(int installId, String templateName) throws DataAccessException;
	public void deleteTemplate(String templateIds) throws DataAccessException;
	public int insertTemplate(TemplateDTO templateDTO, int installId) throws DataAccessException;
	public void insertQuestions(Connection con, String surveyId, TemplateDTO templateDTO, int installId, String operation) throws DataAccessException;
	public void insertOptions(Connection con, QuestionDTO questionDTO, int installId) throws DataAccessException;
	public void insertQuestionOptions(Connection con, QuestionDTO templateDTO, Integer installId) throws DataAccessException;
	public void insertTemplateQuestions(String ids, String templateId, int installId) throws DataAccessException;
	public void updateParentQuestion(Connection con,TemplateDTO templateDTO) throws DataAccessException;
	public TemplateDTO getTemplateDetails(int templateId, Integer installId) throws DataAccessException;
	public QuestionDTO getQuestionDetails(int questionId, Integer installId) throws DataAccessException;
	public void deleteQuestion(int questionId) throws DataAccessException;
	public void addQuestion(String surveyId,int templateId, QuestionDTO questionDTO, String type,int installId)throws DataAccessException;
	public void deleteunsavedQuestion(String unsavedQuestionIds, int templateId)throws DataAccessException;
	public void updateTemplate(TemplateDTO templateDTO)throws DataAccessException;
	public void  updateQuestionOrder(String questionOrder,String type) throws DataAccessException;
	public List<String> getUsedSurveyName(int templateId) throws DataAccessException;
}
