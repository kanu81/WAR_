package com.es.surfbi.dao.impl;

import com.es.surfbi.documents.AssetDocument;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ESCloudException;
import com.es.surfbi.util.ResourceURLs;
import com.fcs.surfbi.generic.ws.client.dto.Config;

import javax.json.JsonObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class AssetDAOImpl {
	private static final Logger	log	= LoggerFactory.getLogger(AssetDAOImpl.class);
	public AssetDocument getAssetById(String id, Config config) throws ESCloudException {
		String APIUrl = config.getUrl();
		String tenantId = "" + config.getTenantId();
log.info( ">> getAssetById");
		AssetDocument asset = null;
		try {
			String assetResource = ResourceURLs.asset;
			if (assetResource != null) {
				assetResource = assetResource + "/" + id;
				JsonObject assetOutput = APICalling.callGETAPI(APIUrl + assetResource, tenantId, config.getToken());
				asset = (AssetDocument) DocumentFactory.createClassObjectFromJson(assetOutput, AssetDocument.class, tenantId);
			}
		} catch (Exception e) {
log.error( "Exception occurred while getting the asset: -" + id + " : " + e.getMessage());
			throw new ESCloudException("Exception occurred while getting the asset");
		}
log.info( "<< asset");
		return asset;
	}
}
