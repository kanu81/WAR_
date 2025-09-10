<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object respObj 			=	request.getAttribute("success");
	Object catList 			=	request.getAttribute("catList");
	Object titleList 			=	request.getAttribute("titleList");
	String userName 		=	(String)request.getAttribute("userName");
		
	String msg = "hello.....";
	if(respObj != null){
		List<String> roleList  = (List<String>) respObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (String role : roleList) {
                    JSONObject surveyJSON = new JSONObject();
                    String[] dms = role.split(":`:");
                    surveyJSON.put("name", (dms[0]));
                    surveyJSON.put("id", (dms[1]));
                    jArray.add(surveyJSON);
                }
                jObject.put("list", jArray);
                msg	=	jObject.toString();
                // System.out.println("getRoleList.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String empCat = "";
	if(catList != null){
		List<String> empTitleList  = (List<String>) catList;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (String role : empTitleList) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("name", (role));
                    surveyJSON.put("id", (role));
                    jArray.add(surveyJSON);
                }
                jObject.put("list", jArray);
                empCat	=	jObject.toString();
                // System.out.println("getCatList : " + empCat);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String empTitle = "";
	if(titleList != null){
		List<String> empCatList  = (List<String>) titleList;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (String role : empCatList) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("name", (role));
                    surveyJSON.put("id", (role));
                    jArray.add(surveyJSON);
                }
                jObject.put("list", jArray);
                empTitle	=	jObject.toString();
                // System.out.println("getCatList : " + empTitle);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>,
	"empCat":<%=empCat %>,
	"empTitle":<%=empTitle %>	
}