package com.es.surfbi.util;


import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class Test {
	
		public static void main(String[] args) {
			String dateTime = convertLongToDate("1425538502000","America/Los_Angeles");
		}
		
		public static String convertLongToDate(String millis, String timezone){
			try{
				System.out.println("TIME ZONE");
				Date date = new Date(Long.parseLong(millis));
				SimpleDateFormat formatter = new SimpleDateFormat(
						"yyyy-MM-dd HH:mm:ss");
				formatter.setTimeZone(TimeZone.getTimeZone(timezone));
				System.out.println("COnverted Date"+formatter.format(date).toString());
				return formatter.format(date).toString();
			
			}catch (Exception e) {
				
				return null;
			}
		}

}
