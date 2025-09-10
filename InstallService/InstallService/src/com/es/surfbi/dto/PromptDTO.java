package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.ArrayList;

public class PromptDTO implements Serializable{
	
	private static final long serialVersionUID = -169915620465157615L;
	
	private String promptId;
	private String promptName;
	private ArrayList<PromptColumnDTO> promptColumnDTOs;
	
	
	public String getPromptId() {
		return promptId;
	}
	public void setPromptId(String promptId) {
		this.promptId = promptId;
	}
	public String getPromptName() {
		return promptName;
	}
	public void setPromptName(String promptName) {
		this.promptName = promptName;
	}
	public ArrayList<PromptColumnDTO> getPromptColumnDTOs() {
		return promptColumnDTOs;
	}
	public void setPromptColumnDTOs(ArrayList<PromptColumnDTO> promptColumnDTOs) {
		this.promptColumnDTOs = promptColumnDTOs;
	}

}
