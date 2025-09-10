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
		Map<String,ContentDTO> contentMap  = (Map<String,ContentDTO>) respObj; 
		JSONObject jObject = new JSONObject();
        try {
        	 	JSONArray jArray = new JSONArray();
                int i = 0; 
                for (String platform : contentMap.keySet()) {
                    JSONArray typeArray = new JSONArray();
                    JSONArray interActiveArray = new JSONArray();
                    JSONArray displayArray = new JSONArray();
                    
                    Map<String, List<String>> typeMap = contentMap.get(platform).getTypeMap();
                    for(String type : typeMap.keySet())
                    {
                    	List<String> itemList = typeMap.get(type);
                    	JSONArray itemArray = new JSONArray();
                    	for(String item : itemList)
                    	{
                    		JSONObject itemJson = new JSONObject();
                    		String[] itemSplit = item.split(":`:");
                    		if(itemSplit!=null)
                    		{
                    			itemJson.put("item", itemSplit[0]);
                    			if(itemSplit.length == 2)
                    				itemJson.put("title", itemSplit[1]);
                    		}
                            itemArray.add(itemJson);
                    	}
                    	JSONObject typeJson = new JSONObject();
                    	typeJson.put("type", type);
                    	typeJson.put("itemList", itemArray);
                		typeArray.add(typeJson);
                	}
                    
                    Map<String, Map<String,List<String>>> interactiveMap = contentMap.get(platform).getInterActiveMap();
                    for(String interactive : interactiveMap.keySet())
                    {
                    	Map<String, List<String>> displayFeatureMap = interactiveMap.get(interactive);
                    	JSONArray displayFeatureArray1 = new JSONArray();
                    	
                    	for(String displayFeature : displayFeatureMap.keySet())
                    	{
                    		List<String> itemsList = displayFeatureMap.get(displayFeature);
                    		JSONArray itemArray1 = new JSONArray();
                        	for(String item : itemsList)
                        	{
                        		JSONObject itemJson = new JSONObject();
                        		String[] itemSplit = item.split(":`:");
                        		if(itemSplit!=null)
                        		{
                        			itemJson.put("item", itemSplit[0]);
                        			if(itemSplit.length == 2)
                        				itemJson.put("title", itemSplit[1]);
                        		}
                                itemArray1.add(itemJson);
                        	}
                        	JSONObject displayFeatureObject = new JSONObject();
                        	displayFeatureObject.put("displayFeature", displayFeature);
                        	displayFeatureObject.put("itemList", itemArray1);
                        	displayFeatureArray1.add(displayFeatureObject);
                    	}
                    	JSONObject typeJson = new JSONObject();
                    	typeJson.put("interactive", interactive);
                    	typeJson.put("displayFeatureList", displayFeatureArray1);
                		interActiveArray.add(typeJson);
                	}
                    
                    Map<String, List<String>> displayMap = contentMap.get(platform).getInterDisplayMap();
                    for(String display : displayMap.keySet())
                    {
                    	List<String> itemList1 = displayMap.get(display);
                    	JSONArray itemArray1 = new JSONArray();
                    	for(String item : itemList1)
                    	{
                    		JSONObject itemJson = new JSONObject();
                    		String[] itemSplit = item.split(":`:");
                    		if(itemSplit!=null)
                    		{
                    			itemJson.put("item", itemSplit[0]);
                    			if(itemSplit.length == 2)
                    				itemJson.put("title", itemSplit[1]);
                    		}
                            itemArray1.add(itemJson);
                    	}
                    	JSONObject typeJson = new JSONObject();
                    	typeJson.put("display", display);
                    	typeJson.put("itemList", itemArray1);
                		displayArray.add(typeJson);
                	}
                    
                    
                    
                    JSONObject subPlatformObject = new JSONObject();
                    subPlatformObject.put("typeArray", typeArray);
                    subPlatformObject.put("interactiveArray", interActiveArray);
                    subPlatformObject.put("displayArray", displayArray);
                    subPlatformObject.put("platform", platform);
                   
                   jArray.add(subPlatformObject);
                }
                jObject.put("platforms", jArray);
                msg	=	jObject.toString();
               // System.out.println("surveyContent.jsp : " + msg);
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }

	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}