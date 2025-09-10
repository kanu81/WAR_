package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.IProductHierarchyDAO;
import com.es.surfbi.dto.DropDownDTO;
import com.es.surfbi.dto.InteractiveDTO;
import com.es.surfbi.dto.MerchantDTO;
import com.es.surfbi.dto.ModelDTO;
import com.es.surfbi.dto.ProductDTO;
import com.es.surfbi.dto.ProductHierarchyDTO;
import com.es.surfbi.dto.ProjectDTO;
import com.es.surfbi.dto.PromoDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;



public class ProductHierarchyDAOImpl extends ABaseDAO implements IProductHierarchyDAO {
	
	private static final Logger log = LoggerFactory.getLogger(ProductHierarchyDAOImpl.class.getName());
	
	protected static final String COL_PLATFORM_ID = "PLATFORM ID";
	protected static final String COL_PLATFORM = "PLATFORM";
	protected static final String COL_PRODUCT_TYPE_ID = "PRODUCT TYPE ID";
	protected static final String COL_PRODUCT_TYPE = "PRODUCT TYPE";
	protected static final String COL_ITEM_ID = "ITEM ID";
	protected static final String COL_ITEM = "ITEM";
	protected static final String COL_MODEL_ID = "MODEL ID";
	protected static final String COL_MERCHANT_ID = "MERCHANT ID";
	protected static final String COL_MERCHANT = "Merchant";
	protected static final String COL_MODEL = "MODEL";
	protected static final String COL_DISPLAY_FEATURE_ID = "DISPLAY FEATURE ID";
	protected static final String COL_DISPLAY_FEATURE = "DISPLAY FEATURE";
	protected static final String COL_DISPLAY_AREA_ID = "DISPLAY AREA ID";
	protected static final String COL_DISPLAY_AREA = "DISPLAY AREA";
	protected static final String COL_TITLE = "TITLE";
	protected static final String COL_DATE = "DATE";
	protected static final String COL_STORES = "Stores";
	protected static final String COL_UPDATE_DATE = "UPDATE_DATE";
	protected static final String COL_STATUS = "Status";
	protected static final String IS_EDITABLE = "IS_EDITABLE";
	//protected static final String IS_EDITABLE_ID = "IS_EDITABLE_ID";
	
	public ProductHierarchyDAOImpl() {
	
	}

	@Override
	public List<ProductDTO> getProducts(int tenantId,List<String> platform,List<String> type,List<String> product,List<String> title) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getProducts ");
		List<ProductDTO> productDTOs = new ArrayList<ProductDTO>();

		if (tenantId > 0) {			
			
			Query query = (Query) getQueries().get("getProducts");
			String sql = query.getQuery();
			
				
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			String platformVal = " AND SP.NAME in (?) ";
			String typeVal = "  AND SPT.PRODUCT_TYPE IN (?) ";
			String productVal = "  AND SEI.ITEM_NAME IN (?) ";
			String titleVal = "  AND SEI.TITLE IN (?)";
			
			try {		
				con = ConnectionManager.instance().getConnection();	
				if(platform != null && platform.size() > 0){
					sql = sql.trim().concat(platformVal);
					sql = setList(sql, platform, 2);
				}
				if(type != null && type.size() > 0){
					sql = sql.trim().concat(typeVal);
					sql = setList(sql, type, 2);
				}
				if(product != null && product.size() > 0){
					sql = sql.trim().concat(productVal);
					sql = setList(sql, product, 2);
				}
				if(title != null && title.size() > 0){
					sql = sql.trim().concat(titleVal) ;
					sql = setList(sql, title, 2);
				}
						
			
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
				log.debug(" ProductHierarchyDAOImpl ---> getProducts ---> Query ---> " + pstmt.toString());
				ProductDTO productDTO = null;
				while (rs.next()) 
				{
					productDTO = new ProductDTO();
					productDTO.setPlatform(rs.getString(COL_PLATFORM));
					productDTO.setType(rs.getString(COL_PRODUCT_TYPE));;
					productDTO.setItem(rs.getString(COL_ITEM));
					productDTO.setTitle(rs.getString(COL_TITLE));
					
					productDTOs.add(productDTO);
				}
				log.info(tenantId + " Exiting PeopleDAO ---> getProducts ");
				return productDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getProducts - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getProducts ");
		return null;	
	}


	@Override
	public List<InteractiveDTO> getInteractives(int tenantId,List<String> platform, List<String> model, List<String> disFeature,List<String> title, List<String> part) 
			throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getInteractives ");
		List<InteractiveDTO> interactiveDTOs = new ArrayList<InteractiveDTO>();

		if (tenantId > 0) {			
			
			Query query = (Query) getQueries().get("getInteractives");
			String sql = query.getQuery();
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			String platformVal = " AND SP.NAME IN (?) ";
			String modelVal = "  AND SPT.PRODUCT_TYPE IN (?)  ";
			String displayFeatureVal = "  AND SEDF.DISPLAY_FEATURE IN (?) ";
			String titleVal = "  AND SEI.TITLE like IN (?) ";
			String partVal = "  AND SEI.ITEM_NAME IN (?) ";
			try {		
				con = ConnectionManager.instance().getConnection();		
				if(platform != null && platform.size() > 0){
					sql = sql.trim().concat(platformVal);
					sql = setList(sql, platform, 2);
				}
				if(model != null && model.size() > 0){
					sql = sql.trim().concat(modelVal);
					sql = setList(sql, model, 2);
				}
				if(disFeature != null && disFeature.size() > 0){
					sql = sql.trim().concat(displayFeatureVal);
					sql = setList(sql, disFeature, 2);
				}
				if(title != null && title.size() > 0){
					sql = sql.trim().concat(titleVal) ;
					sql = setList(sql, title, 2);
				}
				if(part != null && part.size() > 0){
					sql = sql.trim().concat(partVal) ;
					sql = setList(sql, part, 2);
				}
							
			
				pstmt = con.prepareStatement(sql);		
				pstmt.setInt(1, tenantId);
				log.debug(" ProductHierarchyDAOImpl ---> getInteractives ---> Query ---> " + pstmt.toString());
				rs = pstmt.executeQuery();
			
				InteractiveDTO interactiveDTO = null;
				while (rs.next()) 
				{
					interactiveDTO = new InteractiveDTO();
					interactiveDTO.setPlatform(rs.getString(COL_PLATFORM));					
					interactiveDTO.setModel(rs.getString(COL_MODEL));
					interactiveDTO.setDisplyFeature(rs.getString(COL_DISPLAY_FEATURE));
					interactiveDTO.setItem(rs.getString(COL_ITEM));
					interactiveDTO.setTitle(rs.getString(COL_TITLE));
					
					interactiveDTOs.add(interactiveDTO);
				}
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getInteractives ");
				return interactiveDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getInteractives - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime());	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getInteractives ");
		return null;	
	}


	@Override
	public List<PromoDTO> getPromos(int tenantId,List<String> platform,List<String> disArea,List<String> promo,List<String> title) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getPromos ");

		List<PromoDTO> promoDTOs = new ArrayList<PromoDTO>();

		if (tenantId > 0) {			
			
			Query query = (Query) getQueries().get("getPromos");
			String sql = query.getQuery();
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			
			String platformVal = " AND SP.NAME IN (?) ";
			String displayAreaVal = "  AND SED.DISPLAY_AREA IN (?) ";
			String promoVal = "  AND SEI.ITEM_NAME IN (?) ";
			String titleVal = "  AND SEI.TITLE IN (?) ";
			
			
			try {		
				con = ConnectionManager.instance().getConnection();	
				
				if(platform != null && platform.size() > 0){
					sql = sql.trim().concat(platformVal);
					sql = setList(sql, platform, 2);
				}
				if(disArea != null && disArea.size() > 0){
					sql = sql.trim().concat(displayAreaVal);
					sql = setList(sql, disArea, 2);
				}
				if(promo != null && promo.size() > 0){
					sql = sql.trim().concat(promoVal);
					sql = setList(sql, promo, 2);
				}
				if(title != null && title.size() > 0){
					sql = sql.trim().concat(titleVal) ;
					sql = setList(sql, title, 2);
				}
				pstmt = con.prepareStatement(sql);		
				pstmt.setInt(1, tenantId);
				log.debug(" ProductHierarchyDAOImpl ---> getPromos ---> Query ---> " + pstmt.toString());
				rs = pstmt.executeQuery();
			
				PromoDTO promoDTO = null;
				while (rs.next()) 
				{
					promoDTO = new PromoDTO();
					promoDTO.setPlatform(rs.getString(COL_PLATFORM));
					promoDTO.setDisplyArea(rs.getString(COL_DISPLAY_AREA));;
					promoDTO.setItem(rs.getString(COL_ITEM));
					promoDTO.setTitle(rs.getString(COL_TITLE));
					
					promoDTOs.add(promoDTO);
				}
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getPromos ");
				return promoDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getPromos - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getPromos ");
		return null;	
	}

	@Override
	public Boolean insertProductHierarchy(int tenantId, ProductHierarchyDTO productHierarchyDTO) throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> insertProductHierarchy ");
		if(tenantId > 0 && productHierarchyDTO != null)
		{
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			
			try 
			{
				con = ConnectionManager.instance().getConnection();
				
				///////////////////////// Product Hierarchy ///////////////////////////////				
				
				// insert/update distinct platform entries				
				Query query = (Query) getQueries().get("insertPlatform");
				String sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> platformNameIdMap = new LinkedHashMap<String, Integer>();
				String[] platformsArray = productHierarchyDTO.getPlatforms().toArray(new String[productHierarchyDTO.getPlatforms().size()]);
				
				log.debug("Platforms Array Length >>><<<<"+platformsArray.length);
				
				for (String platform : platformsArray) {
					pstmt.setString(1, platform);			
					pstmt.setInt(2, tenantId);
					pstmt.addBatch();	
				}
					
				int[] insertedPlatforms = pstmt.executeBatch();
				
				log.debug("Number of platforms inserted : "+insertedPlatforms.length);
				
				if(insertedPlatforms.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						log.debug("Platform Id : "+rs.getInt(1));
						//System.out.println("Index "+index++);
						platformNameIdMap.put(platformsArray[index++], rs.getInt(1));
					}
				}
				
				// insert/update distinct product type entries				
				query = (Query) getQueries().get("insertProductType");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> productTypeNameIdMap = new HashMap<String, Integer>();
				String[] productTypeArray = productHierarchyDTO.getProductTypes().toArray(new String[productHierarchyDTO.getProductTypes().size()]);
				
				for (String productType : productTypeArray) {
					pstmt.setString(1, productType);
					pstmt.setInt(2, tenantId);
					pstmt.addBatch();					
				}
				
				int[] insertedProductTypes = pstmt.executeBatch();
				
				log.debug("Number of ProductTypes inserted : "+insertedProductTypes.length);
				
				if(insertedProductTypes.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						log.debug("ProductType Id : "+rs.getInt(1));
						productTypeNameIdMap.put(productTypeArray[index++], rs.getInt(1));
					}
				}
				
				// insert/update distinct item entries				
				query = (Query) getQueries().get("insertItem");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> itemNameIdMap = new HashMap<String, Integer>();				
				Map<String, String> items = productHierarchyDTO.getProductItemTitlesMap();
				List<String> productItems = new ArrayList<String>();
				
				for (Map.Entry<String, String> item : items.entrySet()) 
				{
					pstmt.setString(1, item.getKey());
					pstmt.setString(2, item.getValue());
					pstmt.setInt(3, tenantId);
					pstmt.setString(4, item.getValue());
					
					pstmt.addBatch();
					productItems.add(item.getKey());
				}
				
				int[] insertedProductItems = pstmt.executeBatch();
				
				log.debug("Number of ProductItems inserted : "+insertedProductItems.length);
				
				if(insertedProductItems.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						log.debug("ProductItem Id : "+rs.getInt(1));
						itemNameIdMap.put(productItems.get(index++), rs.getInt(1));
					}
				}
				
				// delete SCEA_ES_ITEM_HIERARCHY table where item type is 'PRODUCT';
				query = (Query) getQueries().get("deleteItemHierarchyTable");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery);		
				pstmt.setInt(1, tenantId);
				int delRecs = pstmt.executeUpdate();
				log.debug("Number of Items hierarchies deleted : "+delRecs);
				
				// insert product hierarchy entries				
				query = (Query) getQueries().get("insertItemHierarchy");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery);
				
				List<ProductDTO> itemsHierarchy = productHierarchyDTO.getItems();
				for (ProductDTO item : itemsHierarchy) 
				{
					Integer platformId = platformNameIdMap.get(item.getPlatform());
					Integer productTypeId = productTypeNameIdMap.get(item.getType());
					Integer itemId = itemNameIdMap.get(item.getItem());
					
					if(platformId != null && productTypeId != null && itemId != null)
					{
						pstmt.setInt(1, platformId);
						pstmt.setInt(2, productTypeId);
						pstmt.setInt(3, itemId);
						pstmt.setInt(4, tenantId);
						pstmt.addBatch();
					}
				}
				int[] productCount = pstmt.executeBatch();
				log.debug("Number of Items hierarchies inserted : "+productCount.length);
				
				///////////////////////// Interactive Hierarchy ///////////////////////////////
				
				// insert/update distinct model entries				
				query = (Query) getQueries().get("insertModel");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> modelNameIdMap = new HashMap<String, Integer>();
				String[] modelsArray = productHierarchyDTO.getModels().toArray(new String[productHierarchyDTO.getModels().size()]);
				
				for (String model : modelsArray) {
					pstmt.setString(1, model);
					pstmt.setInt(2, tenantId);
					pstmt.addBatch();
				}
				
				int[] insertedModels = pstmt.executeBatch();
				
				log.debug("Number of Models inserted : "+insertedModels.length);
				
				if(insertedModels.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						log.debug("Model Id : "+rs.getInt(1));
						modelNameIdMap.put(modelsArray[index++], rs.getInt(1));
					}
				}
								
				// insert/update distinct display feature entries				
				query = (Query) getQueries().get("insertDisplayFeature");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> displayFeatureNameIdMap = new HashMap<String, Integer>();
				String[] displayFeaturesArray = productHierarchyDTO.getDisplayFeatures().toArray(new String[productHierarchyDTO.getDisplayFeatures().size()]);
				
				for (String displayFeature : displayFeaturesArray) {
					pstmt.setString(1, displayFeature);
					pstmt.setInt(2, tenantId);
					pstmt.addBatch();
				}
				
				int[] insertedDisplayFeatures = pstmt.executeBatch();
				
				log.debug("Number of Display Features inserted : "+insertedDisplayFeatures.length);
				
				if(insertedDisplayFeatures.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						log.debug("Display Feature Id : "+rs.getInt(1));
						displayFeatureNameIdMap.put(displayFeaturesArray[index++], rs.getInt(1));
					}
				}
				
				
				// insert/update distinct interactive item entries				
				query = (Query) getQueries().get("insertInteractiveItem");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> interactiveItemNameIdMap = new HashMap<String, Integer>();
				Map<String, String> interactives = productHierarchyDTO.getInteractiveItemTitlesMap();
				List<String> interactiveItems = new ArrayList<String>();
				
				for (Map.Entry<String, String> interactive : interactives.entrySet()) {
					pstmt.setString(1, interactive.getKey());
					pstmt.setString(2, interactive.getValue());
					pstmt.setInt(3, tenantId);
					pstmt.setString(4, interactive.getValue());
					pstmt.addBatch();
					interactiveItems.add(interactive.getKey());
				}
				
				int[] insertedInteractiveItems = pstmt.executeBatch();
				
				log.debug("Number of InteractiveItems inserted : "+insertedInteractiveItems.length);
				
				if(insertedInteractiveItems.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						log.debug("InteractiveItem Id : "+rs.getInt(1));
						interactiveItemNameIdMap.put(interactiveItems.get(index++), rs.getInt(1));
					}
				}
				
				// delete SCEA_ES_ITEM_HIERARCHY table where item type is 'INTERACTIVE';
				query = (Query) getQueries().get("deleteInteractiveHierarchyTable");
				sqlQuery = query.getQuery();
				
				pstmt = con.prepareStatement(sqlQuery);	
				pstmt.setInt(1, tenantId);
				int delInteractiveRecords = pstmt.executeUpdate();
				log.debug("Number of Interactive Items hierarchies deleted : "+delInteractiveRecords);
				
				// insert product hierarchy entries				
				query = (Query) getQueries().get("insertInteractiveHierarchy");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery);
				
				List<InteractiveDTO> interactivesHierarchy = productHierarchyDTO.getInteractives();
				
				for (InteractiveDTO interactive : interactivesHierarchy) 
				{
					Integer platformId = platformNameIdMap.get(interactive.getPlatform());
					Integer modelId = modelNameIdMap.get(interactive.getModel());
					Integer displayFeatureId = displayFeatureNameIdMap.get(interactive.getDisplyFeature());
					Integer interactiveItemId = interactiveItemNameIdMap.get(interactive.getItem());
					
					if(platformId != null && modelId != null && displayFeatureId != null && interactiveItemId != null)
					{
						pstmt.setInt(1, platformId);
						pstmt.setInt(2, modelId);
						pstmt.setInt(3, displayFeatureId);
						pstmt.setInt(4, interactiveItemId);
						pstmt.setInt(5, tenantId);
						pstmt.addBatch();
					}
				}
				int[] interactiveCount = pstmt.executeBatch();
				log.debug("Number of Interactive Item hierarchies inserted : "+interactiveCount.length);	
				
				
				///////////////////////// Promo Hierarchy ///////////////////////////////
						
				// insert/update distinct display area entries				
				query = (Query) getQueries().get("insertDisplayArea");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> displayAreaNameIdMap = new HashMap<String, Integer>();
				String[] displayAreasArray = productHierarchyDTO.getDisplayAreas().toArray(new String[productHierarchyDTO.getDisplayAreas().size()]);
				
				for (String displayArea : displayAreasArray) {
					pstmt.setString(1, displayArea);
					pstmt.setInt(2, tenantId);
					pstmt.addBatch();
				}
				
				int[] insertedDisplayAreas = pstmt.executeBatch();
				
				log.debug("Number of Display Areas inserted : "+insertedDisplayAreas.length);
				
				if(insertedDisplayAreas.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						System.out.println("Display Feature Id : "+rs.getInt(1));
						displayAreaNameIdMap.put(displayAreasArray[index++], rs.getInt(1));
					}
				}
				
				// insert/update distinct promo item entries				
				query = (Query) getQueries().get("insertPromoItem");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
				
				Map<String, Integer> promoItemNameIdMap = new HashMap<String, Integer>();
				Map<String, String> promos = productHierarchyDTO.getPromoItemTitlesMap();
				List<String> promosItems = new ArrayList<String>();
				
				for (Map.Entry<String, String> promo : promos.entrySet()) {
					pstmt.setString(1, promo.getKey());
					pstmt.setString(2, promo.getValue());
					pstmt.setInt(3, tenantId);
					pstmt.setString(4, promo.getValue());
					pstmt.addBatch();
					promosItems.add(promo.getKey());
				}
				
				int[] insertedPromoItems = pstmt.executeBatch();
				
				log.debug("Number of PromoItems inserted : "+insertedPromoItems.length);
				
				if(insertedPromoItems.length > 0)
				{
					rs = pstmt.getGeneratedKeys();					
					int index = 0;
					while(rs.next())
					{
						log.debug("PromoItem Id : "+rs.getInt(1));
						promoItemNameIdMap.put(promosItems.get(index++), rs.getInt(1));
					}
				}
				
				// delete SCEA_ES_ITEM_HIERARCHY table where item type is 'PROMO';
				query = (Query) getQueries().get("deletePromoHierarchyTable");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setInt(1, tenantId);
				int delInteraciveRecs = pstmt.executeUpdate();
				
				log.debug("Number of Promo Items hierarchies deleted : "+delInteraciveRecs);
				
				// insert product hierarchy entries				
				query = (Query) getQueries().get("insertPromoHierarchy");
				sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery);
				
				List<PromoDTO> promosHierarchy = productHierarchyDTO.getPromos();
				
				for (PromoDTO promo : promosHierarchy) 
				{
					Integer platformId = platformNameIdMap.get(promo.getPlatform());
					Integer displayAreaId = displayAreaNameIdMap.get(promo.getDisplyArea());
					Integer promoItemId = promoItemNameIdMap.get(promo.getItem());
					
					if(platformId != null && displayAreaId != null && promoItemId != null)
					{
						pstmt.setInt(1, platformId);
						pstmt.setInt(2, displayAreaId);
						pstmt.setInt(3, promoItemId);	
						pstmt.setInt(4, tenantId);
						pstmt.addBatch();
					}					
				}
				int[] promoCount = pstmt.executeBatch();
				log.debug("Number of Promo Item hierarchies inserted : "+promoCount.length);				
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> insertProductHierarchy ");	
				return Boolean.TRUE;
				
			}catch (Exception ex) {		
				log.error(tenantId+" Unable to execute the query - insertProductHierarchy - Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
				throw new DataAccessException(ex);
				
			} finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);				
			}
			
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> insertProductHierarchy ");
		return Boolean.FALSE;
		
	}

	@Override
	public List<DropDownDTO> getDropList(String field, int tenantId,
			Connection con) throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getDropList ");

		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();

		if (tenantId > 0 ) 
		{	
			String sql  = null;
			
			if("platform".equalsIgnoreCase(field))
			{
				sql = "getPlatformList";
			}
			else if("model".equalsIgnoreCase(field))
			{
				sql = "getModelList";
			}
			else if("displayArea".equalsIgnoreCase(field))
			{
				sql = "getdisplayArea";
			}else if("promoList".equalsIgnoreCase(field))
			{
				sql = "getpromolist";
			}else if("productList".equalsIgnoreCase(field))
			{
				sql = "getproductlist";
			}else if("typeList".equalsIgnoreCase(field))
			{
				sql = "gettypelist";
			}else if("titleList".equalsIgnoreCase(field))
			{
				sql = "gettitlelist";
			}else if("displayFeatureList".equalsIgnoreCase(field))
			{
				sql = "getdisplayfeaturelist";
			}else if("partList".equalsIgnoreCase(field))
			{
				sql = "getpartslist";
			}else if("getModelPlatformList".equalsIgnoreCase(field))
			{
				sql = "getModelPlatformList";
			}
			
			
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();
				
				DropDownDTO dropDownDTO = null;
				while (rs.next()) 
				{
					dropDownDTO = new DropDownDTO();
					dropDownDTO.setId(rs.getInt(1));
					dropDownDTO.setValue(rs.getString(2));
					dropDownDTOs.add(dropDownDTO);
				}
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getDropList ");
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getDropList " +field+" - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getDropList ");
		return null;	
	
	}

	@Override
	public List<ModelDTO> getModelTable(int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getModelTable ");
		List<ModelDTO> modelDTOs = new ArrayList<ModelDTO>();

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("getModelTable");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();

				ModelDTO modelDTO = null;
				while (rs.next()) 
				{
					modelDTO = new ModelDTO();
					modelDTO.setId(rs.getString(COL_MODEL_ID));
					modelDTO.setPlatformId(rs.getString(COL_PLATFORM_ID));
					modelDTO.setPlatform(rs.getString(COL_PLATFORM));
					modelDTO.setModel(rs.getString(COL_MODEL));
					modelDTO.setCreationDate(rs.getString(COL_DATE));
					modelDTO.setModificationDate(rs.getString(COL_UPDATE_DATE));
					modelDTO.setIsEditable(rs.getString(IS_EDITABLE));
					modelDTOs.add(modelDTO);
				}
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getModelTable ");
				return modelDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getModelTable - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getModelTable ");
		return null;	


	}

	@Override
	public void deleteModel(Connection con, String modelID, int tenantId)throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> deleteModel ---> modelID ---> " + modelID);
		if (tenantId > 0 ) {			
		
		Query query = (Query) getQueries().get("inactiveModel");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		try {				
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, modelID);
			pstmt.setInt(2, tenantId);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			log.error(tenantId+"Unable to execute the query - inactiveModel " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
		} 
		finally {
			ConnectionManager.instance().cleanUp(null, pstmt, null);
		}
	}
		
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> deleteModel");
	
	
	}

	@Override
	public List<DropDownDTO> getAssignedList(String modelId, int tenantId)throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getAssignedList ---> modelID ---> " + modelId);
		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();
		if (tenantId > 0 ) 
		{	
			String sql  = "getAssignedList";
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {	
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, modelId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();
				
				DropDownDTO dropDownDTO = null;
				while (rs.next()) 
				{
					dropDownDTO = new DropDownDTO();
					dropDownDTO.setId(rs.getInt(1));
					dropDownDTO.setValue(rs.getString(2));
					dropDownDTOs.add(dropDownDTO);
				}
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getAssignedList");
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - "+sql +" "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getAssignedList");
		return null;
	}

	@Override
	public List<DropDownDTO> getAvailableList(String modelId, int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getAvailableList ---> modelID ---> " + modelId);
		List<DropDownDTO> dropDownDTOs = new ArrayList<DropDownDTO>();
		if (tenantId > 0 ) 
		{	
			String sql  = "getAvailableList";
			Query query = (Query) getQueries().get(sql);
			sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {	
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				pstmt.setString(2, modelId);
				pstmt.setInt(3, tenantId);
				rs = pstmt.executeQuery();
				
				DropDownDTO dropDownDTO = null;
				while (rs.next()) 
				{
					dropDownDTO = new DropDownDTO();
					dropDownDTO.setId(rs.getInt(1));
					dropDownDTO.setValue(rs.getString(2));
					dropDownDTOs.add(dropDownDTO);
				}
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getAvailableList");
				return dropDownDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - "+sql +" "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getAvailableList");
		return null;
	}

	@Override
	public int editModel(String name, String platform, String date,List<String> retailers, String modelId, String action, int tenantId, String isEditable)
			throws DataAccessException {
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> editModel ---> modelID ---> " + modelId + " name ---> " + name);
		PreparedStatement pstmt = null;
		PreparedStatement pstmtDel = null;
		PreparedStatement pstmtIns = null;
		ResultSet rs = null;
		Connection con = ConnectionManager.instance().getConnection();;
		Query query = null;
		Query queryDelMap = null;
		Query queryInsMap = null;
		int insertId = 0,genId = 0;
		if("save".equalsIgnoreCase(action))
		{
			query = (Query) getQueries().get("saveModel");
			String sql = query.getQuery();
			
			try {
				pstmt = con.prepareStatement(sql , PreparedStatement.RETURN_GENERATED_KEYS);
				pstmt.setInt(1, Integer.parseInt(platform));
				pstmt.setString(2, name);
				pstmt.setInt(3, tenantId);
				if(date != null && date.length() > 0)
					pstmt.setString(4, date);
				else
					pstmt.setNull(4, Types.DATE);
				pstmt.setString(5, isEditable);
				insertId = pstmt.executeUpdate();
				if(insertId > 0)
				{
					rs = pstmt.getGeneratedKeys();
					if(rs.next())
					{
						genId = rs.getInt(1);
					}
				}
			} catch (SQLException e1) {
				log.error(tenantId+" Unable to execute the query - "+sql +" "+ e1.getMessage() +" " + Calendar.getInstance().getTime(),e1);
			}
		}else {
			query = (Query) getQueries().get("editModel");
			queryDelMap = (Query) getQueries().get("delModelMap");			
			String sql = query.getQuery();
			
			try {
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, Integer.parseInt(platform));
				pstmt.setString(2, name);
				pstmt.setString(3, isEditable);
				pstmt.setInt(4, Integer.parseInt(modelId));
				pstmt.setInt(5, tenantId);
				pstmt.executeUpdate();
			} catch (SQLException e1) {
				log.error(tenantId+" Unable to execute the query - "+sql +" "+ e1.getMessage() +" " + Calendar.getInstance().getTime(),e1);
			}
			
			if(!(retailers.isEmpty()))
			{
				String sqldel = queryDelMap.getQuery();				
				try {
					pstmtDel = con.prepareStatement(sqldel);
					pstmtDel.setInt(1, Integer.parseInt(modelId));
					pstmtDel.setInt(2, tenantId);
					pstmtDel.executeUpdate();
				} catch (SQLException e1) {
					log.error(tenantId+" Unable to execute the query - "+sql +" "+ e1.getMessage() +" " + Calendar.getInstance().getTime(),e1);
				}
			}
		}
		queryInsMap = (Query) getQueries().get("insertModelMap");
		// Mapping in "Save"
		
		try {
			String sqlIns = queryInsMap.getQuery();
			pstmtIns = con.prepareStatement(sqlIns);

			for(String val : retailers)
			{
				if(!("".equalsIgnoreCase(val)))
				{
					pstmtIns.setInt(1, Integer.parseInt(val));
					if("save".equalsIgnoreCase(action)){
						pstmtIns.setInt(2, genId);
					}else{
						pstmtIns.setInt(2, Integer.parseInt(modelId));
					}
					pstmtIns.setInt(3, tenantId);
					pstmtIns.addBatch();
				}
			}
			pstmtIns.executeBatch();
		} catch (SQLException e) {
			log.error(tenantId+" Unable to execute the query - Message - "+" "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}finally {

			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			ConnectionManager.instance().cleanUp(null, pstmtIns, null);
			ConnectionManager.instance().cleanUp(null, pstmtDel, null);
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> editModel");
		
		return genId;
		
		
	}

	@Override
	public List<MerchantDTO> getMerchantTable(int tenantId)throws DataAccessException 
	{
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> getMerchantTable ");
		List<MerchantDTO> merchantDTOs = new ArrayList<MerchantDTO>();

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("getMerchantTable");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				rs = pstmt.executeQuery();

				MerchantDTO merchantDTO = null;
				while (rs.next()) 
				{
					merchantDTO = new MerchantDTO();
					merchantDTO.setMerchantId(Integer.parseInt(rs.getString(COL_MERCHANT_ID)));
					merchantDTO.setMerchantName(rs.getString(COL_MERCHANT));
					merchantDTO.setStoreCount(rs.getString(COL_STORES));
					merchantDTO.setCreationDate(rs.getString(COL_DATE));
					merchantDTO.setStatus(rs.getString(COL_STATUS));
					merchantDTOs.add(merchantDTO);
				}
				log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getMerchantTable ");
				return merchantDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getMerchantTable - "+" "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> getMerchantTable ");

		return null;	
	}

	@Override
	public void merchantInactive(Connection con, String merchantId, String status,int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> merchantInactive ---> merchantId ---> " + merchantId);
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("inactiveMerchant");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			try {				
				pstmt = con.prepareStatement(sql);
				if("Active".equalsIgnoreCase(status))
				{
					pstmt.setDate(1, new java.sql.Date(System.currentTimeMillis()));
				}
				else if("InActive".equalsIgnoreCase(status))
				{
					pstmt.setNull(1, Types.DATE);
				}
				pstmt.setString(2, merchantId);
				pstmt.setInt(3, tenantId);
				pstmt.executeUpdate();
			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - inactiveMerchant " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
				e.printStackTrace();
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> merchantInactive");
	}

	@Override
	public void editMerchant(Connection con, String merchantId,String merchantName, int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> editMerchant ---> merchantName ---> "+ merchantName+ " merchantId ---> " + merchantId);
		System.out.println("in editMerchant DAO " );
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("editMerchant");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1,merchantName);
				pstmt.setString(2, merchantId);
				pstmt.setInt(3, tenantId);
				pstmt.executeUpdate();
			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - editMerchant " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, null);
			}
		}

		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> editMerchant");


	}

	@Override
	public int saveMerchant(String name, String date, int tenantId)throws DataAccessException 
	{
		log.info(tenantId + " Entering ProductHierarchyDAOImpl ---> saveMerchant ---> merchantName ---> "+ name);
		PreparedStatement pstmt = null;
		PreparedStatement pstmtUpd = null;
		ResultSet rs = null;
		Connection con = ConnectionManager.instance().getConnection();;
		Query query = null;
		Query queryUpd = null;
		int insertId = 0,genId = 0;
		query = (Query) getQueries().get("saveMerchant");
		queryUpd = (Query) getQueries().get("updMerchantCode");
		String sql = query.getQuery();
		String sqlUpd = queryUpd.getQuery();
		try {
			pstmt = con.prepareStatement(sql , PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, name.toUpperCase());
			pstmt.setString(2, date);
			pstmt.setInt(3, tenantId);
			insertId = pstmt.executeUpdate();
			if(insertId > 0)
			{
				rs = pstmt.getGeneratedKeys();
				if(rs.next())
				{
					genId = rs.getInt(1);
				}
			}
			pstmtUpd = con.prepareStatement(sqlUpd);
			pstmtUpd.setInt(1, genId);
			pstmtUpd.setInt(2, genId);
			pstmtUpd.setInt(3, tenantId); 
			pstmtUpd.executeUpdate();
		} catch (SQLException e1) {
			e1.printStackTrace();
			log.error(tenantId+" Unable to execute the query - saveMerchant " + e1.getMessage() +" " + Calendar.getInstance().getTime(),e1);
		}
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
			ConnectionManager.instance().cleanUp(null, pstmtUpd, null);

		}
		log.info(tenantId + " Exiting ProductHierarchyDAOImpl ---> saveMerchant");
		return genId;
	}
	
	
}
