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
		List<QuestionDTO> questionDTOs  = (List<QuestionDTO>) respObj; 
		JSONObject jObject = new JSONObject();
		JSONArray jsonArray = new JSONArray();
        try {
        		for(QuestionDTO questionDTO : questionDTOs)
        		{
        			JSONObject questionJsonObject = new JSONObject();
        			questionJsonObject.put("questionId", questionDTO.getQuestionId());
        			questionJsonObject.put("question", questionDTO.getQuestion());
        			questionJsonObject.put("visibility", (questionDTO.getVisiblity()==null)?"":questionDTO.getVisiblity());
        			questionJsonObject.put("responseType", (questionDTO.getResponseType()==null)?"":questionDTO.getResponseType());
        			questionJsonObject.put("lov", (questionDTO.getLov()==null)?"":questionDTO.getLov());
        			questionJsonObject.put("placement", (questionDTO.getPlacements()==null)?"":questionDTO.getPlacements());
        			questionJsonObject.put("engaged", (questionDTO.getEngaged()==null)?"":questionDTO.getEngaged());
        			questionJsonObject.put("content", (questionDTO.getContent()==null)?"":questionDTO.getContent());
        			questionJsonObject.put("funded", (questionDTO.getFunded()==null)?"":questionDTO.getFunded());
        			questionJsonObject.put("trained", (questionDTO.getTrained()==null)?"":questionDTO.getTrained());
        			questionJsonObject.put("demos", (questionDTO.getDemos()==null)?"":questionDTO.getDemos());
        			questionJsonObject.put("items", (questionDTO.getItems()==null)?"":questionDTO.getItems());
        			jsonArray.add(questionJsonObject);
        		}
        	 	jObject.put("questionList", jsonArray);
                msg	=	jObject.toString();
                // System.out.println("insertQuestionForSurvey.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}