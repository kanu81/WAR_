package com.es.surfbi.dto;

import java.io.Serializable;

public class RoleDTO implements Serializable {
	
	private static final long serialVersionUID = -7252273217519558937L;
	
	private Integer roleId = null;
	private String roleName = null;
	private String description = null;
	private String esd = null;
	private String eed = null;
	
	public RoleDTO(){
		
	}

	public String getEsd() {
		return esd;
	}

	public void setEsd(String esd) {
		this.esd = esd;
	}

	public String getEed() {
		return eed;
	}

	public void setEed(String eed) {
		this.eed = eed;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

	/**
	 * @return the roleId
	 */
	public Integer getRoleId() {
		return roleId;
	}

	/**
	 * @param roleId the roleId to set
	 */
	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	/**
	 * @return the roleName
	 */
	public String getRoleName() {
		return roleName;
	}

	/**
	 * @param roleName the roleName to set
	 */
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

}
