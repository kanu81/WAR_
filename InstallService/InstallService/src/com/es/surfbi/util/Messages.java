
package com.es.surfbi.util;

import java.io.InputStream;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;

/**
 * 
 * @author
 */
public class Messages {

	static Properties objProps = null;
	private static final String CONFIG_FILE = "com/es/platform/common/resources/Messages.properties";
	
	static Properties emailProps = null;
	private static final String EMAIL_CONFIG_FILE = "com/es/platform/common/resources/EmailConfig.properties";
	
	
	static {
		loadProperties();
		loadEmailProperties();
	}

	public static synchronized void loadProperties() {
		InputStream inputStream = null;
		try {
			inputStream = Messages.class.getClassLoader().getResourceAsStream(CONFIG_FILE);
			objProps = new Properties();
			objProps.load(inputStream);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (inputStream != null) {
					inputStream.close();
					inputStream = null;
				}
			} catch (Exception e) {}
		}
	}
	public static String getProperty(String key,String messageA){
		String errorMessage = "";
		if (objProps!=null && !StringUtils.isEmpty(key)){
			errorMessage=objProps.getProperty(key);
		}
		if (!StringUtils.isEmpty(messageA)){
			errorMessage = errorMessage.replace("{A}",messageA);
		}else {
			errorMessage = errorMessage.replace("{A}","");
		}
		return errorMessage;
	}
	public static String getProperty(String key,String messageA,String messageB){
		String errorMessage = "";
		if (objProps!=null && !StringUtils.isEmpty(key)){
			errorMessage=objProps.getProperty(key);
		}
		if (!StringUtils.isEmpty(messageA)){
			errorMessage = errorMessage.replace("{A}",messageA);
		}else {
			errorMessage = errorMessage.replace("{A}","");
		}
		if (!StringUtils.isEmpty(messageB)){
			errorMessage = errorMessage.replace("{B}",messageB);
		}else {
			errorMessage = errorMessage.replace("{B}","");
		}
		return errorMessage;
	}
	public static String getProperty(String key,String messageA,String messageB,String messageC) {
		String errorMessage = "";
		if (objProps!=null && !StringUtils.isEmpty(key)){
			errorMessage = objProps.getProperty(key);
			if (!StringUtils.isEmpty(messageA)){
				errorMessage = errorMessage.replace("{A}",messageA);
			}else {
				errorMessage = errorMessage.replace("{A}","");
			}
			if (!StringUtils.isEmpty(messageB)){
				errorMessage = errorMessage.replace("{B}",messageB);
			}else {
				errorMessage = errorMessage.replace("{B}","");
			}
			if (!StringUtils.isEmpty(messageC)){
				errorMessage = errorMessage.replace("{C}",messageC);
			}else {
				errorMessage = errorMessage.replace("{C}","");
			}
		}
		return errorMessage;
	}
	
	public static String getProperty(String key, String... message) {
		String errorMessage = "";
		char ch = 'A';
		if (objProps != null && !StringUtils.isEmpty(key) && message!=null) {
			errorMessage = objProps.getProperty(key);
			for (int i = 0; i < message.length; i++) {
				if (!StringUtils.isEmpty(message[i])) {
					errorMessage = errorMessage.replace("{" + ch + "}", message[i]);					
				}else{
					errorMessage = errorMessage.replace("{" + ch + "}", "");
				}
				ch++;
			}
		}
		
		errorMessage = errorMessage.replaceAll("^[{]{1}[A-Z]{1}[}]{1}]$", "");
		return errorMessage;
	}
	public static synchronized void loadEmailProperties() {
		InputStream inputStream = null;
		try {
			inputStream = Messages.class.getClassLoader().getResourceAsStream(EMAIL_CONFIG_FILE);
			emailProps = new Properties();
			emailProps.load(inputStream);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (inputStream != null) {
					inputStream.close();
					inputStream = null;
				}
			} catch (Exception e) {}
		}
	}
	public static String getProperty(String name)
	{
		return emailProps.getProperty(name);
	}
	
	public static void main(String[] args) {
		
	}
}
