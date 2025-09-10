package com.es.surfbi.documents;

import java.util.ArrayList;
import java.util.Date;

import com.es.surfbi.enums.ItemType;



public class ItemDocument extends BaseDocument {

	public Integer reOrderQuantity;
	public String sourceItemId;
	public String itemName;
	public String itemCode;
	public String description;
	public String itemUOM;
	public String UPC;
	public ItemType itemType;
	public ItemType itemSubType;
	public String status;
	public String assetCategory;
	public String itemCategory;
	public String hazCategory;
	public String serialNumber;
	public String primaryUnitOfMeasure;
	public String commissionedDate;
	public String expiryDate;
	public String orgId;
	public String orgName;
	public Boolean serialNumberControl;
	public String manufacturingDate;
	public String manufacturer;
	public Double itemUnitCost;
	public Double overheadCost;
	public String defaultMaterialAccount;
	public String defaultResourceAccount;
	public String defaultOverheadAccount;
	public String defaultVendorId;
	public Double minimumQty;
	public Double maximumQty;
	public Double reorderQty;
	public String notes;
	public String costMethod;
	public Boolean isPurchaseItem;
	public Boolean isInventoryItem;
	public Boolean isSalesItem;
	public Boolean isExpenseItem;
	public String taxable;
	public String isHazardous;
	public String isLotControlled;
	public String isSerialControlled;
	public String itemStatus;
	public Double shipWeight;

	public String incomeGLAccount;
	public String COGSGLAccount;
	public String inventoryGLAccount;
	public String defaultVendorName;
	public String deferredRevenueGLAccount;
	public String jobCostGLAccount;
	public String expenseGLAccount;
	public String inventoryAdjGLAccount;
	public String PODescription;
	public String basePrice;
	public String SubstituteItemId;
	public String SubstituteItemName;
	public String subInventoryType;
	public String subInventoryTypeId;
	public String subInventoryTypeName;
	public Date lastMinQtyUpdateDate;
	public Integer procurementLeadTime;
	public Long bufferStock;
	public String userDefinedAccount;
	public Boolean enableForAutoReplenishment;
	public String model;
	public String calibrationCompany;
	public String calibrationDate;
	public String ratePerHour;
}
