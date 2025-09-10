package com.es.surfbi.documents;

public class WorkOrderOpListComponentDocument extends BaseDocument implements Comparable<WorkOrderOpListComponentDocument>{
	public String workOrderId;
	public String opListId;
    public String opSeqNumber;
    public String opId;
    public String opDesc;
    public String chargeMaterial;
    public Double standardYield;
    public Double totalLaborHours;
    public Double totalEquipmentHours;
    public Double estimatedCompletionHours;
    public String instructions;
    public String orgLevel;
    public String orgValue;
    public String isPrimary;
    public Double nextOperationSeq;
    public String operationStatus;
    public String assignedCrewId;

    public String scheduledTravelStartDate;
    public String scheduledTravelEndDate;
    public String scheduledActivityStartDate;
    public String scheduledActivityEndDate;
    public String actualTravelStartDate;
    public String actualTravelEndDate;
    public String actualActivityStartDate;
    public String actualActivityEndDate;
    public String prevOperationId;
    public String isMandatory;
    public String isSkippable;
    public Long latitude;
    public Long longitude;
    public Double percentComplete;
    public String sourceWorkOrderId;
	@Override
	public int compareTo(WorkOrderOpListComponentDocument workOrderOpListComponentDocument) {
		int currentSeqNo = 0;
		int gotSeqNo = 0;
				try
		{
					currentSeqNo = Integer.parseInt(this.opSeqNumber);
					gotSeqNo = Integer.parseInt(workOrderOpListComponentDocument.opSeqNumber);
					if(currentSeqNo > gotSeqNo)
						return 1;
					else if(currentSeqNo < gotSeqNo)
						return -1;
					else 
						return 0;
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		return 0;
	}

}
