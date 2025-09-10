package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.ITerritoryDAO;
import com.es.surfbi.dto.CreateTerritoryDTO;
import com.es.surfbi.dto.DistrictManagerDTO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.dto.TerritoryDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;


public class TerritoryDAOImpl extends ABaseDAO implements ITerritoryDAO {
	
	private static final Logger log = LoggerFactory.getLogger(TerritoryDAOImpl.class.getName());
	
	public static final String DELIMITER = ":`:";
	@Override
	public List<TerritoryDTO> getTerritories(String territoryName, String type, String districtName, String storeName, Integer tenantId, Connection con) throws DataAccessException {
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getTerritories ---> territoryName ---> "+ territoryName);
		List<TerritoryDTO> territoryDTOs = new ArrayList<TerritoryDTO>();

		if (con != null && tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getTerritoryList");
			String sql = query.getQuery();
			sql = sql.trim();
			int paramIndex = 3;
			if(type != null && type.trim().length() > 0)
			{
				if("merchandised".equalsIgnoreCase(type))
				{
					sql = sql.replace("&filter_condition",  " AND smt.territory_type = 4 &filter_condition");	
				}
				else if("nonmerchandised".equalsIgnoreCase(type))
				{
					sql = sql.replace("&filter_condition",  " AND smt.territory_type = 1 &filter_condition");
				}else
				{
					sql = sql.replace("&filter_condition",  " AND smt.territory_type = 2 &filter_condition");
				}
				
			}
			
			if(storeName != null && storeName.trim().length() > 0)
			{
				sql = sql.replace("&filter_condition", " AND upper(sms.name) like upper(?) &filter_condition");
				
			}
			
			if(districtName != null && districtName.trim().length() > 0)
			{
				sql = sql.replace("&filter_condition",  " AND smt.parent_id in (select id from scea_mats_territory where upper(name) like upper(?)) &filter_condition");
			}
			
			sql = sql.replace("&filter_condition", " ");
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {						
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				pstmt.setString(2, "%"+territoryName+"%");
				if(storeName != null && storeName.trim().length() > 0 )
				{
					pstmt.setString(paramIndex,"%"+ storeName+"%");
					paramIndex = paramIndex+1;
				}
				if(districtName != null && districtName.trim().length() > 0 )
				{
					pstmt.setString(paramIndex, "%"+districtName+"%");
				}
				
				log.debug(tenantId+" getTerritoryList "+pstmt.toString());
				rs = pstmt.executeQuery();
				TerritoryDTO territoryDTO = null;
				while (rs.next()) 
				{
					territoryDTO = new TerritoryDTO();
					territoryDTO.setTerritoryId(rs.getInt("id"));
					territoryDTO.setTerritoryName(rs.getString("territoryName"));
					territoryDTO.setDistrictName(rs.getString("distirctName"));
					territoryDTO.setStoreCount(rs.getInt("noOfStores"));
					territoryDTO.setRep(rs.getString("rep"));
                    territoryDTO.setMerchStoresCount(rs.getInt("noOfMerchStores"));
                    territoryDTO.setRemoteStoresCount(rs.getInt("noOfRemoteStores"));

					territoryDTOs.add(territoryDTO);
				}
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> getTerritories");
				return territoryDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" "+"Unable to execute the query - getTerritoryList "+e.getMessage() +" " + Calendar.getInstance().getTime());
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getTerritories");
		return null;	
	
	}

	@Override
	public List<DistrictManagerDTO> getDistrictManagers(Integer tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getDistrictManagers");
		List<DistrictManagerDTO> districtManagerDTOs = new ArrayList<DistrictManagerDTO>();

		if (con != null && tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getDistrictManagers");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {		

				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				
				log.debug(tenantId+" getDistrictManagers "+pstmt.toString());
				rs = pstmt.executeQuery();
				DistrictManagerDTO districtManagerDTO = null;
				while (rs.next()) 
				{
					districtManagerDTO = new DistrictManagerDTO();
					districtManagerDTO.setDmID(rs.getInt("districtId"));
					districtManagerDTO.setDmName(rs.getString("distrtictName"));
					districtManagerDTOs.add(districtManagerDTO);
				}
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> getDistrictManagers");
				return districtManagerDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" "+"Unable to execute the query - getDistrictManagers "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getDistrictManagers");
		return null;	
	
	}

	@Override
	public int moveTerritory(Integer districtId, Integer territoryId,Integer tenantId, Connection con) throws DataAccessException {
		log.info(tenantId + " Entering TerritoryDAOImpl ---> moveTerritory ---> territoryId ---> " + territoryId);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			
				Query query = (Query) getQueries().get("moveTerritory");
				String sqlQuery = query.getQuery();				
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setInt(1, districtId);
				pstmt.setInt(2, territoryId);
				pstmt.setInt(3, tenantId);
				log.debug(tenantId+" moveTerritory "+pstmt.toString());
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> moveTerritory");
				return pstmt.executeUpdate();
		} catch (Exception ex) {
			log.error(""+tenantId + " Message - " + ex.getMessage() +" " + Calendar.getInstance().getTime());
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
			log.info(tenantId + " Exiting TerritoryDAOImpl ---> moveTerritory");
		}
	}

	@Override
	public List<DistrictManagerDTO> getRegions(Integer tenantId, Connection con)
			throws DataAccessException {
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getRegions");
		List<DistrictManagerDTO> districtManagerDTOs = new ArrayList<DistrictManagerDTO>();

		if (con != null && tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getRegions");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {		

				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				
				log.debug(tenantId+" getRegions "+pstmt.toString());
				rs = pstmt.executeQuery();
				DistrictManagerDTO districtManagerDTO = null;
				while (rs.next()) 
				{
					districtManagerDTO = new DistrictManagerDTO();
					districtManagerDTO.setDmID(rs.getInt("districtId"));
					districtManagerDTO.setDmName(rs.getString("distrtictName"));
					districtManagerDTOs.add(districtManagerDTO);
				}
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> getRegions");
				return districtManagerDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getRegions "+e.getMessage() +" " + Calendar.getInstance().getTime());	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getRegions");
		return null;	
	
	}

	@Override
	public List<DistrictManagerDTO> getMerchandisers(Integer territoryId, Integer tenantId,
			Connection con) throws DataAccessException {
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getMerchandisers ---> territoryId ---> " + territoryId);
		List<DistrictManagerDTO> districtManagerDTOs = new ArrayList<DistrictManagerDTO>();

		if (con != null && tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getMerchandisers");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			if(territoryId > 0)
			{
				sql = sql.replace("&filter_condition", " and id not in (select distinct smt.merchandiser_id from scea_mats_territory smt where smt.merchandiser_id is not null and smt.id <> ?) ");
			}else
			{
				sql = sql.replace("&filter_condition", " and id not in (select distinct smt.merchandiser_id from scea_mats_territory smt where smt.merchandiser_id is not null ) ");	
			}
			
			try {		

				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				pstmt.setInt(2, tenantId);
				if(territoryId > 0)
				{
					pstmt.setInt(3, territoryId);	
				}
				log.debug(tenantId+" getMerchandisers "+pstmt.toString());
				rs = pstmt.executeQuery();
				DistrictManagerDTO districtManagerDTO = null;
				while (rs.next()) 
				{
					districtManagerDTO = new DistrictManagerDTO();
					districtManagerDTO.setDmID(rs.getInt("id"));
					districtManagerDTO.setDmName(rs.getString("name"));
					districtManagerDTOs.add(districtManagerDTO);
				}
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> getMerchandisers");
				return districtManagerDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getMerchandisers "+e.getMessage() +" " + Calendar.getInstance().getTime());
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getMerchandisers");
		return null;	
	
	}

	@Override
	public int createTerritory(CreateTerritoryDTO createTerritoryDTO, Integer tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> createTerritory ---> Name ---> "+ createTerritoryDTO.getName());

		PreparedStatement pstmt = null;
		ResultSet rs = null;

		int territoryId= -1;
		try {

			Query query = (Query) getQueries().get("createTerritory");
			String sqlQuery = query.getQuery();
			pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, createTerritoryDTO.getCode());
			pstmt.setString(2, createTerritoryDTO.getName());
			if(createTerritoryDTO.getDistrictId() > 0)
			{
				pstmt.setInt(3, createTerritoryDTO.getDistrictId());	
			}else
			{
				pstmt.setObject(3, null);
			}

			if(createTerritoryDTO.getMerchandiserId() > 0)
			{
				pstmt.setInt(4, createTerritoryDTO.getMerchandiserId());	
			}else
			{
				pstmt.setObject(4, null);
			}

			pstmt.setString(5, createTerritoryDTO.getCountry());
			pstmt.setInt(6, createTerritoryDTO.getTerritoryType());
			pstmt.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
			pstmt.setString(8, createTerritoryDTO.getCreatedBy());
			pstmt.setInt(9, tenantId);
			log.info("TerritoryDAOImpl ---> createTerritory - Query -" + pstmt.toString());
			int inserted = pstmt.executeUpdate();
			if(inserted > 0)
			{
				rs = pstmt.getGeneratedKeys();
				if(rs.next())
				{
					territoryId = rs.getInt(1);
				}
			}
			log.info(tenantId + " Exiting TerritoryDAOImpl ---> createTerritory");		
			return territoryId;

		} catch (Exception ex) {
			log.error(tenantId+" Unable to execute the query - createTerritory "+ex.getMessage() +" " + Calendar.getInstance().getTime());	
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);

		}
	}
	
	public int getSameTerritoryAlreadyExist(CreateTerritoryDTO createTerritoryDTO, int tenantId, Connection con) throws DataAccessException
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getSameTerritoryAlreadyExist ---> Name ---> "+ createTerritoryDTO.getName());
		int territoryId = 0;
		if(createTerritoryDTO != null && tenantId > 0)
		{
			Query query = (Query) getQueries().get("getSameTerritoryAlreadyExist");
			String sqlQuery = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setString(1, createTerritoryDTO.getCode());
				pstmt.setString(2, createTerritoryDTO.getName());
				pstmt.setInt(3, tenantId);
				rs = pstmt.executeQuery();
				if(rs.next())
				{
					territoryId = rs.getInt(1);
				}
			}catch (Exception ex) {
				log.debug(tenantId + " Unable to execute the query - getSameTerritoryAlreadyExist "+ex.getMessage() +" " + Calendar.getInstance().getTime());		
				throw new DataAccessException(ex);
			} finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);				
			}			
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getSameTerritoryAlreadyExist");
		return territoryId;
	}
	
	public void activateAlreadyExistTerritory(int alreadyExistTerritoryId, int tenantId, Connection con) throws DataAccessException
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> activateAlreadyExistTerritory -- activateAlreadyExistTerritoryId ---> "+ alreadyExistTerritoryId);
		if(alreadyExistTerritoryId > 0 && tenantId > 0)
		{
			Query query = (Query) getQueries().get("activateAlreadyExistTerritory");
			String sqlQuery = query.getQuery();
			PreparedStatement pstmt = null;
			try {
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setInt(1, alreadyExistTerritoryId);
				pstmt.setInt(2, tenantId);
				pstmt.executeUpdate();
			}catch (Exception ex) {
				log.error(tenantId+" "+"Unable to execute the query - activateAlreadyExistTerritory "+ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);	
				throw new DataAccessException(ex);
			} finally {
				ConnectionManager.instance().cleanUp(null, pstmt, null);				
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> activateAlreadyExistTerritory");
	}

	@Override
	public int updateTerritory(CreateTerritoryDTO createTerritoryDTO,Integer tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> updateTerritory ---> Name ---> "+ createTerritoryDTO.getName());
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			
				Query query = (Query) getQueries().get("updateTerritory");
				String sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setString(1, createTerritoryDTO.getCode());
				pstmt.setString(2, createTerritoryDTO.getName());
				if(createTerritoryDTO.getDistrictId() > 0)
				{
					pstmt.setInt(3, createTerritoryDTO.getDistrictId());	
				}else
				{
					pstmt.setObject(3, null);
				}
				if(createTerritoryDTO.getMerchandiserId() > 0)
				{
					pstmt.setInt(4, createTerritoryDTO.getMerchandiserId());	
				}else
				{
					pstmt.setObject(4, null);
				}
				pstmt.setString(5, createTerritoryDTO.getCountry());
				pstmt.setInt(6, createTerritoryDTO.getTerritoryType());
				pstmt.setInt(7, createTerritoryDTO.getId());
				log.debug("TerritoryDAOImpl ---> updateTerritory --> " + pstmt.toString());
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> updateTerritory");
				return pstmt.executeUpdate();
			
		} catch (Exception ex) {
			log.error(tenantId+" " +"Unable to execute the query - updateTerritory "+ex.getMessage() +" " + Calendar.getInstance().getTime(),ex);
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
			
		}
	}

	@Override
	public CreateTerritoryDTO getTerritoryInfo(Integer tid, Integer tenantId,Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getTerritoryInfo ---> Territoryid ---> " + tid );
		CreateTerritoryDTO createTerritoryDTO = new CreateTerritoryDTO();
		if (con != null && tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getTerritoryInfo");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {		

				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				pstmt.setInt(2, tid);
				log.debug(tenantId+" getTerritoryInfo "+pstmt.toString());
				rs = pstmt.executeQuery();
				
				if (rs.next()) 
				{
					createTerritoryDTO.setCode(rs.getString("code"));
					createTerritoryDTO.setDistrictId(rs.getInt("districtId"));
					createTerritoryDTO.setMerchandiserId(rs.getInt("merchandiserId"));
					createTerritoryDTO.setName(rs.getString("territoryName"));
					createTerritoryDTO.setDistrictName(rs.getString("distirctName"));
					createTerritoryDTO.setCountry(rs.getString("country"));
					createTerritoryDTO.setId(rs.getInt("id"));
					createTerritoryDTO.setTerritoryType(rs.getInt("territoryType"));
				}
			} catch (SQLException e) {
				log.error(tenantId+" "+"Unable to execute the query - getTerritoryInfo "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getTerritoryInfo");
		return createTerritoryDTO;	
	
	}
	
	@Override
	public List<StoreListDTO> getStoreListForTerritories(Integer territoryId, Integer tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getStoreListForTerritories ---> Territoryid ---> " + territoryId );
		List<StoreListDTO> storeListDTOs = new ArrayList<StoreListDTO>();
		if (tenantId > 0 ) 
		{			
			Query query = (Query) getQueries().get("getStoresAssignedToTerritory");
			String sql = query.getQuery();
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {		
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, territoryId);
				pstmt.setInt(2, tenantId);
				rs = pstmt.executeQuery();
			
				StoreListDTO storeListDTO = null;
				while (rs.next()) 
				{
					storeListDTO = new StoreListDTO();
					storeListDTO.setAddress(rs.getString("Address"));;
					storeListDTO.setCity(rs.getString("City"));
					storeListDTO.setPhone(rs.getString("Phone"));
					storeListDTO.setRepName(rs.getString("Playstation Rep"));
					storeListDTO.setStateAbbr(rs.getString("State"));
					storeListDTO.setStoreId(rs.getInt("Store ID"));
					storeListDTO.setStoreName(rs.getString("Store"));
					storeListDTO.setTerritory(rs.getString("Territory"));
					storeListDTO.setZip(rs.getString("Zip"));
					storeListDTOs.add(storeListDTO);
				}
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> getStoreListForTerritories");
				return storeListDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getStoresAssignedToTerritory - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getStoreListForTerritories");
		return null;	
	
	}



	@Override
	public XSSFWorkbook getExcelStoreListForTerritories(Integer territoryId,Integer tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getExcelStoreListForTerritories ---> Territoryid ---> " + territoryId );
		if (tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getStoresAssignedToTerritoryExcel");
			String sql = query.getQuery();
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {
				XSSFWorkbook workbook = new XSSFWorkbook();
			    //Create a blank sheet
			    XSSFSheet sheet = workbook.createSheet("Store List");
			    
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, territoryId);
				log.debug("getStoresAssignedToTerritoryExcel ---> " + pstmt.toString());
				rs = pstmt.executeQuery();
				
				ResultSetMetaData  metaData = rs.getMetaData();
				int columnsCount = metaData.getColumnCount();
				int rownum = 0;
		        Row row = sheet.createRow(rownum++);
		        for(int i = 0; i<columnsCount;i++)
		        {
		        	Cell cell = row.createCell(i);
					cell.setCellValue(metaData.getColumnLabel(i+1));
		        }
		        while(rs.next())
				{
				 	row = sheet.createRow(rownum++);
			        for(int i = 0; i<columnsCount ;i++)
			        {
			        	Cell cell = row.createCell(i);
			        	String value  = rs.getString(i+1);
			        	if(value != null)
			        	{
			        		cell.setCellValue(value.trim());	
			        	}else
			        	{
			        		cell.setCellValue(value);
			        	}
			        }			        
				}
		        log.info(tenantId + " Exiting TerritoryDAOImpl ---> getExcelStoreListForTerritories");
		        return workbook;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getStoresAssignedToTerritoryExcel - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);	
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TerritoryDAOImpl ---> getExcelStoreListForTerritories");
		return null;	
	
	}

	@Override
	public int inactivateTerritory(Integer territoryId, Integer tenantId,Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering TerritoryDAOImpl ---> inactivateTerritory ---> Territoryid ---> " + territoryId );
		PreparedStatement pstmt = null;
		
		try {
			
				Query query = (Query) getQueries().get("deleteTerritory");
				String sqlQuery = query.getQuery();
				pstmt = con.prepareStatement(sqlQuery);
				pstmt.setInt(1, territoryId);
				pstmt.setInt(2, tenantId);
				log.debug("TerritoryDAOImpl ---> inactivateTerritory ---> " +pstmt.toString());
				log.info(tenantId + " Exiting TerritoryDAOImpl ---> inactivateTerritory");
				return pstmt.executeUpdate();
		} catch (Exception ex) {
			log.error( ex.getMessage() +" " + Calendar.getInstance().getTime());
			System.out.println(""+tenantId+" "+ ex.getMessage() +" " + Calendar.getInstance().getTime());
			throw new DataAccessException(ex);
		} finally {
			ConnectionManager.instance().cleanUp(null, pstmt, null);
			
		}
	}

	@Override
	public List<DistrictManagerDTO> getCountry(int installId, Connection con) throws DataAccessException
	{
		log.info(installId + " Entering TerritoryDAOImpl ---> getCountry");
		List<DistrictManagerDTO> countryListDTOs = new ArrayList<DistrictManagerDTO>();
		Query query = (Query) getQueries().get("getCountryList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			rs = pstmt.executeQuery();
			DistrictManagerDTO countryDTO = null;
			while(rs.next())
			{
				countryDTO = new DistrictManagerDTO();
				countryDTO.setDmName(rs.getString("Country"));
				countryDTO.setDmID(rs.getInt("ID"));
				countryListDTOs.add(countryDTO);
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : countryList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt,con);
		}
		log.info(installId + " Exiting TerritoryDAOImpl ---> getCountry");
		return countryListDTOs;
	}

	@Override
	public String getTerritoriesForFTP(int tenantId) throws DataAccessException {
		log.info(tenantId + " Entering TerritoryDAOImpl ---> getTerritoriesForFTP  ");
		
			Query query = (Query) getQueries().get("getTerritoryListForFTP");
			String sql = query.getQuery();
			
				return sql;

	}
    @Override
    public void createRunningLogOfTerritoryChanges(CreateTerritoryDTO originalTerritoryDTO,CreateTerritoryDTO updatedTerritoryDTO, Integer tenantId, Connection con, String loggedInUser, String changeType, String modifiedFrom) throws DataAccessException 
    {
        log.info(tenantId + " Entering TerritoryDAOImpl ---> createRunningLogOfTerritoryChanges ---> Name ---> "+ originalTerritoryDTO.getName());

        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {

            Query query = (Query) getQueries().get("createRunningLogForTerritoryChanges");
            String sqlQuery = query.getQuery();
            pstmt = con.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS);
            boolean isTerritoryUpdated = false;
            
            if(updatedTerritoryDTO.getId() != originalTerritoryDTO.getId()){
                pstmt.setInt(1, originalTerritoryDTO.getId());
                pstmt.setInt(2, updatedTerritoryDTO.getId());
            }else{
                pstmt.setInt(1, originalTerritoryDTO.getId());
                pstmt.setInt(2, 0);
            }
            
            if(!updatedTerritoryDTO.getCode().equalsIgnoreCase(originalTerritoryDTO.getCode())){
                pstmt.setString(3, originalTerritoryDTO.getCode());
                pstmt.setString(4, updatedTerritoryDTO.getCode());
                isTerritoryUpdated = true;
            }else{
                pstmt.setString(3, "");
                pstmt.setString(4, "");
            }
            
            if(!updatedTerritoryDTO.getName().equalsIgnoreCase(originalTerritoryDTO.getName())){
                pstmt.setString(5, originalTerritoryDTO.getName());
                pstmt.setString(6, updatedTerritoryDTO.getName());
                isTerritoryUpdated = true;
            }else{
                pstmt.setString(5, "");
                pstmt.setString(6, "");
            }
            
            if(originalTerritoryDTO.getMerchandiserId() != updatedTerritoryDTO.getMerchandiserId()){
                pstmt.setInt(7, originalTerritoryDTO.getMerchandiserId());
                pstmt.setInt(8, updatedTerritoryDTO.getMerchandiserId());
                isTerritoryUpdated = true;
            }else{
                pstmt.setInt(7,0);
                pstmt.setInt(8,0);
            }
            
            if(originalTerritoryDTO.getDistrictId() != updatedTerritoryDTO.getDistrictId()){
                pstmt.setInt(9,originalTerritoryDTO.getDistrictId());
                pstmt.setInt(10,updatedTerritoryDTO.getDistrictId());
                isTerritoryUpdated = true;
            }else{
                pstmt.setInt(9,0);
                pstmt.setInt(10,0);
            }
            pstmt.setInt(11,updatedTerritoryDTO.getStoreId());
            
            pstmt.setString(12,loggedInUser);
            pstmt.setString(13, changeType);
            pstmt.setInt(14, tenantId);
            pstmt.setString(15, modifiedFrom);
            
            log.info("TerritoryDAOImpl ---> createRunningLogForTerritoryChanges - Query -" + pstmt.toString());
            
            if(isTerritoryUpdated || (changeType != null && "TERRITORY CLOSED".equalsIgnoreCase(changeType)) || (changeType != null && "NEW TERRITORY".equalsIgnoreCase(changeType)) ){
                pstmt.executeUpdate();
            }
        
            log.info(tenantId + " Exiting TerritoryDAOImpl ---> createRunningLogForTerritoryChanges");    

        } catch (Exception ex) {
            log.error(tenantId+" Unable to execute the query - createRunningLogForTerritoryChanges "+ex.getMessage() +" " + Calendar.getInstance().getTime());    
            throw new DataAccessException(ex);
        } finally {
            ConnectionManager.instance().cleanUp(rs, pstmt, null);

        }
    }


}
