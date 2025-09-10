package com.es.surfbi.dao.impl;
import javax.json.JsonObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.es.surfbi.documents.CustomerDocument;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ESCloudException;
import com.es.surfbi.util.ResourceURLs;
import com.fcs.surfbi.generic.ws.client.dto.Config;

public class CustomerDAOImpl {
	private static final Logger	log	= LoggerFactory.getLogger(CustomerDAOImpl.class);
	public CustomerDocument getCustomer(String id, Config config) throws ESCloudException {
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
log.info( ">> getCustomer");
		CustomerDocument customerDoc = null;
		try {
			String customerResource = ResourceURLs.customer;
			if (customerResource != null) {
				customerResource = customerResource + "/" + id;
				JsonObject customerOuput = APICalling.callGETAPI(APIUrl + customerResource, tenantId, config.getToken());
				if (customerOuput != null) {
				customerDoc = (CustomerDocument) DocumentFactory.createClassObjectFromJson(customerOuput, CustomerDocument.class, tenantId);
				}
			}
		} catch (Exception e) {
log.error( "Exception occurred while getting the CustomerDetails: -" + id + " : " + e.getMessage());
			//throw new ESCloudException("Exception occurred while getting the CustomerDetails");
			e.printStackTrace();
		}
log.info( "<< getCustomer");
		return customerDoc;
	}
}
