<%
response.setContentType("application/json");

String boxResp		=	"";
String boxUserInfo	=	"";
String callbackUrl = (String) request.getAttribute("callbackUrl");
String boxAuthCode = (String) request.getAttribute("boxAuthCode");
if(request.getAttribute("boxResp") != "") {
	
	boxResp = (String) request.getAttribute("boxResp");
	
}else
{
	boxResp = "\"\"";
}

if(request.getAttribute("boxUserInfo") != "") {
	
	boxUserInfo = (String) request.getAttribute("boxUserInfo");
	
}else
{
	boxUserInfo = "\"\"";
}

%>
{
"success":true,
"URL":"<%=callbackUrl%>",
"BAC":"<%=boxAuthCode%>",
"boxUserInfo":"<%=boxUserInfo%>",
"boxResp":<%=boxResp%>
}