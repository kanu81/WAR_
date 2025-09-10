package com.es.surfbi.dao;

import java.util.List;

import com.es.surfbi.dto.DataSourceDTO;
import com.es.surfbi.dto.MyAppDTO;
import com.es.surfbi.dto.PeopleDTO;
import com.es.surfbi.dto.UserDTO;
import com.es.surfbi.exception.DataAccessException;

public interface ILoginDAO {

	public UserDTO authenticate(String uname, String pwd, String orgName, String timezone) throws DataAccessException;
	
	public List<MyAppDTO> getMyApps(String tokenId, String orgId, int userId) throws DataAccessException;

	public String changePassword(String uname, String firstname, String lastname, String oldPassword, String newPassword, String orgName) throws DataAccessException;
	
	public String createUser(String uname, String pwd, String firstName, String lastName, String installId,String status, String emailId, String[] roles, String sourceId, String type,String endDate) throws DataAccessException;
	
	public List<DataSourceDTO> getDataSources(String tenantName) throws DataAccessException;

	public PeopleDTO getPeopleDetail(PeopleDTO peopleDTO, int tenantId)throws DataAccessException;
	
}
