package com.es.surfbi.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.dbcp2.BasicDataSource;

/*import org.apache.commons.dbcp2.ConnectionFactory;
import org.apache.commons.dbcp2.DriverManagerConnectionFactory;
import org.apache.commons.dbcp.PoolableConnectionFactory;
import org.apache.commons.dbcp.PoolingDataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.commons.pool.impl.GenericObjectPool;*/





import com.es.surfbi.documents.DailyStatusDocument;

public class JDBCUtil {

	public static Map<String, DataSource> sourceDsMap = new HashMap<>();
	public static final String SURFBI_DELIMITER = ":`:";

	public static List<DailyStatusDocument> getDailyStatusFromDB(String url, String username, String password,String fromDate,String toDate) {
		List<DailyStatusDocument> finalList = new ArrayList<DailyStatusDocument>();
		Connection conn = null;
		PreparedStatement ps=null;
		ResultSet rs = null;
		String query = "select id,emp_id,emp_name,date,TIME_FORMAT(from_time, '%r') as from_time,TIME_FORMAT(to_time, '%r') as to_time,status,task from kg_customdata.employee_daily_status";
		try {
			if((fromDate!=null && fromDate!="") && toDate!=null && toDate!=""){
				query+=" where date between '"+fromDate+"' and '"+toDate+"'";
			}
			else if(fromDate!=null && fromDate!=""){
				query+=" where date between '"+fromDate+"' and '"+fromDate+"'";
			}
			else if(toDate!=null && toDate!=""){
				query+=" where date between '"+toDate+"' and '"+toDate+"'";
			}
			conn = getConnection("mysql", url, username, password, ResourceURLs.getTenantId(null));
			ps=conn.prepareStatement(query);

			rs = ps.executeQuery(query);
			while (rs.next()) {
				DailyStatusDocument dailyStatusDocument = new DailyStatusDocument();
				dailyStatusDocument.empId = rs.getString("emp_id");
				dailyStatusDocument.empName = rs.getString("emp_name");
				dailyStatusDocument.date = rs.getString("date");
				dailyStatusDocument.fromTime = rs.getString("from_time");
				dailyStatusDocument.toTime = rs.getString("to_time");
				dailyStatusDocument.task = rs.getString("task");
				dailyStatusDocument.status = rs.getString("status");
				finalList.add(dailyStatusDocument);

			}
		} catch (Exception e) {

		} finally {
			cleanUp(rs, ps, conn);
		}

		return finalList;
	}
	
	

	public static void insertDailyStatusIntoDB(String url, String username, String password, String empId, String empName, String date, String fromTime, String toTime, String task,
			String status) {
		Connection conn = null;
		PreparedStatement stmt = null;		
		try {	
			
			conn = getConnection("mysql", url, username, password, ResourceURLs.getTenantId(null));
			stmt = conn.prepareStatement("insert into kg_customdata.employee_daily_status(emp_id,emp_name,date,from_time,to_time,task,status) values(?,?,?,STR_TO_DATE(?, '%l:%i %p' ),STR_TO_DATE(?, '%l:%i %p' ),?,?)");
			stmt.setString(1, empId);
			stmt.setString(2, empName);
			stmt.setString(3, date);
			stmt.setString(4, fromTime);
			stmt.setString(5, toTime);
			stmt.setString(6, task);
			stmt.setString(7, status);
			int i =stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			cleanUp(null, stmt, conn);
		}
	}

	public static void cleanUp(ResultSet rs, Statement stmt, Connection con) {
		try {
			if (rs != null) {
				rs.close();
			}
			if (stmt != null) {
				stmt.close();
			}
			if (con != null) {
				con.close();
			}
		} catch (SQLException e) {
		}
	}

	/*public static Connection getConnection(String sourceType, String url, String userName, String password, int installId) {
		try {
			if (sourceType != null) {
				String driverName = null;
				String validationQuery = null;
				String dataSourceKey = installId + "";
				if (sourceDsMap.containsKey(dataSourceKey)) {
					if (sourceDsMap.get(dataSourceKey) != null) {

						return sourceDsMap.get(dataSourceKey).getConnection();

					} else {
						sourceDsMap.remove(dataSourceKey);
					}

				}
				if ("oracle".equalsIgnoreCase(sourceType)) {
					driverName = "oracle.jdbc.OracleDriver";
					// url = "jdbc:oracle:thin:@" + hostName + ":" + port + "/"
					// + schema;
					validationQuery = "select sysdate from dual";
				} else if ("mysql".equalsIgnoreCase(sourceType)) {
					driverName = "com.mysql.cj.jdbc.Driver";
					// url = "jdbc:mysql://" + hostName + ":" + port + "/" +
					// schema+"?noAccessToProcedureBodies=true";
					validationQuery = "select sysdate() from dual";
				} else {
					driverName = "net.sourceforge.jtds.jdbc.Driver";
					// url = "jdbc:jtds:sqlserver://" + hostName + ":" + port +
					// ";databaseName=" + schema;
					validationQuery = "select getdate()";
				}
				try {
					//
					// Load JDBC Driver class.
					//
					Class.forName(driverName).newInstance();

					//
					// Creates an instance of GenericObjectPool that holds our
					// pool of connections object.
					//
					GenericObjectPool connectionPool = new GenericObjectPool();
					connectionPool.setMaxActive(25);
					connectionPool.setMaxWait(10000);
					// connectionPool.setTestOnBorrow(true);

					//
					// Creates a connection factory object which will be use by
					// the pool to create the connection object. We passes the
					// JDBC url info, username and password.
					//
					ConnectionFactory cf = new DriverManagerConnectionFactory(url, userName, password);

					//
					// Creates a PoolableConnectionFactory that will wraps the
					// connection object created by the ConnectionFactory to add
					// object pooling functionality.
					//
					PoolableConnectionFactory pcf = new PoolableConnectionFactory(cf, connectionPool, null, validationQuery, false, true);
					DataSource ds = new PoolingDataSource(connectionPool);
					sourceDsMap.put(dataSourceKey, ds);
					return ds.getConnection();
				} catch (InstantiationException e) {
					// e.printStackTrace();
				} catch (IllegalAccessException e) {
					// e.printStackTrace();
				}
			}

		} catch (ClassNotFoundException cfe) {
			// e.printStackTrace();
		} catch (SQLException e) {
			// e.printStackTrace();
		}
		return null;
	}*/
	
	//Revised for Connection pooling
	public static Connection  getConnection(String sourceType, String url, String userName, String password, int installId) {
		try {
			if(sourceType != null)
			{
				String driverName = null;
				String validationQuery = null;
				String dataSourceKey = installId+"";
				if(sourceDsMap.containsKey(dataSourceKey))
				{
					if(sourceDsMap.get(dataSourceKey)!=null)
					{
						
						return sourceDsMap.get(dataSourceKey).getConnection();
						
					}
					else
					{
						sourceDsMap.remove(dataSourceKey);
					}
					
				}
				if ("oracle".equalsIgnoreCase(sourceType))
				{
					driverName = "oracle.jdbc.OracleDriver";
					//url = "jdbc:oracle:thin:@" + hostName + ":" + port + "/" + schema;
					validationQuery = "select sysdate from dual";
				}
				else if ("mysql".equalsIgnoreCase(sourceType))
				{
					driverName = "com.mysql.cj.jdbc.Driver";
					//driverName = "com.mysql.cj.jdbc.Driver";
					//url = "jdbc:mysql://" + hostName + ":" + port + "/" + schema+"?noAccessToProcedureBodies=true";
					validationQuery = "select 1 from dual";
				}
				else
				{
					driverName = "net.sourceforge.jtds.jdbc.Driver";
					//url = "jdbc:jtds:sqlserver://" + hostName + ":" + port + ";databaseName=" + schema;
					validationQuery = "select getdate()";
				}
				try
				{
					
					BasicDataSource ds = new BasicDataSource();
					ds.setDriverClassName(driverName);

					ds.setUrl(url);
					ds.setUsername(userName);
					ds.setPassword(password);

					ds.setMaxTotal(500);
					ds.setMaxIdle(50);
					ds.setMaxWaitMillis(18000);
					
					ds.setTestOnBorrow(true);
					ds.setRemoveAbandonedOnBorrow(true);
					ds.setRemoveAbandonedTimeout(300);
					ds.setLogAbandoned(true);
					ds.setValidationQuery(validationQuery);
					
					sourceDsMap.put(dataSourceKey, ds);
			        return ds.getConnection();
				}
				catch (SQLException e) {
					e.printStackTrace();
				} 
			}
		}		
		catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	public static List<DailyStatusDocument> getEmployeeFromDB(String url, String username, String password) {
		List<DailyStatusDocument> finalList = new ArrayList<DailyStatusDocument>();
		Connection conn = null;
		PreparedStatement ps=null;
		ResultSet rs = null;
		String query = "select * from kg_customdata.employee_daily_status";
		try {			
			conn = getConnection("mysql", url, username, password, ResourceURLs.getTenantId(null));
			ps=conn.prepareStatement(query);

			rs = ps.executeQuery(query);
			while (rs.next()) {
				DailyStatusDocument dailyStatusDocument = new DailyStatusDocument();
				dailyStatusDocument.empId = rs.getString("emp_id");			
				finalList.add(dailyStatusDocument);

			}
		} catch (Exception e) {

		} finally {
			cleanUp(rs, ps, conn);
		}

		return finalList;
	}
	
	public  static boolean validateDuplicateRecord(String url, String username, String password, String empId, String empName, String date, String fromTime, String toTime ){
		  Connection conn = null;
		  PreparedStatement stmt = null;
		  boolean flag=false;
		   try {			   
				 
			  conn = getConnection("mysql", url, username, password, ResourceURLs.getTenantId(null));
			  //select * from  kg_customdata.employee_daily_status where emp_id='111' and emp_name ='AA' and date='09-15-2017' and ((from_time > '4:00 PM' and from_time <'6:00 PM') or (to_time > '4:00 PM' and to_time<'6:00 PM'));
			  //select * from  kg_customdata.employee_daily_status where emp_id='2121' and emp_name ='A' and date='2017-09-15' and from_time>='2017-09-15 14:58:00' or (to_time<='2017-09-15 15:55:00' and to_time>='2017-09-15 14:58:00');
			  //stmt = conn.prepareStatement("select * from  kg_customdata.employee_daily_status where emp_id=? and emp_name =? and date=? and from_time>=? or (to_time<=? and to_time>=?)");
			   stmt=conn.prepareStatement("select * from  kg_customdata.employee_daily_status where emp_id=? and date=? and from_time between STR_TO_DATE(?, '%l:%i %p' ) and DATE_SUB(STR_TO_DATE(?, '%l:%i %p' ), INTERVAL 60 SECOND)");
			   stmt.setString(1, empId);
			   stmt.setString(2, date);
			   stmt.setString(3, fromTime);
			   stmt.setString(4, toTime);
			   ResultSet resultSet = stmt.executeQuery();
			   if(resultSet.next()){
				   flag= true;
			   }
			   else{
			  stmt=conn.prepareStatement("select * from  kg_customdata.employee_daily_status where emp_id=? and date=? and (DATE_ADD(STR_TO_DATE(?, '%l:%i %p' ), INTERVAL 60 SECOND) between from_time and to_time or DATE_SUB(STR_TO_DATE(?, '%l:%i %p' ), INTERVAL 60 SECOND) between from_time and to_time)");
			  stmt.setString(1, empId);
		   stmt.setString(2, date);
		   stmt.setString(3, fromTime);
		   stmt.setString(4, toTime);
		   resultSet = stmt.executeQuery();
		   if(resultSet.next()){
			   flag= true;	
		   }else{			   
			   flag= false;
		   }
			   }
		  } catch (Exception e) {
		   e.printStackTrace();
		  } finally {
		   cleanUp(null, stmt, conn);
		  }		  
		  return flag;
		 }
	
	/*public static String formatConvertor12To24(String time){		
		  String ampm=time.substring(time.length() - 2);
		  String fromArr[]=time.split(":");
		  String tempFromTime1=fromArr[0];
		  String tempFromTime2=fromArr[1].split(" ")[0];
		  time=("am".equalsIgnoreCase(ampm))?tempFromTime1+":"+tempFromTime2:(12+Integer.parseInt(tempFromTime1))+":"+tempFromTime2;
		  return time;
	}
	public static String formatConvertor24To12(String time){
		  String fromArr[]=time.split(":");
		  String tempFromTime1=fromArr[0];
		  String tempFromTime2=fromArr[1];
		  if(Integer.parseInt(tempFromTime1)>12){
			  tempFromTime1=Integer.parseInt(tempFromTime1)-12+"";
			  tempFromTime2+=" PM";
		  }else{
			  tempFromTime2+=" AM";
		  }		  
		  time=tempFromTime1+":"+tempFromTime2;
		  return time;
	}*/
}
