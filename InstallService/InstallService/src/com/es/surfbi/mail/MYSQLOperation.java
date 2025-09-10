package com.es.surfbi.mail;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.joda.time.LocalTime;


import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.exception.ErrorCode;
import com.es.surfbi.util.ISODate;
import com.sun.mail.iap.ConnectionException;
import com.surfbi.util.SurfBIUtil;




public class MYSQLOperation {
	private static final Logger mLogger = LoggerFactory.getLogger(MYSQLOperation.class.getName());
	static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
	//static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
//	static final String DB_URL = "jdbc:mysql://c-uat-dev.ct4dtkgum6qd.us-west-2.rds.amazonaws.com:3306/KG_CUSTOMER_GREENLIGHT";
	static final String DB_URL = DataAccessFactory.instance().getProperty("SQL_URL");
	
//		static final String USER = "devuser";
//	   static final String PASS = "Kl@udG!n";
		static final String USER = DataAccessFactory.instance().getProperty("SQL_USER_NAME");
	   static final String PASS = DataAccessFactory.instance().getProperty("SQL_PASSWORD");
	
	/*
	   static final String USER = "kgadmin"; 
	   static final String PASS = "c55RkA9l";*/
	   
	public List<OneTimeURLDTO> getOneTimeURLData(Connection con , String token){
		
		mLogger.info(">>getOneTimeURLData");
		//Connection con = null; 
		//conManager.getConnection(url, username, password)
		//OneTimeURLDTO otURLDTO = new OneTimeURLDTO();
		
		List<OneTimeURLDTO> masterConditionsList = new ArrayList<>();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		//Connection con = null;
		//Statement stmt = null;
		try {
			//con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 mLogger.info("Connecting to database...");
		    //  con = DriverManager.getConnection(DB_URL,USER,PASS);
			//Query query = (Query) getQueries().get("getMasterConditionsDashboardAndPage");
			String reportQuery = "select * from kg_one_time_url where token_id =? ";
			pstmt = con.prepareStatement(reportQuery);
			System.out.println("pstmt ---"+pstmt);
			pstmt.setString(1, token);
			System.out.println("pstmt ---"+token);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				OneTimeURLDTO masterCondition = new OneTimeURLDTO();
				masterCondition.setEmailId(rs.getString("email_id"));
				masterCondition.setWoID(rs.getString("work_order_id"));
				masterCondition.setContactId(rs.getString("contact_id"));
				masterCondition.setExpiryDuration(rs.getInt("expiry_duration"));
				masterCondition.setIsLinkUsed(rs.getString("is_link_used"));
				Long test = rs.getDate("mail_sent_time").getTime();
//				System.out.println(test);
				Calendar cal = Calendar.getInstance();
				//Timestamp timeStamp = rs.getTimestamp("mail_sent_time", cal);
				Long timeStamp2 = rs.getTimestamp("mail_sent_time").getTime();
				masterCondition.setMailSentTime(String.valueOf(timeStamp2));
				masterCondition.setOperatingAreaWO(rs.getString("work_order_operating_area"));
				masterCondition.setOrgId(rs.getInt("install_id"));
				masterCondition.setRegionWO(rs.getString("work_order_region"));
				masterCondition.setRequestedDate(rs.getString("requested_date"));
				masterCondition.setSlotTimeZone(rs.getString("slot_time_zone"));
				masterCondition.setSourceWorkOrderId(rs.getString("source_work_order_id"));
				masterCondition.setSourceWorkOrderType(rs.getString("source_work_order_type"));
				masterCondition.setSubmissionDate(rs.getString("submission_date"));
				masterCondition.setToken(rs.getString("token_id"));
				Long timeStamp3 = rs.getTimestamp("token_expiry_time").getTime();
				masterCondition.setTokenExpiryTime(String.valueOf(timeStamp3));
				
				masterCondition.setNotes(rs.getString("customer_booking_notes"));
				masterCondition.setAddress(rs.getString("customer_address"));
				masterCondition.setName(rs.getString("customer_name"));
				masterCondition.setWorOrderStatus(rs.getString("work_order_status"));
				masterCondition.setCustomerPhone(rs.getString("customer_phone"));
				masterConditionsList.add(masterCondition);
			}
		} catch (SQLException e) {
			mLogger.error("Unable to execute the query - getOneTimeURLData", e);
			try {
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
			} catch (DataAccessException e1) {
				e1.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			mLogger.error("Unable to execute the query  - getOneTimeURLData", e);
			e.printStackTrace();
		}  finally {
			try {
				//ConnectionManager.instance().cleanUp(rs, pstmt, null);
				if(rs != null){
					rs.close();
				}
				if(pstmt != null){
					pstmt.close();
				}
				if(con != null){
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				mLogger.error("Unable to execute the query - getOneTimeURLData", e);
				e.printStackTrace();
			}
		}
		
		mLogger.info("<<getOneTimeURLData");
		return masterConditionsList;

		
		//return otURLDTO;
		
	}
	/*private static void testGetMethod(){
		
		MYSQLOperation mysqlOperation = new MYSQLOperation();
		List<OneTimeURLDTO> list =  new ArrayList<>();
		Connection con = null;
		list = mysqlOperation.getOneTimeURLData(con, "QmWVOO");
		//System.out.println(mysqlOperation.getOneTimeURLData());
		for(OneTimeURLDTO oneTimeUrl: list  ){
			System.out.println(oneTimeUrl.getEmailId());
			
			System.out.println(oneTimeUrl.getEmailId());
			System.out.println(oneTimeUrl.getWoID());
			System.out.println(oneTimeUrl.getExpiryDuration());
			System.out.println(oneTimeUrl.getIsLinkUsed());
			System.out.println(oneTimeUrl.getMailSentTime());
			System.out.println(oneTimeUrl.getOperatingAreaWO());
			System.out.println(oneTimeUrl.getOrgId());
			System.out.println(oneTimeUrl.getRegionWO());
			System.out.println(oneTimeUrl.getRequestedDate());
			System.out.println(oneTimeUrl.getSlotTimeZone());
			System.out.println(oneTimeUrl.getSourceWorkOrderId());
			System.out.println(oneTimeUrl.getSourceWorkOrderType());
			System.out.println(oneTimeUrl.getSubmissionDate());
			System.out.println(oneTimeUrl.getToken());
			System.out.println(oneTimeUrl.getTokenExpiryTime());
		}
		
		
	}*/
	//update
	
	/*public boolean updateOneTimeURLData(OneTimeURLDTO data) {
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Connecting to database...");
			con = DriverManager.getConnection(DB_URL, USER, PASS);
			// Query query = (Query)
			// getQueries().get("getMasterConditionsDashboardAndPage");
			String reportQuery = "UPDATE surfbi_oneTimeURL SET "  + "emailId = ?, " + "isLinkUsed =?,"

					+ "woID= ?," + "mailSentTime= ?,"

					+ "tokenExpiryTime= ?," + "expiryDuration= ?," + "regionWO= ?," + "operatingAreaWO= ?,"
					+ "submissionDate= ?," + "requestedDate= ?," + "orgId= ?," + "sourceWorkOrderType= ?,"
					+ "sourceWorkOrderId= ?," + "slotTimeZone = ?"

					+ "  where token =? ";

			pstmt = con.prepareStatement(reportQuery);
			pstmt.setString(1, "QmWVOO");
			pstmt.setBoolean(2, false);
			pstmt.setString(3, "QmWVOO");
			pstmt.setString(4, null);
			pstmt.setString(5, "QmWVOO");
			pstmt.setInt(6, 8);
			pstmt.setString(7, "QmWVOO");
			pstmt.setString(8, "QmWVOO");
			pstmt.setString(9, "QmWVOO");
			pstmt.setString(10, "QmWVOO");
			pstmt.setInt(11, 10);
			pstmt.setString(12, "QmWVOO");
			pstmt.setInt(13, 888);
			pstmt.setString(14, "QmWVOO");
			pstmt.setString(15, "QmWVOO");
			
			
			int count = pstmt.executeUpdate();
			boolean result = false;
			if (count > 0) {
				result = true;
			} else {
				result = false;
			}
		} catch (SQLException e) {
			TenantLogger.error(new Integer("67").toString(),
					"Unable to execute the query - getMasterConditionsDashboardPage", e);
			try {
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
			} catch (DataAccessException e1) {
				e1.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				// ConnectionManager.instance().cleanUp(rs, pstmt, null);
				if (rs != null) {
					rs.close();
				}
				if (pstmt != null) {
					pstmt.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return true;

	}*/
	//post
	//public boolean addOneTimeURLData(String date,boolean bol){
	/*
		
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Connecting to database...");
			con = DriverManager.getConnection(DB_URL, USER, PASS);
			// Query query = (Query)
			// getQueries().get("getMasterConditionsDashboardAndPage");
			String reportQuery = "insert into  surfbi_oneTimeURL ( "   + "emailId , " + "isLinkUsed,"

					+ "woID," + "mailSentTime,"

					+ "tokenExpiryTime," + "expiryDuration," + "regionWO," + "operatingAreaWO,"
					+ "submissionDate," + "requestedDate," + "orgId," + "sourceWorkOrderType,"
					+ "sourceWorkOrderId," +  "token,"+"slotTimeZone)"
					+"VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

			pstmt = con.prepareStatement(reportQuery);
			pstmt.setString(1, "QmWVOR");
			pstmt.setBoolean(2, false);
			pstmt.setString(3, "QmWVOO");
			pstmt.setString(4, null);
			pstmt.setString(5, "QmWVOO");
			pstmt.setInt(6, 8);
			pstmt.setString(7, "QmWVOO");
			pstmt.setString(8, "QmWVOO");
			pstmt.setString(9, "QmWVOO");
			pstmt.setString(10, "QmWVOO");
			pstmt.setInt(11, 10);
			pstmt.setString(12, "QmWVOO");
			pstmt.setInt(13, 888);
			pstmt.setString(14, "OWTPZ");
			pstmt.setString(15, "QmWVOO");
			
			
			int count = pstmt.executeUpdate();
			boolean result = false;
			if (count > 0) {
				result = true;
			} else {
				result = false;
			}
		} catch (SQLException e) {
			TenantLogger.error(new Integer("67").toString(),
					"Unable to execute the query - getMasterConditionsDashboardPage", e);
			try {
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
			} catch (DataAccessException e1) {
				e1.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				// ConnectionManager.instance().cleanUp(rs, pstmt, null);
				if (rs != null) {
					rs.close();
				}
				if (pstmt != null) {
					pstmt.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return true;

	*/
	//}
	
	
	
public boolean addOneTimeURLDataFromWO( String token, String emailId, String woId, boolean isLinkused, String mailSentTime, String tokenExpiryTime, int expiryDuration, String regionWO, String operatingAreaWO, int orgId, String sourceWorkorderType, String sourceWorkOrderId ){
		mLogger.info(">>addOneTimeURLDataFromWO");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			mLogger.info("Connecting to database...");
			con = DriverManager.getConnection(DB_URL, USER,SurfBIUtil.decrypt( PASS));
			// Query query = (Query)
			// getQueries().get("getMasterConditionsDashboardAndPage");
			String reportQuery = "insert into  surfbi_oneTimeURL ( "   + "emailId , " + "isLinkUsed,"

					+ "woID," + "mailSentTime,"

					+ "tokenExpiryTime," + "expiryDuration," + "regionWO," + "operatingAreaWO,"
					//+ "submissionDate," + "requestedDate,"
					+ "orgId," + "sourceWorkOrderType,"
					+ "sourceWorkOrderId," +  "token)"
					//+"slotTimeZone
					+"VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

			pstmt = con.prepareStatement(reportQuery);
			pstmt.setString(1, emailId);
			pstmt.setBoolean(2, isLinkused);
			pstmt.setString(3, woId);
			pstmt.setString(4, mailSentTime);
			pstmt.setString(5, tokenExpiryTime);
			pstmt.setInt(6, expiryDuration);
			pstmt.setString(7, regionWO);
			pstmt.setString(8, operatingAreaWO);
			pstmt.setInt(9, orgId);
			pstmt.setString(10, sourceWorkorderType);
			pstmt.setString(11, sourceWorkOrderId);
			pstmt.setString(12, token);
//			pstmt.setInt(13, 888);
//			pstmt.setString(14, "QmWVOW");
//			pstmt.setString(15, "QmWVOO");
			
			
			int count = pstmt.executeUpdate();
			boolean result = false;
			if (count > 0) {
				result = true;
			} else {
				result = false;
			}
		} catch (SQLException e) {
			mLogger.error("Unable to execute the query - getMasterConditionsDashboardPage", e);
			try {
				throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
			} catch (DataAccessException e1) {
				e1.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				// ConnectionManager.instance().cleanUp(rs, pstmt, null);
				if (rs != null) {
					rs.close();
				}
				if (pstmt != null) {
					pstmt.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		mLogger.info("<<addOneTimeURLDataFromWO");
		return true;

	}


public boolean updateOneTimeURLDataFromCustomer(Connection con, String token, String requestedDate, String note) {
	mLogger.info(">>updateOneTimeURLDataFromCustomer-"+requestedDate);
//	String htmlContent = getHTMLCOntent();
//	EmailService es = new EmailService();
//	es.sendEmail(htmlContent, "achintyaj@kloudgin.com", "subject");
	PreparedStatement pstmt = null;
	ResultSet rs = null;
	//Connection con = null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Connecting to database...");
		//con = DriverManager.getConnection(DB_URL, USER, PASS);
		// Query query = (Query)
		// getQueries().get("getMasterConditionsDashboardAndPage");
		String reportQuery = "UPDATE kg_one_time_url SET "  + 
				"is_link_used =?,"

				+ "submission_date= ?, " 
				+ "requested_date= ?, " 
				+ "requested_slot= ?, " 
				+ "customer_booking_notes=?, "
				+"work_order_status=?, "
				+ "is_notification_sent=?, "
				+ "is_notification_required =?, "
				+ "notification_time=? "
				+ "where token_id =? ";
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"); 
		
//		SimpleDateFormat dtf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm"); 
		SimpleDateFormat dtf2 = new SimpleDateFormat("MM-dd-yyyy hh:mm aa");
		LocalDateTime now = LocalDateTime.now();  
//		String requestedDateSplit = requestedDate.split(" ")[0] +" " + requestedDate.split(" ")[1].split("-")[0].replace(" AM", "").replace(" PM", "");
		String requestedDateSplit = requestedDate.split(" ")[0] +" " + requestedDate.split(" ")[1].split("-")[0].replace("AM", " AM").replace("PM", " PM");
		java.util.Date requestedDateTime = dtf2.parse(requestedDateSplit);
		mLogger.info("*******requestedDateSplit:-"+requestedDateSplit+"    requestedDateTime:"+requestedDateTime);
		
		
		 java.util.Date currentDate = new java.util.Date();
		 
		 DateFormat formatter = new SimpleDateFormat("MM-dd-yyyy hh:mm aa");
		    formatter.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		    String df = formatter.format(currentDate);
		    java.util.Date currentDateTime = dtf2.parse(df);
		    mLogger.info("*******currentDate:-"+currentDate+"    currentDateTime in EDT:"+currentDateTime);
		 
		 
		 
		 long diff = requestedDateTime.getTime() - currentDateTime.getTime();

			//long diffSeconds = diff / 1000 % 60;
			//long diffMinutes = diff / (60 * 1000) % 60;
			long diffHours = diff / (60 * 60 * 1000);
			boolean isNotificationRequired = false;
			boolean isNotificationMailSent = false;
			mLogger.info("*****requestedDateTime.getTime():"+requestedDateTime.getTime());
			long notificationTime = requestedDateTime.getTime() - 86400000;
			mLogger.info("*****notificationTime:"+notificationTime);
			Timestamp notificationReminderTime = null;
			if(diffHours >= 24){
				mLogger.info("Diff hours is more than 24 hrs:-"+diffHours+",   Hence going to enter the Notification time for 24hr mail remider.");
				isNotificationRequired = true;
				notificationReminderTime = new Timestamp(notificationTime); //11-08-2019 9.00.00 PM
				mLogger.info("*****notificationReminderTime:"+notificationReminderTime);
			} else {
				mLogger.info("Diff hours is less than 24 hrs:-"+diffHours+",   Hence discarding entering the Notification time for 24Hr mail Reminder.");
			}
		//System.out.println(dtf.format(now));
		pstmt = con.prepareStatement(reportQuery);
		pstmt.setBoolean(1, true);
		pstmt.setString(2, dtf.format(now));
		pstmt.setString(3, requestedDate);
		pstmt.setString(4, requestedDate.split(" ")[1]);
		pstmt.setString(5, note);
		pstmt.setString(6, "Submitted");
		pstmt.setBoolean(7, isNotificationMailSent);
		pstmt.setBoolean(8, isNotificationRequired);
		
		
		/*as setTimeStamp is setting the date in wrong zone, hence using the UTC sothat we can retrive it in out EDT where ever applicable,
		 * Ex ;if notificationReminderTime:2019-08-08 10:00:00.0
		 * pstmt.setTimestamp is saving it as notification_time='2019-08-08 06:00:00.0' which is not correct, so below is the workaround/expected
		 * 
		 * */
		
		Calendar calEST = Calendar.getInstance();
		calEST.setTimeZone(TimeZone.getTimeZone("UTC"));  
		pstmt.setTimestamp(9, notificationReminderTime,calEST);
		
		pstmt.setString(10, token);		
		
		mLogger.info("One time URL-24Hr reminder query:"+pstmt!=null?pstmt.toString():"Null query");
		
		int count = pstmt.executeUpdate();
		boolean result = false;
		if (count > 0) {
			result = true;
		} else {
			result = false;
		}
	} catch (SQLException e) {
		mLogger.error("Unable to execute the query - getMasterConditionsDashboardPage", e);
		try {
			throw new DataAccessException(ErrorCode.ERR_EXECUTE_QUERY, e);
		} catch (DataAccessException e1) {
			e1.printStackTrace();
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ParseException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} finally {
		try {
			// ConnectionManager.instance().cleanUp(rs, pstmt, null);
			if (rs != null) {
				rs.close();
			}
			if (pstmt != null) {
				pstmt.close();
			}
//			if (con != null) {
//				con.close();
//			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	mLogger.info("<<updateOneTimeURLDataFromCustomer");
	
	return true;

}
	private String getHTMLCOntent() {
	String str = HTMLTemplate.str;
	return str;
}
	
	public static void main1(String[] args)
	   {
		String input = "08-09-2019 01:00 PM";
	      //Format of the date defined in the input String
	      DateFormat df = new SimpleDateFormat("MM-dd-yyyy HH:mm aa");
	      //Desired format: 24 hour format: Change the pattern as per the need
	      DateFormat outputformat = new SimpleDateFormat("MM-dd-yyyy HH:mm:ss");
	      java.util.Date date = null;
	      String output = null;
	      try{
	         //Converting the input String to Date
	    	 date= df.parse(input);
	         //Changing the format of date and storing it in String
	    	 output = outputformat.format(date);
	         //Displaying the date
	    	 System.out.println(output);
	    	 
	    	 
	      }catch(ParseException pe){
	         pe.printStackTrace();
	       }
	   }
	public static void main(String[] args) throws ParseException {
		
		java.util.Date date233 = new java.util.Date();
		DateFormat df33 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		// Use Madrid's time zone to format the date in
		df33.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		String stry = df33.format(date233);
java.util.Date dtrt = df33.parse(stry);
		System.out.println("Date and time in Madrid: " + df33.format(date233));
		long timeInMillis = dtrt.getTime();
		
		System.out.println("ff:"+timeInMillis+"   ;"+System.currentTimeMillis());
		if(timeInMillis > System.currentTimeMillis())
			System.out.println("gree");
		else
			System.out.println("less");
		
		int bookedAppointmentMins = 0;
		int allottedAppointmentMins = 20;
		
//		if(!(allottedAppointmentMins == 0 || allottedAppointmentMins < 60)) {
		if(!( allottedAppointmentMins < 60)) {
			System.out.println("111111111");
		} else {
			System.out.println("22222");
		}
		
		if(!(bookedAppointmentMins>=allottedAppointmentMins)) {
			System.out.println("fff");
		}else {
			System.out.println("dddddddddd");
		}
		
		java.util.Date currentDate = new java.util.Date();
		SimpleDateFormat dtf22 = new SimpleDateFormat("yyyy-MM-dd");
		 
		 DateFormat formatter22 = new SimpleDateFormat("yyyy-MM-dd");
		    formatter22.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		    String df44 = formatter22.format(currentDate);
		    java.util.Date currentDateTime = dtf22.parse(df44);
		    
		    java.util.Date requestedDateTime = dtf22.parse("2019-08-09");
		    List<String> ll = new ArrayList<>();
		    
		    if(!requestedDateTime.before(currentDateTime)) {
		    	System.out.println("ffffffffigh");
		    	ll.add(requestedDateTime.toString());
		    } else {
		    	System.out.println("falsse");
		    }
		    
		    
		    
		    
		
		
		
		java.util.Date current = new java.util.Date();
		
	    String myFormatString = "yyyy-MM-dd";
	    SimpleDateFormat df4 = new SimpleDateFormat(myFormatString);
	    df4.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
	    java.util.Date givenDate2 = df4.parse("2019-08-09");
//	    java.util.Date cuDate2 = df4.format(current);
	    Long l = givenDate2.getTime();
	    //create date object
	    java.util.Date next2 = new Date(l);
		
	    if(!current.before(next2)){
	        System.out.println("The date is future day");
	   }else{
	        System.out.println("The date is older than current day");
	   }
		
		
		String m1= "2019-08-09";
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		java.util.Date givenDate = df.parse("2019-08-09");
		ZoneId z2 = ZoneId.of( "America/New_York" );
		LocalDate today = LocalDate.now( z2 );
		
		
		
		String requestedDate = "08-09-2019 08:00AM-09:00AM Friday";
		ZoneId z = ZoneId.of( ISODate.defaultTimeZone) ;
		LocalTime lo = LocalTime.now();
		LocalTime lo2 = LocalTime.parse( "06:30" );
		
		lo.isAfter( lo2 );
		System.out.println("rru");
		
		
			SimpleDateFormat displayFormat = new SimpleDateFormat("HH:mm");
	       SimpleDateFormat parseFormat = new SimpleDateFormat("hh:mm a");
	       java.util.Date date = parseFormat.parse("12:30 AM");
	       System.out.println(parseFormat.format(date) + " = " + displayFormat.format(date));
		
		
		
		java.time.LocalTime now2 = java.time.LocalTime.now(z);
		java.time.LocalTime limit = java.time.LocalTime.parse( displayFormat.format(date));
		Boolean isLate = now2.isAfter( limit );
		
		/*try {
			Connection con =  ConnectionManager.instance().getConnection("jdbc:mysql:// kg-dev-rds.ct4dtkgum6qd.us-west-2.rds.amazonaws.com:3306/kg_customer_greenlight",
					"roamuat", "mysqlroamuat");
			
			new MYSQLOperation().updateOneTimeURLDataFromCustomer(con, "wTIktxfMY7bjsQ88", requestedDate, "helloneite");
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}*/
		
			//testGetMethod();
		MYSQLOperation mysql = new MYSQLOperation();
		//mysql.updateOneTimeURLData(new OneTimeURLDTO());
		//mysql.addOneTimeURLData(new OneTimeURLDTO());
		//mysql.getOneTimeURLData("Pz1Y0uRD46");
		
		
		
		SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy hh:mm aa", Locale.ENGLISH);
		sdf.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		//format as u want

		try {
			
				
			
			
			Calendar cal = Calendar.getInstance();
			cal.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		    String dateStart = "08-09-2019 08:00 AM";
		    cal.setTime(sdf.parse(dateStart));
		    System.out.println("vv:"+cal.getTime()+"v:"+cal.getTimeZone());
		    //all done
		} catch (ParseException e) {
		    e.printStackTrace();
		}
		
		
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm");  
		SimpleDateFormat dtf2 = new SimpleDateFormat("MM-dd-yyyy hh:mm aa"); 
		LocalDateTime now = LocalDateTime.now();  
//		String requestedDateSplit = requestedDate.split(" ")[0] +" " + requestedDate.split(" ")[1].split("-")[0].replace(" AM", "").replace(" PM", "");
		String requestedDateSplit = requestedDate.split(" ")[0] +" " + requestedDate.split(" ")[1].split("-")[0].replace("AM", " AM").replace("PM", " PM");
		java.util.Date d1 = dtf2.parse(requestedDateSplit);
		 java.util.Date d2 = new java.util.Date();
		 
		 DateFormat formatter = new SimpleDateFormat("MM-dd-yyyy hh:mm aa");
		    formatter.setTimeZone(TimeZone.getTimeZone(ISODate.defaultTimeZone));
		    String df2 = formatter.format(d2);
		    java.util.Date d3 = dtf2.parse(df2);
//		    java.util.Date dd = formatter.parse(());
		 
		 long diff = d1.getTime() - d3.getTime();

			//long diffSeconds = diff / 1000 % 60;
			//long diffMinutes = diff / (60 * 1000) % 60;
			long diffHours = diff / (60 * 60 * 1000);
			boolean isNotificationRequired = false;
			boolean isNotificationMailSent = false;
			long notificationTime = d1.getTime() - 86400000;
			Timestamp notificationReminderTime = null;
			if(diffHours >= 24){
				isNotificationRequired = true;
				notificationReminderTime = new Timestamp(notificationTime);
			}
		
	}

}
