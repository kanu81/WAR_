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
		PeopleDTO peopleDTO  = (PeopleDTO) respObj; 
		JSONObject jObject = new JSONObject();
        try {
        	jObject.put("firstname", (peopleDTO.getFirstName()==null)?"":peopleDTO.getFirstName());
            jObject.put("lastname", (peopleDTO.getLastName()==null)?"":peopleDTO.getLastName());
            jObject.put("employee", (peopleDTO.getEmployeeNo()==null)?"":peopleDTO.getEmployeeNo());
            jObject.put("role", (peopleDTO.getRole()==null)?"":peopleDTO.getRole());
            jObject.put("email", (peopleDTO.getEmail()==null)?"":peopleDTO.getEmail());
            jObject.put("ssoid", (peopleDTO.getSsoid()==null)?"":peopleDTO.getSsoid());
            jObject.put("startDate", (peopleDTO.getStartDate()==null)?"":peopleDTO.getStartDate());
            jObject.put("endDate", (peopleDTO.getEndDate()==null)?"":peopleDTO.getEndDate());
            jObject.put("reason", (peopleDTO.getReason()==null)?"":peopleDTO.getReason());
            jObject.put("territory", (peopleDTO.getTerritory()==null)?"":peopleDTO.getTerritory());
            jObject.put("psnid", (peopleDTO.getPsnid()==null)?"":peopleDTO.getPsnid());
            jObject.put("mensize", (peopleDTO.getMenSize()==null)?"":peopleDTO.getMenSize());
            jObject.put("womansize", (peopleDTO.getWomanSize()==null)?"":peopleDTO.getWomanSize());
            jObject.put("contactphone",(peopleDTO.getContact()==null)?"":peopleDTO.getContact());
            jObject.put("cellphone", (peopleDTO.getCellNo()==null)?"":peopleDTO.getCellNo());
            jObject.put("voicemail", (peopleDTO.getVoiceMail()==null)?"":peopleDTO.getVoiceMail());
            jObject.put("address", (peopleDTO.getAddress()==null)?"":peopleDTO.getAddress());
            jObject.put("address2", (peopleDTO.getAddress2()==null)?"":peopleDTO.getAddress2());
            jObject.put("city", (peopleDTO.getCity()==null)?"":peopleDTO.getCity());
            jObject.put("zipcode", (peopleDTO.getZipCode()==null)?"":peopleDTO.getZipCode());
            jObject.put("country", (peopleDTO.getCountry()==null)?"":peopleDTO.getCountry());
            jObject.put("statprov", (peopleDTO.getState()==null)?"":peopleDTO.getState());
            jObject.put("stateAbrr", (peopleDTO.getStateAbrr()==null)?"":peopleDTO.getStateAbrr());
            jObject.put("terrname", (peopleDTO.getTerritoryName()==null)?"":peopleDTO.getTerritoryName());
            jObject.put("title", (peopleDTO.getTitle()==null)?"":peopleDTO.getTitle());
            jObject.put("status", (peopleDTO.getStatus()==null)?"":peopleDTO.getStatus());
            jObject.put("filename", (peopleDTO.getFileName()==null)?"":peopleDTO.getFileName());
            jObject.put("distmngr", (peopleDTO.getDistMngr()==null)?"":peopleDTO.getDistMngr());
            jObject.put("nationalmngr", (peopleDTO.getNationalMngr()==null)?"":peopleDTO.getNationalMngr());
            jObject.put("updateddate", (peopleDTO.getUpdatedDate()==null)?"":peopleDTO.getUpdatedDate());
            jObject.put("createdby", (peopleDTO.getCreatedBy()==null)?"":peopleDTO.getCreatedBy());
            jObject.put("nofostores", (peopleDTO.getNoOfStore()==null)?"":peopleDTO.getNoOfStore());
            jObject.put("stateterr", (peopleDTO.getStateTerr()==null)?"":peopleDTO.getStateTerr());
            jObject.put("title", (peopleDTO.getTitle()==null)?"":peopleDTO.getTitle());
            jObject.put("category", (peopleDTO.getCategory()==null)?"":peopleDTO.getCategory());
            jObject.put("roleName", (peopleDTO.getRoleName()==null)?"":peopleDTO.getRoleName());
            jObject.put("day", (peopleDTO.getDay()==0)?"":peopleDTO.getDay());
            jObject.put("month", (peopleDTO.getMonth()==null)?"":peopleDTO.getMonth());
            jObject.put("authType", (peopleDTO.getAuthType()==null)?"":peopleDTO.getAuthType());
            jObject.put("password", (peopleDTO.getPassword()==null)?"":peopleDTO.getPassword());
            jObject.put("sourceId", (peopleDTO.getSourceId()==null)?"":peopleDTO.getSourceId());
            
            String roles = "";
            List<RoleDTO> roleDTOs = peopleDTO.getRoleDTOs();
            if(roleDTOs != null && roleDTOs.size() > 0)
            {
            	for(RoleDTO dto : roleDTOs)
            	{	
            		if("".equalsIgnoreCase(roles)) {
            			roles = dto.getRoleName();
            		}else {
            			roles += ","+dto.getRoleName();
            		}
            	}
            }
            jObject.put("roles", roles);
            
            msg	=	jObject.toString();
            
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}