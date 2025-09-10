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
		List<TemplateDTO> templateDTOs  = (List<TemplateDTO>) respObj; 
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (TemplateDTO templateDTO : templateDTOs) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("templateName", (templateDTO.getTemplateName()==null)?"":templateDTO.getTemplateName());
                    surveyJSON.put("usedInSurvey", (Integer.parseInt(templateDTO.getUsedInSurvey())));
                    surveyJSON.put("id", (templateDTO.getTemplateId()==null)?"":templateDTO.getTemplateId());
                    surveyJSON.put("platform", (templateDTO.getPlatform()));
                    surveyJSON.put("product", (templateDTO.getProductType()));
                    surveyJSON.put("title", (templateDTO.getTitle()));
                    surveyJSON.put("model", (templateDTO.getModel()));
                    surveyJSON.put("displayFeature", (templateDTO.getDisplayFeature()));
                    surveyJSON.put("displayArea", (templateDTO.getDisplayArea()));
                    surveyJSON.put("item", (templateDTO.getItem()));
                   jArray.add(surveyJSON);
                }
                jObject.put("templateList", jArray);
                msg	=	jObject.toString();
                System.out.println("templateList.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}