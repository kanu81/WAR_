package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dto.CreateTerritoryDTO;
import com.es.surfbi.dto.DistrictManagerDTO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.dto.TerritoryDTO;
import com.es.surfbi.exception.DataAccessException;

public interface ITerritoryDAO {
	
	public List<TerritoryDTO> getTerritories(String territoryName, String type, String districtName, String storeName, Integer tenantId, Connection con ) throws DataAccessException;
	
	public List<DistrictManagerDTO> getDistrictManagers(Integer tenantId, Connection con ) throws DataAccessException;

	public int moveTerritory(Integer districtId, Integer territoryId, Integer tenantId, Connection con) throws DataAccessException;
	
	public List<DistrictManagerDTO> getRegions(Integer tenantId, Connection con ) throws DataAccessException;
	
	public List<DistrictManagerDTO> getMerchandisers(Integer territoryId,Integer tenantId, Connection con ) throws DataAccessException;
	
	public int createTerritory(CreateTerritoryDTO createTerritoryDTO,Integer tenantId, Connection con) throws DataAccessException;
	
	public int updateTerritory(CreateTerritoryDTO createTerritoryDTO,Integer tenantId, Connection con) throws DataAccessException;
	
	public CreateTerritoryDTO getTerritoryInfo(Integer tid,Integer tenantId, Connection con ) throws DataAccessException;
	
	public List<StoreListDTO> getStoreListForTerritories(Integer territoryId, Integer tenantId , Connection con) throws DataAccessException;
	
	public XSSFWorkbook getExcelStoreListForTerritories(Integer territoryId, Integer tenantId , Connection con) throws DataAccessException;
	
	public int inactivateTerritory(Integer territoryId, Integer tenantId, Connection con) throws DataAccessException;

	public int getSameTerritoryAlreadyExist(CreateTerritoryDTO createTerritoryDTO, int tenantId, Connection con) throws DataAccessException;

	public void activateAlreadyExistTerritory(int alreadyExistTerritoryId, int tenantId, Connection con) throws DataAccessException;

	public List<DistrictManagerDTO> getCountry(int tenantId, Connection con) throws DataAccessException;

	public String getTerritoriesForFTP(int tenantId) throws DataAccessException;
	
    public void createRunningLogOfTerritoryChanges(CreateTerritoryDTO originalTerritoryDTO,CreateTerritoryDTO updatedTerritoryDTO, Integer tenantId, Connection con, String loggedInUser, String changeType, String modifiedFrom) throws DataAccessException;
}
