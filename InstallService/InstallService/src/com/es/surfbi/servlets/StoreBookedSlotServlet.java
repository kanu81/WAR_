package com.es.surfbi.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.es.surfbi.documents.ContactsDocument;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.mail.HTMLTemplate;
import com.es.surfbi.mail.KloudGinAPI;
import com.es.surfbi.mail.MYSQLOperation;
import com.es.surfbi.mail.OneTimeURLDTO;
import com.es.surfbi.mail.UserDTO;
import com.es.surfbi.mail.WebEmailService;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.fcs.surfbi.generic.ws.client.dto.Request;


/**
 * Servlet implementation class StoreBookedSlotServlet
 */
public class StoreBookedSlotServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(StoreBookedSlotServlet.class.getName());

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public StoreBookedSlotServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Boolean exp = false;
		try {

		log.info("Saving requested slot...:"+request.getParameterMap().toString());

		String token = request.getParameter("token");
		String date = request.getParameter("scheduledDate"); // 08-20-2019 08:30AM-09:00AM Tuesday  08-20-2019 08:30AM Tuesday
		String note = request.getParameter("noteAdded");
		String tenantName = request.getParameter("tenantName");
		log.info(">> TENANT" + tenantName);
		MYSQLOperation mysqlOperation = new MYSQLOperation();

		WebEmailService es = new WebEmailService();
		String htmlContent = HTMLTemplate.htmlContent;

		Connection con = null;
		String woId = "";
		List<OneTimeURLDTO> list = null;
		try {
			con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
			mysqlOperation.updateOneTimeURLDataFromCustomer(con, token, date, note);
			
			list = mysqlOperation.getOneTimeURLData(con, token);
			if(list!=null && list.size()>0){
				woId = list.get(0).getWoID();
			}
		} catch (DataAccessException e) {
			log.error(e.getMessage());
			e.printStackTrace();
		}  
		finally {
			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					log.error(e.getMessage());
					e.printStackTrace();
				}
			}
		}
		String[] dateParse = date.split(" "); // 08-02-2019 12:00PM-01:00PM Friday
		Request requestPost = new Request();

		DateFormat originalFormat = new SimpleDateFormat("MM-dd-yyyy");
		DateFormat targetFormat = new SimpleDateFormat("dd-MMM-yyyy");
		Date date2 = null;
		String installStartTimeFormatted = "";
		String installEndTimeFormatted = "";
		try {
			date2 = originalFormat.parse(dateParse[0]);

			if(dateParse[1]!=null && !dateParse[1].isEmpty()) {
				String startTime = dateParse[1].split("-")[0]; //12:00PM-01:00PM   08-03-2019 03:00PM-04:00PM Saturday
				String endTime = dateParse[1].split("-")[1];
				if(startTime!=null) {
					Integer hour = Integer.valueOf(startTime.split(":")[0]);
					if(startTime.contains("PM") || startTime.contains("pm")) {
						if(hour !=null && hour ==12)
							installStartTimeFormatted = startTime.split("PM")[0]+" PM";
						else
							installStartTimeFormatted = startTime.split("PM")[0]+" PM";
			    	 } else {
			    		 installStartTimeFormatted = startTime.split("AM")[0]+" AM";
			    	 }
				}

				if(endTime!=null) {
					Integer hour = Integer.valueOf(endTime.split(":")[0]);
					if(endTime.contains("PM") || endTime.contains("pm")) {
						if(hour !=null && hour ==12)
							installEndTimeFormatted = endTime.split("PM")[0]+" PM";
						else
							installEndTimeFormatted = endTime.split("PM")[0]+" PM";
			    	 } else {
			    		 installEndTimeFormatted = endTime.split("AM")[0]+" AM";
			    	 }
				}
			}
		} catch (ParseException e) {
			log.error(e.getMessage());
			e.printStackTrace();
		}
		String formattedDate = targetFormat.format(date2);

		requestPost.setParameter("date", formattedDate); // "11:00:00 to 12:00:00"
		requestPost.setParameter("slot", dateParse[1].replace("AM", ":00").replace("PM", ":00").replace("-", " to "));
		requestPost.setParameter("logicalPriority", "P2");
		requestPost.setParameter("workOrderId", woId);
		requestPost.setParameter("InstallDateNotes", note);
		requestPost.setParameter("installStartTime", installStartTimeFormatted);
		requestPost.setParameter("installEndTime", installEndTimeFormatted);
		log.info("Updating workorder with the booked slot information."+requestPost.getParameters());

		KloudGinAPI kgApi = new KloudGinAPI();
		kgApi.saveSlotOnWorkorderUpdate(tenantName, con, requestPost);

		String emailId = "";
		if (list.size() > 0) {
			ContactsDocument contact = kgApi.getContacts(list.get(0).getContactId(), tenantName);
			
			emailId = list.get(0).getEmailId();
			System.out.println("emailId---------------"+emailId);
			htmlContent = htmlContent.replace("@name@", list.get(0).getName());
//			htmlContent = htmlContent.replace("@emailId@", list.get(0).getEmailId());
			htmlContent = htmlContent.replace("@contactPerson@", contact!=null ? contact.firstName+" "+contact.lastName : "");
			if(list.get(0).getRequestedDate() != null && !list.get(0).getRequestedDate().isEmpty()) {
				String reqDate =list.get(0).getRequestedDate().trim(); //08-20-2019 08:30AM-09:00AM Tuesday
				String requestedate = "";
				String[] reqDateArr = reqDate.split(" ");
				if(reqDateArr != null && reqDateArr.length>=2) {
					requestedate = reqDateArr[0];
					htmlContent = htmlContent.replace("@appointmentDate@", requestedate);
					htmlContent = htmlContent.replace("@appointmentTime@", reqDateArr[1].split("-")[0]);
				}
			}
			htmlContent = htmlContent.replace("@address@", list.get(0).getAddress());
			htmlContent = htmlContent.replace("@workOrder@", list.get(0).getSourceWorkOrderId());
			htmlContent = htmlContent.replace("@activityType@", list.get(0).getSourceWorkOrderType());
			htmlContent = htmlContent.replace("@notes@", list.get(0).getNotes());	
		}
		
		// sending the email to customer email
		if(emailId!=null && !emailId.isEmpty()){
			es.sendEmail(htmlContent, emailId, "Your appointment has been confirmed");
			log.info("Thank you mail has been sent to:."+emailId);
		}else{
			log.info( "**************Unable to Send the Email Notification to customer");
		}

		Set<String> phoneNumList = new HashSet<>();
		if(list.get(0).getCustomerPhone() !=null && !list.get(0).getCustomerPhone().isEmpty()) {
			String phoneNumber = list.get(0).getCustomerPhone();
				if(!phoneNumber.contains("+"))
					phoneNumber = "+"+phoneNumber;
				phoneNumList.add(phoneNumber);
				boolean responseSMS = es.sendSMSAlert(phoneNumList, "Your appointment has been confirmed"
						+ " \n "+list.get(0).getName()+" \n"+emailId+"\n"+list.get(0).getRequestedDate()+"\n"+list.get(0).getAddress()+"\n"+list.get(0).getNotes() , "Green Light Install-schedule");
				log.info("Response from sendSMSAlertOn schedule: " + responseSMS);
		}
		}catch(Exception e) {
			e.printStackTrace();
			response.setStatus(500);
			response.setContentType("application/json");

			PrintWriter writer = response.getWriter();
			writer.append("{\"msg\" : \"Failed\"}");
			writer.flush();
			exp = true;
		}

		if(!exp) {
			response.setStatus(200);
			response.setContentType("application/json");

			PrintWriter writer = response.getWriter();
			writer.append("{\"msg\" : \"Success\"}");
			writer.flush();
		}

	}

}
