package com.es.surfbi.mail;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.util.ClientHttpRequest;
import com.es.surfbi.util.ConfigConstants;
import com.es.surfbi.util.Messages;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.surfbi.email.dto.AlertEmailTemplate;
import com.surfbi.email.exception.EmailServiceException;
import com.surfbi.email.service.SurfBIEmailService;


import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

public class WebEmailService {
	private static final Logger mLogger = LoggerFactory.getLogger(WebEmailService.class.getName());
	public void sendEmail(String htmlContent, String emailid, String subject) {
		mLogger.info(">>sendEmail-onetime mlogger -------1");
		
		
		AlertEmailTemplate alertMail = new AlertEmailTemplate();
		
		Map<String, String> tenantPropertiesMap = new HashMap<String, String>();

		tenantPropertiesMap.put("mail.smtp.host",Messages.getProperty(ConfigConstants.SMTP_HOST));
		tenantPropertiesMap.put("mail.smtp.port", Messages.getProperty(ConfigConstants.SMTP_PORT));
		tenantPropertiesMap.put("smtp.encryptionType", Messages.getProperty(ConfigConstants.ENCRYPTION_TYPE));
		tenantPropertiesMap.put("sender.email", "noreply@kloudgin.com");
		
		tenantPropertiesMap.put("mail.smtp.app.key",Messages.getProperty( ConfigConstants.APP_KEY));
		tenantPropertiesMap.put("mail.smtp.app.password", Messages.getProperty(ConfigConstants.APP_PASSWORD));

		mLogger.info(">>sendEmail-onetime tenantPropertiesMap properties set completed -mLogger---2");
		
		alertMail.setRecepientEmailAddress(emailid);
		alertMail.setSubjectLine(subject);
		alertMail.setInstallId(303);
		alertMail.setName();
		alertMail.setSenderFirstName("KGICS");
		alertMail.setSenderLastName("");
		alertMail.setReceiverFirstName("");
		alertMail.setReceiverLastName("");
		alertMail.setServerURL("");
		alertMail.setSalesCentralDeskTopUrl("");
		alertMail.setSalesCentralDeviceUrl("");
		alertMail.setEscloudDeskTopUrl("");
		alertMail.setEscloudDeviceUrl("");
		alertMail.setHasTempalte(false);
		alertMail.setContent(htmlContent);
		alertMail.setProjectType("Alerts Services");
		alertMail.setPageId("");
		alertMail.setTakeActionUrl("");
		alertMail.setCovertToPDF(false);
		//alertMail.setAttachments(attachments);
		try {
			mLogger.info(">>>>>--------Email started ");
			new SurfBIEmailService().sendEmail(alertMail, tenantPropertiesMap);

			mLogger.info("Email sent successfully");

		} catch (EmailServiceException e) {

			mLogger.info( "Email send failed" + e.getMessage());
			e.printStackTrace();
		}catch (Exception e) {

			mLogger.info( "Email send failed in exception " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	public boolean sendSMSAlert(Set<String> phoneList, String content,String subject) throws IOException 
	{
		//content = replaceSenderNameInContent(content, config, emailList);
//		String serverUrl = "https://cuatmobile.kloudgin.com/ESCloud/services/AlertNotificationService/sendAlerts";
		String serverUrl = DataAccessFactory.instance().getProperty("ESCLOUD_SERVER_URL")+"services/AlertNotificationService/sendAlerts";
		
		mLogger.info(">> SMS Sending for:  "+ phoneList + "     Subject: " + subject + 	", ServerURL : " + serverUrl);

		ClientHttpRequest req = new ClientHttpRequest(serverUrl);
		JSONObject parentJson = new JSONObject();
		net.sf.json.JSONArray jsonArray = new JSONArray();
		for (String phoneNum : phoneList) {
			JSONObject json = new JSONObject();
			json.put("fromEmail", "");
			json.put("toEmail", "");
			json.put("phoneNo", phoneNum);
			json.put("deliveryMode", "SMS");
			json.put("msg", content);
			json.put("functionalCategory", "");
			json.put("userName", DataAccessFactory.instance().getProperty("FSM_USER_NAME"));
			json.put("subject", subject);
			parentJson.put("alert", json);
			jsonArray.add(parentJson);
		}

		req.setParameter("tenantName", "Greenlight");
		req.setParameter("userName",DataAccessFactory.instance().getProperty("FSM_USER_NAME"));
		req.setParameter("json", jsonArray.toString());

		InputStream resp = req.post();
		if (resp != null) 
		{
			BufferedReader rd;
			try 
			{
				rd = new BufferedReader(new InputStreamReader(resp, "UTF-8"));
				String line;
				StringBuffer response = new StringBuffer();
				while ((line = rd.readLine()) != null) 
				{
					System.out.println(line);
					response.append(line);
					response.append("\n");
				}
				rd.close();
				if (response.toString().contains("1")) 
				{
					return true;
				}
			} 
			catch (Exception e) 
			{

			}
		}
		mLogger.info("<< sendSMSAlert--END ");
		return false;
		
	}
	
	public static void main(String[] args) {
		
		String  token = new String(TokenGenerator.uniqueKeyGenerator(10));
		System.out.println( token);
		WebEmailService es = new WebEmailService();
		String htmlContent2 = ""
				+ "<html>"
				+"<a href=\"http://localhost:8080/ROAMAdmin/pages/home.html?scp=Y#no-back-button\""
				+ token
				+ "> "
				+ token
				+ "</a>"
				+ "/<html>";
		
		String htmlContent = "<html>"+
				"<body>"+
				"<table width=\"70%\" style=\"margin: 5% 5% 5% 5%\"; border=\"0\" bgcolor=\"#009900\" cellpadding=\"15\" cellspacing=\"0\" >"+
				"<tr><td>"+
				"<table width=\"100%\" border=\"0\" bgcolor=\"#CAEBB1\" cellspacing=\"25\" cellpadding=\"5\">"+
				"<th style=\"text-align: left; font-size:40;\"><font size=\"6\">New Appointment</font></th>"+
				"</table>"+
				""+
				"<font size=\"4\" ><table width=\"100%\" border=\"0\"  cellspacing=\"25\" cellpadding=\"5\" bgcolor=\"#FFFFFF\" style=\"font-size:28;\">"+
				"<tr><td >"+
				" <font size=\"5\">The following appointment has been booked..!</font>"+
				" </td></tr>"+
				"<tr><td style=\"text-align: left;\">"+
				"For @name@ @emailId@ @phone@"+
				"</td></tr>"+
				"<tr><td style=\"text-align: left;\">"+
				"on @date@"+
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
				"</table></font>"+
				"</td></tr>"+
				"</table>"+
				"</body>"+
				"</html>";
		htmlContent = htmlContent.replace("@name@", "Vijaya Krishna");
		htmlContent = htmlContent.replace("@emailId@", "vakkala@kloudgin.com");
		htmlContent = htmlContent.replace("@phone@", "9030509078");
		htmlContent = htmlContent.replace("@date@", "06-27-2019 08:00AM-09:00AM Thursday");
		htmlContent = htmlContent.replace("@address@", "Hyderabad");
		htmlContent = htmlContent.replace("@notes@", "sample notess");
		
		es.sendEmail(HTMLTemplate.htmlContent , "vakkala@kloudgin.com", "My Subject");
		System.out.println("fff");
	}

}
