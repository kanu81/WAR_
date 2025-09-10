package com.es.surfbi.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.IExcelStatus;
import com.es.surfbi.dao.ITagDAO;
import com.es.surfbi.dto.ExcelStatusDTO;
import com.es.surfbi.dto.MerchantDTO;
import com.es.surfbi.dto.StatusDTO;
import com.es.surfbi.dto.StoreInfoDTO;
import com.es.surfbi.dto.TagDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;

import com.es.surfbi.util.ConnectionManager;


public class TagDAOImpl extends ABaseDAO implements ITagDAO {
	
	private static final Logger log = LoggerFactory.getLogger(TagDAOImpl.class.getName());
	
	protected static final String COL_TAG_ID = "TAG ID";
	protected static final String COL_TAG_NAME = "TAG NAME";
	protected static final String COL_DATE = "DATE";
	protected static final String COL_TAG_TYPE = "TAG TYPE";
    protected static final String COL_IS_VISIBLE = "IS VISIBLE";

	public TagDAOImpl() {
		
	}
	
	@Override
	public List<TagDTO> getTagTable(int tenantId,String tagType)throws DataAccessException 
	{
				
		log.info(tenantId + " Entering TagDAOImpl ---> getTagTable ");
		List<TagDTO> tagDTOs = new ArrayList<TagDTO>();

		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("getTagTable");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			Connection con = null;
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmt.setInt(1, tenantId);
				pstmt.setString(2, tagType);
				rs = pstmt.executeQuery();

				TagDTO tagDTO = null;
				while (rs.next()) 
				{
					tagDTO = new TagDTO();
					tagDTO.setTagId(Integer.parseInt(rs.getString(COL_TAG_ID)));
					tagDTO.setTagName(rs.getString(COL_TAG_NAME));
					tagDTO.setCreationDate(rs.getString(COL_DATE));
					tagDTO.setTagType(rs.getString(COL_TAG_TYPE));
                    tagDTO.setIsVisible(rs.getString(COL_IS_VISIBLE));
					tagDTOs.add(tagDTO);
				}
				log.info(tenantId + " Exiting TagDAOImpl ---> getTagTable ");
				return tagDTOs;

			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - getTagTable - "+" "+ e.getMessage() +" " + Calendar.getInstance().getTime(),e);
			} 
			finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting TagDAOImpl ---> getTagTable ");

		return null;	
	}
	
	@Override
	public void tagDelete(Connection con, String tagId,int tenantId) throws DataAccessException 
	{
		log.info(tenantId + " Entering TagDAOImpl ---> tagDelete ---> tagId ---> " + tagId);
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("deleteTag");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1, tagId);
				pstmt.setInt(2, tenantId);
				pstmt.executeUpdate();
			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - deleteTag " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
				e.printStackTrace();
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, null);
			}
		}
		log.info(tenantId + " Exiting TagDAOImpl ---> deleteTag");
	}
	
	@Override
    public int saveTag(String name, String date, int tenantId,String tagType, String isVisible)throws DataAccessException   
	{
		log.info(tenantId + " Entering TagDAOImpl ---> saveTag ---> tagName ---> "+ name);
		PreparedStatement pstmt = null;
		
		ResultSet rs = null;
		Connection con = ConnectionManager.instance().getConnection();;
		Query query = null;		
		int insertId = 0,genId = 0;
		int tagId = 0;
		query = (Query) getQueries().get("saveTag");		
		String sql = query.getQuery();
		sql = sql.replace("date","str_to_date (?, '%m/%d/%y')");
		Query queryId = (Query) getQueries().get("getTagId");
		String sqlQuery1 = queryId.getQuery();
		PreparedStatement pstmtId = null;
		ResultSet rsId = null;
		
		try {
			pstmtId = con.prepareStatement(sqlQuery1);
			pstmtId.setString(1,  name.toUpperCase());
			pstmtId.setInt(2, tenantId);
			pstmtId.setString(3, tagType);
			
			rsId = pstmtId.executeQuery();
			if(rsId.next())
			{
				tagId = rsId.getInt(1);
			}
			//If Tag does not exist then insert
		    if(tagId ==0){
			pstmt = con.prepareStatement(sql , PreparedStatement.RETURN_GENERATED_KEYS);
			pstmt.setString(1, name.toUpperCase());
			pstmt.setInt(3, tenantId);
			pstmt.setString(2,date);
			pstmt.setString(4, tagType);
            pstmt.setString(5, isVisible);
			insertId = pstmt.executeUpdate();
			if(insertId > 0)
			{
				rs = pstmt.getGeneratedKeys();
				if(rs.next())
				{
					genId = rs.getInt(1);
				}
			}
		    }
		} catch (SQLException e1) {
			e1.printStackTrace();
			log.error(tenantId+" Unable to execute the query - saveTag " + e1.getMessage() +" " + Calendar.getInstance().getTime(),e1);
		}
		finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, con);

		}
		log.info(tenantId + " Exiting TagDAOImpl ---> saveTag");
		return genId;
	}	
	
	@Override
	public int createTagInfoExcel(Map<String, List<TagDTO>> tagInfoMap, int tenantId) throws DataAccessException
	{
		log.info(tenantId + " Entering TagDAOImpl ---> createTagInfoExcel  ");
		if(tagInfoMap != null && tagInfoMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rs = null;	
			Query query = (Query) getQueries().get("saveTag");
			String sql = query.getQuery();
			sql = sql.replace("date","sysdate()");
			
			int tagId = 0;
			Query queryId = (Query) getQueries().get("getTagId");
			String sqlQuery1 = queryId.getQuery();
			PreparedStatement pstmtId = null;
			ResultSet rsId = null;
			
			try {
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);


				for(Entry<String, List<TagDTO>> entry : tagInfoMap.entrySet()) 
				{	
					for(TagDTO tagInfoDTO : entry.getValue())
					{					
						
						String key = entry.getKey();
						if(key != null){
							pstmtId = con.prepareStatement(sqlQuery1);
							pstmtId.setString(1,  key.toUpperCase());
							pstmtId.setInt(2, tenantId);
							pstmtId.setString(3, tagInfoDTO.getTagType());
                            pstmt.setString(4,"No");
							rsId = pstmtId.executeQuery();
							if(rsId.next())
							{
								tagId = rsId.getInt(1);
							}
							//If Tag does not exist then insert
						    if(tagId ==0){
							pstmt.setString(1, key);
							pstmt.setInt(2,tenantId);
							pstmt.setString(3, tagInfoDTO.getTagType());
							pstmt.addBatch();	
						    }
						}
					}
				}			
				pstmt.executeBatch();
				return 0;
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage(),e);
			} finally {
				ConnectionManager.instance().cleanUp(rs, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting TagDAOImpl ---> createTagInfoExcel  ");
		return 0;
	}
	
	@Override
	public int deleteTagInfoExcel(Map<String, List<TagDTO>> tagInfoMap, int tenantId) throws DataAccessException
	{
		log.info(tenantId + " Entering TagDAOImpl ---> deleteTagInfoExcel  ");
		int tagId= -1;
		if(tagInfoMap != null && tagInfoMap.size() > 0)
		{	
			Connection con = null;
			PreparedStatement pstmt = null;	
			PreparedStatement pstmdId = null;
			ResultSet rs = null;
			Query query = (Query) getQueries().get("deleteTag");
			Query querySId = (Query) getQueries().get("getTagId");
			String sql = query.getQuery();
			String sqlId = querySId.getQuery();
			try {				
				con = ConnectionManager.instance().getConnection();
				pstmt = con.prepareStatement(sql);
				pstmdId = con.prepareStatement(sqlId);
				for(Entry<String, List<TagDTO>> entry : tagInfoMap.entrySet()) 
				{	
					String key = entry.getKey();
					for(TagDTO tagInfoDTO : entry.getValue())
					{
						if(key != null){
							pstmdId.setString(1, key);
							pstmdId.setInt(2, tenantId);
							pstmdId.setString(3, tagInfoDTO.getTagType());
							rs = pstmdId.executeQuery();
							if(rs.next())
							{
								tagId = rs.getInt(1);
							}
						}
						if(tagId > 0)
						{
							pstmt.setInt(1,tagId);
							pstmt.setInt(2, tenantId);
							pstmt.addBatch();
						}

		      		}	
				 pstmt.executeBatch();				
				}
			} catch (SQLException e) {
				log.error("InstallId : " +tenantId +" - "+ Calendar.getInstance().getTime()+" Error - "+e.getMessage() ,e);
			} finally {
				ConnectionManager.instance().cleanUp(null, pstmt, con);
			}
		}
		log.info(tenantId + " Exiting TagDAOImpl ---> deleteTagInfoExcel  ");
		return 0;
	}
	
	@Override
    public void editTag(Connection con, String tagId,String tagName, int tenantId, String isVisible) throws DataAccessException  
	{
        log.info(tenantId + " Entering TagDAOImpl ---> editTag ---> tagName ---> "+ tagName+ " tagId ---> " + tagId+ " isVisible --> "+ isVisible);
		System.out.println("in editTag DAO " );
		if (tenantId > 0 ) {			

			Query query = (Query) getQueries().get("editTag");
			String sql = query.getQuery();
			PreparedStatement pstmt = null;
			try {				
				pstmt = con.prepareStatement(sql);
				pstmt.setString(1,tagName);
                pstmt.setString(2,isVisible);
                pstmt.setString(3, tagId);
                pstmt.setInt(4, tenantId);
				pstmt.executeUpdate();
			} catch (SQLException e) {
				log.error(tenantId+" Unable to execute the query - editTag " + e.getMessage() +" " + Calendar.getInstance().getTime(),e);		
			} 
			finally {
				ConnectionManager.instance().cleanUp(null, pstmt, null);
			}
		}

		log.info(tenantId + " Exiting TagDAOImpl ---> editTag");


	}
}
