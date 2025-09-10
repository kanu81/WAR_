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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
public class BookingSlot extends HttpServlet {
	
	
	
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(BookingSlot.class.getName());   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BookingSlot() {
        super();
        // TODO Auto-generated constructor stub
    }	

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// String username = request.getParameter("username");
		// String password = request.getParameter("password");
		// String tenant = request.getParameter("tenant");
		// //String profileip = request.getParameter("profileip");
		// String timezone = request.getParameter("timezone");
		String token = request.getParameter("token");
		//String token = "IkD204HceECKX314";
		// profileip = DataAccessFactory.instance().getProfileUrl();
		HttpSession httpSession = request.getSession(true);
		// httpSession.setAttribute("profileip", profileip);
		// httpSession.setAttribute("orgName", tenant);

		// int installId = 1;
		// writeTokenToPropertiesFile(token);
		MYSQLOperation mysqlOperation = new MYSQLOperation();
		List<OneTimeURLDTO> list = null;
		try {
			Connection con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
			list = mysqlOperation.getOneTimeURLData(con, token);
			System.out.println("list ---"+list);
		} catch (DataAccessException e) {
			log.error("Exception occured while loading one time url...",e);
			
			e.printStackTrace();
		}
		if (list.size() > 0) {
			// linkUsed
			long currentTime = System.currentTimeMillis();
			log.info("ONE TIME URL Current Millis:"+currentTime);
			
			 DateFormat simple = new SimpleDateFormat("dd MMM yyyy HH:mm:ss:SSS Z");
			 Date result = new Date(currentTime); 
			 
			 log.info("ONE TIME URL Current Millis in Date::"+simple.format(result) );
			 
			 for(OneTimeURLDTO dto : list) {
				 log.info("Token:"+dto.getToken() + ", Token Expiry Time: "+dto.getTokenExpiryTime());
				 log.info("wo status:"+dto.getWorOrderStatus()+",  "+dto.getIsLinkUsed());
				 Date expiry = new Date(Long.valueOf(dto.getTokenExpiryTime())); 
				 log.info("link expiry time in date/long:"+simple.format(expiry)+"       Millis:"+Long.valueOf(list.get(0).getTokenExpiryTime()));
			 }
			 
			 
			request.setAttribute("token", token);
			// get status if not cancelled
			
			/*if (Boolean.getBoolean(list.get(0).getIsLinkUsed()) == true) {
				log.info("Schedule Link has been already used and hence redirecting to Sorry page!");
				response.sendRedirect("pages/sorry.html");
			} else*/ 
			if(list.get(0).getIsLinkUsed()!=null && list.get(0).getIsLinkUsed().equalsIgnoreCase("1")){
				log.info("Schedule Link has already been used and hence redirecting to Sorry pagexx!");
				response.sendRedirect("pages/sorry.html");
			} else if(!(list.get(0).getWorOrderStatus().equalsIgnoreCase("Draft") || list.get(0).getWorOrderStatus().equalsIgnoreCase("AppointmentToBeFixed"))){
				log.info("Workorder status is not in Draft/AppointmentToBeFixed, and status is :"+list.get(0).getWorOrderStatus()+"  hence redirecting to Sorry page!");
				response.sendRedirect("pages/so"
						+ "rry.html?" + "token=" + token);
			}
			else if(Long.valueOf(list.get(0).getTokenExpiryTime()) < currentTime){
				log.info("Link Expiry Time is less than current time, so redirecting to Sorry Page! expiry time:"+Long.valueOf(list.get(0).getTokenExpiryTime())+", current time:"+currentTime);
				response.sendRedirect("pages/so"
						+ "rry.html?" + "token=" + token);
			}
			else{
				log.info("Redirecting to submission page with token:!"+token);
				response.sendRedirect("pages/submission.html?" + "token=" + token);
			}
			//response.sendRedirect("pages/submission.html?" + "token=" + token);
		}
		else{
			response.sendRedirect("pages/sorry.html?" + "token=" + token);
			//System.out.println(URLEncoder.encode("token=fsfsdf"));
		}

		// expiredURL
		// else if(list.get(0).getTokenExpiryTime() >= currentTime){
		// response.sendRedirect("pages/submission.html");
		// }

		//else {
			// localStorage.setItem("tokenId","");
			// getServletConfig().getServletContext().getRequestDispatcher("/pages/assignProjects.jsp").forward(request,
			// response);

//			response.sendRedirect("pages/submission.html?" + "token=" + URLEncoder.encode(token));
//			System.out.println(URLEncoder.encode("token=fsfsdf"));
			// response.sendRedirect("pages/assignProjects.jsp");

			// response.
			// response.setContentType("text/html");
			// PrintWriter out = response.getWriter();
			// out.println("<html>");
			// out.println("<body>");
			// if(1<2){
			// out.println( "<p>"+ token +"</p>");
			// }
			//// else{
			//// out.println( "<p style=\"display:none;\"> Test</p>");
			//// }
			// out.println("</body>");
			// out.println("</html>");
			// response.s
		//}

		// }
		// else {
		// response.sendRedirect("pages/sorry.html");
		// }
		// ILoginDAO loginDAO = DataAccessFactory.instance().getLoginDAO();
		// try{
		// check userId valid and get the userDTO
		// UserDTO userDTO = loginDAO.authenticate(username, password, tenant,
		// timezone);
		// log.debug("User name is "+username);
		// log.debug("Role name is "+userDTO.getRoleName());
		// if(userDTO != null && !userDTO.getSuccess().equals("false") &&
		// userDTO.getRoleName()!=null &&
		// userDTO.getRoleName().equalsIgnoreCase("ROAMADMIN"))
		// {
		// log.info("User name is "+username + " " +
		// Calendar.getInstance().getTime());
		// httpSession.setAttribute("userDTO", userDTO);
		// httpSession.setAttribute("userName", username);
		// httpSession.setAttribute("installId", userDTO.getInstallId());
		// httpSession.setAttribute("userId", userDTO.getUserId());
		// httpSession.setAttribute("session_id", userDTO.getSession_id());

		// List<MyAppDTO> myAppsInfo =
		// loginDAO.getMyApps(userDTO.getSession_id(), userDTO.getInstallId(),
		// userDTO.getUserId());

		// httpSession.setAttribute("myAppsInfo", myAppsInfo);

		// response.sendRedirect("pages/thankYou.html?scp="
		// +URLEncoder.encode(userDTO.getShow_changePassword(), "UTF-8"));
		// }
		// else {
		// response.sendRedirect("pages/sorry.html?error="
		// +URLEncoder.encode("Please verify your credentials", "UTF-8"));
		// }
		// }catch (Exception e) {
		// log.error( e.getMessage() +" " + Calendar.getInstance().getTime());
		// }

	}
	
	
	/*
	 * Read HTML template and replace id's with the value provided in JSON Object
	 */
	private String ReplaceIdsWithValues(JSONObject jsonMaster, ArrayList<String> al, String path) {
		final int BUFFER_SIZE = 4028;
		String content = null;
		StringBuilder contentBuilder = new StringBuilder();

		try (FileInputStream fileInputStream = new FileInputStream(path + "/Template.html");
				) {
			// read html file to string
			byte[] b = new byte[BUFFER_SIZE];
			int count;

			while ((count = fileInputStream.read(b)) > 0) {
				String str = new String(b);
				contentBuilder.append(str);
				b = new byte[BUFFER_SIZE];
			}
			content = contentBuilder.toString();

			contentBuilder = new StringBuilder();

			content = content.replace("@CustomerMailingName@", jsonMaster.getString("customerName"))
					.replace("@FieldTicketNumber@", jsonMaster.getString("invoiceNumber"))
					.replace("@SiteAddressLine1@", jsonMaster.getString("address1"))
					.replace("@FieldTicketComment@", jsonMaster.getString("fieldTicketComment"));

			// replace missing words with empty string
			content = content.replaceAll("@[a-z|A-z|0-9]*@", " ");

			// replace null with empty
			content = content.replaceAll("null", " ");

			// rewrite html file uncomment for debug purpose.
			/*FileOutputStream fileOutputStream = new FileOutputStream(path + "/Template.html");
			byte[] contentInBytes = content.getBytes();
			fileOutputStream.write(contentInBytes);
			fileOutputStream.flush();
			fileOutputStream.close();*/

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return content;
	}
	public static void readPropFile(String token) throws IOException {
		System.out.println(token);
		File configFile = new File("configGL.properties");
		FileOutputStream out = new FileOutputStream(configFile);
		FileInputStream in = new FileInputStream(configFile);
		System.out.println(configFile.getAbsolutePath());
		Properties props = new Properties();
		props.load(in);
		in.close();
		props.setProperty("token",token);
		props.setProperty("outputFolderName", "Jha");
		props.store(out, null);
		out.close();

	}
	
	public   void writeTokenToPropertiesFile(String token) {
//		try {
//			readPropFile(token);
//		} catch (IOException e1) {
//			// TODO Auto-generated catch block
//			e1.printStackTrace();
//		}
		File configFile = new File("../configGL.properties");
		Properties prop = new Properties();
		//File configFile = new File("./configGL.properties");
		OutputStream output = null;

		try {
			
			String path = this.getClass().getClassLoader().getResource("").getPath();
			String fullPath = URLDecoder.decode(path, "UTF-8");
			String pathArr[] = fullPath.split("/WEB-INF/classes/");
			System.out.println(fullPath);
			System.out.println(pathArr[0]);
			fullPath = pathArr[0];
			String reponsePath = "";
			// to read a file from webcontent
			reponsePath = new File(fullPath).getPath() + File.separatorChar + "newfile.txt";
			System.out.println(reponsePath);

			
			 //LoginServlet.getClass().getResourceAsStream("configJha.properties")
			output = new FileOutputStream(configFile);
			System.out.println(configFile.getAbsolutePath());
			// set the properties value
			prop.setProperty("token", token);
			//prop.setProperty("dbuser", "mkyong");
			//prop.setProperty("dbpassword", "password");

			// save properties to project root folder
			prop.store(output, null);

		} catch (IOException io) {
			io.printStackTrace();
		} finally {
			if (output != null) {
				try {
					output.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}

		}
	  }
	public static void main(String[] args) {
		
	}
	
	
}
