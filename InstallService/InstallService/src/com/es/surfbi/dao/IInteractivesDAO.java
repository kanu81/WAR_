package com.es.surfbi.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Map;

import com.es.surfbi.dto.InteractiveChangesDTO;
import com.es.surfbi.exception.DataAccessException;

public interface IInteractivesDAO {
	
	public int createInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap,int tenantId,Connection con, String username) throws DataAccessException;
	
	public int createInteractiveInMaster(PreparedStatement pstmtMatser,int storeId,int interactive_id,int quantity,int tenantId,Connection con) throws DataAccessException;
	
	public int getQuantity(int storeId, int interactiveId, int tenantId,Connection con) throws DataAccessException;
	
	public int updateQuantity(PreparedStatement pstmtMatser,int storeId, int interactiveId,int quantity, int tenantId, Connection con) throws DataAccessException;
	
	public int updateInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap,int tenantId,Connection con , String username) throws DataAccessException;
	
	public int deleteInteractive(Map<String, List<InteractiveChangesDTO>> interactiveMap, int tenantId, Connection con, String username) throws DataAccessException;
	
	public int deleteInteractiveFromMaster(PreparedStatement pstmtMatser,int storeId, int interactiveId, int tenantId, Connection con) throws DataAccessException;
	
	public int getIntereractiveId(String interactiveName,int tenantId, Connection con) throws DataAccessException;
	
	public int updateInteractivesSource(String source,int storeId,int interactiveId,int tenantId, Connection con) throws DataAccessException;
	
	public int getStoreId(String storeId, int tenantId, Connection con ) throws DataAccessException;
	
	
}
