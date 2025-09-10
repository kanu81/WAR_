package com.es.surfbi.documents;

import com.es.surfbi.util.ESCloudException;

public class TimeTemplate {

  public Integer hourOfDay;
  public Integer minutes;
  public Integer seconds;

  public TimeTemplate() {
  }

  public TimeTemplate(Integer hourOfDay) {
    this(hourOfDay, 0, 0);
  }

  public TimeTemplate(Integer hourOfDay, Integer minutes) {
    this(hourOfDay, minutes, 0);
  }

  public TimeTemplate(Integer hourOfDay, Integer minutes, Integer seconds) {

    this.hourOfDay = hourOfDay;
    this.minutes = minutes;
    this.seconds = seconds;
  }

  public static TimeTemplate createMinTime() {
    return new TimeTemplate(0, 0, 0);
  }

  public static TimeTemplate crateMaxTime() {
    return new TimeTemplate(23, 59, 59);
  }

  public static int compare(TimeTemplate time1, TimeTemplate time2) {

    if (time1 == null || time2 == null)
      return -1;
    if (time1.hourOfDay != time2.hourOfDay)
      return (time1.hourOfDay - time2.hourOfDay);
    if (time1.minutes != time2.minutes)
      return (time1.minutes - time2.minutes);
    if (time1.seconds != time2.seconds)
      return (time1.seconds - time2.seconds);

    return 0;

  }

  public Integer getHourOfDay() {
    return this.hourOfDay;
  }

  public void setHourOfDay(Integer hourOfDay) {
    this.hourOfDay = hourOfDay;
  }

  public Integer getMinutes() {
    return this.minutes;
  }

  public void setMinutes(Integer minutes) {
    this.minutes = minutes;
  }

  public Integer getSeconds() {
    return this.seconds;
  }

  public void setSeconds(Integer seconds) {
    this.seconds = seconds;
  }

  public void validate() {

    if (this.hourOfDay < 0 || this.hourOfDay > 23)
      throw new ESCloudException("Invalid value for hourOfDay: " + this.hourOfDay +
              " Valid values: [0-23]");

    if (this.minutes < 0 || this.minutes > 59)
      throw new ESCloudException("Invalid value for minutes: " + this.minutes +
              " Valid values: [0-59]");

    if (this.seconds < 0 || this.minutes > 59)
      throw new ESCloudException("Invalid value for seconds: " + this.seconds +
              " Valid values: [0-59]");

  }

  public String convertTo12HoursFormat() {
      Integer hh = this.getHourOfDay() > 12 ? this.getHourOfDay() % 12 : this.getHourOfDay();
      Integer mm = this.getMinutes();
      String period = this.getHourOfDay() >= 12 ? "PM" : "AM";

      String h = (hh < 10 ? "0" : "") + hh;
      String m = (mm < 10 ? "0" : "") + mm;

      return h + ":" + m + " " + period;
  }

  public int compareTo(TimeTemplate time2) {

		if (time2 == null)
			return -1;
		if (this.hourOfDay != time2.hourOfDay)
			return (this.hourOfDay - time2.hourOfDay);
		if (this.minutes != time2.minutes)
			return (this.minutes - time2.minutes);
		if (this.seconds != time2.seconds)
			return (this.seconds - time2.seconds);

		return 0;

	}
}
