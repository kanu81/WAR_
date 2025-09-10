package com.es.surfbi.dto;

import java.io.Serializable;

public class ProjectStatisticsDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int ScheduledToRun = 0;
	
	private int inProgress = 0;
	
	private int closed = 0;

	public int getScheduledToRun() {
		return ScheduledToRun;
	}

	public void setScheduledToRun(int scheduledToRun) {
		ScheduledToRun = scheduledToRun;
	}

	public int getInProgress() {
		return inProgress;
	}

	public void setInProgress(int inProgress) {
		this.inProgress = inProgress;
	}

	public int getClosed() {
		return closed;
	}

	public void setClosed(int closed) {
		this.closed = closed;
	}
	
	

}
