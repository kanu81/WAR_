package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.IArchwayDAO;
import com.es.surfbi.dao.IPeopleDAO;
import com.es.surfbi.dao.ITerritoryDAO;
import com.es.surfbi.dto.CreateTerritoryDTO;
import com.es.surfbi.dto.PeopleDTO;
import com.es.surfbi.dto.RoleDTO;
import com.es.surfbi.dto.StoreListDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.exception.GeocodingServiceException;
import com.es.surfbi.googleservice.GeocodingService;
import com.es.surfbi.googleservice.bean.AddressBean;
import com.es.surfbi.query.Query;
import com.es.surfbi.thread.ArchwayPostingThread;
import com.es.surfbi.util.ConnectionManager;


public class PeopleDAO extends ABaseDAO implements IPeopleDAO{
	
	private static final Logger log = LoggerFactory.getLogger(PeopleDAO.class.getName());

	public static final String DELIMITER = ":`:";
	ITerritoryDAO territoryDAO= DataAccessFactory.instance().getTerritoryDAO();
	IArchwayDAO archwayDAO = DataAccessFactory.instance().getArchwayDAO();
	
	
	@Override
	public List<PeopleDTO> getPeopleList(int installId, String firstName,String lastName, String distMngr, String territory, String status)
			throws DataAccessException {
		log.info(installId + " Entering PeopleDAO ---> getPeopleList ");
		Query query = (Query) getQueries().get("getPeopleList");
			String sql = query.getQuery();
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;

			List<PeopleDTO> peopleDTOs = new ArrayList<PeopleDTO>();
			List<String> roleList = getRoleList(installId);
			Map<String, String> roleIdNameMap = new HashMap<String, String>();
			if(roleList != null && roleList.size() > 0)
			{
				for(String role : roleList)
				{
					String[] tokens = role.split(DELIMITER);
					roleIdNameMap.put(tokens[1], tokens[0]);
				}
			}
			
			try { 
				con = ConnectionManager.instance().getConnection();
				if(status!=null && !status.equals(""))
				{
					/*if(status.equals("'Terminate Assignment'"))
					{
					//sql = sql.replace("AND (smm.inactive_date is null OR smm.inactive_date > sysdate())", "");
					sql = sql.replace(":status", "AND (ASG_STATUS in ("+status+") or smm.inactive_date < sysdate())");
					}
					else if(status.equals("'Active Assignment'"))
					{
						sql = sql.replace(":status", "AND ASG_STATUS in ("+status+") and (smm.inactive_date > sysdate() or smm.inactive_date is null)");
					}
					else if(status.equals("'Terminate Assignment','Active Assignment'") || status.equals("'Active Assignment','Terminate Assignment'"))
					{
						sql = sql.replace(":status", "AND ASG_STATUS in ("+status+")");
					}*/
					
					if(status.equals("'Active Assignment'"))
					{
						sql = sql.replace(":status", " and (smm.inactive_date > sysdate() or smm.inactive_date is null)");
					}
					else if(status.equals("'Terminate Assignment'"))
					{
						sql = sql.replace(":status", " and smm.inactive_date is not null and smm.inactive_date < sysdate()");
					}
					else
					{
						sql = sql.replace(":status", " ");
					}
						
				}else 
				{
					sql = sql.replace(":status", "");
				}
				
				if(distMngr != null && !distMngr.equals(""))
				{
					String replaceString = "and smm.id in ( "+
							" select merchandiser_id "+
							" from scea_mats_territory smt1 where smt1.install_id = :INSTALLID and smt1.parent_id = "+
							" (select id from scea_mats_territory where install_id = :INSTALLID and merchandiser_id = "+distMngr+")) ";
					
					sql = sql.replace(":distmngr", replaceString);
				} else {
					sql = sql.replace(":distmngr", "");
				}
				
				if(territory != null && territory.trim().length() > 0)
				{
					sql = sql.replace("&filter_condtition", " AND smt.name like '%"+territory+"%' ");
				}
				
				sql = sql.replace("&filter_condtition","");
				sql = sql.replace(":INSTALLID", ""+installId);
				
				pstmt = con.prepareStatement(sql);
				//pstmt.setString(1, "%"+territory+"%");
				pstmt.setInt(1, installId);
				pstmt.setString(2, "%"+firstName+"%");
				pstmt.setString(3, "%"+lastName+"%");

				rs = pstmt.executeQuery();
				PeopleDTO peopleDTO = null;
				while(rs.next())
				{
					peopleDTO = new PeopleDTO();
					peopleDTO.setFirstName(rs.getString("FIRST_NAME"));
					peopleDTO.setLastName(rs.getString("LAST_NAME"));
					peopleDTO.setRole(rs.getString("ROLE"));
					peopleDTO.setTerritory(rs.getString("TERRITORY"));
					peopleDTO.setCountry(rs.getString("COUNTRY"));
					peopleDTO.setStatus(rs.getString("STAtUS"));
					peopleDTO.setId(rs.getString("ID"));
					peopleDTO.setDistMngr(rs.getString("DISTRICT_MNGR"));
					
					if(peopleDTO.getRole() != null && peopleDTO.getRole().length() > 0)
					{
						String allRoles = "";
						String[] roles = peopleDTO.getRole().split(",");
						if(roles != null && roles.length > 0)
						{
							for(String roleId : roles)
							{
								String tempRole = roleIdNameMap.get(roleId);
								if(allRoles.equals(""))
								{
									allRoles = tempRole;
								}else {
									allRoles += ", "+tempRole;
								}
							}
						}
						
						peopleDTO.setRole(allRoles);
					}				
				
					peopleDTOs.add(peopleDTO);
				}
			} catch (Exception e) {
				log.error(installId+"Got Exception while executing query : getPeopleList "+e.getMessage() +" " + Calendar.getInstance().getTime() +" " + Calendar.getInstance().getTime(),e);
			}
			finally
			{
				try {
					ConnectionManager.instance().cleanUp(rs, pstmt,con);
				} catch (DataAccessException e) {
					log.error(installId+"Got Exception while closing the connection in : getPeopleList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
				}
			}
			log.info(installId + " Exiting PeopleDAO ---> getPeopleList ");
			return peopleDTOs;
			}
	/*	@Override
	public List<PeopleDTO> getPeopleList(int installId, String firstName,String lastName, String distMngr, String territory, String status) throws DataAccessException 
	{
		Query query = (Query) getQueries().get("getPeopleList");
		String sql = query.getQuery();
		
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;

		List<PeopleDTO> peopleDTOs = new ArrayList<PeopleDTO>();
		List<String> roleList = getRoleList(installId);
		Map<String, String> roleIdNameMap = new HashMap<String, String>();
		if(roleList != null && roleList.size() > 0)
		{
			for(String role : roleList)
			{
				String[] tokens = role.split(DELIMITER);
				roleIdNameMap.put(tokens[1], tokens[0]);
			}
		}
		
		try { 
			con = ConnectionManager.instance().getConnection();
			if(status!=null && !status.equals(""))
			{
				sql = sql.replace(":status", "AND ASG_STATUS in ("+status+")");
			}else {
				sql = sql.replace(":status", "");
			}
			
			if(distMngr != null && !distMngr.equals(""))
			{
				String replaceString = "and smm.id in ( "+
						" select merchandiser_id "+
						" from scea_mats_territory smt1 where smt1.install_id = :INSTALLID and smt1.parent_id = "+
						" (select id from scea_mats_territory where install_id = :INSTALLID and merchandiser_id = "+distMngr+")) ";
				
				sql = sql.replace(":distmngr", replaceString);
			} else {
				sql = sql.replace(":distmngr", "");
			}
			
			if(territory != null && territory.trim().length() > 0)
			{
				sql = sql.replace("&filter_condtition", " AND smt.name like '%"+territory+"%' ");
			}
			
			sql = sql.replace("&filter_condtition","");
			sql = sql.replace(":INSTALLID", ""+installId);
			
			pstmt = con.prepareStatement(sql);
			//pstmt.setString(1, "%"+territory+"%");
			pstmt.setInt(1, installId);
			pstmt.setString(2, "%"+firstName+"%");
			pstmt.setString(3, "%"+lastName+"%");

			System.out.println("query "+pstmt.toString());
			rs = pstmt.executeQuery();
			PeopleDTO peopleDTO = null;
			while(rs.next())
			{
				peopleDTO = new PeopleDTO();
				peopleDTO.setFirstName(rs.getString("FIRST_NAME"));
				peopleDTO.setLastName(rs.getString("LAST_NAME"));
				peopleDTO.setRole(rs.getString("ROLE"));
				peopleDTO.setTerritory(rs.getString("TERRITORY"));
				peopleDTO.setCountry(rs.getString("COUNTRY"));
				peopleDTO.setStatus(rs.getString("STAtUS"));
				peopleDTO.setId(rs.getString("ID"));
				peopleDTO.setDistMngr(rs.getString("DISTRICT_MNGR"));
				
				if(peopleDTO.getRole() != null && peopleDTO.getRole().length() > 0)
				{
					String allRoles = "";
					String[] roles = peopleDTO.getRole().split(",");
					if(roles != null && roles.length > 0)
					{
						for(String roleId : roles)
						{
							String tempRole = roleIdNameMap.get(roleId);
							if(allRoles.equals(""))
							{
								allRoles = tempRole;
							}else {
								allRoles += ", "+tempRole;
							}
						}
					}
					
					peopleDTO.setRole(allRoles);
				}				
			
				peopleDTOs.add(peopleDTO);
			}
		} catch (Exception e) {
			System.out.println(installId+"Got Exception while executing query : getPeopleList "+e.getMessage() +" " + Calendar.getInstance().getTime() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				System.out.println(installId+"Got Exception while closing the connection in : getPeopleList "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		return peopleDTOs;
	}
*/

	public List<String> getDistMngrList(int installId) throws DataAccessException
	{
		log.info(installId + " Entering PeopleDAO ---> getDistMngrList ");
		Query query = (Query) getQueries().get("getDistMngrList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		List<String> DMList = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			pstmt.setInt(2, installId);
			pstmt.setInt(3, installId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				DMList.add(rs.getString(1)+DELIMITER+rs.getInt(2));
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getDistMngrList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getDistMngrList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> getDistMngrList ");
		return DMList;

	}


	@Override
	public List<String> getRoleList(int installId) throws DataAccessException 
	{	
		log.info(installId + " Entering PeopleDAO ---> getRoleList ");
		Query query = (Query) getQueries().get("getRoleList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;

		List<String> roleList = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				roleList.add(rs.getString(1)+DELIMITER+rs.getInt(2));
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getRoleList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getRoleList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> getRoleList ");
		return roleList;


	}
	
	public List<String> getSelectedRoles(int tenantId, String[] roles) throws DataAccessException
	{	
		log.info(tenantId + " Entering PeopleDAO ---> getSelectedRoles ");
		Query query = (Query) getQueries().get("getSelectedRoles");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		String roleNames = "";

		List<String> roleList = new ArrayList<String>();
		try {
			for(String r : roles)
			{
				if("".equalsIgnoreCase(r))
				{
					roleNames = r;
				}else {
					roleNames += "','"+r;
				}
			}
			roleNames = "'"+roleNames+"'";
			sql = sql.replace(":ROLENAME", roleNames);
			con = ConnectionManager.instance().getConnection();			
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, tenantId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				roleList.add(""+rs.getInt(2));
			}
		} catch (Exception e) {
			log.error(tenantId+"Got Exception while executing query : getRoleList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(tenantId+"Got Exception while closing the connection in : getRoleList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(tenantId + " Exiting PeopleDAO ---> getSelectedRoles ");
		return roleList;

	}


	@Override
	public int insertUpdatePeople(int installId, int type, String firstName, String lastName, String employee, String role, String email, String ssoid, String startDate, 
	String endDate, String reason, String territory,String title, String category, int peopleId, String userName,String day,String month) throws Exception 
	{
		log.info(installId + " Entering PeopleDAO ---> insertUpdatePeople " + "Name ---> "+ firstName + " " + lastName + "Role ---> " + role);
		Query query = null;
		if(type == 0)
			query = (Query) getQueries().get("insertPeople");
		else
			query = (Query) getQueries().get("updatePeople");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		ResultSet rs1 = null;
		ResultSet rs2 = null;
		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, firstName);
			pstmt.setString(2, lastName);
			pstmt.setString(3, employee);
			pstmt.setString(4, employee);
			pstmt.setString(5, role);
			pstmt.setString(6, email);
			pstmt.setString(7, ssoid);
			pstmt.setDate(8, getStringAsDate(startDate));
			if(endDate!=null && !endDate.equals(""))
			{
				pstmt.setDate(9, getStringAsDate(endDate));
			}
			else
			{
				pstmt.setNull(9, Types.DATE);
			}
			pstmt.setString(10, reason);
			if(reason != null && !reason.equals("") &&  !reason.equalsIgnoreCase("select") &&  !reason.equalsIgnoreCase("-11"))
				pstmt.setString(11, "Terminate Assignment");
			else
				pstmt.setString(11, "Active Assignment");
			pstmt.setString(12, userName);
			pstmt.setString(13, title);
			pstmt.setString(14, category);
			if(endDate!=null && !endDate.equals(""))
			{
				pstmt.setDate(15, getStringAsDate(endDate));
			}
			else
			{
				pstmt.setNull(15, Types.DATE);
			}

			if(day!=null && !day.equals(""))
			{
				pstmt.setInt(16,Integer.parseInt(day));
			}
			else
			{
				pstmt.setNull(16, Types.INTEGER);
			}
			
			if(month!=null && !month.equals(""))
			{
				pstmt.setString(17,month);
			}
			else
			{
				pstmt.setNull(17, Types.INTEGER);
			}
			pstmt.setInt(18, installId);
			if(type!=0)
				pstmt.setInt(19, peopleId);
			
			
			pstmt.executeUpdate();
			if(type == 0)
			{
				rs = pstmt.getGeneratedKeys();
				if(rs.next())
					peopleId =  rs.getInt(1);
			}
			
			if(territory!=null && !territory.equals(""))
			{				
				query = (Query) getQueries().get("getSuperVisorinfo");
				sql = query.getQuery();
				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, Integer.parseInt(territory));
				pstmt.setInt(2, installId);
				rs1 = pstmt.executeQuery();
				int supervisorId = 0;
				int superEmployeeNo = 0;
				int territoryType = 0;
                int merchandiserId = 0;

				if(rs1.next())
				{
					supervisorId = rs1.getInt(1);
					superEmployeeNo = rs1.getInt(2);
					territoryType = rs1.getInt(3);
                    merchandiserId = rs1.getInt(4);

				}
				
				if(supervisorId > 0)
				{
					query = (Query) getQueries().get("updateSuperVisorId");
					sql = query.getQuery();
					pstmt = con.prepareStatement(sql);
					pstmt.setInt(1, supervisorId);
					pstmt.setInt(2, superEmployeeNo);
					pstmt.setInt(3, peopleId);
					pstmt.setInt(4, installId);
					pstmt.executeUpdate();
				}
				
				query = (Query) getQueries().get("getOldTerritoryId");
				sql = query.getQuery();
				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
				pstmt.setInt(2, installId);
				rs2 = pstmt.executeQuery();
				int oldTerritoryId = 0;
				if(rs2.next())
				{
					oldTerritoryId = rs2.getInt(1);
					
				}
				
				query = (Query) getQueries().get("unassignTerritory");
				sql = query.getQuery();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
				pstmt.setInt(2, installId);
				pstmt.executeUpdate();
				
                //Insert Territory Running Logs
                if(oldTerritoryId != 0){
                    CreateTerritoryDTO oldTerrDTO = new CreateTerritoryDTO();
                    oldTerrDTO.setId(oldTerritoryId);
                    oldTerrDTO.setMerchandiserId(peopleId);

                    CreateTerritoryDTO newTerrDTO = new CreateTerritoryDTO();
                    newTerrDTO.setMerchandiserId(0);

                    territoryDAO.createRunningLogOfTerritoryChanges(oldTerrDTO, newTerrDTO, installId, con,userName, "UPDATE", "ADMIN UI");
                }

				List<StoreListDTO> storeListDTOs = territoryDAO.getStoreListForTerritories(oldTerritoryId, installId, con);
				//ArchwayPostingThread thread = new ArchwayPostingThread(archwayDAO, storeListDTOs, userName, installId);
				//thread.start();
								
				if(!rs1.next()){
				CreateTerritoryDTO territoryDTO = territoryDAO.getTerritoryInfo(Integer.parseInt(territory), installId, con);
				territoryType = territoryDTO.getTerritoryType();
				}
				
				query = (Query) getQueries().get("updateTerritory");
				sql = query.getQuery();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
				pstmt.setInt(2, ( territoryType == 2 ? 4 : territoryType));
				pstmt.setInt(3, Integer.parseInt(territory));
				pstmt.setInt(4, installId);
				pstmt.executeUpdate();
				
                //Insert Territory Running Logs
                if(Integer.parseInt(territory) > 0){
                    CreateTerritoryDTO oldTerrDTO1 = new CreateTerritoryDTO();
                    oldTerrDTO1.setId(Integer.parseInt(territory));
                    oldTerrDTO1.setMerchandiserId(merchandiserId);

                    CreateTerritoryDTO newTerrDTO1 = new CreateTerritoryDTO();
                    newTerrDTO1.setMerchandiserId(peopleId);

                    territoryDAO.createRunningLogOfTerritoryChanges(oldTerrDTO1, newTerrDTO1, installId, con,userName, "UPDATE", "ADMIN UI");
                }

				storeListDTOs = territoryDAO.getStoreListForTerritories(Integer.parseInt(territory), installId, con);
				//thread = new ArchwayPostingThread(archwayDAO, storeListDTOs, userName, installId);
				//thread.start();
			}
			else
			{				
				query = (Query) getQueries().get("getOldTerritoryId");
				sql = query.getQuery();
				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
				pstmt.setInt(2, installId);
				rs2 = pstmt.executeQuery();
				int oldTerritoryId = 0;
				if(rs2.next())
				{
					oldTerritoryId = rs2.getInt(1);
					
				}
				
				query = (Query) getQueries().get("unassignTerritory");
				sql = query.getQuery();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
				pstmt.setInt(2, installId);
				pstmt.executeUpdate();
				
                //Insert Territory Running Logs
                if(oldTerritoryId != 0){
                    CreateTerritoryDTO oldTerrDTO = new CreateTerritoryDTO();
                    oldTerrDTO.setId(oldTerritoryId);
                    oldTerrDTO.setMerchandiserId(peopleId);

                    CreateTerritoryDTO newTerrDTO = new CreateTerritoryDTO();
                    newTerrDTO.setMerchandiserId(0);
                    newTerrDTO.setCreatedBy(userName);

                    territoryDAO.createRunningLogOfTerritoryChanges(oldTerrDTO, newTerrDTO, installId, con,userName, "UPDATE", "ADMIN UI");
                }
			}
			
			if(endDate!=null && !endDate.equals(""))
			{
				
				query = (Query) getQueries().get("getOldTerritoryId");
				sql = query.getQuery();
				
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
				pstmt.setInt(2, installId);
				rs2 = pstmt.executeQuery();
				int oldTerritoryId = 0;
				if(rs2.next())
				{
					oldTerritoryId = rs2.getInt(1);
					
				}
				
				query = (Query) getQueries().get("unassignTerritory");
				sql = query.getQuery();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
				pstmt.setInt(2, installId);
				pstmt.executeUpdate();
				
				
				List<StoreListDTO> storeListDTOs = territoryDAO.getStoreListForTerritories(oldTerritoryId, installId, con);
				//ArchwayPostingThread thread = new ArchwayPostingThread(archwayDAO, storeListDTOs, userName, installId);
				//thread.start();
			}
			log.info(installId + " Exiting PeopleDAO ---> insertUpdatePeople ");
			return peopleId;
			
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : insertUpdatePeople "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			throw e;
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
				ConnectionManager.instance().cleanUp(rs1, null,null);
				ConnectionManager.instance().cleanUp(rs2, null,null);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : insertUpdatePeople "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
	}
	
	
	protected Date getStringAsDate(String date) {
		if (date != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
			try {
				return new java.sql.Date(formatter.parse(date).getTime()); 
			} catch (ParseException e) {
				e.printStackTrace();
				log.error(e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		return null;
	}


	@Override
	public PeopleDTO getPeopleDetails(int installId, int peopleId) throws DataAccessException 
	{	
		log.info(installId + " Entering PeopleDAO ---> getPeopleDetails ---> " + " peopleId --->" + peopleId);
		PeopleDTO peopleDTO = new PeopleDTO();
		Query query = (Query) getQueries().get("getPeopleDetails");
		String sql = query.getQuery();
		sql = sql.replace(":INSTALLID", ""+installId);
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setInt(1, installId);
			pstmt.setInt(2, peopleId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				peopleDTO.setFirstName(rs.getString("FIRST_NAME"));
				peopleDTO.setLastName(rs.getString("LAST_NAME"));
				peopleDTO.setEmployeeNo(rs.getString("EMPLOYEE_ID"));
				if(rs.getString("ROLE_CD") == null || rs.getString("ROLE_CD").equals(""))
					peopleDTO.setRole("-11");
				else
					peopleDTO.setRole(rs.getString("ROLE_CD"));
				peopleDTO.setEmail(rs.getString("EMAIL"));
				peopleDTO.setSsoid(rs.getString("NETWORK_ID"));
				peopleDTO.setStartDate(rs.getString("START_DATE"));
				peopleDTO.setEndDate(rs.getString("END_DATE"));
				peopleDTO.setReason(rs.getString("TERM_REASON_CD"));
				peopleDTO.setTerritory(rs.getString("territory_id"));
				peopleDTO.setPsnid(rs.getString("PSN_ID"));
				peopleDTO.setMenSize(rs.getString("TSHIRT_SIZE_M"));
				peopleDTO.setWomanSize(rs.getString("TSHIRT_SIZE_F"));
				peopleDTO.setContact(rs.getString("PHONE"));
				peopleDTO.setCellNo(rs.getString("PHONE_NUMBER"));
				peopleDTO.setVoiceMail(rs.getString("VOICE_MAIL"));
				peopleDTO.setAddress(rs.getString("ADDRESS"));
				peopleDTO.setAddress2(rs.getString("ADDRESS2"));
				peopleDTO.setCity(rs.getString("CITY"));
				peopleDTO.setState(rs.getString("STATE_ID"));
				peopleDTO.setStateAbrr(rs.getString("STATE"));
				peopleDTO.setZipCode(rs.getString("ZIP_CODE"));
				peopleDTO.setCountry(rs.getString("COUNTRY"));
				peopleDTO.setTerritoryName(rs.getString("TERRITORY_NAME"));
				peopleDTO.setTitle(rs.getString("TITLE"));
				peopleDTO.setStatus(rs.getString("STATUS"));
				peopleDTO.setFileName(rs.getString("FILE_NAME"));
				peopleDTO.setDistMngr(rs.getString("DISTRICT_MNGR"));
				peopleDTO.setNationalMngr(rs.getString("NATIONAL_MNGR"));
				peopleDTO.setUpdatedDate(rs.getString("UPDATED_DATE"));
				peopleDTO.setCreatedBy(rs.getString("CREATED_BY"));
				peopleDTO.setNoOfStore(rs.getString("NO_OF_STORES"));
				peopleDTO.setStateTerr(rs.getString("STATE_TERR"));
				peopleDTO.setTitle(rs.getString("TITLE"));
				peopleDTO.setCategory(rs.getString("EMPLOYMENT_CAT"));
				peopleDTO.setRoleName(rs.getString("roleName"));
				peopleDTO.setDay(rs.getInt("day"));
				peopleDTO.setMonth(rs.getString("month"));
			}
			
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getPeopleDetails "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getPeopleDetails "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> getPeopleDetails");
		return peopleDTO;

	
	}


	@Override
	public List<String> getTerritoryList(int installId, int peopleId) throws DataAccessException 
	{	
		log.info(installId + " Entering PeopleDAO ---> getTerritoryList ---> peopleId ---> " + peopleId);
		Query query = (Query) getQueries().get("getTerritoryList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		List<String> territoryList = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			if(peopleId!= 0)
				sql = sql.replace(":merchant", "or merchandiser_id = "+peopleId+" or territory_type=8");
			else
				sql = sql.replace(":merchant", " or territory_type=8 ");
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
		//	System.out.println(pstmt.toString());
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				territoryList.add(rs.getString(1)+DELIMITER+rs.getInt(2)+DELIMITER+rs.getString(3));
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getTerritoryList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getTerritoryList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> getTerritoryList");
		return territoryList;

	
	
	}


	@Override
	public int updatePeople2(int installId, String psnid, String mensize,String womansize, String contactPhone, String cellphone,String voicemail, 
			String fileName, int peopleId) throws Exception {
		log.info(installId + " Entering PeopleDAO ---> updatePeople2 ---> peopleId ---> " + peopleId + " psnid ---> " + psnid);
		Query query = null;
		query = (Query) getQueries().get("updatePeople2");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			if(psnid != null && psnid.trim().length() > 0){
				pstmt.setString(1, psnid);
			}else{
				pstmt.setNull(1, Types.VARCHAR);
			}
			if(mensize!=null && mensize.equalsIgnoreCase("select"))
				pstmt.setNull(2, Types.VARCHAR);
			else
				pstmt.setString(2, mensize);
			
			if(womansize!=null && womansize.equalsIgnoreCase("select"))
				pstmt.setNull(3, Types.VARCHAR);
			else
				pstmt.setString(3, womansize);
			if(contactPhone != null && contactPhone.trim().length() > 0){
				pstmt.setString(4, contactPhone);
			}else{
				pstmt.setNull(4, Types.VARCHAR);
			}
			pstmt.setString(5, cellphone);
			pstmt.setString(6, voicemail);
			pstmt.setString(7, fileName);
			pstmt.setInt(8, installId);
			pstmt.setInt(9, peopleId);
			log.debug(installId + " Query PeopleDAO ---> updatePeople2 --->" + pstmt.toString() );
			log.info(installId + " Exiting PeopleDAO ---> updatePeople2");
			return pstmt.executeUpdate();
		
			
			
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : updatePeople2 "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			throw e;
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : updatePeople2 "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
	}


	@Override
	public int updatePeople3(int installId, String address, String address2,String city, String statprov, String zipcode, String country,
			int peopleId) throws Exception {
		log.info(installId + " Entering PeopleDAO ---> updatePeople3 --> peopleId ---> " + peopleId);
		Query query = null;
		query = (Query) getQueries().get("updatePeople3");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		String involeGoogleAPI = "N";
		Map<String, String> tenantPropsMap = DataAccessFactory.roamBusinessRuleMap.get(installId); 
        involeGoogleAPI = tenantPropsMap.get("INVOKE_GOOGLE_API");
		
		try {
            
            PeopleDTO oldMerchandiser = DataAccessFactory.instance().getPeopleDAO().getPeopleDetails(installId, peopleId);
            PeopleDTO newMerchandiser = new PeopleDTO();
            newMerchandiser.setAddress(address);
            newMerchandiser.setAddress2(address2);
            newMerchandiser.setCity(city);
            newMerchandiser.setState(statprov);
            newMerchandiser.setZipCode(zipcode);
            newMerchandiser.setCountry(country);
            
            Double latitude =0.0;
            Double longitude =0.0;
            
            try{
            boolean isLocationChanged = updateLatLong(con, installId, oldMerchandiser, newMerchandiser);
            if(isLocationChanged && "Y".equalsIgnoreCase(involeGoogleAPI)){
                List<AddressBean> addressList = GeocodingService.instance().getAddressByCompleteAddress(newMerchandiser.getAddress(), newMerchandiser.getAddress2(), newMerchandiser.getCity(),newMerchandiser.getState(),newMerchandiser.getZipCode(),newMerchandiser.getCountry(),installId);
                if(addressList != null && addressList.size() > 0)
                {
                    latitude = addressList.get(0).getLatitude();
                    longitude = addressList.get(0).getLongitude();
                }
            }          
            }catch(GeocodingServiceException e)
			{	
				e.printStackTrace();
				log.info(" GeocodingServiceException - Unable to calculate distance from google api - " + e.getMessage());
			}catch(Exception e)
			{	
				e.printStackTrace();
				log.info(" Exception - Unable to calculate distance from google api - " + e.getMessage());
			}
            

			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, address);
			pstmt.setString(2, address2);
			pstmt.setString(3, city);
			pstmt.setString(4, statprov);
			pstmt.setString(5, zipcode);
			pstmt.setString(6, country);
			pstmt.setDouble(7, latitude);
            pstmt.setDouble(8, longitude);
			pstmt.setInt(9, installId);
			pstmt.setInt(10, peopleId);
            
			log.debug(installId + " Query PeopleDAO ---> updatePeople3 --->" + pstmt.toString() );
			log.info(installId + " Exiting PeopleDAO ---> updatePeople3");
			return pstmt.executeUpdate();
		
			
			
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : updatePeople3 "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			throw e;
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : updatePeople3 "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
	}


	@Override
	public List<String> getStateList(int installId) throws DataAccessException 
	{
		log.info(installId + " Entering PeopleDAO ---> getStateList");
		Query query = (Query) getQueries().get("getStateList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		List<String> stateList = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				stateList.add(rs.getString(1)+DELIMITER+rs.getInt(2));
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getStateList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getStateList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> getStateList");
		return stateList;

	
	
	}


	@Override
	public List<String> getEmpTitle(int installId) throws DataAccessException 
	{
		log.info(installId + " Entering PeopleDAO ---> getEmpTitle");
		Query query = (Query) getQueries().get("getEmpTitle");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		List<String> stateList = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				stateList.add(rs.getString(1));
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getEmpTitle "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getEmpTitle "+e.getMessage() +" " + Calendar.getInstance().getTime());
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> getEmpTitle");
		return stateList;

	
	
	}


	@Override
	public List<String> getEmpCategory(int installId)throws DataAccessException 
	{
		log.info(installId + " Entering PeopleDAO ---> getEmpCategory");
		Query query = (Query) getQueries().get("getEmpCat");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		
		List<String> stateList = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			log.debug("Emp_Category: " + pstmt.toString());
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				stateList.add(rs.getString(1));
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getEmpCat "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getEmpCat "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> getEmpCategory");
		return stateList;

	
	
	}


	@Override
	public List<StoreListDTO> getStoreListForPeople(Integer peopleId,Integer tenantId, Connection con) throws DataAccessException 
	{
		log.info(tenantId + " Entering PeopleDAO ---> getStoreListForPeople --->  peopleId ---> " + peopleId);
		List<StoreListDTO> storeListDTOs = new ArrayList<StoreListDTO>();

		if (tenantId > 0 ) {			
			
			Query query = (Query) getQueries().get("getStoresAssignedToPeople");
			String sql = query.getQuery();
			
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			
			try {		
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, peopleId);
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
				log.info(tenantId + " Exiting PeopleDAO ---> getStoreListForPeople");
				return storeListDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getStoresAssignedToTerritory - Message - " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);				
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting PeopleDAO ---> getStoreListForPeople");
		return null;	
	
	}


	@Override
	public List<String> getCountryList(int installId) throws DataAccessException 
	{
		log.info(installId + " Entering PeopleDAO ---> getCountryList");
		Query query = (Query) getQueries().get("getCountryList");
		String sql = query.getQuery();
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<String> countryList = new ArrayList<String>();
		try {
			con = ConnectionManager.instance().getConnection();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, installId);
			rs = pstmt.executeQuery();
			while(rs.next())
			{
				countryList.add(rs.getString(1)+DELIMITER+rs.getInt(2));
			}
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : countryList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt,con);			
		}
		log.info(installId + " Exiting PeopleDAO ---> getCountryList");
		return countryList;
	}


	@Override
	public XSSFWorkbook downloadPeopleList(int installId, String firstName,String lastName, String distMngr, String territory, String status)
			throws DataAccessException {
		log.info(installId + " Entering PeopleDAO ---> downloadPeopleList ---> Name ---> " + firstName + " "+ lastName);
		Query query = (Query) getQueries().get("downloadPeopleList");
		String sql = query.getQuery();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection con = null;
		String sheetName = "PeopleList";
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		try {
			con = ConnectionManager.instance().getConnection();
			if(status!=null && !status.equals(""))
				sql = sql.replace(":status", "AND ASG_STATUS in ("+status+")");
			else
				sql = sql.replace(":status", "");
			if(distMngr != null && !distMngr.equals(""))
			{
				String replaceString = "and smm.id in ( "+
						                " select merchandiser_id "+
						                " from scea_mats_territory smt1 where smt1.parent_id = "+
						                " (select id from scea_mats_territory where merchandiser_id = "+distMngr+")) ";	
				sql = sql.replace(":distmngr", replaceString);
			}
			else
				sql = sql.replace(":distmngr", "");
			
			if(territory != null && territory.trim().length() > 0)
			{
				sql = sql.replace("&filter_condtition", " AND smt.name like '%"+territory+"%' ");
			}
			sql = sql.replace("&filter_condtition","");
			
			pstmt = con.prepareStatement(sql);
			//pstmt.setString(1, "%"+territory+"%");
			pstmt.setInt(1, installId);
			pstmt.setString(2, "%"+firstName+"%");
			pstmt.setString(3, "%"+lastName+"%");
			
			
			log.debug(" PeopleDAO ---> downloadPeopleList ---> Query ---> " + pstmt.toString());
			rs = pstmt.executeQuery();
			ResultSetMetaData  metaData;    // Define variable to hold meta data
			metaData = rs.getMetaData();  // Get meta data of result set     

			int columnsCount = metaData.getColumnCount();
			
	        //Create a blank sheet
	        XSSFSheet sheet = workbook.createSheet(sheetName);
	        int rownum = 0;
	        Row row = sheet.createRow(rownum++);
	        for(int i = 0; i<columnsCount ;i++)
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
	        log.info(installId + " Exiting PeopleDAO ---> downloadPeopleList");
	        return workbook;
	        
		} catch (Exception e) {
			log.error(installId+"Got Exception while executing query : getPeopleList "+e.getMessage() +" " + Calendar.getInstance().getTime() +" " + Calendar.getInstance().getTime(),e);
		}
		finally
		{
			try {
				ConnectionManager.instance().cleanUp(rs, pstmt,con);
			} catch (DataAccessException e) {
				log.error(installId+"Got Exception while closing the connection in : getPeopleList "+e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			}
		}
		log.info(installId + " Exiting PeopleDAO ---> downloadPeopleList");
		return workbook;
		
}

	@Override
	public String getPeopleListForFTP(int installId) throws DataAccessException {
		log.info(installId + " Entering PeopleDAO ---> getPeopleList ");
		Query query = (Query) getQueries().get("getPeopleListForFTP");
			String sql = query.getQuery();
			
			return sql;
	}

    public boolean updateLatLong(Connection con, int installId, PeopleDTO oldMerchandiser, PeopleDTO newMerchandiser) throws DataAccessException {
        log.info(installId + " Entering PeopleDAO ---> updateLatLong ");
        boolean isMerchandiserUpdated = false;
        
        if(oldMerchandiser.getAddress() == null ){
            isMerchandiserUpdated = true;            
        }
        if(oldMerchandiser.getAddress() != null && newMerchandiser.getAddress() != null && !oldMerchandiser.getAddress().equalsIgnoreCase(newMerchandiser.getAddress())){
            isMerchandiserUpdated = true;
        }
        /*if(oldMerchandiser.getAddress2() != null && newMerchandiser.getAddress2() != null && !oldMerchandiser.getAddress2().equalsIgnoreCase(newMerchandiser.getAddress2())){
            isMerchandiserUpdated = true;
        }*/
        if(oldMerchandiser.getCity() != null && newMerchandiser.getCity() != null && !oldMerchandiser.getCity().equalsIgnoreCase(newMerchandiser.getCity())){
            isMerchandiserUpdated = true;
        }
        if(oldMerchandiser.getState() != null && newMerchandiser.getState() != null && !oldMerchandiser.getState().equalsIgnoreCase(newMerchandiser.getState())){
            isMerchandiserUpdated = true;
        }
        if(oldMerchandiser.getZipCode() != null && newMerchandiser.getZipCode() != null && !oldMerchandiser.getZipCode().equalsIgnoreCase(newMerchandiser.getZipCode())){
            isMerchandiserUpdated = true;
        }
        if(oldMerchandiser.getCountry() != null && newMerchandiser.getCountry() != null && !oldMerchandiser.getCountry().equalsIgnoreCase(newMerchandiser.getCountry())){
            isMerchandiserUpdated = true;
        }
        return isMerchandiserUpdated;        
    }


    @Override
    public void insertGoogleAPIUsageTracking(String startLat, 
    		String startLong,String endLat,String endLong,String add1,String add2, 
    		String city,String state,String country, String zip,String category,int tenantId) throws DataAccessException {

		Connection con = null;

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {				

			con = ConnectionManager.instance().getConnection();
			
			Query query = (Query) getQueries().get("insertGoogleAPIUsage");
			String sql = query.getQuery();
			
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, startLat);
			pstmt.setString(2, startLong);
			pstmt.setString(3, endLat);
			pstmt.setString(4, endLong);
			pstmt.setString(5, add1);
			pstmt.setString(6, add2);
			pstmt.setString(7, city);
			pstmt.setString(8, state);
			pstmt.setString(9, country);
			pstmt.setString(10, zip);
			pstmt.setString(11, category);
			pstmt.setInt(12, tenantId);

			pstmt.executeUpdate();

		} catch (SQLException e) {
			log.error("Exception occured in cacheGeocodingAPIHit", e);
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);
		}
	}
}
	
	
