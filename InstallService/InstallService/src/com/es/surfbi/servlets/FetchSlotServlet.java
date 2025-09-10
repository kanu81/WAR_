package com.es.surfbi.servlets;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.sql.Connection;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.IArchwayDAO;
import com.es.surfbi.dao.ITagDAO;
import com.es.surfbi.dto.DataSourceDTO;
import com.es.surfbi.dto.PeopleDTO;
import com.es.surfbi.dto.TagDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.ftp.rapid.RapidFtpService;
import com.es.surfbi.mail.KloudGinAPI;
import com.es.surfbi.mail.MYSQLOperation;
import com.es.surfbi.mail.OneTimeURLDTO;
import com.es.surfbi.util.ClientHttpRequest;
import com.es.surfbi.util.ConnectionManager;


public class FetchSlotServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	//IArchwayDAO archwayDAO = DataAccessFactory.instance().getArchwayDAO();
	//ITagDAO tagDAO = DataAccessFactory.instance().getTagDAO();
	private static final Logger log = LoggerFactory.getLogger(FetchSlotServlet.class.getName());
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req,resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)	throws ServletException, IOException {
		//req.removeAttribute("");
		String token = req.getParameter("token");
		String cancel = req.getParameter("cancel");
		String woId = req.getParameter("woId");
		
		
		log.info("FetchSlotServletONE TIME URL token:"+token);
		System.out.println("FetchSlotServletONE TIME URL token FetchSlot:========" +token );
		MYSQLOperation mysqlOperation = new MYSQLOperation();
		List<OneTimeURLDTO> list = null;
		try {
			Connection con = com.es.surfbi.util.ConnectionManager.instance().getConnection();
			list = mysqlOperation.getOneTimeURLData(con, token);
			if (list.size() > 0) {
				log.info("IS Link used already::"+list.get(0).getIsLinkUsed());
				if(list.get(0).getIsLinkUsed()!=null && list.get(0).getIsLinkUsed().equalsIgnoreCase("1")){
					log.info("Schedule Link has already been used and hence redirecting to Sorry page!"+list.get(0).getIsLinkUsed());
					resp.getWriter().write("LinkExpired");
				}
				else{
					

					if(("true").equalsIgnoreCase(cancel)){
						System.out.println("cancel ========" + cancel);
						if(woId!=null){
							System.out.println("woId ========" + woId);
							KloudGinAPI api = new KloudGinAPI();
							api.cancelWorkOrder(woId,list.get(0));
							resp.getWriter().write("Success");
						}else{
							OneTimeURLDTO oneTimeURLDTO = list.get(0);
							String workOrderId = oneTimeURLDTO.getWoID();
							String sourceWorkOrderId = oneTimeURLDTO.getSourceWorkOrderId();
							String message = workOrderId+"::"+sourceWorkOrderId;
							resp.setContentType("text/plain");  
							resp.setCharacterEncoding("UTF-8"); 
							resp.getWriter().write( message );
						}
							
						
					}else{
						getServletConfig().getServletContext().getRequestDispatcher("/pages/data.jsp").forward(req, resp);
						
					}
					
					
					
						
					}
						
					
				
			}
		} catch (DataAccessException e) {
			log.error("Exception occured while loading one time url...",e);
			resp.getWriter().write("Error");
			e.printStackTrace();
		}
		
		
		}
	
	public void uploadImage(HttpServletRequest req, String installId, String userId)
	{/*

		FileItemFactory factory = new DiskFileItemFactory();
		ServletFileUpload upload = new ServletFileUpload(factory);
		
		List uploadedItems = null;
		FileItem fileItem = null;
		String fileName = null;
		byte[] fileContent = null;
		
		try
		{
			uploadedItems = upload.parseRequest(req);
			if(uploadedItems != null && uploadedItems.size() > 0)
			{
				Iterator itr = uploadedItems.iterator();
				while (itr.hasNext()) 
				{
					fileItem = (FileItem) itr.next();
					if(!fileItem.isFormField())
					{
						fileName = fileItem.getFieldName();						
						//START
						
						InputStream stream = null;
						ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
						try {
							stream = fileItem.getInputStream();
							if (stream != null) {
								int read = 0;
								byte[] bytes = new byte[1024];
								while ((read = stream.read(bytes)) != -1) {
									outputStream.write(bytes, 0, read);
								}
								stream.close();
								outputStream.flush();
								String serverUrl = DataAccessFactory.instance().getServerUrl();

								ClientHttpRequest request = new ClientHttpRequest(
										serverUrl
												+ "services/ReportDataService/uploadCustomImage");
								request.setParameter("installId",installId);
								request.setParameter("userId",userId);
								request.setParameter("fileName", fileName);
								request.setParameter("fileContent",
										outputStream.toByteArray());
								request.setParameter("filePath","ThumbnailImages");
								request.setParameter("isFlyer","Y");
								InputStream response = request.post();
								if (response != null) {
									try {
										BufferedReader rd = new BufferedReader(
												new InputStreamReader(response, "UTF-8"));
										String line;
										StringBuffer response1 = new StringBuffer();
										while ((line = rd.readLine()) != null) {
											response1.append(line);
											response1.append("\n");
										}
										rd.close();
										if (response.toString().contains("1")) {
											log.debug(" People success");
										}else{log.debug("People failed");}
									} catch (Exception e) {
										log.error("PeopleServlet - Message - "  + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
									}
								}
							
							}

						} catch (IOException e) {
							log.error("PeopleServlet - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
						}
						//END
					}
				}				
			}
		}
		catch(FileUploadException e){
			log.error("PeopleServlet - Message -  " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}			
		
		
	
	*/}
}
