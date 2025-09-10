package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dto.PeopleDTO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.exception.DataAccessException;

public interface IPeopleDAO {
	
	public List<PeopleDTO> getPeopleList(int installId, String firstName, String lastName, String distMngr,String territory, String status) throws DataAccessException;
	
	public List<String> getDistMngrList(int installId) throws DataAccessException;
	
	public List<String> getRoleList(int installId) throws DataAccessException;
	
	public List<String> getStateList(int installId) throws DataAccessException;
	
	public List<String> getTerritoryList(int installId,int peopleId) throws DataAccessException;
	
	public int updatePeople2(int installId, String psnid, String mensize,String womansize, String contactPhone, String cellphone, String voicemail,String fileName, int peopleId ) throws Exception;
	
	public int updatePeople3(int installId, String address, String address2,String city, String statprov, String zipcode, String country, int peopleId ) throws Exception;
	
	public int insertUpdatePeople(int installId, int type,String firstName, String lastName, String employee, String role, String email,String ssoid, String startDate, String endDate, String reason,String territory, String title, String category, int peopleId, String userName, String day,String month) throws Exception;

	public PeopleDTO getPeopleDetails(int tenantId, int peopleId)throws DataAccessException;
	
	public List<String> getEmpTitle(int installId) throws DataAccessException;
	
	public List<String> getEmpCategory(int installId) throws DataAccessException;
	
	public List<StoreListDTO> getStoreListForPeople(Integer peopleId, Integer tenantId , Connection con) throws DataAccessException;

	public List<String> getCountryList(int installId)throws DataAccessException;
	
	public XSSFWorkbook downloadPeopleList(int installId, String firstName, String lastName, String distMngr,String territory, String status) throws DataAccessException;

	public List<String> getSelectedRoles(int tenantId, String[] roles) throws DataAccessException;

	public String getPeopleListForFTP(int tenantId) throws DataAccessException;
	
	public void insertGoogleAPIUsageTracking(String startLat, 
    		String startLong,String endLat,String endLong,String add1,String add2, 
    		String city,String state,String country, String zip,String category,int tenantId)  throws DataAccessException;
}
