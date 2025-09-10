package com.es.surfbi.dao;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

import com.es.surfbi.dto.StoreInfoDTO;
import com.es.surfbi.dto.TagDTO;
import com.es.surfbi.exception.DataAccessException;

public interface ITagDAO {

	public List<TagDTO> getTagTable(int tenantId, String tagType)throws DataAccessException;
	public void tagDelete(Connection con, String tagId,int tenantId)throws DataAccessException;
    public int saveTag(String name, String date, int tenantId, String tagType,String isVisible)throws DataAccessException;
	public int createTagInfoExcel(Map<String, List<TagDTO>> tagInfoMap,int tenantId) throws DataAccessException;
	public int deleteTagInfoExcel(Map<String, List<TagDTO>> tagInfoMap, int tenantId)throws DataAccessException;
    public void editTag(Connection con, String tagId,String tagName, int tenantId, String isVisible)throws DataAccessException;
}
