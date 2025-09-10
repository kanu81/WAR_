<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object projectTypeListObj =	request.getAttribute("projectTypeList");
	Integer projectId = (Integer)	request.getAttribute("projectId");
	Object projInfoObj =	request.getAttribute("createProjectDTO");
	
	String ProjectTypeList = null;
	if(projectTypeListObj != null){
		List<ProjectTypeDTO> projectTypeDTOs  = (List<ProjectTypeDTO>) projectTypeListObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(projectTypeDTOs.size() > 0)
                {
                	for (ProjectTypeDTO projectDTO : projectTypeDTOs) {
                        JSONObject projectJSON = new JSONObject();
                        projectJSON.put("cycleTypeId", (projectDTO.getProjectTypeId() == 0 )?"":projectDTO.getProjectTypeId());
                        projectJSON.put("cycleType", (projectDTO.getProjctType()==null )?"":projectDTO.getProjctType());
                        jArray.add(projectJSON);
                    }
                    jObject.put("projectTypeList", jArray);
                    ProjectTypeList	=	jObject.toString();	
                }
                
                // System.out.println("projectTypeList.jsp : " + ProjectTypeList);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
	String projectInfo = null;
	if(projInfoObj != null){
		CreateProjectDTO projectTypeDTO = (CreateProjectDTO) projInfoObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
	                JSONObject projectJSON = new JSONObject();
		                projectJSON.put("projectId", (projectTypeDTO.getProjectId() == 0 )?"":projectTypeDTO.getProjectId());
		                projectJSON.put("projectName", (projectTypeDTO.getProjectName()==null )?"":projectTypeDTO.getProjectName());
		                projectJSON.put("projectTypeId", (projectTypeDTO.getProjectTypeId() == 0 )?"":projectTypeDTO.getProjectTypeId());
		                projectJSON.put("startDate", (projectTypeDTO.getStartDate()==null )?"":projectTypeDTO.getStartDate());
		                projectJSON.put("endDate", (projectTypeDTO.getEndDate()==null )?"":projectTypeDTO.getEndDate());
		                projectJSON.put("startDate", (projectTypeDTO.getStartDate()==null )?"":projectTypeDTO.getStartDate());
		                projectJSON.put("regenerated", (projectTypeDTO.getRegenerated()==null )?"":projectTypeDTO.getRegenerated());
		                projectJSON.put("regeneratedTimes", (projectTypeDTO.getRegeneratedTimes()== 0 )?"":projectTypeDTO.getRegeneratedTimes());
		                projectJSON.put("instructions", (projectTypeDTO.getInstructions()== null )?"":projectTypeDTO.getInstructions());
		                projectJSON.put("boxUrl", (projectTypeDTO.getBoxUrl()== null )?"":projectTypeDTO.getBoxUrl());
		                projectJSON.put("estimatedCompletedTime", (projectTypeDTO.getEstimatedTimeCompleted()== 0 )?"":projectTypeDTO.getEstimatedTimeCompleted());
		                projectJSON.put("instructions", (projectTypeDTO.getInstructions()== null ) ?"":projectTypeDTO.getInstructions());
		                projectJSON.put("publicAccess", (projectTypeDTO.getPublicAccess()==null )?"":projectTypeDTO.getPublicAccess());
	                jArray.add(projectJSON);
                jObject.put("projInfo",jArray);
                projectInfo = jObject.toString();	
                // System.out.println("projectInfo.jsp : " + projectInfo);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
	
%>
{
	"success":true,	
	"projectTypeList":<%= ProjectTypeList %>,
	"projectId" : <%= projectId %>,
	"projInfo" : <%= projectInfo %>
	
}