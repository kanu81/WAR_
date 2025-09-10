package com.es.surfbi.mail;

public class HTMLTemplate {
	
	public static String str = "<html>"+
					"<body>"+
					"<table style=\"margin: 5% 25% 5% 25%\"; border=\"0\" bgcolor=\"#4131eb\" cellpadding=\"15\" cellspacing=\"0\">"+
					"<tr><td>"+
					"<table width=\"100%\" border=\"0\" bgcolor=\"#b1daeb\" cellspacing=\"25\" cellpadding=\"5\">"+
					"<th style=\"text-align: left; font-size:40;\">New Appointment</th>"+
					"</table>"+
					""+
					"<table width=\"100%\" border=\"0\"  cellspacing=\"25\" cellpadding=\"5\" bgcolor=\"#FFFFFF\" style=\"font-size:28;\">"+
					"<tr><td >"+
					"The following appointment has been booked.."+
					" </td></tr>"+
					"<tr><td style=\"text-align: left;\">"+
					"For @name@ @emailId@ @phone@"+
					"</td></tr>"+
					""+
					"<tr><td>"+
					"At this address @address@"+
					"</td></tr>"+
					""+
					"<tr><td>"+
					"Notes: @notes@"+
					"</td></tr>"+
					"</table>"+
					""+
					"</td></tr>"+
					"</table>"+
					"</td></tr>"+
					"</table>"+
					"</html>"+
					"</body>";
						
;

public static String htmlContent = "<html>"+
		"<body>"+
		"<table width=\"70%\" style=\"margin: 5% 5% 5% 5%\"; border=\"0\" bgcolor=\"#4131eb\" cellpadding=\"15\" cellspacing=\"0\" >"+
		"<tr><td>"+
		"<table width=\"100%\" border=\"0\" bgcolor=\"#b1daeb\" cellspacing=\"25\" cellpadding=\"5\">"+
		"<th style=\"text-align: left; font-size:40;\"><font size=\"6\">Appointment Confirmation</font></th>"+
		"</table>"+
		""+
		"<font size=\"4\" ><table width=\"100%\" border=\"0\"  cellspacing=\"25\" cellpadding=\"5\" bgcolor=\"#FFFFFF\" style=\"font-size:28;\">"+
		"<tr><td >"+
		" <font size=\"5\">The following appointment has been booked!</font>"+
		" </td></tr>"+
		""+
		"<tr><td>Work Order#: @workOrder@</td></tr>"+
		"<tr><td>Activity: @activityType@</td></tr>"+
		"<tr><td>Appointment Date: @appointmentDate@</td></tr>"+
		"<tr><td>Appointment Time: @appointmentTime@</td></tr>"+
		"<tr><td>Contact Person: @contactPerson@</td></tr>"+
		"<tr><td>Customer Name: @name@</td></tr>"+
		"<tr><td>Site Address: @address@</td></tr>"+
		"<tr><td>Notes: @notes@</td></tr>"+
		"</table>"+
		""+
		"</td></tr>"+
		"</table></font>"+
		"</td></tr>"+
		"</table>"+
		"</body>"+
		"</html>";

}
