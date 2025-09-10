package com.es.surfbi.dto;

import java.io.Serializable;

public class MerchandiserDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int merchandiserId = 0;
	
	private String merchandiserName = null;

	public int getMerchandiserId() {
		return merchandiserId;
	}

	public void setMerchandiserId(int merchandiserId) {
		this.merchandiserId = merchandiserId;
	}

	public String getMerchandiserName() {
		return merchandiserName;
	}

	public void setMerchandiserName(String merchandiserName) {
		this.merchandiserName = merchandiserName;
	}

}
