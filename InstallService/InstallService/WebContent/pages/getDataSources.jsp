<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object respObj 			=	request.getAttribute("datasources");
		
	String datasources = "hello.....";
	if(respObj != null){
		List<DataSourceDTO> roleList  = (List<DataSourceDTO>) respObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (DataSourceDTO role : roleList) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("name", role.getSourceString());
                    surveyJSON.put("type", role.getSourceType());
                    surveyJSON.put("id", role.getSourceId()+":`:"+role.getSourceType());
                    jArray.add(surveyJSON);
                }
                jObject.put("list", jArray);
                datasources	=	jObject.toString();
                // System.out.println("getRoleList.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	
%>
{
	"datasources":<%= datasources %>
		
}