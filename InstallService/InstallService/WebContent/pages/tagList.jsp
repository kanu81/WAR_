<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
Object tagTableObj =	request.getAttribute("tagTable");
System.out.println(tagTableObj);

String tagTable = null;
	if(tagTableObj != null){
		List<TagDTO> tagDTOs  = (List<TagDTO>) tagTableObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(tagDTOs.size() > 0)
                {
                	for (TagDTO tagDTO : tagDTOs) {
                        JSONObject storeJSON = new JSONObject();
                        storeJSON.put("id", (tagDTO.getTagId() == 0 )?"":tagDTO.getTagId());
                        storeJSON.put("tagName", (tagDTO.getTagName() == null )?"":tagDTO.getTagName());
                        storeJSON.put("creationDate", (tagDTO.getCreationDate() == null )?"":tagDTO.getCreationDate());
                        storeJSON.put("tagType", (tagDTO.getTagType() == null )?"":tagDTO.getTagType());
                        storeJSON.put("isVisible", (tagDTO.getIsVisible() == null )?"":tagDTO.getIsVisible());
                        jArray.add(storeJSON);
                    }
                    jObject.put("tagTable", jArray);
                    tagTable	=	jObject.toString();	
                    System.out.println("tagTable.jsp : " + tagTable);
                }
                
             //   // System.out.println("merchantTable.jsp : " + merchantTable);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"tagTable":<%= tagTable %>	
}