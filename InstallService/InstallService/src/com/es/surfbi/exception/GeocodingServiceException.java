package com.es.surfbi.exception;


public class GeocodingServiceException extends Exception {
	private ErrorCode errorCode = null;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public GeocodingServiceException(ErrorCode errorCode) {
		this.errorCode = errorCode;
	}

	public GeocodingServiceException(Throwable cause) {
		super(cause);
	}

	public GeocodingServiceException(ErrorCode errorCode, Throwable cause) {
		super(cause);
		this.errorCode = errorCode;
	}

	public ErrorCode getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(ErrorCode errorCode) {
		this.errorCode = errorCode;
	}

	public String toString() {
		return errorCode.toString();
	}
	
}
