package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.IExcelStatus;
import com.es.surfbi.dao.IInteractivesDAO;
import com.es.surfbi.dao.IStoresDAO;
import com.es.surfbi.dto.ExcelStatusDTO;
import com.es.surfbi.dto.InteractiveChangesDTO;
import com.es.surfbi.dto.StatusDTO;
import com.es.surfbi.dto.StoreViewDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;


public class InteractivesDAOImpl extends ABaseDAO implements IInteractivesDAO {

	@Override
	public int createInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId, Connection con,
			String username) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int createInteractiveInMaster(PreparedStatement pstmtMatser, int storeId, int interactive_id, int quantity,
			int tenantId, Connection con) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getQuantity(int storeId, int interactiveId, int tenantId, Connection con) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateQuantity(PreparedStatement pstmtMatser, int storeId, int interactiveId, int quantity, int tenantId,
			Connection con) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId, Connection con,
			String username) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId, Connection con,
			String username) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteInteractiveFromMaster(PreparedStatement pstmtMatser, int storeId, int interactiveId, int tenantId,
			Connection con) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getIntereractiveId(String interactiveName, int tenantId, Connection con) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateInteractivesSource(String source, int storeId, int interactiveId, int tenantId, Connection con)
			throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getStoreId(String storeId, int tenantId, Connection con) throws DataAccessException {
		// TODO Auto-generated method stub
		return 0;
	}/*
	
	private static final Logger log = LoggerFactory.getLogger(InteractivesDAOImpl.class.getName());
	IStoresDAO storeDAO = DataAccessFactory.instance().getStoresDAO();  
		
	@Override
	public int createInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap,int tenantId,Connection con ,String loggedInUser) throws DataAccessException 
	{
		log.info( tenantId + " Entering InteractivesDAOImpl ---> createInteractive ");
		if(interactiveMap != null && interactiveMap.size() > 0)
		{
			PreparedStatement pstmt = null;
			PreparedStatement pstmtMatser = null;
			PreparedStatement pstmtQuantity = null;
			PreparedStatement pstmtUpdateStore = null;	
			ResultSet rs = null;

			try {
				Query query = (Query) getQueries().get("addInteractive");
				String sql = query.getQuery();
				pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);


				query = (Query) getQueries().get("addInteractiveInMaster");
				sql = query.getQuery();
				pstmtMatser = con.prepareStatement(sql);


				query = (Query) getQueries().get("updateInteractiveQuantity");
				sql = query.getQuery();
				pstmtQuantity = con.prepareStatement(sql);
				
				query = (Query) getQueries().get("updateStoreModified");
				sql = query.getQuery();
				pstmtUpdateStore = con.prepareStatement(sql);
				
				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}

				for (Map.Entry<String, List<InteractiveChangesDTO>> entry : interactiveMap.entrySet())
				{
					String storeName = entry.getKey();
					List<InteractiveChangesDTO> interactiveDTOs = entry.getValue();
					int storeId = getStoreId(storeName, tenantId, con);
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					if(storeId > 0)
					{
						for(InteractiveChangesDTO interactive : interactiveDTOs)
						{
							if(interactive.getModel() != null)
							{
								int interactiveId = getIntereractiveId(interactive.getModel(), tenantId, con);
								if(interactiveId > 0)
								{
									if(interactive.getQty() != null && getStringToInt(interactive.getQty()) > 0)
									{
										for(int i=0;i<getStringToInt(interactive.getQty()) ;i++)
										{
											pstmt.setInt(1, storeId);
											pstmt.setInt(2, interactiveId);
											pstmt.setString(3, interactive.getCurrConSerNum());
											pstmt.setString(4, interactive.getConsoleName());
											pstmt.setString(5, interactive.getFixtureSerialNum());
											pstmt.setString(6, interactive.getFixtureSerialName());
											pstmt.setString(7, interactive.getLanguage());
											pstmt.setString(8, interactive.getHardwired());
											pstmt.setString(9, interactive.getSystemName());
											pstmt.setString(10, interactive.getMacAddress());
											pstmt.setString(11, interactive.getIpAddress());
											pstmt.setString(12, interactive.getFirmwareVersion());
											pstmt.setString(13, interactive.getNotes());
											pstmt.setString(14, interactive.getNatType());
											pstmt.setInt(15, tenantId);
											pstmt.addBatch();
											
											pstmtUpdateStore.setInt(1,storeId );
											pstmtUpdateStore.setInt(2, tenantId);
											pstmtUpdateStore.executeUpdate();
										}

										try {
											// insert into MATS_STORE_INTERACTIVE TABLE
											int quantity = getQuantity(storeId, interactiveId, tenantId, con);
											if(quantity > 0)
											{
												updateQuantity(pstmtQuantity,storeId, interactiveId, quantity+getStringToInt(interactive.getQty()), tenantId, con);
												pstmtQuantity.executeBatch();
											}else
											{
												createInteractiveInMaster(pstmtMatser,storeId,interactiveId, getStringToInt(interactive.getQty()), tenantId, con);
												pstmtMatser.executeBatch();
											}

										}catch (SQLException e) {
											log.error(tenantId+" Got Exception while executing query : createInteractive "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
										}
									}else {
										Map<String, String> placeHolderValueMap = new HashMap<String, String>();
										placeHolderValueMap.put("@QUANTITY@", interactive.getQty());
										placeHolderValueMap.put("@STORENAME@", entry.getKey());
										excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.QUANTITY_INVALID_ADD, placeHolderValueMap));
										statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
									}
								}else {
									Map<String, String> placeHolderValueMap = new HashMap<String, String>();
									placeHolderValueMap.put("@MODEL@", interactive.getModel());
									placeHolderValueMap.put("@STORENAME@", entry.getKey());
									excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.QUANTITY_INVALID_ADD, placeHolderValueMap));
									statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
								}
							}else {
								Map<String, String> placeHolderValueMap = new HashMap<String, String>();
								placeHolderValueMap.put("@STORENAME@", entry.getKey());
								excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.MODEL_ABSENT_ADD_INTERACTIVE, placeHolderValueMap));
								statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
							}
						}						
					}else {
						Map<String, String> placeHolderValueMap = new HashMap<String, String>();
						placeHolderValueMap.put("@STORENAME@", entry.getKey());
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_INTERACTIVE_ADD_UPD, placeHolderValueMap));
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}

					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addInteractiveErr(excelStatusDTO);					
					}
				}
				int[] insertedInteractive = pstmt.executeBatch();				
				for(int i : insertedInteractive){
					if(i == 1){
						statusDTO.setInserted((statusDTO.getInserted())+1);
					}
				}
				ArrayList<Integer> interactiveIds = new ArrayList<Integer>();
				if(insertedInteractive.length > 0){
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						interactiveIds.add(rs.getInt(1));
					}
				}
				HashMap<String,StoreViewDTO> newInteractives = storeDAO.getStoreInteractives(con, interactiveIds, null, tenantId);
				storeDAO.insertStoreInteractvRunningLogs( con,null,newInteractives,  null,null,  tenantId,  loggedInUser,  "ADD TRAIT",  "STORE UPLOAD");

				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);

			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" Got Exception while executing query : createInteractive  - " + "Error - "+e.getMessage() + " - " + Calendar.getInstance().getTime(),e);
			} catch(Exception ex){
				log.error("InstallId : " +tenantId +" Got Exception while executing query : createInteractive  - " + "Error - "+ex.getMessage() + " - " + Calendar.getInstance().getTime(),ex);
			}finally {

				try {
					ConnectionManager.instance().cleanUp(rs, pstmt, null);
					ConnectionManager.instance().cleanUp(null, pstmtMatser, null);
					ConnectionManager.instance().cleanUp(null, pstmtQuantity, null);
				} catch (Exception e) {
					// TODO: handle exception
				}
			}


		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> createInteractive ");
		return 0;
	}
	
	
	@Override
	public int createInteractiveInMaster(PreparedStatement pstmt,int storeId,int interactive_id, int quantity, int tenantId, Connection con) throws DataAccessException {
		log.info( tenantId + " Entering InteractivesDAOImpl ---> createInteractiveInMaster ---> storeId ---> " + storeId + " interactive_id ---> " + interactive_id + " quantity ---> " + quantity);
		try {
			
			
			pstmt.setInt(1, storeId);
			pstmt.setInt(2, interactive_id);
			pstmt.setInt(3, storeId);
			pstmt.setInt(4, interactive_id);
			pstmt.setInt(5, quantity);
			pstmt.setInt(6, tenantId);
			pstmt.addBatch();
			
		} catch (SQLException e) {
			log.error(tenantId+" Got Exception while executing query : createInteractiveInMaster - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} catch(Exception ex){
			log.error(tenantId+" Got Exception while executing query : createInteractiveInMaster - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(), ex);
		}finally {
			//ConnectionManager.instance().cleanUp(null, pstmt,con);
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> createInteractiveInMaster");
		return 0;
	}

	@Override
	public int getQuantity(int storeId, int interactiveId, int tenantId, Connection con) throws DataAccessException {
		log.info( tenantId + " Entering InteractivesDAOImpl ---> getQuantity ---> storeId ---> " + storeId + " interactiveId ---> " + interactiveId );
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			Query query = (Query) getQueries().get("getQuantityOfInteractives");
			String sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			
			pstmt.setInt(1, storeId);
			pstmt.setInt(2, interactiveId);
			pstmt.setInt(3, tenantId);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			TenantLogger.error(tenantId+"", e.getMessage());
			log.error(tenantId+" Got Exception while executing query : getQuantity - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime());
		} catch(Exception ex){
			ex.printStackTrace();
			TenantLogger.error(tenantId+"", ex.getMessage());
			log.error(tenantId+" Got Exception while executing query : getQuantity - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime());
		}finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> getQuantity ");
		return 0;
	}

	@Override
	public int updateQuantity(PreparedStatement pstmt,int storeId, int interactiveId, int quantity,
			int tenantId, Connection con) throws DataAccessException {
		log.info( tenantId + " Entering InteractivesDAOImpl ---> updateQuantity ---> storeId ---> " + storeId + " interactiveId ---> " + interactiveId + " quantity ---> " + quantity );
		//PreparedStatement pstmt = null;
		//ResultSet rs = null;
		
		try {
			
			pstmt.setInt(1, quantity);
			pstmt.setInt(2, storeId);
			pstmt.setInt(3, interactiveId);
			pstmt.setInt(4, tenantId);
			pstmt.addBatch();
			
		} catch (SQLException e) {
			e.printStackTrace();
			TenantLogger.error(tenantId+"", e.getMessage());
			log.error(tenantId+" Got Exception while executing query : updateQuantity - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} catch(Exception ex){
			ex.printStackTrace();
			TenantLogger.error(tenantId+"", ex.getMessage());
			log.error(tenantId+" Got Exception while executing query : updateQuantity - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		}finally {
			//ConnectionManager.instance().cleanUp(null, null,con);
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> updateQuantity ");
		return 0;
	}

	@Override
	public int updateInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId, Connection con, String loggedInUser) throws DataAccessException 
	{
		log.info( tenantId + " Entering InteractivesDAOImpl ---> updateInteractive " );
		if(interactiveMap != null && interactiveMap.size() > 0)
		{
			PreparedStatement pstmt = null;
			PreparedStatement pstmtUpdateStore = null;	
			ResultSet rs = null;
			ArrayList<Integer> interactiveIds = new ArrayList<Integer>();
			HashMap<Integer,Integer> storeInteractiveMap = new HashMap<Integer, Integer>();

			try {
				Query query = (Query) getQueries().get("updateInteractive");
				String sql = query.getQuery();
				pstmt = con.prepareStatement(sql);
				
				query = (Query) getQueries().get("updateStoreModified");
				sql = query.getQuery();
				pstmtUpdateStore = con.prepareStatement(sql);
				
				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}
				for (Map.Entry<String, List<InteractiveChangesDTO>> entry : interactiveMap.entrySet())
				{
					String storeName = entry.getKey();
					List<InteractiveChangesDTO> interactiveDTOs = entry.getValue();
					int storeId = getStoreId(storeName, tenantId, con);
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					if(storeId > 0)
					{
						for(InteractiveChangesDTO interactive : interactiveDTOs)
						{
							if(interactive.getModel() != null && interactive.getCurrConSerNum() != null )
							{
								String strPushInter= getStorePushInteractiveId(storeId, interactive.getModel(),interactive.getCurrConSerNum(), tenantId, con);
								if(strPushInter != null)
								{
									String[] interactiveIdArray = strPushInter.split(":':");
									//int interactiveId =getStringToInt(interactiveIdArray[0]);
									int pushInteractiveId = getStringToInt(interactiveIdArray[1]);
									if(pushInteractiveId > 0)
									{
										pstmt.setString(1, interactive.getUpdConSerNum());
										pstmt.setString(2, interactive.getConsoleName());
										pstmt.setString(3, interactive.getFixtureSerialNum());
										pstmt.setString(4, interactive.getFixtureSerialName());
										//Check and update for canada
											if(interactive.getLanguage() != null && interactive.getLanguage().length() > 0  )
												pstmt.setString(5, interactive.getLanguage());
											else
												pstmt.setNull(5, Types.VARCHAR);
											if(interactive.getNatType() != null && interactive.getNatType().length() > 0 )
												pstmt.setString(6, interactive.getNatType());
											else
												pstmt.setNull(6, Types.VARCHAR);
											if(interactive.getHardwired() != null && interactive.getHardwired().length() > 0 )
												pstmt.setString(7, interactive.getHardwired());
											else
												pstmt.setNull(7, Types.VARCHAR);
											if(interactive.getSystemName() != null && interactive.getSystemName().length() > 0 )
												pstmt.setString(8, interactive.getSystemName());
											else
												pstmt.setNull(8, Types.VARCHAR);
											if(interactive.getMacAddress() != null && interactive.getMacAddress().length() > 0 )
												pstmt.setString(9, interactive.getMacAddress());
											else
												pstmt.setNull(9, Types.VARCHAR);
											if(interactive.getIpAddress() != null && interactive.getIpAddress().length() > 0 )
												pstmt.setString(10, interactive.getIpAddress());
											else
												pstmt.setNull(10, Types.VARCHAR);
											if(interactive.getFirmwareVersion() != null && interactive.getFirmwareVersion().length() > 0 )
												pstmt.setString(11, interactive.getFirmwareVersion());
											else
												pstmt.setNull(11, Types.VARCHAR);
											if(interactive.getNotes() != null && interactive.getNotes().length() > 0 )
												pstmt.setString(12, interactive.getNotes());
											else
												pstmt.setNull(12, Types.VARCHAR);
											
										pstmt.setInt(13,pushInteractiveId);
										pstmt.setInt(14, tenantId);
										pstmt.addBatch();
										interactiveIds.add(pushInteractiveId);
										storeInteractiveMap.put(pushInteractiveId, storeId);
										
										pstmtUpdateStore.setInt(1,storeId );
										pstmtUpdateStore.setInt(2, tenantId);
										pstmtUpdateStore.executeUpdate();
									}
								}
								else{
									Map<String, String> placeHolderValueMap = new HashMap<String, String>();
									placeHolderValueMap.put("@MODEL@", interactive.getModel());
									placeHolderValueMap.put("@CONSOLE@", interactive.getCurrConSerNum());
									placeHolderValueMap.put("@STORENAME@", interactive.getStoreName());
									excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.MODEL_INVALID_UPD_INTERACTIVE, placeHolderValueMap));									
									statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
								}
								//int pushInteractiveId = getStorePushInteractiveId(storeId, interactive.getModel(),interactive.getCurrConSerNum(), tenantId, con);

							}else{
								Map<String, String> placeHolderValueMap = new HashMap<String, String>();
								placeHolderValueMap.put("@MODEL@", interactive.getModel());
								placeHolderValueMap.put("@CONSOLE@", interactive.getCurrConSerNum());
								placeHolderValueMap.put("@STORENAME@", interactive.getStoreName());
								excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.MODEL_ABSENT_UPD_INTERACTIVE, placeHolderValueMap));								
								statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
							}
						}
					}else {
						Map<String, String> placeHolderValueMap = new HashMap<String, String>();
						placeHolderValueMap.put("@STORENAME@", storeName);
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_INTERACTIVE_UPDATE, placeHolderValueMap));
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}
					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addInteractiveErr(excelStatusDTO);					
					}
				}
				HashMap<String,StoreViewDTO> oldInteractives = storeDAO.getStoreInteractives(con, interactiveIds, null, tenantId);
				int[] updatedInteractive = pstmt.executeBatch();	
				HashMap<String,StoreViewDTO> newInteractives = storeDAO.getStoreInteractives(con, interactiveIds, null, tenantId);
				
				storeDAO.insertStoreInteractvRunningLogs( con,oldInteractives,newInteractives,  null,storeInteractiveMap,  tenantId,  loggedInUser,  "EDIT TRAIT",  "STORE UPLOAD");
				
				for(int i : updatedInteractive){
					if(i == 1){
						statusDTO.setUpdated((statusDTO.getUpdated())+1);
					}
				}

				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);

			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" Got Exception while executing query : updateInteractive - Message - "+e.getMessage() +" - " + Calendar.getInstance().getTime(),e);
			} catch(Exception ex){
				log.error("InstallId : " +tenantId +" Got Exception while executing  : updateInteractive - Message - "+ex.getMessage() +" - "+ Calendar.getInstance().getTime(),ex);
			}finally {
				if (rs != null) {
					try {
						rs.close();
					} catch (SQLException e) {
						log.error("InstallId : " +tenantId +" Got Exception while closing result set  : updateInteractive - Message - "+e.getMessage() +" - "+ Calendar.getInstance().getTime(),e);
					}
				}
				if (pstmt != null) {
					try {
						pstmt.close();
					} catch (SQLException e) {
						log.error("InstallId : " +tenantId +" Got Exception while closing pstmt  : updateInteractive - Message - "+e.getMessage() +" - "+ Calendar.getInstance().getTime(),e);
					}
				}
			}


		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> updateInteractive " );
		
		return 0;
	}
	
	private String getStorePushInteractiveId(int storeId,String interactive,String consoleSerialNo,int tenantId,Connection con) throws DataAccessException
	{
		log.info( tenantId + " Entering InteractivesDAOImpl ---> updateQuantity ---> storeId ---> " + storeId + " interactive ---> " + interactive + " consoleSerialNo ---> " + consoleSerialNo );
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			
			Query query = (Query) getQueries().get("getPushStoreInteractiveIdWithoutConsoleName");
			if(consoleSerialNo != null)
				query = (Query) getQueries().get("getPushStoreInteractiveId");
			
			String sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			
			pstmt.setInt(1, storeId);
			pstmt.setString(2, interactive);
			if(consoleSerialNo != null)
			{
				pstmt.setString(3, consoleSerialNo);
				pstmt.setInt(4, tenantId);
					
			}else
			{
				pstmt.setInt(3, tenantId);	
			}
			
			
			
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				return rs.getString(1);
			}
		} catch (SQLException e) {
			log.error(tenantId+" Got Exception while executing query : updateInteractive - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} catch(Exception ex){
			log.error(tenantId+" Got Exception while executing  : updateInteractive - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		}finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> updateQuantity ");
		return null;
	
	}

	@Override
	public int deleteInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId, Connection con, String loggedInUser) throws DataAccessException 
	{
		log.info( tenantId + " Entering InteractivesDAOImpl ---> deleteInteractive ");
		if(interactiveMap != null && interactiveMap.size() > 0)
		{	
			PreparedStatement pstmt = null;			
			PreparedStatement pstmtUpdateStore = null;			
			PreparedStatement pstmtQuantity = null;			
			PreparedStatement pstmtMatser = null;
			ArrayList<Integer> interactiveIds = new ArrayList<Integer>();

			try {
				Query query = (Query) getQueries().get("deleteInteractive");
				String sql = query.getQuery();
				pstmt = con.prepareStatement(sql);				

				query = (Query) getQueries().get("updateStoreModified");
				sql = query.getQuery();
				pstmtUpdateStore = con.prepareStatement(sql);

				query = (Query) getQueries().get("updateInteractiveQuantity");
				sql = query.getQuery();
				pstmtQuantity = con.prepareStatement(sql);	

				query = (Query) getQueries().get("deleteInteractiveInMaster");
				sql = query.getQuery();
				pstmtMatser = con.prepareStatement(sql);
				StatusDTO statusDTO = null;
				if(UploadStoreServlet.uploadStatusMap.containsKey(new Integer(tenantId)))
				{
					statusDTO = UploadStoreServlet.uploadStatusMap.get(new Integer(tenantId));
				}else {
					statusDTO = new StatusDTO();
				}
				for (Map.Entry<String, List<InteractiveChangesDTO>> entry : interactiveMap.entrySet())
				{
					String storeName = entry.getKey();
					List<InteractiveChangesDTO> interactiveDTOs = entry.getValue();
					int storeId = getStoreId(storeName, tenantId, con);
					ExcelStatusDTO excelStatusDTO = new ExcelStatusDTO();
					if(storeId > 0)
					{
						for(InteractiveChangesDTO interactive : interactiveDTOs)
						{
							if(interactive.getModel() != null)
							{
								if(interactive.getQty() != null && getStringToInt(interactive.getQty()) > 0)
								{
									for(int i=0;i<getStringToInt(interactive.getQty()) ;i++)
									{
										String strPushInter= getStorePushInteractiveId(storeId, interactive.getModel(),interactive.getCurrConSerNum(), tenantId, con);
										if(strPushInter != null)
										{
											String[] interactiveIdArray = strPushInter.split(":':");
											int interactiveId =getStringToInt(interactiveIdArray[0]);
											int pushInteractiveId = getStringToInt(interactiveIdArray[1]);
											if(pushInteractiveId > 0 && interactiveId > 0)
											{
												pstmt.setInt(1,pushInteractiveId);
												pstmt.setInt(2, tenantId);
												//pstmt.executeUpdate();
												pstmt.addBatch();
												interactiveIds.add(pushInteractiveId);

												int quantity = getQuantity(storeId, interactiveId, tenantId, con);
												if(quantity > 0)
												{
													if(quantity == 1)
													{
														deleteInteractiveFromMaster(pstmtMatser,storeId, interactiveId, tenantId, con);
														pstmtMatser.executeUpdate();
														pstmtUpdateStore.setInt(1,storeId );
														pstmtUpdateStore.setInt(2, tenantId);
														pstmtUpdateStore.executeUpdate();
													}else
													{
														updateQuantity(pstmtQuantity,storeId, interactiveId, quantity-1, tenantId, con);
														pstmtQuantity.executeUpdate();
														pstmtUpdateStore.setInt(1,storeId );
														pstmtUpdateStore.setInt(2, tenantId);
														pstmtUpdateStore.executeUpdate();
													}
												}else
												{
													pstmtUpdateStore.setInt(1,storeId );
													pstmtUpdateStore.setInt(2, tenantId);
													pstmtUpdateStore.executeUpdate();
												}
											}
										}else {
											Map<String, String> placeHolderValueMap = new HashMap<String, String>();
											placeHolderValueMap.put("@MODEL@", interactive.getModel());
											placeHolderValueMap.put("@CONSOLE@", interactive.getCurrConSerNum());
											placeHolderValueMap.put("@STORENAME@", entry.getKey());
											excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.MODEL_INVALID_DEL_INTERACTIVE, placeHolderValueMap));
											statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
										}
									}
								}else {
									Map<String, String> placeHolderValueMap = new HashMap<String, String>();
									placeHolderValueMap.put("@QUANTITY@", interactive.getModel());
									placeHolderValueMap.put("@STORENAME@", entry.getKey());
									excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.QUANTITY_INVALID_DEL, placeHolderValueMap));
									statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
								}
							}else {
								Map<String, String> placeHolderValueMap = new HashMap<String, String>();
								placeHolderValueMap.put("@MODEL@", interactive.getModel());
								placeHolderValueMap.put("@STORENAME@", entry.getKey());
								excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.MODEL_ABSENT_DEL_INTERACTIVE, placeHolderValueMap));
								statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
							}
						}
					}else {
						Map<String, String> placeHolderValueMap = new HashMap<String, String>();
						placeHolderValueMap.put("@STORENAME@", entry.getKey());
						excelStatusDTO.setErrorStatus(setErrorMessage(IExcelStatus.STORE_INVALID_INTERACTIVE_DELETE, placeHolderValueMap));
						statusDTO.setUnprocessed(statusDTO.getUnprocessed()+1);
					}
					if(excelStatusDTO.getErrorStatus() != null)
					{
						statusDTO.addInteractiveErr(excelStatusDTO);					
					}
				}

				HashMap<String,StoreViewDTO> oldInteractives = storeDAO.getStoreInteractives(con, interactiveIds, null, tenantId);
				
				int[] deleteInteractive = pstmt.executeBatch();
				
				storeDAO.insertStoreInteractvRunningLogs( con,oldInteractives,new HashMap<String,StoreViewDTO>(),null,null,tenantId,loggedInUser,"DELETE TRAIT","STORE UPLOAD");
				for(int i : deleteInteractive){
					if(i == 1){
						statusDTO.setDeleted((statusDTO.getDeleted())+1);
					}
				}
				UploadStoreServlet.uploadStatusMap.put(new Integer(tenantId), statusDTO);
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" Got Exception while executing query : deleteInteractive -  Error - "+e.getMessage()+ Calendar.getInstance().getTime(),e);
			} catch(Exception ex){
				log.error("InstallId : " +tenantId +" Got Exception while executing : deleteInteractive -  Error - "+ex.getMessage()+ Calendar.getInstance().getTime(),ex);
			}finally {

				try {
					ConnectionManager.instance().cleanUp(null, pstmt, null);
					ConnectionManager.instance().cleanUp(null, pstmtMatser, null);
					ConnectionManager.instance().cleanUp(null, pstmtQuantity, null);
					ConnectionManager.instance().cleanUp(null, pstmtUpdateStore, null);
				} catch (Exception e) {
					// TODO: handle exception
				}
			}
			log.info( tenantId + " Exiting InteractivesDAOImpl ---> deleteInteractive ");

		}
		
		return 0;
	}

	@Override
	public int deleteInteractiveFromMaster(PreparedStatement pstmt,int storeId, int interactiveId,
			int tenantId, Connection con) throws DataAccessException {
		log.info( tenantId + " Entering InteractivesDAOImpl ---> deleteInteractiveFromMaster ---> storeId ---> " + storeId + " interactiveId ---> " + interactiveId  );		
		try {
			
			
			pstmt.setInt(1,storeId);
			pstmt.setInt(2,interactiveId);
			pstmt.setInt(3, tenantId);
			//pstmt.addBatch();
			//return pstmt.executeUpdate();
			
		} catch (SQLException e) {
			log.error(tenantId+" Got Exception while executing query : deleteInteractiveFromMaster - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} catch(Exception ex){
			log.error(tenantId+" Got Exception while executing : deleteInteractiveFromMaster - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		}finally {
			
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> deleteInteractiveFromMaster ");
		return 0;
	}

	@Override
	public int getIntereractiveId(String interactiveName, int tenantId,
			Connection con) throws DataAccessException {
		log.info( tenantId + " Entering InteractivesDAOImpl ---> getIntereractiveId ---> interactiveName ---> " + interactiveName);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			Query query = (Query) getQueries().get("getInteractiveId");
			String sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			
			pstmt.setString(1, interactiveName);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			log.error(tenantId+" Got Exception while executing query : getIntereractiveId - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} catch(Exception ex){
			log.error(tenantId+" Got Exception while executing  : getIntereractiveId - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		}finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> getIntereractiveId");
		return 0;
	}

	@Override
	public int updateInteractivesSource(String source, int storeId,
			int interactiveId, int tenantId, Connection con)
			throws DataAccessException {
		log.info( tenantId + " Entering InteractivesDAOImpl ---> updateInteractivesSource ---> storeId ---> " + storeId + " interactiveId ---> " + interactiveId + " source ---> " + source );
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		//String timeZone = getTimeZoneOfRep(repId,tenantId,con);
		
		try {
			Query query = (Query) getQueries().get("updateInteractiveSource");
			String sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			
			pstmt.setString(1,source);
			pstmt.setInt(2,storeId);
			pstmt.setInt(3,interactiveId);
			return pstmt.executeUpdate();
			
		} catch (SQLException e) {
			log.error(tenantId+" Got Exception while executing query : updateInteractivesSource - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} catch(Exception ex){
			log.error(tenantId+" Got Exception while executing  : updateInteractivesSource - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		}finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> updateInteractivesSource ");
		return 0;
	}



	@Override
	public int getStoreId(String storeName, int tenantId, Connection con)
			throws DataAccessException {
		log.info( tenantId + " Entering InteractivesDAOImpl ---> getStoreId ---> storeName ---> " + storeName);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			Query query = (Query) getQueries().get("getStoreId");
			String sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			
			pstmt.setString(1, storeName);
			pstmt.setInt(2, tenantId);
			rs = pstmt.executeQuery();
			if(rs.next())
			{
				return rs.getInt(1);
			}
		} catch (SQLException e) {
			log.error(tenantId+"Got Exception while executing query  : getStoreId - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} catch(Exception ex){
			log.error(tenantId+" Got Exception while executing  : getStoreId - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
		}finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
		}
		log.info( tenantId + " Exiting InteractivesDAOImpl ---> getStoreId  ");
		return 0;
	}
	
	

*/}
