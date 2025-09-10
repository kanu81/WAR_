package com.es.surfbi.ftp.rapid;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.servlets.FetchSlotServlet;
import com.es.surfbi.util.ConnectionManager;


public class RapidFtpService {
	
	private static final Logger log = LoggerFactory.getLogger(FetchSlotServlet.class.getName());
	
	private static final String NEW_LINE = "\n";
	private static final String COMMA = ",";
	
	public static boolean uploadFile(int tenantId, String requestType) throws Exception
	{
		Map<String, String> tenantPropsMap = DataAccessFactory.roamBusinessRuleMap.get(tenantId);
		String postArchway = tenantPropsMap.get("POST_ARCHWAY");
		if(postArchway == null || "No".equalsIgnoreCase(postArchway))
		{
			return false;
		}
		
		long startTime = System.currentTimeMillis();
		long endTime   =0;
		boolean status= false;
		String ftpServer = DataAccessFactory.instance().getFTPServerURL();
		String ftpUser = DataAccessFactory.instance().getFTPUserId();
		String ftpPassword = DataAccessFactory.instance().getFTPUserPassword();		

		if(ftpServer == null)
		{
			log.error(""+tenantId +" RapidFtpService - uploadFile :  FTP ftpServer not found" + Calendar.getInstance().getTime());
			return false;
		}

		if(ftpUser == null)
		{
			log.error(""+tenantId +" RapidFtpService - uploadFile :  FTP ftpUser not found" + Calendar.getInstance().getTime());
			return false;
		}

		if(ftpPassword == null)
		{
			log.error(""+tenantId +" RapidFtpService - uploadFile :  FTP ftpPassword not found" + Calendar.getInstance().getTime());
			return false;
		}

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String sqlQuery = null;
		String fileName = null;

		try {
			if("People".equalsIgnoreCase(requestType))
			{
				sqlQuery =  DataAccessFactory.instance().getPeopleDAO().getPeopleListForFTP(tenantId);
				fileName = "ROAM-People Information";
			}else {
				sqlQuery = DataAccessFactory.instance().getTerritoryDAO().getTerritoriesForFTP(tenantId);
				fileName = "ROAM-Territory Information";
			}
			
			sqlQuery = sqlQuery.replace(":INSTALLID", tenantId+"");
			fileName += "_"+getCurrentDateAsString("dd-MMM-yyyy")+".csv";
			
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sqlQuery);
			rs = pstmt.executeQuery();
			ResultSetMetaData meta = rs.getMetaData();
			
			StringBuffer builder = new StringBuffer();			
			File file = new File(fileName);
			
			// construct column headers
			for(int i=1; i<=meta.getColumnCount(); i++)
			{
				builder.append(meta.getColumnLabel(i));
				if(i != meta.getColumnCount()) {
					builder.append(COMMA);
				}
			}
			
			while(rs.next())
			{
				builder.append(NEW_LINE);
				for(int i = 1; i<=meta.getColumnCount() ;i++)
				{
					builder.append(rs.getString(i));
					if(i != meta.getColumnCount()) {
						builder.append(COMMA);
					}
				}
			}
			
			// append the line feed after the last record
			builder.append(NEW_LINE);

			FileUtils.writeStringToFile(file, builder.toString());

			FTPClient ftp = new FTPClient();
			ftp.connect(ftpServer);
			if(!ftp.login(ftpUser, ftpPassword))
			{
				ftp.logout();
				System.out.println("Login Error");
			}
			ftp.enterLocalPassiveMode();
			ftp.setFileType(FTP.BINARY_FILE_TYPE);			
			status  = ftp.storeFile(fileName, new FileInputStream(file));		
			endTime = System.currentTimeMillis();
			return status;
		}catch (Exception e) {
			log.error(""+tenantId +" RapidFtpService - uploadFile : " + Calendar.getInstance().getTime(), e);
			throw e;
		}finally {	
			if(status){
				updatejobTracker( tenantId, con, startTime, endTime,"SUCCESS",requestType);
			}else{
				updatejobTracker( tenantId, con, startTime, endTime,"FAILED",requestType);
			}
			ConnectionManager.instance().closeConnection(con);
		}		
	}
	
	public static String getCurrentDateAsString(String format) 
	{		
		if(format == null) {
			format = "yyyy/MM/dd";
		}
		DateFormat formatter = new SimpleDateFormat(format);
		return formatter.format(new java.util.Date());
	}
	
	public static int updatejobTracker( int tenantId, Connection con, long startTime, long endTime, String status,String requestType ) throws Exception {
		
		PreparedStatement pstmt = null;
		try {
			String query ="INSERT INTO SCEA_ES_MATS_JOB_TRACKER(RUN_ID,JOB_RUN_DATE, install_id,START_TIME,END_TIME,TIME_TAKEN,status, JOB_NAME,records_processed) " +
					      " values (null,sysdate(),?,?,?,?,?,?,'1')";
			
			pstmt = con.prepareStatement(query);
			pstmt.setInt(1,tenantId);
			pstmt.setTimestamp(2, new java.sql.Timestamp(startTime));
			pstmt.setTimestamp(3, new java.sql.Timestamp(endTime));
			pstmt.setLong(4, (endTime-startTime));
			pstmt.setString(5, status);
			if("People".equalsIgnoreCase(requestType))
			{
			  pstmt.setString(6, "Rapid_People");
			}else if("Territory".equalsIgnoreCase(requestType)){
			  pstmt.setString(6, "Rapid_Territory");
			}else{
			  pstmt.setString(6, "Rapid_Store");
			}
			return pstmt.executeUpdate();
			
		}catch (Exception e) {
			log.error(""+tenantId +" RapidFtpService - updatejobTracker : " + Calendar.getInstance().getTime(), e);
			throw e;
		}finally {	
			ConnectionManager.instance().cleanUp(null, pstmt, null);
		}	
	}
	 
}
