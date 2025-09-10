<%@page import="com.es.surfbi.util.ConnectionManager"%>
<%@page import="org.json.simple.JSONObject"%>
<%@page import="com.es.surfbi.mail.KloudGinAPI"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>
<%
	String workOrderId = "";
	String installId = "";
	String msg = "hello.....";
	String q = request.getParameter("q");
	String token = request.getParameter("token");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
		Statement smt = con.createStatement(); //Create Statement to interact
		ResultSet r = smt
				.executeQuery("select work_order_id, install_id from kg_one_time_url where token_id="
						+ "'" + token + "'");
		JSONObject jObject = new JSONObject();

		KloudGinAPI kgapi = new KloudGinAPI();
		while (r.next()) {
			workOrderId = r.getString("work_order_id");
			installId = r.getInt("install_id")+"";
			
			System.out.println(workOrderId);
		}
		System.out.println(workOrderId);
		System.out.println(con);
		jObject.put("result", kgapi.getAvailableSlots(installId, workOrderId, con));
		System.out.println(jObject);
		msg = jObject.toString();
		System.out.println("msg :" + msg);
		con.close();

	} catch (Exception e) {
		e.printStackTrace();
	}
%>
{
	"success":true,	
	"msg":<%= msg %>	
}