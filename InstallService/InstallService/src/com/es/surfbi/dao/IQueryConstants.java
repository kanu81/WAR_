package com.es.surfbi.dao;

import com.es.surfbi.util.ISODate;

public interface IQueryConstants {

	
	/*public static final String getDataFromCgToKg=""
			+"	    select kdck.integration_id as integration_id,"
			+ "     kdck.entity_name as entity_name,"
			+ "     kdck.entity_number as entity_number,"
			+ "     kdck.error_message as error_message,"
			+ "     kdck.ERROR_DESCRIPTION as ERROR_DESCRIPTION,"
			+ "	    kdck.creation_date as creation_date,"
			+ "     kdck.created_by as created_by,"
			+ "     kdck.updation_date as updation_date,"
			+ "     kdck.updated_by as updated_by"
			+"		from kg_error_data_cg_to_kg kdck &filterCond "
			+ "     order by kdck.updation_date desc;";*/
	
	public static final String getDataFromCgToKg=""
			+"	    select integration_id as integration_id,"
			+ "     entity_name as entity_name,"
			+ "     entity_number as entity_number,"
			+ "     error_message as error_message,"
			+ "     ERROR_DESCRIPTION as ERROR_DESCRIPTION,"
			+ "	    CONVERT_TZ(creation_date,@@session.time_zone, '"+ISODate.defaultTimeZone+"') as creation_date,"
			+ "     created_by as created_by,"
			+ "     CONVERT_TZ(updation_date,@@session.time_zone, '"+ISODate.defaultTimeZone+"') as updation_date,"
			+ "     updated_by as updated_by,"
			+ "     input_payload as input_payload"
			+"		from kg_error_data_cg_to_kg &filterCond "
			+ "     order by updation_date desc limit 3000;";

	
	/*public static final String getDataFromKgToCg=""
			+"	    select kdkc.integration_id as integration_id,"
			+ "     kdkc.entity_name as entity_name,"
			+ "     kdkc.entity_number as entity_number,"
			+ "     kdkc.error_message as error_message,"
			+ "     kdkc.ERROR_DESCRIPTION as ERROR_DESCRIPTION,"
			+ "     KDKC.creation_date as creation_date,"
			+ "     KDKC.created_by as created_by,"
			+ "     KDKC.updation_date as updation_date,"
			+ "     KDKC.updated_by as updated_by"
			+"		from kg_error_data_kg_to_cg kdkc &filterCond"
			+ "     order by kdkc.updation_date desc;";*/
	
	public static final String getDataFromKgToCg=""
			+"	    select integration_id as integration_id,"
			+ "     entity_name as entity_name,"
			+ "     entity_number as entity_number,"
			+ "     error_message as error_message,"
			+ "     ERROR_DESCRIPTION as ERROR_DESCRIPTION,"
			+ "     CONVERT_TZ(creation_date,@@session.time_zone, '"+ISODate.defaultTimeZone+"') as creation_date,"
			+ "     created_by as created_by,"
			+ "     CONVERT_TZ(updation_date,@@session.time_zone, '"+ISODate.defaultTimeZone+"') as updation_date,"
			+ "     updated_by as updated_by,"
			+ "     input_payload as input_payload"
			+"		from kg_error_data_kg_to_cg &filterCond"
			+ "     order by updation_date desc limit 3000;";
	
	public static final String insertDataFromKgToCg = " "
			+ "		INSERT INTO kg_error_data_kg_to_cg"
		    + "		(INTEGRATION_ID, ENTITY_NAME, ENTITY_NUMBER, ERROR_MESSAGE, ERROR_DESCRIPTION, CREATION_DATE, CREATED_BY, UPDATION_DATE, UPDATED_BY,install_id,input_payload)"
		    + "		VALUES(null, ?, ?, ?, ?, ?, 'IntegrationCode', ?, 'IntegrationCode',?,?);";
	
	
	public static final String getNotificationDetails=""
			+ " select * from "
			+" (SELECT "
			+"  WORK_ORDER_ID, "
			+"  SOURCE_WORK_ORDER_ID, "
			+"  EMAIL_ID,"
			+"  CUSTOMER_NAME,"
			+"  CUSTOMER_PHONE,"
			+"  DATE_FORMAT(CONVERT_TZ(mail_sent_time, @@session.time_zone, 'America/New_York'), '%m-%d-%Y %H:%i:%s') AS mail_sent_time, "
			+"  date (mail_sent_time) as mail_sent_date "
			+" FROM kg_one_time_url "
			+" &filterCond "
			+ " UNION "
			+" SELECT "
			+"  WORK_ORDER_ID, "
			+"  SOURCE_WORK_ORDER_ID, "
			+"  EMAIL_ID,"
			+"  CUSTOMER_NAME,"
			+"  CUSTOMER_PHONE,"
			+"  DATE_FORMAT(CONVERT_TZ(notification_time, @@session.time_zone, 'America/New_York'), '%m-%d-%Y %H:%i:%s') AS mail_sent_time, "
			+" date (notification_time) as mail_sent_date"
			+" FROM kg_one_time_url "
			+" &filterNotification "
			+ " and notification_time is not null "
			+" group by WORK_ORDER_ID)notifications"
		    + " ORDER BY mail_sent_date desc,mail_sent_time ASC";

	public static final String getworkOrderIds=""
			+"SELECT * FROM "
			+" (SELECT "
			+"  WORK_ORDER_ID,"
			+ " DATE_FORMAT(CONVERT_TZ(mail_sent_time, @@session.time_zone, 'America/New_York'), '%m-%d-%Y %H:%i:%s') AS mail_sent_time, "
			+"  date (mail_sent_time) as mail_sent_date "
			+" FROM kg_one_time_url "
			+" &filterCond "			
			+" UNION"
			+" SELECT "
			+"  WORK_ORDER_ID,"
			+" DATE_FORMAT(CONVERT_TZ(NOTIFICATION_TIME, @@session.time_zone, 'America/New_York'), '%m-%d-%Y %H:%i:%s') AS mail_sent_time,"
			+"  date (NOTIFICATION_TIME) as mail_sent_date "
			+" FROM kg_one_time_url "
			+" &filterNotification "
			+ "  and notification_time is not null "
			+" GROUP BY WORK_ORDER_ID) WORK_ORDERS "
			+" ORDER BY mail_sent_date desc,mail_sent_time ASC";
			
			

	
	
	
}
