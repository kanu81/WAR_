package com.es.surfbi.enums;

public enum AssetWorkType {
	
	PreventiveMaintenance("Preventive Maintenance"),
    CorrectiveMaintenance("Corrective Maintenance"),
    Breakdown("Break Down");
    private String mName;
    private AssetWorkType(String name) {
        this.mName = name;
    }
    public String getName() {
        return this.mName;
    }

    public String toString() {
        return this.mName;
    }
    
    public static AssetWorkType getEnum(String value) {
    	AssetWorkType assetWorkType = null;
		for (AssetWorkType type : AssetWorkType.values()) {
			if (type.mName != null && value.equalsIgnoreCase(type.mName))
				assetWorkType = type;
		}
		return assetWorkType;
	}

}
