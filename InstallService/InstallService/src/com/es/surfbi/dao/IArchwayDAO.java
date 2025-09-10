package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;

import com.es.surfbi.dto.StoreHeaderDTO;
import com.es.surfbi.dto.StoreItemsDTO;
import com.es.surfbi.dto.StoreProfileArchwayDTO;
import com.es.surfbi.exception.DataAccessException;




public interface IArchwayDAO {
	
public List<StoreHeaderDTO> getStoreHeaderInfo(int tenantId,int storeId ,Connection con) throws DataAccessException;
	
	public StoreProfileArchwayDTO getStoreProfileInfo(int storeId,String createdOn,int tenantId,Connection con) throws DataAccessException;
	
	public List<StoreItemsDTO> getStoreItemsInfo(int storeId,int tenantId,Connection con) throws DataAccessException;
	
	public Boolean sendStoreProfile(String strXML) throws Exception;
	
	public boolean updateArchway(Connection con,int storeId,String userName,int tenantId) throws DataAccessException;
	
	public int createDataExchangeEntry(int tenantId, String xmlContent, int storeId, boolean success, String userName, String timeZone, Connection con) throws DataAccessException;
	
}
