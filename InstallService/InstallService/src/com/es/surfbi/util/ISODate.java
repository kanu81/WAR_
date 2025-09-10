package com.es.surfbi.util;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang.StringUtils;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ISODate {

	private static final Logger	log	= LoggerFactory.getLogger(ISODate.class);
	// private static final SimpleDateFormat _formatter = new
	// SimpleDateFormat(ISO_FORMAT);
	public static String ISO_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSZZ";
	public static final String ISODateFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
	public static String MongoDateFormat = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
	public static final String DEFAULT_DATE_FORMAT = "dd-MMM-yyyy";
	public static final String DEFAULT_DATE_TIME_FORMAT = "dd-MMM-yyyy HH:mm";
	public static final String ISO_DATE_ONLY_FORMAT = "yyyy-MM-dd";
	public static final String ISO_DATE_24HR_TIME_FORMAT = "yyyy-MM-dd HH:mm";

	public static final String MONTH_DAY_FORMAT = "MM-dd-yyyy";
	public static final String MONTH_DAY_FORMAT_SLASH = "MM/dd/yyyy";
	public static final String MONTH_DAY_FORMAT_TIME_SLASH = "MM/dd/yyyy HH:mm";
	public static final String TIME_FORMAT = "hh:mm a";
	public static final String TIME_FORMAT_24HR_NO_SECS = "HH:mm";
	public static final String TIME_FORMAT_24HR = "HH:mm:ss";
	// public static String defaultTimeZone = "Europe/London";
	public static String defaultTimeZone = "America/Los_Angeles";
	public static String ISODateFormatCrewCalendar = "yyyy-MM-dd'T'HH:mm:ss";
	public static final String MONTH_DAY_FORMAT_TIME = "MM-dd-yyyy HH:mm:ss";
	public static final String MONTH_DATE_TIME_FORMAT = "dd MMM yyyy HH:mm";
	public static final String MONTH_DAY_TIME_FORMAT = "MM-dd-yyyy HH:mm";
	public static final String ISO_DATE_TIME_FORMAT = "yyyy-MM-dd'T'hh:mm a";
	public static final String ISO_DATE_TIME_FORMAT_WITH_TIMEZONE = "yyyy-MM-dd'T'HH:mm:ss:SSS";
	public static final String ISO_DATE_24HR_TIME_FORMAT_SECS = "yyyy-MM-dd HH:mm:ss";
	public static final String MONTH_DAY_FORMAT_TIME_SLASH_SECS = "MM/dd/yyyy HH:mm:ss";
	public static final String DEFAULT_DATE_TIME_FORMAT_SECS = "dd-MMM-yyyy HH:mm:ss";
	public static final String MONTH_DAY_FORMAT_SPACE = "MM dd yyyy";
	public static final String ISO_DATE_24HR_TIME_FORMAT_MYSQL_DATE = "yyyy-MM-dd HH:mm:ss";
	public static final String MMM_DAY_FORMAT_SPACE = "MMM-dd-yyyy";
	public static final String MMM_YYYY_FORMAT = "MMM-yyyy";
	public static final String DEFAULT_DATE_12HR_TIME_FORMAT = "dd-MMM-yyyy hh:mm a";
	public static final String DATE_MONTH_FORMAT_TIME_SLASH_SECS = "dd/MM/yyyy HH:mm:ss";
	public static final String DATE_TIME_PRINT_FORMAT = "EEE MMM dd HH:mm zzz yyyy";
	public static final String DATE_TIME_PRINT_FORMAT_1 = "EEEE, MMMM dd, yyyy";
	public static final String DEFAULT_DATE_TIME_FORMAT_SPACE = "dd MMM yyyy HH:mm:ss z";
	public static final String DEFAULT_DATE_TIME_FORMAT_AMPM = "dd-MMM-yyyy'T'hh:mm a";
	public static final String DATE_MONTH_FORMAT_SLASH = "dd/MM/yyyy";
	public static final String MONTH_DAY_FORMAT_TIME_SLASH_SECS_T = "MM/dd/yyyy 'T'HH:mm:ss";
	public static final String MONTH_DAY_FORMAT_TIME_AMPM = "MM-dd-yyyy hh:mm a";
	public static final String DATE_TIME_PRINT_FORMAT_2 = "MMM dd,yyyy";
	public static final String WEEK_NUM_FORMAT = "yyyyMMdd";
	public static final String EEEE_MMMM_DD_YYYY = "EEEE, MMMM dd, yyyy";
	public static final String MMMM_DD_YYYY = "MMMM dd, yyyy";

	/*
	 * static { _formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
	 * // _formatter.setTimeZone(TimeZone.getDefault()); }
	 */
	public static Date parse(String date) {
		Date formattedDate = null;

		try {
			SimpleDateFormat _formatter = new SimpleDateFormat(ISO_FORMAT);
			_formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
			formattedDate = _formatter.parse(date);
		} catch (ParseException e) {
			
				log.error("ParseException: " + e.getMessage());
		}

		return formattedDate;
	}

	public static Date parse(String date, String dateFormat, String timeZone) {
		Date formattedDate = null;

		try {
			SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
			if (timeZone != null)
				formatter.setTimeZone(TimeZone.getTimeZone(timeZone));
			formattedDate = formatter.parse(date);
		} catch (ParseException e) {
			
				log.error("ParseException: " + e.getMessage());
		}

		return formattedDate;
	}

	/** Returns the given date with the time set to the start of the day. */
	public static Date getStart(Date date, String timeZone) {
		return clearTime(date, timeZone);
	}
	public static String todayAsString(String timeZone) {
		return todayAsString(null, timeZone);
	}
	public static String todayAsString(String dateFormat, String timeZone) {
		if(dateFormat == null)
			dateFormat = ISO_FORMAT;
        SimpleDateFormat dateFormatter = new SimpleDateFormat(dateFormat);
        dateFormatter.setTimeZone(TimeZone.getTimeZone(timeZone));
        return dateFormatter.format(today(timeZone));
    }

	public static Date today(String timeZone) {
        return DateUtils.resetTime(new Date(), new com.es.surfbi.documents.TimeTemplate(0,0), timeZone);
    }

	/** Returns the given date with the time values cleared. */
	public static Date clearTime(Date date, String timeZone) {
		if (date == null) {
			return null;
		}
		Calendar c = Calendar.getInstance();
		if (timeZone != null)
			c.setTimeZone(TimeZone.getTimeZone(timeZone));
		c.setTime(date);

		c.set(Calendar.HOUR_OF_DAY, 0);
		c.set(Calendar.MINUTE, 0);
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.MILLISECOND, 0);
		return c.getTime();
	}

	public static Date getEnd(Date date, String timeZone) {
		if (date == null) {
			return null;
		}
		Calendar c = Calendar.getInstance();
		if (timeZone != null)
			c.setTimeZone(TimeZone.getTimeZone(timeZone));
		c.setTime(date);

		c.set(Calendar.HOUR_OF_DAY, 23);
		c.set(Calendar.MINUTE, 59);
		c.set(Calendar.SECOND, 59);
		c.set(Calendar.MILLISECOND, 999);
		return c.getTime();
	}

	public static String toString(Date date, String dateFormat, String timeZone) {
		SimpleDateFormat dateFormatter = new SimpleDateFormat(dateFormat);
		dateFormatter.setTimeZone(TimeZone.getTimeZone(timeZone));
		if (date != null)
			return dateFormatter.format(date);
		return "";
	}

	public static String toString(Date date, String dateFormat) {
		return toString(date, dateFormat, defaultTimeZone);
	}

	public static String dateAsString(Date date) {
		SimpleDateFormat _formatter = new SimpleDateFormat(ISO_FORMAT);
		_formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
		return _formatter.format(date).toString();
	}

	public static String dateAsString(Date date, String dateFormat) {
		if (date != null) {
			if (dateFormat == null) {
				dateFormat = ISO_DATE_ONLY_FORMAT;
			}
			SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
			formatter.setTimeZone(TimeZone.getTimeZone(ResourceURLs.defaultTimeZone));
			try {
				return formatter.format(date).toString();
			} catch (Exception e) {
				log.error( "Exception occurred while converting the date to string : " + e.getMessage());
			}
		}
		return null;
	}

	public static Date dateWithTimeStamp() {
		Calendar cal = Calendar.getInstance();
		cal.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.clear(Calendar.AM_PM);
		cal.clear(Calendar.MINUTE);
		cal.clear(Calendar.SECOND);
		cal.clear(Calendar.MILLISECOND);
		return cal.getTime();
	}

	public static int getDifferenceInDays(String startDate, String endDate, String dateFormat) {
		SimpleDateFormat myFormat = new SimpleDateFormat(dateFormat);
		Long numOfDays = 0L;
		try {
			Date date1 = myFormat.parse(startDate);
			Date date2 = myFormat.parse(endDate);
			long diff = date2.getTime() - date1.getTime();
			numOfDays = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);

		} catch (ParseException e) {
			e.printStackTrace();
		}
		return numOfDays.intValue();
	}
	
	public static int getDifferenceInHours(String startDate, String endDate, String dateFormat, String timeZone) {
		SimpleDateFormat myFormat = new SimpleDateFormat(dateFormat);
		Long numOfDays = 0L;
		try {
			Date date1 = myFormat.parse(startDate);
			Date date2 = myFormat.parse(endDate);
			long diff = date2.getTime() - date1.getTime();
			numOfDays = TimeUnit.HOURS.convert(diff, TimeUnit.MILLISECONDS);

		} catch (ParseException e) {
			e.printStackTrace();
		}
		return numOfDays.intValue();
	}

	public static String nowAsString() {
		SimpleDateFormat _formatter = new SimpleDateFormat(ISO_FORMAT);
		_formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
		return _formatter.format(new Date()).toString();
	}

	public static Date nowAsDate() {
		return new Date();
	}

	public static String getYesterdayUTCStartTime() {
		Date today = DateUtils.resetTime(new Date(), new com.es.surfbi.documents.TimeTemplate(0, 0, 0),
				DateUtils.UTC_TIME_ZONE);
		Date yday = new Date(today.getTime() - 24 * 60 * 60 * 1000);
		return toString(yday, ISODateFormat, DateUtils.UTC_TIME_ZONE);
	}

	public static java.util.Date getStringAsDate(String date, String dateFormat) {
		if (date != null) {
			if (dateFormat == null) {
				dateFormat = MONTH_DAY_FORMAT;
			}
			SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
			try {
				return formatter.parse(date);
			} catch (ParseException e) {
				log.error( "Exception occurred while converting the string to date : " + e.getMessage());
			}
		}
		return null;
	}

	public static String getCurrentDateInISOFormat() {
		SimpleDateFormat _formatter = new SimpleDateFormat(ISO_FORMAT);
		_formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.clear(Calendar.AM_PM);
		cal.clear(Calendar.MINUTE);
		cal.clear(Calendar.SECOND);
		cal.clear(Calendar.MILLISECOND);
		return _formatter.format(cal.getTime());

	}

	public static String getTomorrowDateInISOFormat() {
		SimpleDateFormat _formatter = new SimpleDateFormat(ISO_FORMAT);
		_formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
		DateTime now = new DateTime();
		DateTime tomorrow = now.plusDays(1);
		java.util.Date tomorrowAsJUDate = tomorrow.toDate();

		Calendar cal = Calendar.getInstance();
		cal.setTime(tomorrowAsJUDate);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.clear(Calendar.AM_PM);
		cal.clear(Calendar.MINUTE);
		cal.clear(Calendar.SECOND);
		cal.clear(Calendar.MILLISECOND);
		return _formatter.format(cal.getTime());
	}

	public static Double getUsageTimeDifferenceBetweenDates(String date1, String date2, String format) {

		DateTime d1 = new DateTime(parse(date1).getTime());
		DateTime d2 = new DateTime(parse(date2).getTime());

		long diffInMillis = d2.getMillis() - d1.getMillis();
		Double diff = 0.0;
		if ("hours".equalsIgnoreCase(format))
			diff = diffInMillis / (1000.0 * 60.0 * 60.0);
		else if ("minutes".equalsIgnoreCase(format))
			diff = diffInMillis / (1000.0 * 60.0);

		return diff;
	}

	public static Long getTimeDifferenceBetweenDates(String date1, String date2, String format) {

		DateTime d1 = new DateTime(parse(date1).getTime());
		DateTime d2 = new DateTime(parse(date2).getTime());

		long diffInMillis = d2.getMillis() - d1.getMillis();
		if ("hours".equalsIgnoreCase(format))
			return diffInMillis / (1000 * 60 * 60);
		else if ("minutes".equalsIgnoreCase(format))
			return diffInMillis / (1000 * 60);
		else
			return diffInMillis;
	}

	/*
	 * public static void main(String[] args) { }
	 */

	/*
	 * public static String convertFormat(String date, String dateFormat) {
	 * if(date != null) { if(dateFormat == null){ dateFormat = MONTH_DAY_FORMAT;
	 * } SimpleDateFormat formatter = new SimpleDateFormat(dateFormat); try{
	 * return formatter.format(_formatter.parse(date)); }catch (ParseException
	 * e) { TenantLogger.error(null,
	 * "Exception occurred while converting the format for the string: "
	 * +e.getMessage()); } } return null; }
	 */

	public static String convertFormat(String date, String dateFormat) {
		try {
			return convertFormat(date, null, defaultTimeZone, defaultTimeZone, dateFormat, null);
		} catch (Exception e) {
			log.error( "Exception occurred in converting the " + date + " to format : " + dateFormat);
			return null;
		}
	}

	public static String convertFormat(String date, String dateFormat, String tenantId) {
		try {
			return convertFormat(date, null, defaultTimeZone, defaultTimeZone, dateFormat, tenantId);
		} catch (Exception e) {
			log.error( "Exception occurred in converting the " + date + " to format : " + dateFormat);
			return null;
		}
	}

	public static String convertFormat(String fromDateTime, String fromDateFormat, String fromTimeZoneString,
			String toTimeZoneString, String outputDateFormat, String tenantId) {
		return convertFormat(fromDateTime, fromDateFormat, fromTimeZoneString, toTimeZoneString, outputDateFormat,
				tenantId, 0);
	}

	public static String convertFormat(String fromDateTime, String fromDateFormat, String fromTimeZoneString,
			String toTimeZoneString, String outputDateFormat, String tenantId, int addDays) {

		SimpleDateFormat _formatter = new SimpleDateFormat(ISO_FORMAT);
		_formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));

		Long time = null;
		if (!StringUtils.isEmpty(fromDateTime)) {
			try {
				if (fromDateFormat != null) {
					SimpleDateFormat formatter = new SimpleDateFormat(fromDateFormat);
					formatter.setTimeZone(TimeZone.getTimeZone(fromTimeZoneString));
					time = formatter.parse(fromDateTime).getTime();

				} else {
					time = _formatter.parse(fromDateTime).getTime();
				}

				if (addDays != 0) {
					Calendar cal = Calendar.getInstance();
					cal.setTime(new Date(time));
					cal.add(Calendar.DAY_OF_MONTH, addDays);
					cal.set(Calendar.HOUR_OF_DAY, 0);
					cal.clear(Calendar.AM_PM);
					cal.clear(Calendar.MINUTE);
					cal.clear(Calendar.SECOND);
					cal.clear(Calendar.MILLISECOND);
					time = cal.getTimeInMillis();
				}
				final DateTimeZone fromTimeZone = DateTimeZone.forID(fromTimeZoneString);
				final DateTimeZone toTimeZone = DateTimeZone.forID(toTimeZoneString);
				final DateTime dateTime = new DateTime(time, fromTimeZone);
				final DateTimeFormatter outputFormatter = DateTimeFormat.forPattern(outputDateFormat)
						.withZone(toTimeZone);
				return outputFormatter.print(dateTime);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				log.info( "Exception occurred in the convertFormat method : " + e.getMessage());
			}
		}
		return null;

		/*
		 * if(date != null) { if(dateFormat == null){ dateFormat =
		 * MONTH_DAY_FORMAT; } SimpleDateFormat formatter = new
		 * SimpleDateFormat(dateFormat); try{ return
		 * formatter.format(_formatter.parse(date)); }catch (ParseException e) {
		 * TenantLogger.error(null,
		 * "Exception occurred while converting the format for the string: "
		 * +e.getMessage()); } } return null;
		 */
	}

	public static String convertIntoISOFormat(String date, String dateFormat) {
		SimpleDateFormat _formatter = new SimpleDateFormat(ISO_FORMAT);
		_formatter.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));

		if (date != null) {
			// log.info("Date : "+date +" date format :
			// "+dateFormat);
			if (dateFormat == null) {
				dateFormat = MONTH_DAY_FORMAT;
			}
			SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
			try {
				return _formatter.format(formatter.parse(date));
			} catch (ParseException e) {
				log.error(
						"Exception occurred while converting the format for the string: " + e.getMessage());
			}
		}
		return null;
	}

	public static String convertBetweenFormats(String date, String currentDateFormat, String newDateFormat) {
		if (date != null) {
			try {
				DateTimeFormatter dtf = DateTimeFormat.forPattern(currentDateFormat);
				DateTime jodatime = dtf.parseDateTime(date);
				DateTimeFormatter dtfOut = DateTimeFormat.forPattern(newDateFormat);
				return dtfOut.print(jodatime);
			} catch (Exception e) {
				log.error( "Exception occurred while converting the format for the string: " + e.getMessage());
			}
		}
		return null;
	}

	public static String convertMillisIntoHoursAndMinutes(Long millis) {
		String time = null;
		if (millis > 0) {
			Long minutes = millis / (1000 * 60);
			Long hours = minutes / 60;
			minutes = minutes % 60;

			if (hours < 10 && hours >= 0) {
				time = "0" + hours.intValue();
			} else {
				time = hours.intValue() + "";
			}

			if (minutes < 10 && minutes >= 0) {
				time += ":" + "0" + minutes.intValue();
			} else {
				time += ":" + minutes.intValue();
			}
		} else {
			time = "00:00";
		}

		return time;
	}

	public static String convertTimeZones(final String fromTimeZoneString, final String toTimeZoneString,
			final String fromDateTime, String dateFormat) {
		final DateTimeZone fromTimeZone = DateTimeZone.forID(fromTimeZoneString);
		final DateTimeZone toTimeZone = DateTimeZone.forID(toTimeZoneString);
		final DateTime dateTime = new DateTime(fromDateTime, fromTimeZone);
		final DateTimeFormatter outputFormatter = DateTimeFormat.forPattern(dateFormat).withZone(toTimeZone);
		return outputFormatter.print(dateTime);
	}

	public static String convertLongToISODate(String millis, String tenantId) {
		try {
			if (millis != null && !millis.isEmpty()) {
				Date date = new Date(Long.parseLong(millis));
				return dateAsString(date);
			}
		} catch (Exception e) {
			log.error( "Exception occurred in convertLongToISODate method : " + e.getMessage());
		}
		return null;
	}

	public static Date date(int year, int month, int day, String timeZone) {
		Calendar calendar = Calendar.getInstance();
		calendar.clear();
		calendar.setTimeZone(TimeZone.getTimeZone(timeZone));
		calendar.set(Calendar.DATE, day);
		calendar.set(Calendar.MONTH, month);
		calendar.set(Calendar.YEAR, year);
		return calendar.getTime();
	}

	public static String getISODateFormat(String tenantId, String date, String inputDateFormat) {

		String outputDate = null;

		DateFormat inputdateFormat = new SimpleDateFormat(inputDateFormat);
		inputdateFormat.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));
		try {
			Date appointmentdate = inputdateFormat.parse(date);

			String isoformat = ISODateFormat;
			DateFormat dateFormat = new SimpleDateFormat(isoformat);
			dateFormat.setTimeZone(TimeZone.getTimeZone(defaultTimeZone));

			outputDate = dateFormat.format(appointmentdate);

		} catch (Exception e) {
			log.info( "Unable to Converted date ");
			outputDate = date;
			e.printStackTrace();
		}
		log.info( "Converted date from " + date + " to iso format" + outputDate);
		return outputDate;
	}

	public static Date addHours(Date startDate, Integer hour) {
		return addHours(startDate, hour, null);
	}

	public static Date addHours(Date startDate, Integer hour, String timeZone) {

		Calendar calendar = getCalendarInstance(startDate, timeZone);

		calendar.add(Calendar.HOUR, hour);

		return calendar.getTime();

	}

	public static Date addDays(Date startDate, Integer days) {
		return addDays(startDate, days, null);
	}

	public static Date addDays(Date startDate, Integer days, String timeZone) {

		Calendar calendar = getCalendarInstance(startDate, timeZone);

		calendar.add(Calendar.DATE, days);

		return calendar.getTime();

	}

	public static String addDays(String date, String dateFormat, Integer days, String timeZone) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
			Calendar c = Calendar.getInstance();
			c.setTime(sdf.parse(date));
			c.add(Calendar.DATE, 1); // number of days to add

			date = sdf.format(c.getTime());
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return date;
	}

	public static Calendar getCalendarInstance(Date date, String timeZone) {

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		if (timeZone == null || timeZone.isEmpty()) {
			timeZone = defaultTimeZone;
		}

		calendar.setTimeZone(TimeZone.getTimeZone(timeZone));

		return calendar;
	}

	public static void main(String[] args) {
		String scheduledActivityStartDate = "2014-12-13T14:55:00";
		try {
			getTimeZoneListWithCode();

		} catch (Exception e) {
			e.printStackTrace();
		}
		// Double time =
		// getUsageTimeDifferenceBetweenDates("2016-09-22T11:55:23.192+0000","2016-09-22T11:58:23.192+0000",
		// "minutes");
		String dateStr = "23-SEP-2016";
		Date date = ISODate.parse(dateStr, DEFAULT_DATE_FORMAT, DateUtils.UTC_TIME_ZONE);
		String outStr = ISODate.convertFormat(dateStr, DEFAULT_DATE_FORMAT, DateUtils.UTC_TIME_ZONE,
				DateUtils.UTC_TIME_ZONE, MongoDateFormat, "", 0);
	}

	public static Object getMongoDateValue(String dateStr, String dateFormat) {
		String outStr = ISODate.convertFormat(dateStr, dateFormat, DateUtils.UTC_TIME_ZONE, DateUtils.UTC_TIME_ZONE,
				ISODateFormat, "", 0);
		Object obj = null;
		try {
			obj = new SimpleDateFormat(ISODateFormat).parse(outStr);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return obj;
		// return "ISODate(\""+outStr+"\")";
	}

	public static String convertFormatGetStartOfDay(String fromDateTime, String fromDateFormat, String toTimeZoneString,
			String outputDateFormat) {

		if (fromDateTime != null && fromDateTime != "") {
			SimpleDateFormat dateFormatter = new SimpleDateFormat(fromDateFormat);
			dateFormatter.setTimeZone(TimeZone.getTimeZone(toTimeZoneString));
			try {
				// Date formattedDate = dateFormatter.parse(fromDateTime);
				// SimpleDateFormat outputDateFormatter = new
				// SimpleDateFormat(outputDateFormat);
				// outputDateFormatter.setTimeZone(TimeZone.getTimeZone(toTimeZoneString));
				// String newdate = outputDateFormatter.format(formattedDate);

				Date formattedDate = dateFormatter.parse(fromDateTime);
				formattedDate = getStart(formattedDate);

				SimpleDateFormat outputDateFormatter = new SimpleDateFormat(outputDateFormat);
				outputDateFormatter.setTimeZone(TimeZone.getTimeZone(toTimeZoneString));
				String newdate = outputDateFormatter.format(formattedDate);

				return newdate;

				// Date newdate = outputDateFormatter.parse(formattedDate);

			} catch (Exception e) {
				e.printStackTrace();
				return null;
			}
		} else {
			return "";
		}
	}

	public static Date getStart(Date date) {
		return clearTime(date);
	}

	public static Date clearTime(Date date) {
		if (date == null) {
			return null;
		}
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		c.set(Calendar.HOUR_OF_DAY, 0);
		c.set(Calendar.MINUTE, 0);
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.MILLISECOND, 0);
		return c.getTime();
	}

	public static String convertFormats(String date, String currentDateFormat, String newDateFormat) {
		if (date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat(currentDateFormat);
			SimpleDateFormat newFormatter = new SimpleDateFormat(newDateFormat);
			formatter.setTimeZone(TimeZone.getTimeZone(ResourceURLs.defaultTimeZone));
			newFormatter.setTimeZone(TimeZone.getTimeZone(ResourceURLs.defaultTimeZone));
			try {
				return newFormatter.format(formatter.parse(date));
			} catch (ParseException e) {
				log.error(
						"Exception occurred while converting the format for the string: " + e.getMessage());
			}
		}
		return null;
	}

	public static Date getDayEnd(Date date, String timeZone) {
		if (date == null) {
			return null;
		}
		Calendar c = Calendar.getInstance();
		if (timeZone != null)
			c.setTimeZone(TimeZone.getTimeZone(timeZone));
		c.setTime(date);
		c.set(Calendar.HOUR_OF_DAY, 23);
		c.set(Calendar.MINUTE, 59);
		c.set(Calendar.SECOND, 59);
		c.set(Calendar.MILLISECOND, 999);
		return c.getTime();
	}

	public static Date getDayStart(Date date, String timeZone) {
		if (date == null) {
			return null;
		}
		Calendar c = Calendar.getInstance();
		if (timeZone != null)
			c.setTimeZone(TimeZone.getTimeZone(timeZone));
		c.setTime(date);
		c.set(Calendar.HOUR_OF_DAY, 0);
		c.set(Calendar.MINUTE, 0);
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.MILLISECOND, 0);
		return c.getTime();
	}

	public static Date endOfDay(Date date) {
		if (date == null) {
			return null;
		}
		Calendar c = Calendar.getInstance();
		c.setTime(date);
		c.set(Calendar.HOUR_OF_DAY, 23);
		c.set(Calendar.MINUTE, 59);
		c.set(Calendar.SECOND, 59);
		c.set(Calendar.MILLISECOND, 59);
		return c.getTime();
	}

	public static String convertFormatGetEndOfDay(String fromDateTime, String fromDateFormat, String toTimeZoneString,
			String outputDateFormat) {

		if (fromDateTime != null && fromDateTime != "") {
			SimpleDateFormat dateFormatter = new SimpleDateFormat(fromDateFormat);
			dateFormatter.setTimeZone(TimeZone.getTimeZone(toTimeZoneString));
			try {
				/*
				 * Date formattedDate = dateFormatter.parse(fromDateTime);
				 * SimpleDateFormat outputDateFormatter = new
				 * SimpleDateFormat(outputDateFormat);
				 * outputDateFormatter.setTimeZone(TimeZone.getTimeZone(
				 * toTimeZoneString)); String newdate =
				 * outputDateFormatter.format(formattedDate);
				 */

				Date formattedDate = dateFormatter.parse(fromDateTime);
				formattedDate = getEnd(formattedDate);

				SimpleDateFormat outputDateFormatter = new SimpleDateFormat(outputDateFormat);
				outputDateFormatter.setTimeZone(TimeZone.getTimeZone(toTimeZoneString));
				String newdate = outputDateFormatter.format(formattedDate);

				return newdate;

				// Date newdate = outputDateFormatter.parse(formattedDate);

			} catch (Exception e) {
				e.printStackTrace();
				return null;
			}
		} else {
			return "";
		}
	}

	public static Date getEnd(Date date) {
		return endOfDay(date);
	}

	public static String mergeDateAndTime(String date, String time, String dateFormat, String timeFormat,
			String dateTimeFormat, String timeZone) {

		String dateTime = null;
		try {
			if (timeZone == null || "".equals(timeZone))
				timeZone = defaultTimeZone;
			Date inputDate = (Date) new SimpleDateFormat(dateFormat).parse(date);
			Date inputTime = (Date) new SimpleDateFormat(timeFormat).parse(time);

			Calendar calendarDate = Calendar.getInstance();
			calendarDate.setTimeZone(TimeZone.getTimeZone(timeZone));
			calendarDate.setTime(inputDate);
			Calendar calendarTime = Calendar.getInstance();
			calendarTime.setTimeZone(TimeZone.getTimeZone(timeZone));
			calendarTime.setTime(inputTime);

			calendarDate.set(Calendar.HOUR_OF_DAY, calendarTime.get(Calendar.HOUR_OF_DAY));
			calendarDate.set(Calendar.MINUTE, calendarTime.get(Calendar.MINUTE));
			calendarDate.set(Calendar.SECOND, calendarTime.get(Calendar.SECOND));
			calendarDate.set(Calendar.MILLISECOND, calendarTime.get(Calendar.MILLISECOND));

			Date result = calendarDate.getTime();
			SimpleDateFormat dateFormatter = new SimpleDateFormat(dateTimeFormat);
			dateFormatter.setTimeZone(TimeZone.getTimeZone(timeZone));
			dateTime = dateFormatter.format(result);
			return dateTime;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	protected String getSQLDateAsString(java.sql.Date date, String format, String zone) {
		if (date != null) {
			if (format == null) {
				format = DEFAULT_DATE_FORMAT;
			}
			DateFormat formatter = new SimpleDateFormat(format);
			if (zone != null) {
				formatter.setTimeZone(TimeZone.getTimeZone(zone));
			}

			return formatter.format(date);
		}
		return null;
	}

	public static String getDateAsString(java.util.Date date, String format, String zone) {
		if (date != null) {
			if (format == null) {
				format = DEFAULT_DATE_FORMAT;
			}
			DateFormat formatter = new SimpleDateFormat(format);
			if (zone != null) {
				formatter.setTimeZone(TimeZone.getTimeZone(zone));
			}

			return formatter.format(date);
		}
		return null;
	}

	protected String getTimeAsString(java.util.Date date, String format, String zone) {
		if (date != null) {
			if (format == null) {
				format = TIME_FORMAT;
			}
			DateFormat formatter = new SimpleDateFormat(format);
			if (zone != null) {
				formatter.setTimeZone(TimeZone.getTimeZone(zone));
			}

			return formatter.format(date);
		}
		return null;
	}

	protected String getLocalConvertedOnlyDate(java.util.Date localTime, String timeZone) {
		SimpleDateFormat parseMeetingDate = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		if (timeZone != null) {
			TimeZone tz = TimeZone.getTimeZone(timeZone);
			parseMeetingDate.setTimeZone(tz);
		}
		String meetingDate = parseMeetingDate.format(localTime);
		return meetingDate;
	}

	protected java.util.Date getDateForMeetingDateAndTime(String meetingDate, String meetingTime, String timeZone) {
		DateFormat parseMeetingDate = new SimpleDateFormat(DEFAULT_DATE_12HR_TIME_FORMAT);
		// SimpleDateFormat parseMeetingDate = new
		// SimpleDateFormat(DATE_TIME_PRINT_FORMAT);
		parseMeetingDate.setTimeZone(TimeZone.getTimeZone(timeZone));
		String meetingDateAndTime = meetingDate + " " + meetingTime;
		try {
			java.util.Date parsedMeetingDateInAm = parseMeetingDate.parse(meetingDateAndTime);
			return parsedMeetingDateInAm;

		} catch (ParseException e) {
			e.printStackTrace();
		}

		return null;
	}

	public static java.util.Date getDateInTimeZone(String date, String time, String format, String zone) {
		if (date == null || "".equalsIgnoreCase(date)) {
			return null;
		}

		try {
			String dateString = "";
			String SPACE = " ";
			// Calendar cal = Calendar.getInstance(TimeZone.getTimeZone(zone));
			Calendar cal = null;
			if (zone == null) {
				cal = Calendar.getInstance();
			} else {
				cal = Calendar.getInstance(TimeZone.getTimeZone(zone));
			}
			DateFormat dateFormat = new SimpleDateFormat(format == null ? DEFAULT_DATE_TIME_FORMAT_AMPM : format);
			dateFormat.setTimeZone(cal.getTimeZone());
			if (format == null) {
				if (time != null && time.length() > 0) {
					dateString = date + "T" + time;
				} else {
					dateString = date.split(SPACE)[0] + "T" + date.split(SPACE)[1] + SPACE + date.split(SPACE)[2];
				}
			} else {
				dateString = date;
			}

			java.util.Date dateInTimeZone = dateFormat.parse(dateString);
			return dateInTimeZone;
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static String getDateStringInTimeZone(String startTime, String inFormat, String outFormat,
			String timeZone) {
		if (startTime != null) {
			Long inMillies = getDateInTimeZoneFromJodaTime(startTime, null, inFormat, null);

			if (outFormat == null) {
				outFormat = DEFAULT_DATE_FORMAT;
			}

			DateTimeFormatter jodaParser = DateTimeFormat.forPattern(outFormat);
			DateTime jodaTime = new DateTime(inMillies, DateTimeZone.forTimeZone(TimeZone.getTimeZone(timeZone)));

			String dateTime = jodaTime.toString(outFormat);
			return dateTime;
		}
		return null;
	}

	protected static String getServerTimeZone() {
		Calendar now = Calendar.getInstance();

		// get current TimeZone using getTimeZone method of Calendar class
		TimeZone timeZone = now.getTimeZone();
		return timeZone.getID();
	}

	protected static Long getDateInTimeZoneFromJodaTime(String date, String time, String format, String userTimeZone) {
		if (date == null || "".equalsIgnoreCase(date)) {
			return null;
		}

		if (userTimeZone == null) {
			userTimeZone = defaultTimeZone;
		}

		String dateString = "";
		String SPACE = " ";

		if (format == null) {
			if (time != null && time.length() > 0) {
				dateString = date + " " + time;
			} else {
				dateString = date.split(SPACE)[0] + " " + date.split(SPACE)[1] + SPACE + date.split(SPACE)[2];
			}
			format = DEFAULT_DATE_12HR_TIME_FORMAT;
		} else {
			dateString = date;
		}

		final DateTimeFormatter df = DateTimeFormat.forPattern(format);
		DateTime jodaDate = df.withZone(DateTimeZone.forID(userTimeZone)).parseDateTime(dateString);
		return jodaDate.getMillis();
	}

	protected static Long getCurrentDateInJoda(String timeZone) {
		if (timeZone == null) {
			timeZone = defaultTimeZone;
		}
		DateTime jodaTime = new DateTime(System.currentTimeMillis(),
				DateTimeZone.forTimeZone(TimeZone.getTimeZone(timeZone)));
		return jodaTime.getMillis();
	}

	protected static Long getCurrentDateWithCeilInJoda(String timeZone) {
		if (timeZone == null) {
			timeZone = defaultTimeZone;
		}
		DateTime jodaTime = new DateTime(new DateTime().hourOfDay().roundCeilingCopy().getMillis(),
				DateTimeZone.forTimeZone(TimeZone.getTimeZone(timeZone)));
		return jodaTime.getMillis();
	}

	protected static Long getCurrentDateInStartTimeInJoda(String timeZone) {
		if (timeZone == null) {
			timeZone = defaultTimeZone;
		}
		DateTime jodaTime = new DateTime(System.currentTimeMillis(),
				DateTimeZone.forTimeZone(TimeZone.getTimeZone(timeZone)));
		DateTime joda3 = jodaTime.withTime(0, 0, 0, 0);
		return joda3.getMillis();

		/*
		 * DateTime jodaTime1 = new
		 * DateTime(jodaTime.withTimeAtStartOfDay().getMillis(),
		 * DateTimeZone.forTimeZone(TimeZone.getTimeZone(defaultTimeZone)));
		 * return jodaTime1.getMillis();
		 */
	}

	protected static Long getNextDateInStartTimeInJoda(String timeZone) {
		if (timeZone == null) {
			timeZone = defaultTimeZone;
		}
		DateTime jodaTime = new DateTime(System.currentTimeMillis(),
				DateTimeZone.forTimeZone(TimeZone.getTimeZone(timeZone)));
		DateTime joda3 = jodaTime.withTime(23, 59, 0, 0);
		return joda3.getMillis();

		/*
		 * DateTime jodaTime1 = new
		 * DateTime(jodaTime.withTimeAtStartOfDay().getMillis(),
		 * DateTimeZone.forTimeZone(TimeZone.getTimeZone(defaultTimeZone)));
		 * return jodaTime1.getMillis();
		 */
	}

	protected java.util.Date getDateForMeetingWithTimeStamp(Timestamp timestamp, String timeZone) {
		SimpleDateFormat parseMeetingDate = new SimpleDateFormat(ISO_DATE_24HR_TIME_FORMAT_SECS);
		parseMeetingDate.setTimeZone(TimeZone.getTimeZone(timeZone));
		String date = timestamp.toString();
		date = date.substring(0, date.lastIndexOf("."));
		try {
			java.util.Date parsedMeetingDateInAm = parseMeetingDate.parse(date);
			return parsedMeetingDateInAm;

		} catch (ParseException e) {
			e.printStackTrace();
		}

		return null;
	}

	protected boolean compareDate(String date, String timeZone) {
		SimpleDateFormat sdf = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		try {
			Date date1 = sdf.parse(date);
			Date date2 = new Date();
			if (date1.before(date2) || date1.equals(date2)) {
				return true;
			} else {
				return false;
			}

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;
	}

	// Activity

	protected long getCurrentDateTimeInZone(String timeZone) {
		Calendar cal = null;
		if (timeZone != null) {
			cal = Calendar.getInstance(TimeZone.getTimeZone(timeZone));
		} else {
			cal = Calendar.getInstance();
		}

		cal.setTime(new java.util.Date());
		return cal.getTimeInMillis();
	}

	protected java.util.Date getCurrentMondayDate(String timeZone) {
		Calendar c = Calendar.getInstance(TimeZone.getTimeZone(timeZone));
		c.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
		return c.getTime();

	}

	protected java.util.Date getNextSundayDate(String timeZone) {
		Calendar c = Calendar.getInstance(TimeZone.getTimeZone(timeZone));
		c.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
		c.add(Calendar.DAY_OF_MONTH, 6);

		return c.getTime();

	}

	protected String getDayFromDate(String date) {
		SimpleDateFormat newDateFormat = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		Date MyDate;
		try {
			MyDate = newDateFormat.parse(date);
			newDateFormat.applyPattern("EEEE");
			return newDateFormat.format(MyDate);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}

	protected String getWeekFromDate(String date) {
		SimpleDateFormat newDateFormat = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
		Date MyDate;
		try {
			MyDate = newDateFormat.parse(date);
			Calendar cal = Calendar.getInstance();
			cal.setTime(MyDate);
			return "Week " + cal.get(Calendar.WEEK_OF_YEAR);

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}

	protected String getDate(long milliSeconds, String dateFormat) {
		// Create a DateFormatter object for displaying date in specified
		// format.
		if (dateFormat == null) {
			dateFormat = MONTH_DAY_FORMAT;
		}
		DateFormat formatter = new SimpleDateFormat(dateFormat);

		// Create a calendar object that will convert the date and time value in
		// milliseconds to date.
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(milliSeconds);
		return formatter.format(calendar.getTime());
	}


	public static Double roundTo4Decimals(Double val) {
		if (val == null)
			return null;
		DecimalFormat df2 = new DecimalFormat("###.####");
		return Double.valueOf(df2.format(val));
	}

	public static boolean isValidDate(String inDate, String dateFormat) {
		if(StringUtils.isEmpty(inDate))
			return false;
		if (StringUtils.isEmpty(dateFormat)) {
			dateFormat = "dd-MMM-YYY";
		}
		SimpleDateFormat dateFormatter = new SimpleDateFormat(dateFormat);
		dateFormatter.setLenient(false);
		try {
			dateFormatter.parse(inDate.trim());
		} catch (ParseException pe) {
			return false;
		}
		return true;
	}

	public static String dateConversionWithFormat(String dateInString,
			String fromFormat, String toFormat, String timeZone, String tenantId) {
		return dateConversionWithFormat(dateInString, fromFormat, toFormat,
				timeZone, tenantId, 0);
	}

	public static String dateConversionWithFormat(String dateInString,
			String fromFormat, String toFormat, String timeZone,
			String tenantId, int addDays) {
		log.info( ">>dateConversion");
		log.info( "dateInString :: " + dateInString);
		SimpleDateFormat inputDateFormat = new SimpleDateFormat(fromFormat);
		inputDateFormat.setTimeZone(TimeZone.getTimeZone(timeZone));
		SimpleDateFormat outputDateFormat = new SimpleDateFormat(toFormat);
		outputDateFormat.setTimeZone(TimeZone.getTimeZone(timeZone));
		String outputDate = "";
		try {
			Date inputDate = inputDateFormat.parse(dateInString);
			inputDate = DateUtils.addDays(inputDate, addDays);
			log.info( "inputDate :: " + inputDate);
			outputDate = outputDateFormat.format(inputDate);
			log.info( "outputDate :: " + outputDate);

		} catch (ParseException e) {
			// e.printStackTrace();
			outputDate = "";
			log.error(
					"Exception occured in parsing the time :");
		}
		log.info( "<<dateConversion");
		return outputDate;
	}

	public static String dateConversion(String dateInString, String tenantId,
			String timeZone) {
		log.info( ">>dateConversion");
		log.info( "dateInString :: " + dateInString);
		SimpleDateFormat inputDateFormat = new SimpleDateFormat(
				ISODate.MONTH_DAY_FORMAT);
		inputDateFormat.setTimeZone(TimeZone.getTimeZone(timeZone));
		SimpleDateFormat outputDateFormat = new SimpleDateFormat(
				ISODate.ISODateFormat);
		outputDateFormat.setTimeZone(TimeZone.getTimeZone(timeZone));
		String outputDate = "";
		try {
			Date inputDate = inputDateFormat.parse(dateInString);
			log.info( "inputDate :: " + inputDate);
			outputDate = outputDateFormat.format(inputDate);
			log.info( "outputDate :: " + outputDate);

		} catch (ParseException e) {
			// e.printStackTrace();
			outputDate = "";
			log.error(
					"Exception occured in parsing the time :");
		}
		log.info( "<<dateConversion");
		return outputDate;
	}

	public static boolean compareDates(String startDate, String endDate, String dateFormat)
			throws ParseException {
		DateFormat df = new SimpleDateFormat(dateFormat);
		if (startDate != null && startDate.length() > 0 && endDate != null
				&& endDate.length() > 0) {
			Date startDateObj = df.parse(startDate);
			Date endDateObj = df.parse(endDate);
			if (startDateObj != null && endDateObj != null && endDateObj.before(startDateObj)) {
				return true;
			}
		}
		return false;
	}
	public static String convertMilliToDate(String milliSecond,String dateFormat) {
		DateFormat formatter = new SimpleDateFormat(dateFormat);
		long milliSeconds = Long.parseLong(milliSecond);

		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(milliSeconds);
		return formatter.format(calendar.getTime());
	}
	
	public static boolean dateDiff(String startDate, String endDate) {
		SimpleDateFormat format = new SimpleDateFormat("dd-MMM-yyyy");

		Date contractendDate = null;
		Date contractExtendedDate = null;
		Date todayDate = new Date();

		long diffDays = Long.MAX_VALUE;
		long diffDays2 = Long.MAX_VALUE;
		
		try {
			todayDate = format.parse(format.format(todayDate));
			if (startDate != null && startDate.length() > 0) {
				contractendDate = format.parse(startDate);
				long diff2 = contractendDate.getTime() - todayDate.getTime();
				diffDays2 = diff2 / (24 * 60 * 60 * 1000);
			}
			if (endDate != null && endDate.length() > 0) {
				contractExtendedDate = format.parse(endDate);
				long diff = contractExtendedDate.getTime() - todayDate.getTime();
				diffDays = diff / (24 * 60 * 60 * 1000);
			}
			if ((diffDays < 30 && diffDays > 0) || (diffDays2 < 30 && diffDays2 > 0)) {
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public static List<String> getTimeZoneListWithCode() {
		List<String> timeZoneListWithCode = new ArrayList<>();
		String[] timeZoneList = TimeZone.getAvailableIDs();

		for (String id : timeZoneList) {
			TimeZone timeZone = TimeZone.getTimeZone(id);
			timeZoneListWithCode.add(timeZone.getID());
		}

		return timeZoneListWithCode;
	}

	private static String getTimeZone(TimeZone tz) {
		long hours = TimeUnit.MILLISECONDS.toHours(tz.getRawOffset());
		long minutes = TimeUnit.MILLISECONDS.toMinutes(tz.getRawOffset()) - TimeUnit.HOURS.toMinutes(hours);

		minutes = Math.abs(minutes);
		String result = "";

		if (hours > 0) {
			result = String.format("%s (GMT+%d:%02d)", tz.getID(), hours, minutes);
		} else if (hours < 0) {
			result = String.format("%s (GMT%d:%02d)", tz.getID(), hours, minutes);
		} else {
			result = String.format("%s (GMT)", tz.getID());
		}

		return result;
	}
	public static Date getDayEndWithMilliSecsZero(Date date, String timeZone) {
		if (date == null) {
			return null;
		}
		Calendar c = Calendar.getInstance();
		if (timeZone != null)
			c.setTimeZone(TimeZone.getTimeZone(timeZone));
		c.setTime(date);
		c.set(Calendar.HOUR_OF_DAY, 23);
		c.set(Calendar.MINUTE, 59);
		c.set(Calendar.SECOND, 59);
		c.set(Calendar.MILLISECOND, 000);
		return c.getTime();
	}
}
