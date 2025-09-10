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
		List<PeopleDTO> peopleDTOs  = (List<PeopleDTO>) respObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (PeopleDTO peopleDTO : peopleDTOs) {
                    JSONObject surveyJSON = new JSONObject();
                    surveyJSON.put("firstname", peopleDTO.getFirstName()==null?"":peopleDTO.getFirstName());
                    surveyJSON.put("lastname", peopleDTO.getLastName()==null?"":peopleDTO.getLastName());
                    surveyJSON.put("role", peopleDTO.getRole()==null?"":peopleDTO.getRole());
                    surveyJSON.put("territory", peopleDTO.getTerritory()==null?"":peopleDTO.getTerritory());
                    surveyJSON.put("country", peopleDTO.getCountry()==null?"":peopleDTO.getCountry());
                    surveyJSON.put("status", peopleDTO.getStatus()==null?"":peopleDTO.getStatus());
                    surveyJSON.put("id", peopleDTO.getId()==null?"":peopleDTO.getId());
                    surveyJSON.put("distmngr", peopleDTO.getDistMngr()==null?"":peopleDTO.getDistMngr());
                    jArray.add(surveyJSON);
                }
                jObject.put("peopleList", jArray);
                msg	=	jObject.toString();
                // System.out.println("getPeopleList.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}