<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object respObj 			=	request.getAttribute("success");
	String userName 		=	(String)request.getAttribute("userName");
		
	String msg = "hello.....";
	if(respObj != null){
		TemplateDTO templateDTO  = (TemplateDTO) respObj; 
		JSONObject jObject = new JSONObject();
        try {
        	 	jObject.put("templateId", templateDTO.getTemplateId()==null ?"":templateDTO.getTemplateId());
        	 	jObject.put("templateName", templateDTO.getTemplateName()==null ?"":templateDTO.getTemplateName());
        	 	jObject.put("platform", templateDTO.getPlatform());
        	 	jObject.put("product", templateDTO.getProductType());
        	 	jObject.put("title", templateDTO.getTitle());
        	 	jObject.put("model", templateDTO.getModel());
        	 	jObject.put("displayFeature", templateDTO.getDisplayFeature());
        	 	jObject.put("displayArea", templateDTO.getDisplayArea());
        	 	jObject.put("item", templateDTO.getItem());
        	 	//jObject.put("usedInSurvey", "Y");
                JSONArray jArray = new JSONArray();
                int i = 0; 
                int order = 0;
                for (QuestionDTO questionDTO : templateDTO.getQuestionList()) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("question", (questionDTO.getQuestion()==null)?"":questionDTO.getQuestion());
                    surveyJSON.put("id", (questionDTO.getId()==null)?"":questionDTO.getId());
                    surveyJSON.put("responseType", (questionDTO.getResponseType()==null)?"":questionDTO.getResponseType());
                    surveyJSON.put("isMandatory", (questionDTO.getIsMandatory()==null)?"":questionDTO.getIsMandatory());
                    surveyJSON.put("visiblity", (questionDTO.getVisiblity()==null)?"":questionDTO.getVisiblity());
                    surveyJSON.put("parentQuestion", (questionDTO.getParentQuestion()==null)?"":questionDTO.getParentQuestion());
                    surveyJSON.put("parentQuestionValue", (questionDTO.getParentQuestionValue()==null)?"":questionDTO.getParentQuestionValue());
                    surveyJSON.put("placement", (questionDTO.getPlacements()==null)?"":questionDTO.getPlacements());
                    surveyJSON.put("engaged", (questionDTO.getEngaged()==null)?"":questionDTO.getEngaged());
                    surveyJSON.put("content", (questionDTO.getContent()==null)?"":questionDTO.getContent());
                    surveyJSON.put("funded", (questionDTO.getFunded()==null)?"":questionDTO.getFunded());
                    surveyJSON.put("trained", (questionDTO.getTrained()==null)?"":questionDTO.getTrained());
                    surveyJSON.put("demos", (questionDTO.getDemos()==null)?"":questionDTO.getDemos());
                    surveyJSON.put("items", (questionDTO.getItems()==null)?"":questionDTO.getItems());
                    surveyJSON.put("lov", (questionDTO.getLov()==null)?"":questionDTO.getLov());
                    surveyJSON.put("questionId", (questionDTO.getQuestionId()));
                    surveyJSON.put("optionId", (questionDTO.getOptionId()));
                    surveyJSON.put("questionOptionId", (questionDTO.getQuestion_option_id()));
                    surveyJSON.put("status", (questionDTO.getStatus()));
                    surveyJSON.put("order", (order));
                    order++;
                	jArray.add(surveyJSON);
                }
                jObject.put("questionList", jArray);
                msg	=	jObject.toString();
                // System.out.println("editTemplate.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}