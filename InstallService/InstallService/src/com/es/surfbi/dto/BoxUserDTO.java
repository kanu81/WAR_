package com.es.surfbi.dto;

import com.box.boxjavalibv2.dao.BoxUser;


public class BoxUserDTO
{
	public BoxUserDTO()
	{
		super();
	}
	
	public BoxUserDTO(BoxUser boxUser)
	{
		/*setAccessId(boxUser.getAccessId());
		setEmail(boxUser.getEmail());
		setLogin(boxUser.getLogin());
		setSpaceAmount(boxUser.getSpaceAmount());
		setSpaceUsed(boxUser.getSpaceUsed());
		setUserId(boxUser.getUserId());*/
	}
	
	private String authToken = null;

	public String getAuthToken()
	{
		return authToken;
	}

	public void setAuthToken(String authToken)
	{
		this.authToken = authToken;
	}
	
	@Override
	public String toString()
	{
		return super.toString()+" userEmail:";
	}
}
