package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;

import com.es.surfbi.dto.DropDownDTO;
import com.es.surfbi.dto.InteractiveDTO;
import com.es.surfbi.dto.MerchantDTO;
import com.es.surfbi.dto.ModelDTO;
import com.es.surfbi.dto.ProductDTO;
import com.es.surfbi.dto.ProductHierarchyDTO;
import com.es.surfbi.dto.PromoDTO;
import com.es.surfbi.exception.DataAccessException;

public interface IProductHierarchyDAO {
	
	public List<ProductDTO> getProducts(int tenantId,List<String> platform,List<String> type,List<String> product,List<String> title) throws DataAccessException;
	
	public List<InteractiveDTO> getInteractives(int tenantId,List<String> platform, List<String> type, List<String> disFeature,List<String> title, List<String> part) throws DataAccessException;
	
	public List<PromoDTO> getPromos(int tenantId,List<String> platform,List<String> disArea,List<String> promo,List<String> title) throws DataAccessException;
	
	public Boolean insertProductHierarchy(int tenantId, ProductHierarchyDTO productHierarchyDTO) throws DataAccessException;
	
	public List<DropDownDTO> getDropList(String field, int tenantId, Connection con) throws DataAccessException;

	public List<ModelDTO> getModelTable(int tenantId)throws DataAccessException;

	public void deleteModel(Connection con, String modelID, int tenantId)throws DataAccessException;

	public List<DropDownDTO> getAssignedList(String modelId, int tenantId) throws DataAccessException;

	public List<DropDownDTO> getAvailableList(String modelId, int tenantId)throws DataAccessException;

	public int editModel(String name, String platform, String date,List<String> retailers, String modelId, String action, int tenantId, String isEditable)throws DataAccessException;

	public List<MerchantDTO> getMerchantTable(int tenantId)throws DataAccessException;

	public void merchantInactive(Connection con, String merchantId, String status,int tenantId)throws DataAccessException;

	public void editMerchant(Connection con, String merchantId,String merchantName, int tenantId)throws DataAccessException;

	public int saveMerchant(String name, String date, int tenantId)throws DataAccessException;
}
