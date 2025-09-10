<%
response.setContentType("application/json");

String boxUserName		=	(String)request.getAttribute("boxUserName");
//System.out.println("boxUserName"+ boxUserName);

%>
{
"success":true,
"boxUserName":"<%=boxUserName%>"
}