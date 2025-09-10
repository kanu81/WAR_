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
		QuestionDTO questionDTO  = (QuestionDTO) respObj; 
		JSONObject jObject = new JSONObject();
        try {
        	jObject.put("question", (questionDTO.getQuestion()==null)?"":questionDTO.getQuestion());
            jObject.put("id", (questionDTO.getId()==null)?"":questionDTO.getId());
            jObject.put("responseType", (questionDTO.getResponseType()==null)?"":questionDTO.getResponseType());
            jObject.put("isMandatory", (questionDTO.getIsMandatory()==null)?"":questionDTO.getIsMandatory());
            jObject.put("visiblity", (questionDTO.getVisiblity()==null)?"":questionDTO.getVisiblity());
            jObject.put("parentQuestion", (questionDTO.getParentQuestion()==null)?"":questionDTO.getParentQuestion());
            jObject.put("parentQuestionValue", (questionDTO.getParentQuestionValue()==null)?"":questionDTO.getParentQuestionValue());
            jObject.put("lov", (questionDTO.getLov()==null)?"":questionDTO.getLov());
            jObject.put("allowedImages", (questionDTO.getAllowedImages()==null)?"":questionDTO.getAllowedImages());
            jObject.put("questionId", (questionDTO.getQuestionId()));
            jObject.put("optionId", (questionDTO.getOptionId()));
            jObject.put("questionOptionId", (questionDTO.getQuestion_option_id()));
            jObject.put("resolutionType", (questionDTO.getResolutionType()==null)?"":questionDTO.getResolutionType());
            jObject.put("operationName", (questionDTO.getOperationName()==null)?"":questionDTO.getOperationName());
           
            jObject.put("reportingTag", (questionDTO.getReportingTag()==null)?"":questionDTO.getReportingTag());
            jObject.put("productTag", (questionDTO.getProductTag()==null)?"":questionDTO.getProductTag());
                msg	=	jObject.toString();
                // System.out.println("getQuestionDetails.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}