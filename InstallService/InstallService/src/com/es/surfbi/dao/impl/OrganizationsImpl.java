package com.es.surfbi.dao.impl;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.json.JsonArray;
import javax.json.JsonObject;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;




import com.es.surfbi.documents.OrganizationDocument;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ESCloudException;
import com.es.surfbi.util.JDBCUtil;
import com.es.surfbi.util.ResourceURLs;
import com.es.surfbi.util.SQLQueryConstants;
import com.es.surfbi.util.SurfBIUtil;
import com.fcs.surfbi.generic.ws.client.dto.Config;

public class OrganizationsImpl {
	private static final Logger mLogger = LoggerFactory.getLogger(OrganizationsImpl.class);
	public OrganizationDocument getOrg(String id, Config config) {
        String APIUrl = config.getUrl();
        String tenantId = "" + config.getTenantId();
        mLogger.info( ">> getOrg");
        OrganizationDocument organizationDocument = null;
        try {
            String organizationResource = ResourceURLs.organizations;
            if (organizationResource != null) {
                organizationResource = organizationResource + "/" + id;
                JsonObject organizationOutput = APICalling.callGETAPI(APIUrl + organizationResource, tenantId, config.getToken());
                organizationDocument = (OrganizationDocument) DocumentFactory.createClassObjectFromJson(organizationOutput, OrganizationDocument.class, tenantId);
            }
        } catch (Exception e) {
        	mLogger.error( "Exception occurred while getting the organization: -" + id + " : " + e.getMessage());
        }
        mLogger.info( "<< getOrg");
        return organizationDocument;
    }
	
	public Map<String, OrganizationDocument> getOrgs(List<String> orgIds, Config config) {
		Map<String, OrganizationDocument> orgs = new HashMap<String, OrganizationDocument>();

		try {
			if (orgIds != null && orgIds.size() > 0) {
				//OrganizationDocument org = null;
				String resource = ResourceURLs.organizations;
				if (resource != null) {
					Map<String, String> filters = new HashMap<String, String>();
					filters.put("id", getCommaSepIds(orgIds));
					List<String> projection = new ArrayList<String>();
					projection.add("id");
					projection.add("orgName");
					projection.add("orgType");
					String queryParam = DocumentFactory.getQueryParamFromMap(filters, null, projection,
							config);
					if (queryParam != null && !queryParam.equals("")) {
						resource = resource + "?query=" + URLEncoder.encode(queryParam,"utf-8");
					}
					JsonObject crewOuput = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "", config.getToken());

					JsonArray list = (JsonArray) crewOuput.get("list");
					JsonObject resourceJson = null;
                    List<OrganizationDocument> orgDocs = new ArrayList<>();
                    if(list !=null && list.size() >0){
                        orgDocs = (List<OrganizationDocument>) DocumentFactory.createListOfClassObjectFromJson(list,OrganizationDocument.class,config.getTenantId()+"");
                    }
                    
                    for(OrganizationDocument org : orgDocs){
                        orgs.put(org.getId(), org);
                    }
                    //object conversion violation
					/*for (int i = 0; i < list.size(); i++) {
						resourceJson = (JsonObject) list.get(i);
						org = (OrganizationDocument) DocumentFactory.createClassObjectFromJson(resourceJson,
								OrganizationDocument.class, config.getTenantId() + "");
						orgs.put(org.getId(), org);
					}*/
				}
			}
		} catch (Exception e) {

			throw new ESCloudException("Exception occurred while getting the orgs");
		}

		return orgs;
	}
	
	private String getCommaSepIds(List<String> ids) {
		String commaSepIds = null;
		if (ids != null) {
			for (String id : ids) {
				if (commaSepIds == null)
					commaSepIds = id;
				else
					commaSepIds += ":`:" + id;
			}
		}
		return commaSepIds;
	}
	
	public List<OrganizationDocument> getOrgs(Map<String, String> filters, Config config){
		List<OrganizationDocument> orgs = new ArrayList<OrganizationDocument>();

		try{
			if(filters.containsKey("value"))
			{
				filters.put("orgName", filters.remove("value"));
			}
			String region = null;
			if(filters.get("region")!=null && !filters.get("region").isEmpty()) {
				region = filters.remove("region");
			}
			
			String zone = null;
			if(region !=null) {
				zone = getZoneFromRegion(region,config);
			}

			if(zone !=null && !zone.isEmpty()) {
				filters.put("orgName", zone);
			}
			if(region!=null && (zone==null || zone=="" || zone.isEmpty())){
				orgs = null;
				return orgs;
			}
			HashMap<String, String> inputParams	=	new HashMap<String, String>();
			inputParams.putAll(filters);
			inputParams.put("status", "active");
			String orgResource = ResourceURLs.organizations;
			if(orgResource != null){
				List<String> projection = new ArrayList<String>();
				projection.add("orgName");
				projection.add("orgSourceCode");
				projection.add("active");
				projection.add("location");
				projection.add("locationId");
				projection.add("contactName");
				projection.add("contactId");
				projection.add("levelCode");
				projection.add("backDatedTransactionEnabled");
				Map<String, String> sortBy = new HashMap<String, String>();
				sortBy.put("orgName", "DESC_ORDER");
				String queryParam = DocumentFactory.getQueryParamFromMap(inputParams, sortBy, projection,config);
				if(queryParam != null && !queryParam.equals("")){
					orgResource = orgResource + "?query="+URLEncoder.encode(queryParam, "utf-8");
				}
				
				JsonObject orgoutput = APICalling.callGETAPI(config.getUrl()+orgResource, config.getTenantId()+"", config.getToken());
				JsonArray jsonArray = null;
				if(orgoutput != null && orgoutput.containsKey("list")){
					jsonArray = (JsonArray) orgoutput.get("list");
					orgs = (List<OrganizationDocument>) DocumentFactory.createListOfClassObjectFromJson(jsonArray, 
							OrganizationDocument.class, config.getTenantId()+"");
				}
				/*JsonArray list = (JsonArray) orgoutput.get("list");
				JsonObject resourceJson =  null;
				for (int i = 0; i < list.size(); i++) {
					resourceJson = (JsonObject)list.get(i);
					org = (OrganizationDocument) DocumentFactory.createClassObjectFromJson(resourceJson, OrganizationDocument.class, config.getTenantId()+"");
					orgs.add(org);
				}*/	
				
			}			
		}catch (Exception e) {

			throw new ESCloudException("Exception occurred while getting the Orgs");
		}

		return orgs;
	}
	private String getZoneFromRegion(String region, Config config) {

		
					Connection con = null;
					PreparedStatement pstmt = null;
					ResultSet resultSet= null;
					String zone = null;
					try {
						/* pwd encrypt change*/
						/*con = com.es.platform.common.util.ConnectionManager.instance().getConnection(config.getAttribute2(), config.getAttribute3(), 
								SurfBIUtil.decrypt(config.getAttribute4()));*/
						
						 con = JDBCUtil.getConnection("mysql", config.getAttribute2(), config.getAttribute3(), 
								SurfBIUtil.decrypt(config.getAttribute4()), config.getTenantId());

						String sql = SQLQueryConstants.GET_ZONE_REGION;
						pstmt = con.prepareStatement(sql);
						pstmt.setString(1, region);
						pstmt.setInt(2, config.getTenantId());
	

						resultSet = pstmt.executeQuery();
						
						if(resultSet.next()){
							zone= resultSet.getString("zone");
						}
						// stmt.execute();
					} catch (Exception se) {
						se.printStackTrace();
					} finally {
						try {
							com.es.surfbi.util.ConnectionManager.instance().cleanUp(null, pstmt, con);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
		
					return zone;
				
				}
}
