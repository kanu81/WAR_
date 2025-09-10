package com.es.surfbi.servlets;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.sql.Connection;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.ILoginDAO;
import com.es.surfbi.dto.MyAppDTO;
import com.es.surfbi.dto.UserDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.mail.MYSQLOperation;
import com.es.surfbi.mail.OneTimeURLDTO;


import net.sf.json.JSONObject;


/**
 * Servlet implementation class LoginServlet
 */
public class CancelAppointment extends HttpServlet{
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(BookingSlot.class.getName());
	
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doPost(request, response);
	}

protected void doPost(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException{
	String token = request.getParameter("token");
	//String token = "2qhX1PhCYjUb4hr6";
	HttpSession httpSession = request.getSession(true);
	MYSQLOperation mysqlOperation = new MYSQLOperation();
	List<OneTimeURLDTO> list = null;
	try{
		Connection con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
		list = mysqlOperation.getOneTimeURLData(con, token);
		
	}catch(DataAccessException e){
		log.error("Exception occured while loading one time url...",e);
		e.printStackTrace();
	}
	
	if (list.size() > 0){
		// linkUsed
		long currentTime = System.currentTimeMillis();
		log.info("ONE TIME URL Current Millis:"+currentTime);
		 DateFormat simple = new SimpleDateFormat("dd MMM yyyy HH:mm:ss:SSS Z");
		 Date result = new Date(currentTime);
		 log.info("ONE TIME URL Current Millis in Date::"+simple.format(result) );
		 
		 for(OneTimeURLDTO dto : list){
			 log.info("Token:"+dto.getToken() + ", Token Expiry Time: "+dto.getTokenExpiryTime());
			 log.info("wo status:"+dto.getWorOrderStatus()+",  "+dto.getIsLinkUsed());
			 Date expiry = new Date(Long.valueOf(dto.getTokenExpiryTime())); 
			 log.info("link expiry time in date/long:"+simple.format(expiry)+"       Millis:"+Long.valueOf(list.get(0).getTokenExpiryTime()));
		 }
		 
		 request.setAttribute("token", token);
		 
		 if(list.get(0).getIsLinkUsed()!=null && list.get(0).getIsLinkUsed().equalsIgnoreCase("1")){
				log.info("Schedule Link has already been used and hence redirecting to Sorry pagexx!");
				response.sendRedirect("pages/sorry.html");
			}else if(!(list.get(0).getWorOrderStatus().equalsIgnoreCase("Submitted"))){
				log.info("Workorder status is not in Submitted, and status is :"+list.get(0).getWorOrderStatus()+"  hence redirecting to Sorry page!");
				response.sendRedirect("pages/so"
						+ "rry.html?" + "token=" + token);
			}else if(Long.valueOf(list.get(0).getTokenExpiryTime()) < currentTime){
				log.info("Link Expiry Time is less than current time, so redirecting to Sorry Page! expiry time:"+Long.valueOf(list.get(0).getTokenExpiryTime())+", current time:"+currentTime);
				response.sendRedirect("pages/so"
						+ "rry.html?" + "token=" + token);
			}else{
				log.info("Redirecting to submission page with token:!"+token);
				response.sendRedirect("pages/cancelAppointment.html?" + "token=" + token);
			}
	}else{
		response.sendRedirect("pages/sorry.html?" + "token=" + token);
		//System.out.println(URLEncoder.encode("token=fsfsdf"));
	}
}

}
