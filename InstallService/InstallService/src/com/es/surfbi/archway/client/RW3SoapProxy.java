package com.es.surfbi.archway.client;

public class RW3SoapProxy implements com.es.surfbi.archway.client.RW3Soap {
  private String _endpoint = null;
  private com.es.surfbi.archway.client.RW3Soap rW3Soap = null;
  
  public RW3SoapProxy() {
    _initRW3SoapProxy();
  }
  
  public RW3SoapProxy(String endpoint) {
    _endpoint = endpoint;
    _initRW3SoapProxy();
  }
  
  private void _initRW3SoapProxy() {
    try {
      rW3Soap = (new com.es.surfbi.archway.client.RW3Locator()).getRW3Soap();
      if (rW3Soap != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)rW3Soap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)rW3Soap)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (rW3Soap != null)
      ((javax.xml.rpc.Stub)rW3Soap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public com.es.surfbi.archway.client.RW3Soap getRW3Soap() {
    if (rW3Soap == null)
      _initRW3SoapProxy();
    return rW3Soap;
  }
  
  public java.lang.String updateRoster(java.lang.String strXML) throws java.rmi.RemoteException{
    if (rW3Soap == null)
      _initRW3SoapProxy();
    return rW3Soap.updateRoster(strXML);
  }
  
  
}