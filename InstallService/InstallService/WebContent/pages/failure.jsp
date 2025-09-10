<%
	Object msgObj = request.getAttribute("msg");
	String msg = "";
	if(msgObj != null){
		msg = (String) msgObj;
	}
%>
{
	"success":false,
	<%if(msg != null){ %>
		"msg":"<%=msg.replaceAll("\"", "\\\\\"").replaceAll("\r\n", "\n").replaceAll("\r", "\n").replaceAll("\n", "\\\\n")%>"
	<%}else{%>
	"msg":"<%=msg%>"
	<%}%>
}