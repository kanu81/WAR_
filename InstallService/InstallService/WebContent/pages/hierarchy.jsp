<%@ page import="com.es.surfbi.dto.*" %>
<%@ page import="java.util.*" %>
<%@ page import="net.sf.json.JSONObject" %>
<%@ page import="net.sf.json.JSONArray" %>
<%@ page import="net.sf.json.JSONException" %>

<%
	Object productListObj =	request.getAttribute("productList");
	Object interactiveListObj =	request.getAttribute("interactiveList");
	Object promoListObj =	request.getAttribute("promoList");
	
	String productList = "";	
	if(productListObj != null){
		List<ProductDTO> productDTOs  = (List<ProductDTO>) productListObj; 
		//JSONObject jObject = new JSONObject();
        try {
        		JSONObject jObject = new JSONObject();
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(productDTOs.size() > 0)
                {
                	for (ProductDTO productDTO : productDTOs) {
                        JSONObject productJSON = new JSONObject();
                        productJSON.put("platform", (productDTO.getPlatform() == null )?"":productDTO.getPlatform());
                        productJSON.put("type", (productDTO.getType()==null )?"":productDTO.getType());
                        productJSON.put("item", (productDTO.getItem()==null )?"":productDTO.getItem());
                        productJSON.put("title", (productDTO.getTitle()==null )?"":productDTO.getTitle());
                       
                       jArray.add(productJSON);
                    }
                    //jObject.put("productList", jArray);
                    //productList	=	jObject.toString();	
                }
                jObject.put("productList", jArray);
                productList	=	jObject.toString();	
                // System.out.println("hierarchy.jsp : " + productList);
                
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String interactiveList = "";
	if(interactiveListObj != null){
		List<InteractiveDTO> interactiveDTOs  = (List<InteractiveDTO>) interactiveListObj;
		//JSONObject jObject = new JSONObject();
        try {
        		JSONObject jObject = new JSONObject();
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(interactiveDTOs.size() > 0)
                {
                	for (InteractiveDTO interactiveDTO : interactiveDTOs) {
                        JSONObject productJSON = new JSONObject();
                        productJSON.put("platform", (interactiveDTO.getPlatform() == null )?"":interactiveDTO.getPlatform());
                        productJSON.put("model", (interactiveDTO.getModel()==null )?"":interactiveDTO.getModel());
                        productJSON.put("displayFeature", (interactiveDTO.getDisplyFeature()==null )?"":interactiveDTO.getDisplyFeature());
                        productJSON.put("item", (interactiveDTO.getItem()==null )?"":interactiveDTO.getItem());
                        productJSON.put("title", (interactiveDTO.getTitle()==null )?"":interactiveDTO.getTitle());
                       
                       jArray.add(productJSON);
                    }
                    //jObject.put("interactiveList", jArray);
                    //interactiveList	=	jObject.toString();	
                }
                jObject.put("interactiveList", jArray);
                interactiveList	=	jObject.toString();	
                // System.out.println("hierarchy.jsp : " + interactiveList);
                
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
	
	String promoList = "";
	if(promoListObj != null){
		List<PromoDTO> promoDTOs  = (List<PromoDTO>) promoListObj;
		//JSONObject jObject = new JSONObject();
        try {
        		JSONObject jObject = new JSONObject();
                JSONArray jArray = new JSONArray();
                int i = 0; 
                if(promoDTOs.size() > 0)
                {
                	for (PromoDTO promoDTO : promoDTOs) {
                        JSONObject productJSON = new JSONObject();
                        productJSON.put("platform", (promoDTO.getPlatform() == null )?"":promoDTO.getPlatform());
                        productJSON.put("displyArea", (promoDTO.getDisplyArea()==null )?"":promoDTO.getDisplyArea());
                        productJSON.put("item", (promoDTO.getItem()==null )?"":promoDTO.getItem());
                        productJSON.put("title", (promoDTO.getTitle()==null )?"":promoDTO.getTitle());
                       
                       jArray.add(promoDTO);
                    }
                    //jObject.put("promoList", jArray);
                    //promoList =	jObject.toString();	
                }
                jObject.put("promoList", jArray);
                promoList =	jObject.toString();
                // System.out.println("hierarchy.jsp : " + promoList);
                
        } catch (JSONException jse) {
            //jse.printStacktrace();
        }
	}
%>
{
	"success":true,
	<%
		if(productList != null && productList.length() > 0)
		{
	%>
	"productList":<%= productList %>	
	<%
		}
	%>
	<%
		if(interactiveList != null && interactiveList.length() > 0)
		{
	%>
	"interactiveList":<%= interactiveList %>	
	<%
		}
	%>
	<%
		if(promoList != null && promoList.length() > 0)
		{
	%>
	"promoList":<%= promoList %>	
	<%
		}
	%>
	
}
	