package com.es.surfbi.dao;


import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import com.es.surfbi.query.Query;

public class ABaseDAO {

	private static final Logger log = LoggerFactory.getLogger(ABaseDAO.class.getName());
	private Map<String, Query> queries = null;

	public ABaseDAO() {

	}

	public Map<String, Query> getQueries() {
		return queries;
	}

	public void setQueries(Map<String, Query> queries) {
		this.queries = queries;
	}

	protected String setArray(String query, int[] array, int index) {
		if (query != null && array != null && array.length > 0) {
			String strArray = "";
			for (int i = 0; i < array.length; i++) {
				strArray = (strArray.length() > 0) ? strArray + ", " + array[i]
						: strArray + array[i];
			}

			int replaceIndex = -1;
			int i = 0;
			for (i = 0; i < index; i++) {
				if ((replaceIndex = query.indexOf('?', replaceIndex + 1)) > 0)
					continue;
				else
					log.error("Index not found...");
				throw new ArrayIndexOutOfBoundsException();
			}
			if (replaceIndex != -1 && i == index)
				query = query.substring(0, replaceIndex) + strArray
						+ query.substring(replaceIndex + 1);
		}
		return query;
	}
	
	protected String setList(String query, List<String> stringList, int index) {
		
		if (query != null) 
		{
			String result = "%";
			if(stringList.size() > 0)
			{
				String separator = ", ";
				int total = stringList.size() * separator.length();
				for (String s : stringList) {
				    total += s.length();
				}

				StringBuilder sb = new StringBuilder(total);
				for (String s : stringList) {
				    sb.append(separator).append("'"+s+"'");
				}

				result = sb.substring(separator.length());	
			}

			int replaceIndex = -1;
			int i = 0;
			for (i = 0; i < index; i++) {
				if ((replaceIndex = query.indexOf('?', replaceIndex + 1)) > 0)
					continue;
				else
					log.error("Index not found...");
				throw new ArrayIndexOutOfBoundsException();
			}
			if (replaceIndex != -1 && i == index)
				query = query.substring(0, replaceIndex) + result
						+ query.substring(replaceIndex + 1);
		}
		return query;
	}
	
	
	
	protected String getDateAsString(Date date) {
		if (date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy");
			return formatter.format(date);
		}
		return null;
	}
	
	protected long getDateInMillies(Date date)
	{
		if(date != null) {
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			log.info("Date in Milllies : " + cal.getTimeInMillis());
			return cal.getTimeInMillis();
		}
		return 0;
	}
	
	protected long getStringAsDateWithAppend2AM(String date) {
		if (date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yy");
			try {
				
				Calendar cal = Calendar.getInstance(); // creates calendar
			    cal.setTime(new java.sql.Date(formatter.parse(date).getTime())); // sets calendar time/date
			    cal.add(Calendar.HOUR_OF_DAY, 2); // adds one hour
			    return cal.getTimeInMillis(); 
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return 0;
	}
	
	protected long getStringAsDateWithAppend1159PM(String date) {
		if (date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yy");
			try {
				
				Calendar cal = Calendar.getInstance(); // creates calendar
			    cal.setTime(new java.sql.Date(formatter.parse(date).getTime())); // sets calendar time/date
			    cal.add(Calendar.HOUR_OF_DAY, 23); // adds one hour
			    cal.add(Calendar.MINUTE, 49); // adds one hour
			    System.out.println("Calendar "+cal.getTime());
			    return cal.getTimeInMillis(); 
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return 0;
	}
	
	public static void main(String[] args) {
		
		//Date date = new Date(2014,04, 30);
		//System.out.println(getStringAsDate("04/30/15"));
	}

	 
	
	protected Date getStringAsDate(String date) {
		if (date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yy");
			try {
				return new java.sql.Date(formatter.parse(date).getTime()); 
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return null;
	}
	
	

	public long last90Days()
	{
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, -90);
		return  cal.getTimeInMillis();
	}
	
	
	//Done
	public long getCurrentQuarterStartDate()
	{
		Calendar year=Calendar.getInstance();
		int month = year.get(Calendar.MONTH);
		if(month >= Calendar.JANUARY && month <= Calendar.MARCH)
		{
			year.set(Calendar.MONTH,0);
			year.set(Calendar.DAY_OF_MONTH,1);
		}else if(month >= Calendar.APRIL && month <= Calendar.JUNE)
		{
			year.set(Calendar.MONTH,3);
			year.set(Calendar.DAY_OF_MONTH,1);
		}else if(month >= Calendar.JULY && month <= Calendar.SEPTEMBER)
		{
			year.set(Calendar.MONTH,6);
			year.set(Calendar.DAY_OF_MONTH,1);
		}else
		{
			year.set(Calendar.MONTH,9);
			year.set(Calendar.DAY_OF_MONTH,1);
		}
		//java.util.Date startDate=year.getTime();
		return year.getTimeInMillis();
	}
	
	
	
	public long getCurrentQuarterEndDate()
	{
		Calendar year=Calendar.getInstance();
		int month = year.get(Calendar.MONTH);
		if(month >= Calendar.JANUARY && month <= Calendar.MARCH)
		{
			year.set(Calendar.MONTH,2);
			year.set(Calendar.DAY_OF_MONTH,year.getActualMaximum(Calendar.DAY_OF_MONTH));
		}else if(month >= Calendar.APRIL && month <= Calendar.JUNE)
		{
			year.set(Calendar.MONTH,5);
			year.set(Calendar.DAY_OF_MONTH,year.getActualMaximum(Calendar.DAY_OF_MONTH));
		}else if(month >= Calendar.JULY && month <= Calendar.SEPTEMBER)
		{
			year.set(Calendar.MONTH,8);
			year.set(Calendar.DAY_OF_MONTH,year.getActualMaximum(Calendar.DAY_OF_MONTH));
		}else
		{
			year.set(Calendar.MONTH,11);
			year.set(Calendar.DAY_OF_MONTH,year.getActualMaximum(Calendar.DAY_OF_MONTH));
		}
		return year.getTimeInMillis();
	}
	
	
	protected String getDateAsString(java.util.Date date, String format, String zone) 
	{
		if (date != null) 
		{
			if(format == null) {
				format = "MM/dd/yy";
			}
			DateFormat formatter = new SimpleDateFormat(format);
			if(zone != null) {
				formatter.setTimeZone(TimeZone.getTimeZone(zone));
			}

			return formatter.format(date);
		}
		return null;
	}
	
	protected static Long getCurrentDateInJoda(String timeZone)
	{
		  if(timeZone == null)
		  {
			  timeZone = "America/Los_Angeles";
		  }
		  DateTime jodaTime = new DateTime(System.currentTimeMillis(), DateTimeZone.forTimeZone(TimeZone.getTimeZone(timeZone)));
		  return  jodaTime.getMillis();
	}
	
	protected static Long getDateInTimeZoneFromJodaTime(String date, String time, String format, String userTimeZone) 
	{
		if(date == null || "".equalsIgnoreCase(date))
		{
			return null;
		}
		
		if(userTimeZone == null)
		{
			userTimeZone = "America/Los_Angeles";
		}

		String dateString = "";
		String SPACE = " ";

		if(format == null)
		{
			if(time != null && time.length() > 0)
			{
				dateString = date+" "+time;
			}else {
				dateString = date.split(SPACE)[0]+" "+date.split(SPACE)[1]+SPACE+date.split(SPACE)[2];
			}
			format = "dd-MMM-yyyy hh:mm a";
		}else {
			dateString = date;
		}


		final DateTimeFormatter df = DateTimeFormat.forPattern(format);
		DateTime jodaDate = df.withZone(DateTimeZone.forID(userTimeZone)).parseDateTime(dateString);
		return jodaDate.getMillis();
	}
	
	protected static Integer getStringToInt(String text) {
		  try {
		    return new Integer(text);
		  } catch (NumberFormatException e) {
		    return 0;
		  }
		}
	
	public static String setErrorMessage(String errStatement,Map<String, String> placeHolderValueMap)
	{
		if(placeHolderValueMap != null && placeHolderValueMap.size() > 0)
		{
			for(Map.Entry<String, String> entry : placeHolderValueMap.entrySet())
			{	
				String data =  (entry.getValue() != null) ? entry.getValue() : "";
				errStatement = errStatement.replace(entry.getKey(), data.toUpperCase());
			}
		}
		return errStatement;
	}
	
}
