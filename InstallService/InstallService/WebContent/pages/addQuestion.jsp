<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object respObj 			=	request.getAttribute("success");
	Object survyeId 		 = request.getAttribute("id");
	String userName 		=	(String)request.getAttribute("userName");
		
	String msg = "hello.....";
	if(respObj != null){
		List<QuestionDTO> questionDTOs  = (List<QuestionDTO>) respObj; 
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (QuestionDTO questionDTO : questionDTOs) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("question", (questionDTO.getQuestion()==null)?"":questionDTO.getQuestion());
                    surveyJSON.put("id", (questionDTO.getId()==null)?"":questionDTO.getId());
                    surveyJSON.put("visibility", (questionDTO.getVisiblity()==null)?"":questionDTO.getVisiblity());
                    surveyJSON.put("questionId", (questionDTO.getQuestionId()));
                    surveyJSON.put("responseType", (questionDTO.getResponseType()==null)?"":questionDTO.getResponseType());
                    surveyJSON.put("lov", (questionDTO.getLov()==null)?"":questionDTO.getLov());
                    surveyJSON.put("allowedImages", (questionDTO.getAllowedImages() ==null)?"":questionDTO.getAllowedImages());
                    surveyJSON.put("newQuestion", (questionDTO.getIsNewQuestion()));
                    surveyJSON.put("resolutionType", (questionDTO.getResolutionType()==null)?"":questionDTO.getResolutionType());
                    surveyJSON.put("isMandatory", (questionDTO.getIsMandatory()==null)?"":questionDTO.getIsMandatory());
                    surveyJSON.put("operationName", (questionDTO.getOperationName()==null)?"":questionDTO.getOperationName());

                    surveyJSON.put("reportingTag", (questionDTO.getReportingTag()==null)?"":questionDTO.getReportingTag());
                    surveyJSON.put("productTag", (questionDTO.getProductTag()==null)?"":questionDTO.getProductTag());

                    
                    
                	jArray.add(surveyJSON);
                }
                jObject.put("questionList", jArray);
                if(survyeId != null )
                	jObject.put("surveyId", (Integer) survyeId);
                
                msg	=	jObject.toString();
                // System.out.println("addQuestion.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}