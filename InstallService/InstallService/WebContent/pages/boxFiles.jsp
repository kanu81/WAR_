<%
response.setContentType("application/json");

String boxResp		=	"";
if(request.getAttribute("boxResp") != "") {
	
	boxResp = (String) request.getAttribute("boxResp");
	
}else
{
	boxResp = "\"\"";
}

%>
{
"success":true,
"boxResp":<%=boxResp%>
}