package com.es.surfbi.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class SurfBIDateUtil {

	public java.sql.Date stringToDate(String date) {
		if (date != null) {
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");

			try {
				Date today = df.parse(date);
				java.sql.Date sqlDate = new java.sql.Date(today.getTime());
				return sqlDate;
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return null;

	}
	
	public java.util.Calendar stringToCalendar(String date) {
		if (date != null) {
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");

			try {
				Date today = df.parse(date);
				java.sql.Date sqlDate = new java.sql.Date(today.getTime());
				Calendar c= new GregorianCalendar();
				c.setTime(sqlDate);
				return c;
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return null;

	}
	
	public Calendar getCurrentDate() {
		  return Calendar.getInstance();
	}
	
	
	
}
