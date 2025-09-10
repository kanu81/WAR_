<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	String imgs[]			=	{"db_icon_1.png", "db_icon_2.png", "db_icon_3.png", "db_icon_4.png", "db_icon_5.png","db_icon_6.png", "db_icon_7.png", "db_icon_8.png", "db_icon_9.png", "db_icon_10.png"};
	Object respObj 			=	request.getAttribute("dashboardDTOs");
	String userName 		=	(String)request.getAttribute("userName");
	String isBoxLoggedIn 	=	(String)request.getAttribute("isBoxLoggedIn");
	String enableBox 		= 	(String)request.getAttribute("enableBox");
	
	String msg = "hello.....";
	if(respObj != null){
		List<DashboardDTO> dashboardDTOs  = (List<DashboardDTO>) respObj;
		JSONObject jObject = new JSONObject();
        try {
                JSONArray jArray = new JSONArray();
                int i = 0; 
                for (DashboardDTO dashboardDTO : dashboardDTOs) {
                    JSONObject dashboardJSON = new JSONObject();
                    dashboardJSON.put("id", (dashboardDTO.getDashboardId()==null)?"":dashboardDTO.getDashboardId());
                    dashboardJSON.put("name", (dashboardDTO.getDashboardName()==null)?"":dashboardDTO.getDashboardName());
                     /* if(dashboardDTO.getDashboardImgName() != null && !dashboardDTO.getDashboardImgName().equalsIgnoreCase("")) {
                    	 dashboardJSON.put("imgName", (dashboardDTO.getDashboardImgName()==null)?"":dashboardDTO.getDashboardImgName());
                    }
                    else {  */
                    	dashboardJSON.put("imgName", imgs[i++%imgs.length]);                    		
                   	//}
                   /*  dashboardJSON.put("type", (dashboardDTO.getDashboardType()==null)?"":dashboardDTO.getDashboardType());
                    dashboardJSON.put("category", (dashboardDTO.getDashboardCategory()==null)?"":dashboardDTO.getDashboardCategory());
                    */ 
                   /*  if( dashboardDTO.getIsCustomStatusIndicator() != null && !dashboardDTO.getIsCustomStatusIndicator().equalsIgnoreCase("") && dashboardDTO.getIsCustomStatusIndicator().equalsIgnoreCase("Y"))  {
                    	dashboardJSON.put("isCustomStatusIndicator", (dashboardDTO.getIsCustomStatusIndicator()==null)?"":dashboardDTO.getIsCustomStatusIndicator());
                    	if(dashboardDTO.getCustomStatusIndicatorMap() != null && dashboardDTO.getCustomStatusIndicatorMap().size() > 0) {
                    		dashboardJSON.put("csiPageId", dashboardDTO.getCustomStatusIndicatorMap().get("csiPageId"));
                            dashboardJSON.put("csiReportId", dashboardDTO.getCustomStatusIndicatorMap().get("csiReportId"));
                            dashboardJSON.put("csiShowPopUp", dashboardDTO.getCustomStatusIndicatorMap().get("csiShowPopover"));
                    	}
                    } */
                    
                    ArrayList<PageDTO> dbLinkedPages	=	dashboardDTO.getLinkedPagesDTO();
                //    System.out.print("dbLinkedPages "+dbLinkedPages);
                    JSONArray pageArray = new JSONArray();
                    for(int j = 0; j < dbLinkedPages.size(); j++) {
                    	PageDTO pageDTO	=	dbLinkedPages.get(j);
                    	
                    	JSONObject pageJSON = new JSONObject();

                		pageJSON.put("pageId", (pageDTO.getPageId()==null)?"":pageDTO.getPageId());
                		pageJSON.put("pageName", (pageDTO.getPageName()==null)?"":pageDTO.getPageName());
                	
                		pageArray.add(pageJSON);
                	
                    }
                    dashboardJSON.put("dashboardPages", pageArray); 
                    jArray.add(dashboardJSON);
                }
                jObject.put("dashboards", jArray);
               /*  jObject.put("userName", userName);
                jObject.put("isBoxLoggedIn", isBoxLoggedIn);
                jObject.put("enableBox", enableBox);
                */
                msg	=	jObject.toString();
                // System.out.println("dashboards.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	,
	"userName":"<%= userName %>"
}