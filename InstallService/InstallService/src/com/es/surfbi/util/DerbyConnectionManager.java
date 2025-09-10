package com.es.surfbi.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.exception.DerbyDataAccessException;
import com.es.surfbi.exception.ErrorCode;


public class DerbyConnectionManager {
	
	private static final Logger log = LoggerFactory.getLogger(DerbyConnectionManager.class.getName());
	
    private static final String derbyDBJDBCClass = "org.apache.derby.jdbc.EmbeddedDriver";
    private static final String derbyJDBCProtocol = "jdbc:derby:";
    //private static String derbyDB = "surfbiDerby";
    
    private static DerbyConnectionManager cm = null;
	
	private DerbyConnectionManager() throws DerbyDataAccessException
	{
        try
        {
            Class.forName(derbyDBJDBCClass).newInstance();
        } catch (Exception e) {
            log.error("Unable to load the derbyDBJDBCClass class", e);
            throw new DerbyDataAccessException(ErrorCode.ERR_LOAD_DERBY_CLASS_DRIVER, e, log);            
        }
	}
	
	public static DerbyConnectionManager instance() throws DerbyDataAccessException
	{
		synchronized (DerbyConnectionManager.class) {
			if(cm == null)
			{
				cm = new DerbyConnectionManager();
			}
			return cm;
		}
	}
	
	public Connection getConnection() throws DerbyDataAccessException
	{	
		try {
			String derbyDB = "ESDesktopDerby";
			log.info("Derby DBPath :" + System.getProperty("user.dir") + " DBName : "+derbyDB);
			
			return DriverManager.getConnection(derbyJDBCProtocol+derbyDB+";create=true");
			
		} catch (SQLException e) {			
			throw new DerbyDataAccessException(ErrorCode.ERR_GET_CONNECTION, e, log);
		}		
	}
	
	public Connection getConnection(int installId) throws DerbyDataAccessException
	{	
		try {
			String derbyDB = "ESDesktopDerby/Tenant_"+installId;
			log.info("Derby DBPath :" + System.getProperty("user.dir") + " DBName : "+derbyDB);
			
			return DriverManager.getConnection(derbyJDBCProtocol+derbyDB+";create=true");
			
		} catch (SQLException e) {			
			throw new DerbyDataAccessException(ErrorCode.ERR_GET_CONNECTION, e, log);
		}		
	}
	
	public void closeConnection(Connection con) throws DerbyDataAccessException
	{
		try {
			if(con != null && !con.isClosed())
			{	
				con.close();
				//DriverManager.getConnection(derbyJDBCProtocol+derbyDB+";shutdown=true");
			}
		} catch (SQLException e) {
			if(e instanceof java.sql.SQLNonTransientConnectionException)
			{
				log.info("Derby Database shutdown successfully");
			}else {
				throw new DerbyDataAccessException(ErrorCode.ERR_CLOSE_CONNECTION, e, log);
			}
		}
	}
	
	public void cleanUp(ResultSet rs, Statement stmt, Connection con) throws DerbyDataAccessException
	{
		try {
			if(rs != null)
			{
				rs.close();
			}
			if(stmt != null)
			{
				stmt.close();
			}
			if(con != null)
			{
				con.close();
			}
		} catch (SQLException e) {			
			throw new DerbyDataAccessException(ErrorCode.ERR_CLOSE_CONNECTION, e, log);			
		}
	}

}
