package com.es.surfbi.util;

import com.es.surfbi.enums.StatusCode;

@SuppressWarnings("serial")
public class ESCloudException extends RuntimeException {

	private StatusCode mCode = StatusCode.SYSTEM_ERROR;

	public ESCloudException(String message) {
		super(message);
	}

	public ESCloudException(String message, StatusCode code) {
		super(message);
		mCode = code;
	}

	public ESCloudException(Throwable cause) {
		super(cause);
	}

	public ESCloudException(String message, Throwable cause) {
		super(message, cause);
	}

	public StatusCode getCode() {
		return mCode;
	}
	
	public ESCloudException(String errorCode, String messageA, String messageB, String messageC){
		super(Messages.getProperty(errorCode,messageA,messageB,messageC));
	}
	public ESCloudException(String errorCode, String messageA, String messageB, String messageC,StatusCode statusCode){
		super(Messages.getProperty(errorCode,messageA,messageB,messageC));
		mCode = statusCode;
	}
}
