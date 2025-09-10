package com.es.surfbi.dao.impl;
import java.sql.Connection;
import java.sql.PreparedStatement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.IQueryConstants;
import com.es.surfbi.util.ConnectionManager;
import com.es.surfbi.util.JDBCUtil;
import com.es.surfbi.util.SurfBIUtil;
import com.fcs.surfbi.generic.ws.client.dto.Config;
public class CostguardDAOImpl {
	private static final Logger	log	= LoggerFactory.getLogger(CostguardDAOImpl.class);
	public void insertIntoStaging(String ENTITY_NAME, String ENTITY_NUMBER, String ERROR_MESSAGE, String ERROR_DESCRIPTION,String payload,Config config) {
		log.info(">> Processing insertIntoStaging..START ");
				Connection con = null;
				PreparedStatement pstmt = null;
				
				try {
					/* pwd encrypt change*/
					// commented to restrict opening new con on every req
					 /*con =  ConnectionManager.instance().getConnection(config.getAttribute2(), config.getAttribute3(), 
							 SurfBIUtil.decrypt(config.getAttribute4()));*/
					 
					con = JDBCUtil.getConnection("mysql", config.getAttribute2(), config.getAttribute3(), 
							SurfBIUtil.decrypt(config.getAttribute4()), config.getTenantId()); // Conection pooling has been used
					
			
//					String dbUrl = "jdbc:mysql://c-uat-dev.ct4dtkgum6qd.us-west-2.rds.amazonaws.com:3306/smb_dev_customer_data";
//					
//						String userName ="kgadmin";
//						String pwd ="c55RkA9l";



					String sql = IQueryConstants.insertDataFromKgToCg;
					pstmt = con.prepareStatement(sql);
//					String tenantId = "138";
//					Integer tenantId= ResourceURLs.esCloudTenant;
					
					Integer tenantId= config.getTenantId();

					pstmt.setString(1, ENTITY_NAME);
					pstmt.setString(2, ENTITY_NUMBER);
					pstmt.setString(3, ERROR_MESSAGE);
					pstmt.setString(4, ERROR_DESCRIPTION);
					pstmt.setTimestamp(5, new java.sql.Timestamp(System.currentTimeMillis()));
					pstmt.setTimestamp(6, new java.sql.Timestamp(System.currentTimeMillis()));
//					pstmt.setInt(7, Integer.parseInt(tenantId));
					pstmt.setInt(7, tenantId);
					pstmt.setString(8, payload);
		log.info("Staging Query:  "+pstmt!= null ?pstmt.toString():"Null");

					int rs = pstmt.executeUpdate();
					// stmt.execute();
				} catch (Exception se) {
					se.printStackTrace();
		log.error(">> Exception occured while inserting records in to insertIntoStaging: ",se);
				} finally {
					try {
						ConnectionManager.instance().cleanUp(null, pstmt, con);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
		log.info(">> Processing insertIntoStaging..END ");
			}

}
