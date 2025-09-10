package com.es.surfbi.enums;

import java.util.ArrayList;
import java.util.Collections;

public enum EntityName {
	Meters("Meters"),
	UOMMaster("UOM Master"),
    Invoice ("Invoice"),
    PurchaseOrder ("Purchase Order"),
    WorkOrder ("WorkOrder"),
    GroupWorkOrder ("GroupWorkOrder"),
    MasterWorkOrder ("Master WorkOrder"),
    Quotation ("Operation"),
    Case ("Case"),
    AccountNumber ("Account Number"),
    Customer ("Customer"),
    User ("User"),
    Item ("Item"),
    Contact ("Contact"),
    MasterAddress ("Master Address"),
    Contract ("Service Contract"),
    CustomerSite ("Customer Site"),
    PurchaseOrderLine ("Purchase Order Line"),
    Project ("Project"),
    JournalEntry ("Journal Entry"),
    SaleOrder ("Sales Order"),
    Vendor ("Vendor"),
    SalesOrderLine ("Sales Order Line"),
    Vehicle ("Vehicle"),
    MaterialOrder ("Material Order"),
    MaterialOrderLine ("Material Order Line"),
    Locator ("Locator"),
    PickSlip ("Pick Slip"),
    Subinventory ("Subinventory"),
    PickSlipLine ("Pick Slip Line"),
    MaintenanceSchedule ("Maintenance Schedule"),
    MaintenanceScheduleLine ("Maintenance Schedule Line"),
    MaterialOrderLineSourcing ("Material Order Line Sourcing"),
    InventoryTransactionBatch ("Inventory Transaction Batch"),
    VendorEquipment ("Vendor Equipment"),
    VendorInsurance ("VendorInsurance"),
	InventoryTransaction ("InventoryTransaction"),
	Asset("Asset"),
    Bid ("Bid"),
    BidLine ("Bid Line"),
    BidInvite ("Bid Invite"),
    BidInviteLine ("Bid Invite Line"),
    BidDocument ("Bid Document"),
    VendorAgreement("Vendor Agreement"),
    VendorAgreementLine("Vendor Agreement Line"),
    PayableInvoice ("Payable Invoice"),
    PayableInvoiceLine ("Payable Invoice Line"),
    CustomerPremise ("Customer Premise"),
    FileUpload("File Upload"),
    TimeCard("Time Card"),
    AssetInstallBase("Asset InstallBase"),
    AssetMeter("Asset Meter"),
    Inventory("Inventory"),
    GLInterface("GLInterface"),
    InvoiceLine("Invoice Line"),
    ContractLine("Contract Line"),
    PriceListHeader("PriceListHeader"),
    PriceListLine("Price List Line"),
    Survey("Survey"),
    SurveyResponses("SurveyResponses"),
    SurveyQuestion("Survey Question"),
    BillOfMaterials("BillOfMaterials"),
    BOMComponent("BOMComponent"),
    NotificationEvent("NotificationEvent"),
    Notification("Notification"),
    NotificationEventInstance("NotificationEventInstance"),
    NotificationEventSubscription("NotificationEventSubscription"),
    ServicePoint("Service Point"),
    ServiceCycles("Service Cycles"),
    ServiceRoutes("Service Routes"),
    Organization("Organization"),
    WorkOrderBatch("WorkOrderBatch"),
    WorkPlan("WorkPlan"),
    WorkPlanInstructions("Work Plan Instructions"),
    WorkOrderOutboundStaging("WorkOrderOutboundStaging"),
    PhysicalInventory("Physical Inventory"),
    PhysicalInventoryLine("Physical Inventory Line"),
    AssetOpeningTransaction("Asset Opening Transaction"),
    AssetTransaction("Asset Transaction"),
    AssetNotes("Asset Notes"),
    AssetWarranty("Asset Warranty"),
    AssetTransactionBatch("Asset Transaction Batch"),
    AssetTransactionBatchLine("Asset Transaction Batch Line"),
    Meter("Meter"),
    WorkPlanEstimates("Work Plan Estimates"),
    WorkOrderEstimates("WorkOrder Estimates"),
    WorkOrderInstructions("WorkOrder Instructions"),
    WorkFlowRule("Work Flow Rule"),
    AssetGroup("Asset Group"),
    PurchaseOrderTransaction("Purchase Order Transaction"),
    PurchaseOrderBatchTransaction("Purchase Order Batch Transaction"),
    WeatherEvent("Weather Event"),
    EntityExcelUploadBatchSequence("Entity ExcelUpload Batch Sequence"),
    WeatherEventReading("Weather Event Reading"),
    LocationHierarchy("Location Hierarchy"),
    WorkExecutionPlan("Work Execution Plan"),
    WorkExecutionPlanLine("Work Execution Plan Line"),
    WorkAllocation("Work Allocation"),
    RuleSet("Rule Set"),
    Rule("Rule"),
    RuleCondition("Rule Condition"),
    WorkOrderTransaction("Work Order Transaction"),
    ActivityType("Activity Type"),
    SalesOrderLineEstimates("SalesOrder Line Estimates"),
    ContractLineEstimates("Contract Line Estimates"),
    ProcessorFileName("Processor File Name"),
    AssetMeters("Asset Meters"),
    AssetGroupLine("AssetGroupLine"),
    AssetCostRegister("Asset Cost Register"),
    CrewUpload("Crew"),
    WorkOrderDetails("Work Order Details");

	
	private final String mName;

    private EntityName(String name) {
        this.mName = name;
    }
    
    public String getName() {
		return this.mName;
	}

    public static EntityName getValue(String name) throws IllegalArgumentException {
        EntityName value = null;

        for (EntityName entity : EntityName.values()) {
            if (entity.mName.equalsIgnoreCase(name)) {
                value = entity;
                break;
            }
        }
        if (value != null)
            return value;
        else
            throw new IllegalArgumentException("Unknown enum value :" + name);

    }

    public static EntityName getEnum(String value) {
   
    	
    	EntityName codeSetupType = null;
		for (EntityName type : EntityName.values()) {
			if (type.mName != null && value.equalsIgnoreCase(type.mName))
				codeSetupType = type;
		}
		return codeSetupType;
	}
    
    public static String getEnumVal(String value) {
   
    	for (int i = 0; i < EntityName.values().length; i++) {
            if (value.equals(EntityName.values()[i].mName))
                return EntityName.values()[i].name();
        }
		return null;
	}
    
    @Override
    public String toString() {
        return this.mName;
    }
    
    public static EntityName[] getSortedValues(){ 
		int n = EntityName.values().length;
		EntityName[] codetypes = new EntityName[n];
		ArrayList<String> list = new ArrayList<String>();
		for (CodeSetupType type : CodeSetupType.values()) {
			list.add(type.getName());
		}
		Collections.sort(list, String.CASE_INSENSITIVE_ORDER);
		for (int i = 0; i < list.size(); i++) {
			codetypes[i] = EntityName.getEnum(list.get(i));
		}
		return codetypes;
	}

}
