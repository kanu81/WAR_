package com.es.surfbi.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.es.surfbi.documents.DateTemplate;
import com.es.surfbi.documents.TimeTemplate;





public class DateUtils {

  public static final String DEFAULT_TIME_ZONE = ISODate.defaultTimeZone;
  public static final String UTC_TIME_ZONE = "GMT";
  private static final TimeTemplate DEFAULT_LOGICAL_DAY_START_TIME = new TimeTemplate(7, 0, 0);

  private static final Logger log	= LoggerFactory.getLogger(DateUtils.class);
	
  public static Date resetTime(Date startDate,
                               TimeTemplate time) {
    return resetTime(startDate, time, DEFAULT_TIME_ZONE);
  }

  public static Date resetTime(Date startDate,
                               TimeTemplate time,
                               String timeZone) {

    Calendar calendar = Calendar.getInstance();
    calendar.setTimeZone(TimeZone.getTimeZone(timeZone));
    calendar.setTime(startDate);

    calendar.set(Calendar.HOUR_OF_DAY, time.getHourOfDay());
    calendar.set(Calendar.MINUTE, time.getMinutes());
    calendar.set(Calendar.SECOND, time.getSeconds());
    calendar.set(Calendar.MILLISECOND, 0);

    return calendar.getTime();

  }
  public static Date addMonths(Date startDate,
          Integer months,
          String timeZone) {

Calendar calendar = getCalendarInstance(startDate, timeZone);

calendar.add(Calendar.MONTH, months);

return calendar.getTime();

}
  public static Date addYears(Date startDate,
          Integer years,
          String timeZone) {

Calendar calendar = getCalendarInstance(startDate, timeZone);

calendar.add(Calendar.YEAR, years);

return calendar.getTime();

}
  public static void main(String[] args) {
	  getDifferenceInDays("20-Jun-2018", "25-Aug-2018", ISODate.DEFAULT_DATE_FORMAT);
  }
  public static int getDifferenceInDays(String startDate, String endDate, String dateFormat) {
      Long numOfDays = 0L;
      try {
          Date date1 = ISODate.parse(startDate, dateFormat, null);
          Date date2 = ISODate.parse(endDate, dateFormat, null);
          long diff = date2.getTime() - date1.getTime();
          numOfDays = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);

      } catch (Exception e) {
          e.printStackTrace();
      }
      return numOfDays.intValue();
  }
  /*public static DayOfWeek getDayOfWeek(Date date) {
      return getDayOfWeek(date, DEFAULT_TIME_ZONE);
  }
  @SuppressWarnings("static-access")
  public static DayOfWeek getDayOfWeek(Date date, String timeZone) {

    if (mLogger.isDebugEnabled())
      mLogger.debug("getDayOfWeek: " + date);

    Calendar calendar = Calendar.getInstance();
    calendar.setTime(date);
    calendar.setTimeZone(TimeZone.getTimeZone(timeZone));

    DayOfWeek dayOfWeek = null;

    Integer calDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
    switch (calDayOfWeek) {
      case (1):
        dayOfWeek = DayOfWeek.SUNDAY;
        break;
      case (2):
        dayOfWeek = DayOfWeek.MONDAY;
        break;
      case (3):
        dayOfWeek = DayOfWeek.TUESDAY;
        break;
      case (4):
        dayOfWeek = DayOfWeek.WEDNESDAY;
        break;
      case (5):
        dayOfWeek = DayOfWeek.THURSDAY;
        break;
      case (6):
        dayOfWeek = DayOfWeek.FRIDAY;
        break;
      case (7):
        dayOfWeek = DayOfWeek.SATURDAY;
        break;
    }

    if (mLogger.isDebugEnabled())
      mLogger.debug("getDayOfWeek: " + date + " returning: " + dayOfWeek);

    return dayOfWeek;
  }*/

  public static Calendar getCalendarInstance(Date date, String timeZone) {

    Calendar calendar = Calendar.getInstance();
    calendar.setTime(date);
    if (timeZone == null || timeZone.isEmpty()) {
      timeZone = DEFAULT_TIME_ZONE;
    }

    calendar.setTimeZone(TimeZone.getTimeZone(timeZone));

    return calendar;
  }

  @SuppressWarnings("static-access")
  public static Integer getYear(Date date) {
    return getYear(date, null);
  }

  public static Integer getYear(Date date, String timeZone) {
    Calendar calendar = getCalendarInstance(date, timeZone);

    return calendar.get(calendar.YEAR);
  }

  public static Integer getMonth(Date date) {

    return getMonth(date, null);
  }

  public static Integer getMonth(Date date, String timeZone) {
    Calendar calendar = getCalendarInstance(date, timeZone);

    return calendar.get(calendar.MONTH) + 1; // returns 0-11
  }

  public static Integer getDayOfMonth(Date date) {
    return getDayOfMonth(date, null);
  }

  public static Integer getDayOfMonth(Date date, String timeZone) {
    Calendar calendar = getCalendarInstance(date, timeZone);

    return calendar.get(calendar.DAY_OF_MONTH);
  }

  public static Integer getHourOfDay(Date date) {
    return getHourOfDay(date, null);
  }


  public static Integer getHourOfDay(Date date, String timeZone) {

    Calendar calendar = getCalendarInstance(date, timeZone);

    return calendar.get(calendar.HOUR_OF_DAY);
  }

  public static Integer getMinutes(Date date) {

    return getMinutes(date, null);
  }

  public static Integer getMinutes(Date date, String timeZone) {

    Calendar calendar = getCalendarInstance(date, timeZone);
    return calendar.get(calendar.MINUTE);
  }

  public static Integer getWeekOfMonth(Date date) {
    return getWeekOfMonth(date, null);
  }

  public static Integer getWeekOfMonth(Date date, String timeZone) {
    Calendar calendar = getCalendarInstance(date, timeZone);
    return calendar.get(calendar.WEEK_OF_MONTH);
  }

  public static Integer getWeekOfYear(Date date) {
    return getWeekOfYear(date, null);
  }

  public static Integer getWeekOfYear(Date date, String timeZone) {
    Calendar calendar = getCalendarInstance(date, timeZone);
    return calendar.get(calendar.WEEK_OF_YEAR);
  }

  public static Boolean lastWeekOfMonth(Date date) {
    return lastWeekOfMonth(date, null);
  }

  public static Boolean lastWeekOfMonth(Date date, String timeZone) {
    Calendar calendar = getCalendarInstance(date, timeZone);

    Integer month = calendar.get(calendar.MONTH);
    calendar.add(Calendar.DATE, 7);
    Integer newMonth = calendar.get(calendar.MONTH);

    if (month == newMonth)
      return false;

    return true;
  }

  public static Date addMinutes(Date startDate,
                                Integer minute) {

    return addMinutes(startDate, minute, null);

  }

  public static Date addMinutes(Date startDate,
                                Integer minute,
                                String timeZone) {

    Calendar calendar = getCalendarInstance(startDate, timeZone);

    calendar.add(Calendar.MINUTE, minute);

    return calendar.getTime();

  }

  public static Date addSeconds(Date startDate,
                                Integer second,
                                String timeZone) {

      Calendar calendar = getCalendarInstance(startDate, timeZone);

      calendar.add(Calendar.SECOND, second);

      return calendar.getTime();

  }

  public static Date addHours(Date startDate,
                              Integer hour) {
    return addHours(startDate, hour, null);
  }

  public static Date addHours(Date startDate,
                              Integer hour,
                              String timeZone) {

    Calendar calendar =  getCalendarInstance(startDate, timeZone);

    calendar.add(Calendar.HOUR, hour);

    return calendar.getTime();

  }

  public static Date addDays(Date startDate,
                             Integer days) {
    return addDays(startDate, days, null);
  }

  public static Date addDays(Date startDate,
                             Integer days,
                             String timeZone) {

    Calendar calendar = getCalendarInstance(startDate, timeZone);

    calendar.add(Calendar.DATE, days);

    return calendar.getTime();

  }

  public static Calendar date(DateTemplate template) {
    return date(template.year, template.month, template.day);
  }

  public static Calendar date(int year, int month, int day) {
    return new GregorianCalendar(year, month, day, 0, 0, 0);
  }

  public static Calendar date(int year, int month, int day, int hour,
                              int minute, int seconds) {
    return new GregorianCalendar(year, month, day, hour, minute, seconds);
  }

 

  public static Integer minutesToDays(Integer totalMinutes) {
    if (totalMinutes == null || totalMinutes < 0)
      log.error("Minutes are expected to be positive integer");

    Double days = new Double(Math.floor(totalMinutes / (24 * 60)));
    return days.intValue();
  }

  public static TimeTemplate minutesToTimeOfDay(Integer totalMinutes) {
    if (totalMinutes == null || totalMinutes < 0)
    	log.error("Minutes are expected to be positive integer");

    Integer remHrs = (totalMinutes % (24 * 60) ) / 60;
    Integer hours = new Double(Math.floor(remHrs)).intValue();
    Integer minutes = totalMinutes % 60;

    return new TimeTemplate(hours, minutes);
  }

  public static Long timeDiff(Date time1, Date time2) {

    if (time1 == null || time2 == null)
    	log.error("Null time1 or time2 passed");

    Long milliseconds = time1.getTime() - time2.getTime();
    // convert to minutes
    return milliseconds / (1000 * 60);

  }

  public static Date toUTC(Date date) {

    Calendar calendar = Calendar.getInstance();
    calendar.setTimeZone(TimeZone.getTimeZone(UTC_TIME_ZONE));
    calendar.setTime(date);
    date = calendar.getTime();

    return date;
  }

  public static DateTemplate getTodayDateTemplate(String timeZone) {
   Date today = resetTime(new Date(), new TimeTemplate(0,0,0), timeZone);
   return getDateTemplate(today, timeZone);

  }

  public static DateTemplate getDateTemplate(Date date, String timeZone) {

    DateTemplate dateTemplate = new DateTemplate();
    Calendar calendar = getCalendarInstance(date, timeZone);
    dateTemplate.year = calendar.get(calendar.YEAR);
    dateTemplate.month = calendar.get(calendar.MONTH) + 1;
    dateTemplate.day = calendar.get(calendar.DAY_OF_MONTH);

    return dateTemplate;
  }
  public static DateTemplate getLogicalDateTemplate(Date date, String timeZone, TimeTemplate logicalDayStartTime) {

      if (logicalDayStartTime == null)
          logicalDayStartTime = DEFAULT_LOGICAL_DAY_START_TIME;
      
      if (timeZone == null)
    	  timeZone = DEFAULT_TIME_ZONE;

      DateTemplate dateTemplate = new DateTemplate();
      Calendar calendar = getCalendarInstance(date, timeZone);

      TimeTemplate curTimeTemplate = getTimeTemplate(date, timeZone);

      if (logicalDayStartTime.compareTo(curTimeTemplate) > 0) {
          calendar.add(Calendar.DATE, -1);
      }

      dateTemplate.year = calendar.get(Calendar.YEAR);
      dateTemplate.month = calendar.get(Calendar.MONTH) + 1;
      dateTemplate.day = calendar.get(Calendar.DAY_OF_MONTH);

      return dateTemplate;
  }
  public static TimeTemplate getTimeTemplate(Date date, String timeZone) {

      TimeTemplate timeTemplate = new TimeTemplate();
      Calendar calendar = getCalendarInstance(date, timeZone);
      timeTemplate.hourOfDay = calendar.get(Calendar.HOUR_OF_DAY);
      timeTemplate.minutes = calendar.get(Calendar.MINUTE);
      timeTemplate.seconds = calendar.get(Calendar.SECOND);

      return timeTemplate;
  }

  }
