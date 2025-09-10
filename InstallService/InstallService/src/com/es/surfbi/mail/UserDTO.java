package com.es.surfbi.mail;



import java.io.Serializable;

public class UserDTO implements Serializable {
	

	

		private static final long serialVersionUID = 6635696135437785834L;

		private int userId;
		private String firstName = null;
		private String lastName = null;
		private String userName = null;
		private String installId = null;
		private String message = null;
		private String success = null;
		private String firstTimeLogin = null;
		private String upgrade = null;
		private String roleId = null;	
		private String androidLoc = null;
		private String authType = null;
		private String changePassword = "N";
		private String companyName = null;
		private String eed = null;
		private String esd = null;
		private String email_id = null;
		private String phoneNumber = null;
		private String status = null;
		private String tenantName = null;
		private String unAcceptedLicFiles = null;
		private String url = null;
		private String userType = null;
		private String errorCode = null;
		private String session_id = null;
		private String show_changePassword	= "N";
		private String cookie=null;
		private String showAlertOnFormCancel=null;
		private String alertMessageForFormCancel=null;
		private String appHelpHTML=null;
		private String menu_Type=null;
		private String isHeartBeatEnabled = "N";
		private String isPersonalizationEnabled = "N";
		private String heartBeatInterval = null;
		private String apitokenId=null;
		private String estokenId=null;
		private String token=null;
		private int tenantId;
		private String fsmApitokenId=null;
		private String externalTenant=null;
		private String fsmApiUrl=null;
		private String currentLat=null;
		private String currentLong=null;
		private String isTwoFactorAuthEnabled = null;
		private String expiryTime = null;
		private String aiWelcomeMsg = null;
		private String noOfDayaToRemember = null;
		
		
		
		public String getIsPersonalizationEnabled() {
			return isPersonalizationEnabled;
		}
		public void setIsPersonalizationEnabled(String isPersonalizationEnabled) {
			this.isPersonalizationEnabled = isPersonalizationEnabled;
		}
		public String getNoOfDayaToRemember() {
			return noOfDayaToRemember;
		}
		public void setNoOfDayaToRemember(String noOfDayaToRemember) {
			this.noOfDayaToRemember = noOfDayaToRemember;
		}
		public String getCurrentLat() {
			return currentLat;
		}
		public void setCurrentLat(String currentLat) {
			this.currentLat = currentLat;
		}
		public String getCurrentLong() {
			return currentLong;
		}
		public void setCurrentLong(String currentLong) {
			this.currentLong = currentLong;
		}

		public String getFsmApiUrl() {
			return fsmApiUrl;
		}
		public void setFsmApiUrl(String fsmApiUrl) {
			this.fsmApiUrl = fsmApiUrl;
		}
		public String getIsHeartBeatEnabled(){
			return isHeartBeatEnabled;
		}
		public void setIsHeartBeatEnabled(String isHeartBeatEnabled){
			this.isHeartBeatEnabled = isHeartBeatEnabled;
		}
		
		
		public String getHeartBeatInterval(){
			return heartBeatInterval;
		}
		public void setHeartBeatInterval(String heartBeatInterval){
			this.heartBeatInterval = heartBeatInterval;
		}
		
		public String getCookie() {
			return cookie;
		}

		public void setCookie(String cookie) {
			this.cookie = cookie;
		}

		public UserDTO() {

		}
		
		public String getAndroidLoc() {
			return androidLoc;
		}

		public void setAndroidLoc(String androidLoc) {
			this.androidLoc = androidLoc;
		}

		public String getAuthType() {
			return authType;
		}

		public void setAuthType(String authType) {
			this.authType = authType;
		}

		public String getCompanyName() {
			return companyName;
		}

		public void setCompanyName(String companyName) {
			this.companyName = companyName;
		}

		public String getEed() {
			return eed;
		}

		public void setEed(String eed) {
			this.eed = eed;
		}

		public String getEsd() {
			return esd;
		}

		public void setEsd(String esd) {
			this.esd = esd;
		}

		public String getEmail_id() {
			return email_id;
		}

		public void setEmail_id(String email_id) {
			this.email_id = email_id;
		}

		public String getPhoneNumber() {
			return phoneNumber;
		}

		public void setPhoneNumber(String phoneNumber) {
			this.phoneNumber = phoneNumber;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getTenantName() {
			return tenantName;
		}

		public void setTenantName(String tenantName) {
			this.tenantName = tenantName;
		}

		public String getUnAcceptedLicFiles() {
			return unAcceptedLicFiles;
		}

		public void setUnAcceptedLicFiles(String unAcceptedLicFiles) {
			this.unAcceptedLicFiles = unAcceptedLicFiles;
		}

		public String getUrl() {
			return url;
		}

		public void setUrl(String url) {
			this.url = url;
		}

		public String getUserType() {
			return userType;
		}

		public void setUserType(String userType) {
			this.userType = userType;
		}

		public String getErrorCode() {
			return errorCode;
		}

		public void setErrorCode(String errorCode) {
			this.errorCode = errorCode;
		}

		public int getUserId() {
			return userId;
		}

		public void setUserId(int userId) {
			this.userId = userId;
		}

		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
		}

		public String getRoleId() {
			return roleId;
		}

		public void setRoleId(String roleId) {
			this.roleId = roleId;
		}
		
		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public String getSuccess() {
			return success;
		}

		public void setSuccess(String success) {
			this.success = success;
		}

		public String getFirstTimeLogin() {
			return firstTimeLogin;
		}

		public void setFirstTimeLogin(String firstTimeLogin) {
			this.firstTimeLogin = firstTimeLogin;
		}

		public String getUpgrade() {
			return upgrade;
		}

		public void setUpgrade(String upgrade) {
			this.upgrade = upgrade;
		}

		public String getInstallId() {
			return installId;
		}

		public void setInstallId(String installId) {
			this.installId = installId;
		}

		private String password = null;

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getUserName() {
			return userName;
		}

		public void setUserName(String userName) {
			this.userName = userName;
		}
		
		public String getSession_id() {
			return session_id;
		}

		public void setSession_id(String session_id) {
			this.session_id = session_id;
		}

		public String getShow_changePassword() {
			return show_changePassword;
		}

		public void setShow_changePassword(String show_changePassword) {
			//System.out.println("************** Show Change Password : " + show_changePassword);
			this.show_changePassword = show_changePassword;
		}

		public String getChangePassword() {
			return changePassword;
		}

		public void setChangePassword(String changePassword) {
			this.changePassword = changePassword;
		}

		/**
		 * @return the showAlertOnFormCancel
		 */
		public String getShowAlertOnFormCancel() {
			return showAlertOnFormCancel;
		}

		/**
		 * @param showAlertOnFormCancel the showAlertOnFormCancel to set
		 */
		public void setShowAlertOnFormCancel(String showAlertOnFormCancel) {
			this.showAlertOnFormCancel = showAlertOnFormCancel;
		}

		/**
		 * @return the alertMessageForFormCancel
		 */
		public String getAlertMessageForFormCancel() {
			return alertMessageForFormCancel;
		}

		/**
		 * @param alertMessageForFormCancel the alertMessageForFormCancel to set
		 */
		public void setAlertMessageForFormCancel(String alertMessageForFormCancel) {
			this.alertMessageForFormCancel = alertMessageForFormCancel;
		}
		/**
		 * @return the apphelp
		 */
		public String getAppHelpHTML() {
			return appHelpHTML;
		}
		/**
		 * @param apphelp to set
		 */
		public void setAppHelpHTML(String appHelpHTML){
			this.appHelpHTML = appHelpHTML;
		}
		
		public String getMenu_Type() {
			return menu_Type;
		}

		public void setMenu_Type(String menu_Type) {
			this.menu_Type = menu_Type;
		}
		
		public String getApitokenId() {
			return apitokenId;
		}
		/**
		 * @param apphelp to set
		 */
		public void setApitokenId(String apitokenId){
			this.apitokenId = apitokenId;
		}
		
		public String getEstokenId() {
			return estokenId;
		}
		/**
		 * @param apphelp to set
		 */
		public void setEstokenId(String estokenId){
			this.estokenId = estokenId;
		}
		
		/*public String getToken() {
			return token;
		}
		*//**
		 * @param apphelp to set
		 *//*
		public void setToken(String token){
			this.token = token;
		}*/
		public int getTenantId() {
			return tenantId;
		}
		/**
		 * @param apphelp to set
		 */
		public void setTenantId(int tenantId){
			this.tenantId = tenantId;
		}
		//External Tenant Id
		public String getExtTenantId() {
			return externalTenant;
		}
		/**
		 * @param apphelp to set
		 */
		public void setExtTenantId(String externalTenant){
			this.externalTenant = externalTenant;
		}
		
		
		public String getIsTwoFactorAuthEnabled() {
			return isTwoFactorAuthEnabled;
		}
		public void setIsTwoFactorAuthEnabled(String isTwoFactorAuthEnabled) {
			this.isTwoFactorAuthEnabled = isTwoFactorAuthEnabled;
		}
		public String getExpiryTime() {
			return expiryTime;
		}
		public void setExpiryTime(String expiryTime) {
			this.expiryTime = expiryTime;
		}
		public String getAiWelcomeMsg() {
			return aiWelcomeMsg;
		}
		public void setAiWelcomeMsg(String aiWelcomeMsg) {
			this.aiWelcomeMsg = aiWelcomeMsg;
		}
		@Override
		public String toString() {
			return "UserDTO [userId=" + userId + ", firstName=" + firstName + ", lastName=" + lastName + ", userName="
					+ userName + ", installId=" + installId + ", message=" + message + ", success=" + success
					+ ", firstTimeLogin=" + firstTimeLogin + ", upgrade=" + upgrade + ", roleId=" + roleId
					+ ", androidLoc=" + androidLoc + ", authType=" + authType + ", changePassword=" + changePassword
					+ ", companyName=" + companyName + ", eed=" + eed + ", esd=" + esd + ", email_id=" + email_id
					+ ", phoneNumber=" + phoneNumber + ", status=" + status + ", tenantName=" + tenantName
					+ ", unAcceptedLicFiles=" + unAcceptedLicFiles + ", url=" + url + ", userType=" + userType
					+ ", errorCode=" + errorCode + ", session_id=" + session_id + ", show_changePassword="
					+ show_changePassword + ", cookie=" + cookie + ", showAlertOnFormCancel=" + showAlertOnFormCancel
					+ ", alertMessageForFormCancel=" + alertMessageForFormCancel + ", appHelpHTML=" + appHelpHTML
					+ ", menu_Type=" + menu_Type + ", isHeartBeatEnabled=" + isHeartBeatEnabled
					+ ", isPersonalizationEnabled=" + isPersonalizationEnabled + ", heartBeatInterval="
					+ heartBeatInterval + ", apitokenId=" + apitokenId + ", estokenId=" + estokenId + ", token="
				    + ", tenantId=" + tenantId + ", fsmApitokenId=" + fsmApitokenId + ", externalTenant="
					+ externalTenant + ", fsmApiUrl=" + fsmApiUrl + ", currentLat=" + currentLat + ", currentLong="
					+ currentLong + ", isTwoFactorAuthEnabled=" + isTwoFactorAuthEnabled + ", expiryTime=" + expiryTime
					+ ", aiWelcomeMsg=" + aiWelcomeMsg + ", noOfDayaToRemember=" + noOfDayaToRemember + ", password="
					+ password + "]";
		}
		public String getToken() {
			return token;
		}
		public void setToken(String token) {
			this.token = token;
		}
		
		
		
	}


