package com.es.surfbi.dto;

import com.es.surfbi.dao.IBoxDAO;

public class BoxCollaborationDTO 
{
	private Long collaborationId = null;
	private int acceptedStatus = IBoxDAO.EXCEL_TEMPLATES_SHARE_FAIL;
	
	public Long getCollaborationId() 
	{
		return collaborationId;
	}
	public void setCollaborationId(Long collaborationId) 
	{
		this.collaborationId = collaborationId;
	}
	public int getAcceptedStatus() 
	{
		return acceptedStatus;
	}
	public void setAcceptedStatus(int acceptedStatus) 
	{
		this.acceptedStatus = acceptedStatus;
	}
	
	
}
