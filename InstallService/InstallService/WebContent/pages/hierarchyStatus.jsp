<%
	Boolean status =	(Boolean)request.getAttribute("status");	
	String statusMsg = "false";
	if(status)
	{
		statusMsg = "true";
	}
%>
{
	"success":true,
	"status":<%= status %>
}
