package com.es.surfbi.thread;

import java.sql.Connection;
import java.util.List;

import com.es.surfbi.dao.IArchwayDAO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.util.ConnectionManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ArchwayPostingThread extends Thread {

	//TenantLogger.error(""+tenantId, e.getMessage());
	private IArchwayDAO archwayDAO;
	private List<StoreListDTO> storeListDTOs;
	private String loggedInUser;
	private Integer tenantId;
	private static final Logger log	= LoggerFactory.getLogger(ArchwayPostingThread.class);

	 
	public ArchwayPostingThread(IArchwayDAO archwayDAO, List<StoreListDTO> storeListDTOs, String loggedInUser, Integer tenantId)
	{
		super();
		this.archwayDAO = archwayDAO;
		this.storeListDTOs = storeListDTOs;
		this.loggedInUser = loggedInUser;
		this.tenantId = tenantId;
	}

	@Override
	public void run()
	{		
		System.out.println("Run Method Started ");
		Connection con = null;
		try{
			con = ConnectionManager.instance().getConnection();
			System.out.println("connection created ");
			for(StoreListDTO storeListDTO : storeListDTOs)
			{
				System.out.println("Store Id"+storeListDTO.getStoreId());
				archwayDAO.updateArchway(con, storeListDTO.getStoreId(), loggedInUser, tenantId);
				
			}
		}catch (Exception e) {
			log.error( e.getMessage());
		}finally
		{
			if(con != null)
			{
				try {
					ConnectionManager.instance().cleanUp(null, null, con);
				} catch (DataAccessException e) {
					log.error(e.getMessage());
					//e.printStackTrace();
				}
			}
		}
		
		
	}
}
