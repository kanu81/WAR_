package com.es.surfbi.util;

public interface SQLQueryConstants {
String GET_REGION = "SELECT * FROM kg_region_zone_mapping";
String SAVE_REGION = "insert into kg_region_zone_mapping(install_id,region_name,zone,creation_date,created_by,updation_date,updated_by) values(?,?,?,?,?,?,?)";
String UPDATE_REGION = "update kg_region_zone_mapping set region_name = ? , zone = ?,updation_date=? where region_id = ?";

public final String GET_REGION_ZONE_REGION_COMB = "SELECT * FROM kg_region_zone_mapping WHERE region_name = ? AND zone = ?";

public final String GET_REGION_IF_EXITS = "SELECT * FROM kg_region_zone_mapping WHERE region_name= ?";

public final String DELETE_REGION_WITH_ID = "DELETE FROM kg_region_zone_mapping WHERE region_id = ?";

String GET_REGION_FOR_FILTER="SELECT DISTINCT region_name from kg_region_zone_mapping";
String GET_OPERATINGAREA_FOR_FILTER="SELECT DISTINCT zone from kg_region_zone_mapping";

//public final String GET_AVAILABLE_SLOTS = "SELECT Count(*) AS customer_booked_count,requested_date, requested_slot, work_order_zone FROM   kg_one_time_url WHERE  1 = 1 AND work_order_status <> 'Cancelled' AND requested_date IS NOT NULL AND requested_slot IS NOT NULL GROUP  BY requested_date, requested_slot, work_order_zone";
public final String GET_AVAILABLE_SLOTS = "SELECT Count(kotu.token_id) AS customer_booked_count,kotu.requested_date,kotu.requested_slot,krzm.zone,kotu.work_order_region FROM   kg_one_time_url kotu, kg_region_zone_mapping krzm  WHERE  1 = 1 AND kotu.work_order_region = krzm.region_name AND work_order_status <> 'Cancelled' AND requested_date IS NOT NULL AND requested_slot IS NOT NULL GROUP  BY kotu.requested_date,kotu.requested_slot,krzm.zone,kotu.work_order_region;";
public final String GET_STATUS_FOR_DATES = "SELECT * FROM kg_calendar_days_available WHERE `date` BETWEEN Date(?) AND Date(?) AND zone = ?";

//public final String CHECK_IF_RECORD_EXISTS = "SELECT COUNT(*) AS record_count FROM kg_calendar_days_available WHERE `date` BETWEEN Date(?) AND Date(?) AND zone = ?";
public final String CHECK_IF_RECORD_EXISTS = "SELECT COUNT(*) AS record_count FROM kg_calendar_days_available WHERE `date` = Date(?)  AND zone = ?";

//public final String UPDATE_RECORD_STATUS_ZONE_DATE_BASED = "UPDATE kg_calendar_days_available SET status = ? WHERE `date` = Date(?) AND zone = ?";

public final String UPDATE_RECORD_STATUS_ZONE_DATE_BASED = " UPDATE kg_calendar_days_available SET status = ?, updated_by = ?, updation_date=sysdate() WHERE date LIKE ? AND zone = ?";

public final String CREATE_RECROD_STATUS_ZONE_DATE_BASED = "INSERT INTO kg_calendar_days_available (install_id,`date`,zone,`status`,`created_by`, creation_date) VALUES (?,?, ?, ?,?, sysdate())";

public final String GET_REGION_BASED_ON_WOID = "SELECT * from kg_one_time_url WHERE work_order_id = ? and requested_date is not null";

public static final String GET_ZONE_REGION = "SELECT * FROM kg_region_zone_mapping WHERE region_name= ? and install_id= ?";



}
