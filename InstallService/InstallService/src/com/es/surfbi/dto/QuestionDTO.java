package com.es.surfbi.dto;

import java.util.Set;

public class QuestionDTO {

	private String question= null;
	private String isMandatory = null;
	private String visiblity = null;
	private String parentQuestion = null;
	private String parentQuestionValue = null;
	private String placements = null;
	private String engaged = null;
	private String content = null;
	private String funded = null;
	private String trained = null;
	private String demos = null;
	private String items = null;
	private String share = null;
	private String responseType = null;
	private String lov = null;
	private String id = null;
	private int questionId = 0 ;
	private int optionId = 0;
	private int question_option_id;
	private String status = "old";
	private String platformId = null;
	private String productId = null;
	private String modelId = null;
	private String displayFeatureId = null;
	private String displayAreaId = null;
	private String itemId = null;
	private int questionOrder;
	private int oldQuestionId;
	private int isNewQuestion = 0;
	private int order;
	private String allowedImages = null;
	private String resolutionType = null ;
	private String operationName = null ;
	
	
	private String prodPlacements = null;
	private String popPlacements = null;
	private String popCount = null;
	private String refGraphics = null;
	private String refContent = null;
	private String partsReplaced = null;
	private String consumerEngaged = null;
	private String consumerDemoed = null;
	private String focalSigns = null;
	private String digitalDisp = null;
	private String prodGaming201 = null;
	private String preCards = null;
	private String sign = null;
	private String nreSignage = null;
	private String shipper = null;
	private String sreGraphic = null;
	private String awTakeOver = null;
	private String dvd = null;
	private String endGondola = null;
	private String relPoster = null;
	private String floorSign = null;
	private String postSec = null;
	private String countDisp = null;
	private String cashwrap = null;
	private String boxPlacement = null;
	private String boxCount = null;
	private String banner = null;
	private String lpHeader = null;
	private String lpProd = null;
	private String blades = null;
	private String shrouds = null;
	private String endGraphics = null;

	private String reportingTag = null;
	private String productTag = null;

	private String totemSigns = null;
	private String BPTP = null;
	private String PDQ = null;
	private String removals = null;
	private String PSNCards = null;
	private String windowDISP = null;
	private String MiscBranding = null;
	private String VRCase = null;
	private String fixtureInstall = null;

	
	public void setReportingTag(String reportingTag) {
		this.reportingTag = reportingTag;
	}
	public void setProductTag(String productTag) {
		this.productTag = productTag;
	}
	public String getQuestion() {
		return question;
	}
	public void setQuestion(String question) {
		this.question = question;
	}
	public String getIsMandatory() {
		return isMandatory;
	}
	public void setIsMandatory(String isMandatory) {
		this.isMandatory = isMandatory;
	}
	public String getVisiblity() {
		return visiblity;
	}
	public void setVisiblity(String visiblity) {
		this.visiblity = visiblity;
	}
	public String getParentQuestion() {
		return parentQuestion;
	}
	public void setParentQuestion(String parentQuestion) {
		this.parentQuestion = parentQuestion;
	}
	public String getParentQuestionValue() {
		return parentQuestionValue;
	}
	public void setParentQuestionValue(String parentQuestionValue) {
		this.parentQuestionValue = parentQuestionValue;
	}
	public String getPlacements() {
		return placements;
	}
	public void setPlacements(String placements) {
		this.placements = placements;
	}
	public String getEngaged() {
		return engaged;
	}
	public void setEngaged(String engaged) {
		this.engaged = engaged;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getFunded() {
		return funded;
	}
	public void setFunded(String funded) {
		this.funded = funded;
	}
	public String getTrained() {
		return trained;
	}
	public void setTrained(String trained) {
		this.trained = trained;
	}
	public String getDemos() {
		return demos;
	}
	public void setDemos(String demos) {
		this.demos = demos;
	}
	public String getItems() {
		return items;
	}
	public void setItems(String items) {
		this.items = items;
	}
	
	public String getResponseType() {
		return responseType;
	}
	public void setResponseType(String responseType) {
		this.responseType = responseType;
	}
	public String getLov() {
		return lov;
	}
	public void setLov(String lov) {
		this.lov = lov;
	}
			
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public int getQuestionId() {
		return questionId;
	}
	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}
	public int getOptionId() {
		return optionId;
	}
	public void setOptionId(int optionId) {
		this.optionId = optionId;
	}
	public int getQuestion_option_id() {
		return question_option_id;
	}
	public void setQuestion_option_id(int question_option_id) {
		this.question_option_id = question_option_id;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getPlatformId() {
		return platformId;
	}
	public void setPlatformId(String platformId) {
		this.platformId = platformId;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getModelId() {
		return modelId;
	}
	public void setModelId(String modelId) {
		this.modelId = modelId;
	}
	public String getDisplayFeatureId() {
		return displayFeatureId;
	}
	public void setDisplayFeatureId(String displayFeatureId) {
		this.displayFeatureId = displayFeatureId;
	}
	public String getDisplayAreaId() {
		return displayAreaId;
	}
	public void setDisplayAreaId(String displayAreaId) {
		this.displayAreaId = displayAreaId;
	}
	public String getItemId() {
		return itemId;
	}
	public void setItemId(String itemId) {
		this.itemId = itemId;
	}
	public int getQuestionOrder() {
		return questionOrder;
	}
	public void setQuestionOrder(int questionOrder) {
		this.questionOrder = questionOrder;
	}
	public int getOldQuestionId() {
		return oldQuestionId;
	}
	public void setOldQuestionId(int oldQuestionId) {
		this.oldQuestionId = oldQuestionId;
	}
	public int getIsNewQuestion() {
		return isNewQuestion;
	}
	public void setIsNewQuestion(int isNewQuestion) {
		this.isNewQuestion = isNewQuestion;
	}
	
	public int getOrder() {
		return order;
	}
	public void setOrder(int order) {
		this.order = order;
	}
	public String getShare() {
		return share;
	}
	public void setShare(String share) {
		this.share = share;
	}
	public String getProdPlacements() {
		return prodPlacements;
	}
	public void setProdPlacements(String prodPlacements) {
		this.prodPlacements = prodPlacements;
	}
	public String getPopPlacements() {
		return popPlacements;
	}
	public void setPopPlacements(String popPlacements) {
		this.popPlacements = popPlacements;
	}
	public String getPopCount() {
		return popCount;
	}
	public void setPopCount(String popCount) {
		this.popCount = popCount;
	}
	public String getRefGraphics() {
		return refGraphics;
	}
	public void setRefGraphics(String refGraphics) {
		this.refGraphics = refGraphics;
	}
	public String getRefContent() {
		return refContent;
	}
	public void setRefContent(String refContent) {
		this.refContent = refContent;
	}
	public String getPartsReplaced() {
		return partsReplaced;
	}
	public void setPartsReplaced(String partsReplaced) {
		this.partsReplaced = partsReplaced;
	}
	public String getConsumerEngaged() {
		return consumerEngaged;
	}
	public void setConsumerEngaged(String consumerEngaged) {
		this.consumerEngaged = consumerEngaged;
	}
	public String getConsumerDemoed() {
		return consumerDemoed;
	}
	public void setConsumerDemoed(String consumerDemoed) {
		this.consumerDemoed = consumerDemoed;
	}
	public String getFocalSigns() {
		return focalSigns;
	}
	public void setFocalSigns(String focalSigns) {
		this.focalSigns = focalSigns;
	}
	public String getDigitalDisp() {
		return digitalDisp;
	}
	public void setDigitalDisp(String digitalDisp) {
		this.digitalDisp = digitalDisp;
	}
	public String getProdGaming201() {
		return prodGaming201;
	}
	public void setProdGaming201(String prodGaming201) {
		this.prodGaming201 = prodGaming201;
	}
	public String getPreCards() {
		return preCards;
	}
	public void setPreCards(String preCards) {
		this.preCards = preCards;
	}
	public String getSign() {
		return sign;
	}
	public void setSign(String sign) {
		this.sign = sign;
	}
	public String getNreSignage() {
		return nreSignage;
	}
	public void setNreSignage(String nreSignage) {
		this.nreSignage = nreSignage;
	}
	public String getShipper() {
		return shipper;
	}
	public void setShipper(String shipper) {
		this.shipper = shipper;
	}
	public String getSreGraphic() {
		return sreGraphic;
	}
	public void setSreGraphic(String sreGraphic) {
		this.sreGraphic = sreGraphic;
	}
	public String getAwTakeOver() {
		return awTakeOver;
	}
	public void setAwTakeOver(String awTakeOver) {
		this.awTakeOver = awTakeOver;
	}
	public String getDvd() {
		return dvd;
	}
	public void setDvd(String dvd) {
		this.dvd = dvd;
	}
	public String getEndGondola() {
		return endGondola;
	}
	public void setEndGondola(String endGondola) {
		this.endGondola = endGondola;
	}
	public String getRelPoster() {
		return relPoster;
	}
	public void setRelPoster(String relPoster) {
		this.relPoster = relPoster;
	}
	public String getFloorSign() {
		return floorSign;
	}
	public void setFloorSign(String floorSign) {
		this.floorSign = floorSign;
	}
	public String getPostSec() {
		return postSec;
	}
	public void setPostSec(String postSec) {
		this.postSec = postSec;
	}
	public String getCountDisp() {
		return countDisp;
	}
	public void setCountDisp(String countDisp) {
		this.countDisp = countDisp;
	}
	public String getCashwrap() {
		return cashwrap;
	}
	public void setCashwrap(String cashwrap) {
		this.cashwrap = cashwrap;
	}
	public String getBoxPlacement() {
		return boxPlacement;
	}
	public void setBoxPlacement(String boxPlacement) {
		this.boxPlacement = boxPlacement;
	}
	public String getBoxCount() {
		return boxCount;
	}
	public void setBoxCount(String boxCount) {
		this.boxCount = boxCount;
	}
	public String getBanner() {
		return banner;
	}
	public void setBanner(String banner) {
		this.banner = banner;
	}
	public String getLpHeader() {
		return lpHeader;
	}
	public void setLpHeader(String lpHeader) {
		this.lpHeader = lpHeader;
	}
	public String getLpProd() {
		return lpProd;
	}
	public void setLpProd(String lpProd) {
		this.lpProd = lpProd;
	}
	public String getBlades() {
		return blades;
	}
	public void setBlades(String blades) {
		this.blades = blades;
	}
	public String getShrouds() {
		return shrouds;
	}
	public void setShrouds(String shrouds) {
		this.shrouds = shrouds;
	}
	public String getEndGraphics() {
		return endGraphics;
	}
	public void setEndGraphics(String endGraphics) {
		this.endGraphics = endGraphics;
	}
	public String getAllowedImages() {
		return allowedImages;
	}
	public String getReportingTag() {
		return reportingTag;
	}
	public String getProductTag() {
		return productTag;
	}
	public void setAllowedImages(String allowedImages) {
		this.allowedImages = allowedImages;
	}
	public String getResolutionType() {
		return resolutionType;
	}
	public void setResolutionType(String resolutionType) {
		this.resolutionType = resolutionType;
	}
	public String getOperationName() {
		return operationName;
	}
	public void setOperationName(String operationName) {
		this.operationName = operationName;
	}
	public String getTotemSigns() {
		return totemSigns;
	}
	public void setTotemSigns(String totemSigns) {
		this.totemSigns = totemSigns;
	}
	public String getBPTP() {
		return BPTP;
	}
	public void setBPTP(String bPTP) {
		BPTP = bPTP;
	}
	public String getPDQ() {
		return PDQ;
	}
	public void setPDQ(String pDQ) {
		PDQ = pDQ;
	}
	public String getRemovals() {
		return removals;
	}
	public void setRemovals(String removals) {
		this.removals = removals;
	}
	public String getPSNCards() {
		return PSNCards;
	}
	public void setPSNCards(String pSNCards) {
		PSNCards = pSNCards;
	}
	public String getWindowDISP() {
		return windowDISP;
	}
	public void setWindowDISP(String windowDISP) {
		this.windowDISP = windowDISP;
	}
	public String getMiscBranding() {
		return MiscBranding;
	}
	public void setMiscBranding(String miscBranding) {
		MiscBranding = miscBranding;
	}
	public String getVRCase() {
		return VRCase;
	}
	public void setVRCase(String vRCase) {
		VRCase = vRCase;
	}
	public String getFixtureInstall() {
		return fixtureInstall;
	}
	public void setFixtureInstall(String fixtureInstall) {
		this.fixtureInstall = fixtureInstall;
	}
	
	
}
