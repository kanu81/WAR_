package com.es.surfbi.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
import java.util.zip.ZipInputStream;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.es.surfbi.dto.CustomHeaderDTO;
import com.es.surfbi.dto.FileDTO;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.itextpdf.tool.xml.exceptions.RuntimeWorkerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConvertHtmlToPdfUtil {
private static final Logger	log	= LoggerFactory.getLogger(ConvertHtmlToPdfUtil.class);
	private static final int BUFFER_SIZE = 4028;

	public void convertHTMLToPdf(String pdfPath, String templatePath) throws DocumentException, RuntimeWorkerException, IOException
	{
		Document document = new Document();
		PdfWriter writer = null;
		try {
			
			writer = PdfWriter.getInstance(document, new FileOutputStream(pdfPath));
			HeaderFooterPageEvent event = new HeaderFooterPageEvent();		
			event.setPath(templatePath);			
	        writer.setPageEvent(event);
	        
		} catch (FileNotFoundException e) {

			throw new FileNotFoundException();
		} catch (DocumentException e) {

			throw new DocumentException("UNABLE TO CREATE NEW PDF FILE");
		}
		document.open();
		try {
			XMLWorkerHelper.getInstance().parseXHtml(writer, document, new FileInputStream(templatePath), Charset.forName("UTF-8"));
			// document.add(new Paragraph("Enterprise Signals India Pvt Ltd-Confidential."));
		} catch (FileNotFoundException e) {

			throw new FileNotFoundException("HTML TEMPLATE NOT FOUND AT REQUIRED PATH");
		} catch (RuntimeWorkerException re) {
			throw re;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}
		document.close();

	}

	public String generatePDFgetString(JSONObject jsonMaster, Config config, String fileName, String uniqueIdForFileName, String zipfilename)
	{
log.info( ">>generatePDF");
		DownloadZipUtil downloadZipUtil = new DownloadZipUtil();
		String path = config.getContextPath();
log.info( "path :"+path);
		File MainFile = new File(path + "/PDFTemplates");
log.info( "MainFile :"+MainFile);

		File tenantFile = new File(path + "/" + config.getAttribute2());
log.info( "tenantFile :"+tenantFile);
		File userFile = new File(path + "/" + config.getUserName());
log.info( "userFile :"+userFile);
		if (MainFile.exists()) {
			downloadZipUtil.deleteDir(MainFile);
		}
		new File(path + "/" + MainFile).mkdirs();
		if (tenantFile.exists()) {
			if (userFile.exists())
				downloadZipUtil.deleteDir(userFile);
			userFile.mkdirs();
			new File(path + "/PDFTemplates/" + config.getTenantId() + "/" + config.getUserName() + "/TemplateFolder").mkdirs();
		} else {
			tenantFile.mkdirs();
			userFile.mkdirs();
			new File(path + "/PDFTemplates/" + config.getTenantId() + "/" + config.getUserName() + "/TemplateFolder").mkdirs();
		}
		String downloadURL = "";
		String serverUrl = config.getAttribute1();
log.info( "serverUrl :"+serverUrl);
		if (serverUrl == null || serverUrl.trim().length() == 0) {
			serverUrl = ResourceURLs.profileUrl;
		}
		if (!serverUrl.startsWith("http"))
			serverUrl = "http://" + serverUrl + "/ESCloud/";
log.info( "serverUrl :"+serverUrl);
		String userID = getUserIDForUser(config);
		downloadURL = serverUrl + "DownloadImageServlet?downloadType=stream&requestType=Templates&installId=" + config.getTenantId() + "&images=" + zipfilename
				+ ".zip&userId="+userID;
		downloadURL = downloadURL.replaceAll(" ", "+");
log.info( "downloadURL :"+downloadURL + "session:" + config.getToken());
		try {
			URL url = new URL(downloadURL);
			path = path + "/PDFTemplates/" + config.getTenantId() + "/" + config.getUserName() + "/TemplateFolder";
log.info( "path :"+path + "session Id:" + config.getToken());
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.addRequestProperty("content-type", "application/zip");
			//config.getconn.addRequestProperty("content-type", "application/zip");
			conn.addRequestProperty("Cookie","JtokenId="+config.getToken()+"; Path=/ESCloud/; HttpOnly\";");
			conn.addRequestProperty("SecretKey","JtokenId="+config.getToken());
			InputStream inputStream = conn.getInputStream();
			ZipInputStream zipInputStream = new ZipInputStream(inputStream);
			ArrayList<String> al = downloadZipUtil.unzip(zipInputStream, path);
			// al.add("images/CSSInvoiceIntacct.jpg");
log.info( "al :"+al.toString());
			ReplaceIdsWithValues(jsonMaster, al, path);
			if (uniqueIdForFileName != null && uniqueIdForFileName.startsWith("\""))
				uniqueIdForFileName = uniqueIdForFileName.substring(1, uniqueIdForFileName.length() - 1);
			String PDFName = uniqueIdForFileName + "_" + config.getUserName() + "_" + fileName;
log.info( "PDFName :"+PDFName);
			String pdfPath = config.getContextPath().substring(0, config.getContextPath().indexOf("ESCloud") + 7) + "/CustomImages/PDFTemplates/"
					+ config.getTenantId() + "/" + PDFName;
log.info( "pdfPath :"+pdfPath);
			String templatePath = path + "/Template.html";
log.info( "templatePath :"+templatePath);
			File f = new File(config.getContextPath().substring(0, config.getContextPath().indexOf("ESCloud") + 7) + "/CustomImages/PDFTemplates/"
					+ config.getTenantId());
			if (!f.exists())
				f.mkdirs();
			//https://htmobileuat.kloudgin.com/ESCloud/DownloadImageServlet?downloadType=stream&requestType=Templates&userId=1436&installId=98&images=WorkOrderCSSTemplate.zip
			String pdfURL = serverUrl + "DownloadImageServlet?downloadType=stream&requestType=WriteBackImages&installId=" + config.getTenantId() + "&images=" + PDFName
					+ "&userId="+userID;
			
			convertHTMLToPdf(pdfPath, templatePath);
			
			File pdf = new File(pdfPath);
			InputStream stream = new FileInputStream(pdfPath);
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			int nRead;
			byte[] data = new byte[1024];
			while ((nRead = stream.read(data, 0, data.length)) != -1) {
				outputStream.write(data, 0, nRead);
			}
			outputStream.flush();
			//String serverUrl = "https://htmobileuat.kloudgin.com/ESCloud/";
			ClientHttpRequest req = new ClientHttpRequest(serverUrl+"services/ReportDataService/uploadCustomImage");
			req.setParameter("content-type", "application/zip");
			req.setParameter("Cookie","JtokenId="+config.getToken()+"; Path=/ESCloud/; HttpOnly\";");
			req.setParameter("SecretKey","JtokenId="+config.getToken());
			req.setParameter("installId", config.getTenantId());
			req.setParameter("userId",userID);
			req.setParameter("fileName", PDFName);
			req.setParameter("fileContent", outputStream.toByteArray());
			req.setParameter("filePath","WritebackImages");
			req.post();
			outputStream.close();
			
						
log.error( "PDF Deletion : " + pdf.delete());
			return pdfURL;
		} catch (MalformedURLException e) {
log.error( "Exception occurred in generatePDF()1 : " + e.getMessage());
			e.printStackTrace();
		} catch (IOException e) {
log.error( "Exception occurred in generatePDF()2 : " + e.getMessage());
			e.printStackTrace();
		} catch (RuntimeWorkerException e) {
log.error( "Exception occurred in generatePDF()3 : " + e.getMessage());
			e.printStackTrace();
		} catch (DocumentException e) {
log.error( "Exception occurred in generatePDF()4 : " + e.getMessage());
			e.printStackTrace();
		}
log.info( "<<generatePDF");
		return null;
	}

	

	@SuppressWarnings("unchecked")
	private void ReplaceIdsWithValues(JSONObject jsonMaster, ArrayList<String> al, String path)
	{
		StringBuilder contentBuilder = new StringBuilder();
		FileInputStream fileInputStream;
		try {
			// read html file to string
			fileInputStream = new FileInputStream(path + "/Template.html");
			byte[] b = new byte[BUFFER_SIZE];
			int count;
			while ((count = fileInputStream.read(b)) > 0) {
				String str = new String(b);
				contentBuilder.append(str);
				b = new byte[BUFFER_SIZE];
			}
			fileInputStream.close();
			String content = contentBuilder.toString();

			// replace Master values
			JSONObject quotationJson = (JSONObject) jsonMaster.get("master");

			Set<String> keys = quotationJson.keySet();
			String value;
			for (String key : keys) {
				value = quotationJson.get(key).toString();
				if (value != null && value.startsWith("\""))
					value = value.substring(1, value.length() - 1);
				content = content.replace("@" + key + "@", value);
			}

			// replace child values
			if (jsonMaster.containsKey("childs") && jsonMaster.get("childs") != null) {
				JSONArray Mainchilds = (JSONArray) jsonMaster.get("childs");
				JSONArray childJsonArray;
				for (int childsIndex = 0; childsIndex < Mainchilds.size(); childsIndex++) {
					String key = Mainchilds.getJSONObject(childsIndex).keySet().toArray()[0].toString();
					JSONObject childs = Mainchilds.getJSONObject(childsIndex);
					childJsonArray = (JSONArray) childs.get(key);
					JSONObject childJsonRecordColumnValuePairs;
					// String reportId =
					// ((JSONObject)childJsonArray.get(0)).getString("reportId");
					String surfBiRepeatData = subStringBetween(content, "<surfbi_repeat:" + key + ">", "</surfbi_repeat:" + key + ">");
					if (surfBiRepeatData != null) {
						String copyOfSurfBiRepeatData = surfBiRepeatData;
						String stringToReplace = "";
						if (childJsonArray.size() <= 0) {

						} else {
							for (int childJsonArrayIndex = 0; childJsonArrayIndex < childJsonArray.size(); childJsonArrayIndex++) {
								childJsonRecordColumnValuePairs = (JSONObject) childJsonArray.get(childJsonArrayIndex);
								Set<String> childPhysicalColumnNames = childJsonRecordColumnValuePairs.keySet();
								String value1;
								for (String columnName : childPhysicalColumnNames) {
									value1 = childJsonRecordColumnValuePairs.get(columnName).toString();
									if (value1 != null && value1.startsWith("\""))
										surfBiRepeatData = surfBiRepeatData.replaceAll("@" + columnName + "@", value1.substring(1, value1.length() - 1));
									else if (value1 != null)
										surfBiRepeatData = surfBiRepeatData.replaceAll("@" + columnName + "@", value1);

								}
								stringToReplace = stringToReplace + surfBiRepeatData;
								surfBiRepeatData = copyOfSurfBiRepeatData;

							}
						}
						content = content.replace("<surfbi_repeat:" + key + ">" + surfBiRepeatData + "</surfbi_repeat:" + key + ">", stringToReplace);
					}
				}
			}
			// replace image paths
			for (String imageName : al) {
				path = path.replace("\\", "/");
				content = content.replaceAll(imageName, path + "/" + imageName);
			}

			// replace all remaining columnNames with space
			content = content.replaceAll("@[a-z|A-z|0-9]*@", " ");

			// replace null with empty
			content = content.replaceAll("null", " ");

			// rewrite html file
			FileOutputStream fileOutputStream = new FileOutputStream(path + "/Template.html");
			byte[] contentInBytes = content.getBytes();

			fileOutputStream.write(contentInBytes);
			fileOutputStream.flush();
			fileOutputStream.close();

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public String subStringBetween(String originalString, String startDelimeter, String EndDelimeter)
	{
		if (originalString.indexOf(startDelimeter) > 0 && originalString.indexOf(EndDelimeter) > 0)
			return originalString.substring(originalString.indexOf(startDelimeter) + startDelimeter.length(), originalString.indexOf(EndDelimeter));
		else
			return null;

	}
	
	public static String getUserIDForUser(Config config) 
	{		
log.info( ">>getUserIDForUser");
		String userId = null;
		InputStream resp	=	null;
		try {	
			
			String serverUrl = config.getAttribute1();
log.info( "serverUrl :"+serverUrl);
			if (serverUrl == null || serverUrl.trim().length() == 0) {
				serverUrl = ResourceURLs.profileUrl;
			}
			if (!serverUrl.startsWith("http"))
				serverUrl = "http://" + serverUrl + "/ESCloud/";
log.info( "serverUrl :"+serverUrl);
			
			String url	=	serverUrl+"services/LoginWebservice/createEsUser";
								
			ClientHttpRequest req = new ClientHttpRequest(url);
			req.setHeader(config.getToken());
			req.setParameter("username", config.getUserName());
			req.setParameter("uname", config.getUserName());
			req.setParameter("installId", ""+config.getTenantId());
			req.setParameter("roleIds", "");
			req.setParameter("roleNames", "");
			req.setParameter("type", "get");
			
			resp = req.post();
			if(resp != null)
			{
			
				SAXParserFactory parserFactory = SAXParserFactory.newInstance();
				SAXParser sp = parserFactory.newSAXParser();

				PeopleParser peopleParser = new PeopleParser();
				sp.parse(resp, peopleParser);
				
				
				userId	=	peopleParser.getUserId();
			}				
		}catch(Exception e) {
log.error( "Error occured in getUserIDForUser",e);
		}
		finally {
			if (resp != null) {
				try {
					resp.close();
				} catch (IOException e) {
log.error( "Error occured in getUserIDForUser",e);
				}
			}
		}
	
		return userId;
	}
	
	public FileDTO generatePDF(JSONObject jsonMaster, Config config, String fileName, String uniqueIdForFileName, String zipfilename)
	{
		
log.info( ">>generatePDF");
		DownloadZipUtil downloadZipUtil = new DownloadZipUtil();
		String path = config.getContextPath();
log.info( "path :"+path);
		File MainFile = new File(path + "/PDFTemplates");
log.info( "MainFile :"+MainFile);

		File tenantFile = new File(path + "/" + config.getAttribute2());
log.info( "tenantFile :"+tenantFile);
		File userFile = new File(path + "/" + config.getUserName());
log.info( "userFile :"+userFile);
		if (MainFile.exists()) {
			downloadZipUtil.deleteDir(MainFile);
		}
		new File(path + "/" + MainFile).mkdirs();
		if (tenantFile.exists()) {
			if (userFile.exists())
				downloadZipUtil.deleteDir(userFile);
			userFile.mkdirs();
			new File(path + "/PDFTemplates/" + config.getTenantId() + "/" + config.getUserName() + "/TemplateFolder").mkdirs();
		} else {
			tenantFile.mkdirs();
			userFile.mkdirs();
			new File(path + "/PDFTemplates/" + config.getTenantId() + "/" + config.getUserName() + "/TemplateFolder").mkdirs();
		}
		String downloadURL = "";
		String serverUrl = config.getAttribute1();
		//serverUrl="http://localhost:8080/ESCloud/";
log.info( "serverUrl :"+serverUrl);
		if (serverUrl == null || serverUrl.trim().length() == 0) {
			serverUrl = ResourceURLs.profileUrl;
		}
		if (!serverUrl.startsWith("http"))
			serverUrl = "http://" + serverUrl + "/ESCloud/";
log.info( "serverUrl :"+serverUrl);
		String userID = getUserIDForUser(config);
		downloadURL = serverUrl + "DownloadImageServlet?downloadType=stream&requestType=Templates&installId=" + config.getTenantId() + "&images=" + zipfilename
				+ ".zip&userId="+userID;
		downloadURL = downloadURL.replaceAll(" ", "+");
log.info( "downloadURL :"+downloadURL + "session:" + config.getToken());
		try {
			URL url = new URL(downloadURL);
			path = path + "/PDFTemplates/" + config.getTenantId() + "/" + config.getUserName() + "/TemplateFolder";
log.info( "path :"+path + "session Id:" + config.getToken());
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.addRequestProperty("content-type", "application/zip");
			//config.getconn.addRequestProperty("content-type", "application/zip");
			conn.addRequestProperty("Cookie","JtokenId="+config.getToken()+"; Path=/ESCloud/; HttpOnly\";");
			conn.addRequestProperty("SecretKey","JtokenId="+config.getToken());
			InputStream inputStream = conn.getInputStream();
			ZipInputStream zipInputStream = new ZipInputStream(inputStream);
			ArrayList<String> al = downloadZipUtil.unzip(zipInputStream, path);
			// al.add("images/CSSInvoiceIntacct.jpg");
log.info( "al :"+al.toString());
			ReplaceIdsWithValues(jsonMaster, al, path);
			CustomHeaderDTO customHeaderDTO = new CustomHeaderDTO();
			if(uniqueIdForFileName !=null && uniqueIdForFileName.contains(":`:")){
				String str[] = uniqueIdForFileName.split(":`:");
				uniqueIdForFileName = str[0];
				if(str.length>=2){
					customHeaderDTO.contractNumber = str[1];
				}
			}
			if (uniqueIdForFileName != null && uniqueIdForFileName.startsWith("\""))
				uniqueIdForFileName = uniqueIdForFileName.substring(1, uniqueIdForFileName.length() - 1);
			String PDFName = uniqueIdForFileName + "_" + config.getUserName() + "_" + fileName;
log.info( "PDFName :"+PDFName);
			String pdfPath = config.getContextPath().substring(0, config.getContextPath().indexOf("ESCloud") + 7) + "/CustomImages/PDFTemplates/"
					+ config.getTenantId() + "/" + PDFName;
log.info( "pdfPath :"+pdfPath);
			String templatePath = path + "/Template.html";
log.info( "templatePath :"+templatePath);
			File f = new File(config.getContextPath().substring(0, config.getContextPath().indexOf("ESCloud") + 7) + "/CustomImages/PDFTemplates/"
					+ config.getTenantId());
			if (!f.exists())
				f.mkdirs();
			//https://htmobileuat.kloudgin.com/ESCloud/DownloadImageServlet?downloadType=stream&requestType=Templates&userId=1436&installId=98&images=WorkOrderCSSTemplate.zip
			String pdfURL = serverUrl + "DownloadImageServlet?downloadType=stream&requestType=WriteBackImages&installId=" + config.getTenantId() + "&images=" + PDFName
					+ "&userId="+userID;
			
			convertHTMLToPdf(pdfPath, templatePath,customHeaderDTO);
			
			File pdf = new File(pdfPath);
			InputStream stream = new FileInputStream(pdfPath);
			
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			int nRead;
			byte[] data = new byte[1024];
			while ((nRead = stream.read(data, 0, data.length)) != -1) {
				outputStream.write(data, 0, nRead);
			}
			outputStream.flush();
			//String serverUrl = "https://htmobileuat.kloudgin.com/ESCloud/";
			ClientHttpRequest req = new ClientHttpRequest(serverUrl+"services/ReportDataService/uploadCustomImage");
			req.setParameter("content-type", "application/zip");
			req.setParameter("Cookie","JtokenId="+config.getToken()+"; Path=/ESCloud/; HttpOnly\";");
			req.setParameter("SecretKey","JtokenId="+config.getToken());
			req.setParameter("installId", config.getTenantId());
			req.setParameter("userId",userID);
			req.setParameter("fileName", PDFName);
			req.setParameter("fileContent", outputStream.toByteArray());
			req.setParameter("filePath","WritebackImages");
			req.post();
			outputStream.close();
			
						
log.error( "PDF Deletion : " + pdf.delete());
			
			FileDTO file=new FileDTO();
			file.setFileURL(pdfURL);
			file.setByteArray(outputStream.toByteArray());
			file.setFileName(PDFName);
			file.setEntityId(uniqueIdForFileName);
			return file;
			//return pdfURL;
		} catch (MalformedURLException e) {
log.error( "Exception occurred in generatePDF()1 : " + e.getMessage());
			e.printStackTrace();
		} catch (IOException e) {
log.error( "Exception occurred in generatePDF()2 : " + e.getMessage());
			e.printStackTrace();
		} catch (RuntimeWorkerException e) {
log.error( "Exception occurred in generatePDF()3 : " + e.getMessage());
			e.printStackTrace();
		} catch (DocumentException e) {
log.error( "Exception occurred in generatePDF()4 : " + e.getMessage());
			e.printStackTrace();
		}
log.info( "<<generatePDF");
		return null;
	}
	
	public void convertHTMLToPdf(String pdfPath, String templatePath,CustomHeaderDTO customHeaderDTO) throws DocumentException, RuntimeWorkerException, IOException
	{
		Document document = new Document(PageSize.A4);
		document.setMargins(10, 10, 130, 40);
		PdfWriter writer = null;
		try {
			
			writer = PdfWriter.getInstance(document, new FileOutputStream(pdfPath));
			HeaderFooterPageEvent event = new HeaderFooterPageEvent(customHeaderDTO);
			event.setPath(templatePath);			
	        writer.setPageEvent(event);
	        
		} catch (FileNotFoundException e) {

			throw new FileNotFoundException();
		} catch (DocumentException e) {

			throw new DocumentException("UNABLE TO CREATE NEW PDF FILE");
		}
		document.open();
		try {
			 //document.add(new Paragraph("Enterprise Signals India Pvt Ltd-Confidential."));
			XMLWorkerHelper.getInstance().parseXHtml(writer, document, new FileInputStream(templatePath), Charset.forName("UTF-8"));
			
		} catch (FileNotFoundException e) {

			throw new FileNotFoundException("HTML TEMPLATE NOT FOUND AT REQUIRED PATH");
		} catch (RuntimeWorkerException re) {
			throw re;
		} catch (IOException e) {
			throw new IOException(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
		}
		document.close();

	}
	
	public static void main(String[] args){
		try {
			URL url = new URL("https://htmobileuat.kloudgin.com/ESCloud/DownloadImageServlet?downloadType=stream&requestType=Templates&userId=1436&installId=98&images=WorkOrderCSSTemplate.zip");
			String path = "C:/Users/bvuppala/Desktop/css/download/";
			DownloadZipUtil downloadZipUtil = new DownloadZipUtil();
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.addRequestProperty("content-type", "application/zip");
			conn.addRequestProperty("SecretKey","JtokenId=2CCD9A933B3B36CC0CEC37FE0BD25173");
			conn.addRequestProperty("Cookie","JtokenId=2CCD9A933B3B36CC0CEC37FE0BD25173; Path=/ESCloud/; Secure; HttpOnly");
			
			//this.connection.addRequestProperty("Cookie", cookie);
			//this.connection.addRequestProperty("SecretKey", "JtokenId="+tokenId);
			conn.setDoOutput(true);
			
			//conn.setRequestProperty("SecretKey","JtokenId="+config.getToken());
			InputStream inputStream = conn.getInputStream();
			ZipInputStream zipInputStream = new ZipInputStream(inputStream);
			ArrayList<String> al = downloadZipUtil.unzip(zipInputStream, path);
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
