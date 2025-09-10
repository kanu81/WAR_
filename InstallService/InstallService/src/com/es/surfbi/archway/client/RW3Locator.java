/**
 * RW3Locator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.es.surfbi.archway.client;

public class RW3Locator extends org.apache.axis.client.Service implements com.es.surfbi.archway.client.RW3 {

    public RW3Locator() {
    }


    public RW3Locator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public RW3Locator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for RW3Soap
    private java.lang.String RW3Soap_address = "https://demosony.corporatesvcs.com/communication/rw3.asmx";

    public java.lang.String getRW3SoapAddress() {
        return RW3Soap_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String RW3SoapWSDDServiceName = "RW3Soap";

    public java.lang.String getRW3SoapWSDDServiceName() {
        return RW3SoapWSDDServiceName;
    }

    public void setRW3SoapWSDDServiceName(java.lang.String name) {
        RW3SoapWSDDServiceName = name;
    }

    public com.es.surfbi.archway.client.RW3Soap getRW3Soap() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(RW3Soap_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getRW3Soap(endpoint);
    }

    public com.es.surfbi.archway.client.RW3Soap getRW3Soap(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.es.surfbi.archway.client.RW3SoapStub _stub = new com.es.surfbi.archway.client.RW3SoapStub(portAddress, this);
            _stub.setPortName(getRW3SoapWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setRW3SoapEndpointAddress(java.lang.String address) {
        RW3Soap_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.es.surfbi.archway.client.RW3Soap.class.isAssignableFrom(serviceEndpointInterface)) {
                com.es.surfbi.archway.client.RW3SoapStub _stub = new com.es.surfbi.archway.client.RW3SoapStub(new java.net.URL(RW3Soap_address), this);
                _stub.setPortName(getRW3SoapWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("RW3Soap".equals(inputPortName)) {
            return getRW3Soap();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://tempuri.org/", "RW3");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://tempuri.org/", "RW3Soap"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("RW3Soap".equals(portName)) {
            setRW3SoapEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
