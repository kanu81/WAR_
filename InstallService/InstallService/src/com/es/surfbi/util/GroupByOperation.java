package com.es.surfbi.util;

import java.util.ArrayList;
import java.util.List;

public class GroupByOperation {

	private List<String> groupBy;
    private List<String> groupMethod;
    private List<String> groupColumn;
    private List<String> groupAlias;
    
    public List<String> getGroupMethod() {
        return groupMethod;
    }

    public void setGroupMethod(List<String> grouMethod) {
        this.groupMethod = grouMethod;
    }
    
    public void addGroupMethod(String groupMethod) {
    	if(this.groupMethod == null)
    		this.groupMethod = new ArrayList<>();
        this.groupMethod.add(groupMethod);
    }

    public List<String> getGroupColumn() {
        return groupColumn;
    }

    public void setGroupColumn(List<String> groupColumn) {
        this.groupColumn = groupColumn;
    }
    
    public void addGroupColumn(String groupColumn) {
    	if(this.groupColumn == null)
    		this.groupColumn = new ArrayList<>();
        this.groupColumn.add(groupColumn);
    }

    public List<String> getGroupAlias() {
        return groupAlias;
    }

    public void setGroupAlias(List<String> groupAlias) {
        this.groupAlias = groupAlias;
    }

    public void addGroupAlias(String groupAlias) {
    	if(this.groupAlias == null)
    		this.groupAlias= new ArrayList<>();
        this.groupAlias.add(groupAlias);
    }
    
    public List<String> getGroupBy() {
        return groupBy;
    }

    public void setGroupBy(List<String> groupBy) {
        this.groupBy = groupBy;
    }
    
    public void addGroupBy(String groupBy) {
    	if(this.groupBy == null)
    		this.groupBy= new ArrayList<>();
        this.groupBy.add(groupBy);
    }

    public Boolean validate(){ 
    	Boolean result = true;
    	if(groupBy == null || groupMethod == null || groupColumn == null || groupAlias == null || groupBy.size() < 1
    			|| groupMethod.size() < 1 
    			|| (groupMethod.size() != groupAlias.size())
    			|| (groupMethod.size() != groupColumn.size())
    			|| (groupColumn.size() != groupAlias.size()))
    		result = false;
    	
    	return result;
    }
}
