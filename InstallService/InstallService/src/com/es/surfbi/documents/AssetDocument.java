package com.es.surfbi.documents;

import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

import com.es.surfbi.enums.OptionalEnum;


/**
 * Created by vporeddy on 09-02-2016.
 */
public class AssetDocument extends BaseDocument {
 
	public String orgId;
    public String orgName;
    public String sourceAssetId;
    public String assetName;
    public String assetNumber;
    public String description;
    public String serialNumber;
    public String manufacturingDate;
    public String manufacturer;
    public String acquisitionDate;
    public Map<String, String> assetHierarchyView;
    public OptionalEnum underWarranty;
    public String lastMaintenanceDate;
    public String modelNumber;
    public String assetFinancialType;
    public String assetCategory1;
    public String assetCategory2;
    public String assetCategory;
    public String assetTag;
    public String make;
    public ArrayList<DimensionDTO> assetMeasurement;
    
    public String assetClass;
    public String parentAssetId;
    public String parentAssetName;
    public Boolean virtualAsset;

    public String building;
    public String floor;
    public String roomNo;

}
