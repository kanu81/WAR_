/**
 * 
 */
package com.es.surfbi.googleservice;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.es.surfbi.exception.ErrorCode;
import com.es.surfbi.exception.GeocodingServiceException;
import com.es.surfbi.googleservice.bean.AddressBean;
import com.es.surfbi.googleservice.bean.DistanceBean;



/**
 * @author fcs-inc
 * 
 */
public class GeocodeResponseParser {
	private static final Logger logger = LoggerFactory.getLogger(GeocodeResponseParser.class.getName());
	private Document doc;
	private static DocumentBuilder builder;

	private String STATUS_ELEM = "//status/text()";

	/*
	 * "OK" : Indicates that no errors occurred; the address was successfully
	 * parsed and at least one geocode was returned. "ZERO_RESULTS" : Indicates
	 * that the geocode was successful but returned no results. This may occur
	 * if the geocode was passed a non-existent address or a latlng in a remote
	 * location. "OVER_QUERY_LIMIT" : Indicates that you are over your quota.
	 * "REQUEST_DENIED" : Indicates that your request was denied, generally
	 * because of lack of a sensor parameter. "INVALID_REQUEST" : Generally
	 * indicates that the query (address or latlng) is missing.
	 */
	private enum GeocodeResponseCodes {
		OK, ZERO_RESULTS, OVER_QUERY_LIMIT, REQUEST_DENIED, INVALID_REQUEST;
	}

	/**
	 * static block to initialize the DocumentBuilder
	 */
	static {
		DocumentBuilderFactory domFactory = DocumentBuilderFactory
				.newInstance();
		domFactory.setNamespaceAware(true);
		try {
			builder = domFactory.newDocumentBuilder();
		} catch (ParserConfigurationException e) {
			logger.error(e.getMessage());
		}

	}

	public GeocodeResponseParser(String responseXml) {
		try {
			doc = builder.parse(new InputSource(new StringReader(responseXml)));
			normalizeDocument();
		} catch (SAXException e) {
			logger.error("SAXException occurred while parsing response xml:"
					+ e);
		} catch (IOException e) {
			logger.error("IOException occurred while parsing response xml:" + e);
		}
	}

	/**
	 * private method to normalize the Document
	 */
	private void normalizeDocument() {
		// Otherwise, your "Document" object is going to contain so many
		// useless (empty) "Text" nodes that you are going to have a
		// tough time reaching the useful textual content within an element.
		doc.getDocumentElement().normalize();
	}

	public List<AddressBean> getAddressList() throws GeocodingServiceException {
		List<AddressBean> addressList = new ArrayList<AddressBean>();
		try {
			handleResponseStatus();
			AddressBean address = null;
			String resultExpr = "/GeocodeResponse/result";
			XPath xpath = XPathFactory.newInstance().newXPath();
			NodeList results = (NodeList) xpath.evaluate(resultExpr, doc,
					XPathConstants.NODESET);
			for (int i = 0; i < results.getLength(); i++) {
				Node resultNode = (Node) results.item(i);
				address = populateAddressBean(xpath, resultNode);
				addressList.add(address);
			}
		} catch (GeocodingServiceException ex) {
			throw ex;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error(
					"Exception occurred while reading address list from response",
					ex);
		}
		return addressList;
	}

	private AddressBean populateAddressBean(XPath xpath, Node resultNode) {
		AddressBean address = new AddressBean();

		try {
			Node exprNode = null;
			Node addressResultChildNode = null;

			String addressCompType1Expr = null;
			String addressCompLongNameExpr = null;

			String nodeName = null;
			String nodeValue = null;

			NodeList addressResultChildNodes = resultNode.getChildNodes();
			for (int index = 0; ++index < addressResultChildNodes.getLength();) {
				addressResultChildNode = addressResultChildNodes.item(index);
				nodeName = addressResultChildNode.getNodeName();

				if (nodeName.equals("type")) {
					address.setAddressType(addressResultChildNode
							.getTextContent());
				}
				if (nodeName.equals("formatted_address")) {
					address.setCompleteFormattedAddress(addressResultChildNode
							.getTextContent());
				}

				addressCompType1Expr = "//address_component[" + (index)
						+ "]/type[1]/text()";
				exprNode = (Node) xpath.evaluate(addressCompType1Expr,
						addressResultChildNode, XPathConstants.NODE);
				if (exprNode != null) {
					nodeValue = exprNode.getNodeValue();
					addressCompLongNameExpr = "//address_component[" + (index)
							+ "]/long_name/text()";
					exprNode = (Node) xpath.evaluate(addressCompLongNameExpr,
							addressResultChildNode, XPathConstants.NODE);
					if (nodeValue.equals("administrative_area_level_1")) {
						address.setState(exprNode.getNodeValue());
					} else if (nodeValue.equals("administrative_area_level_2")) {
						address.setCounty(exprNode.getNodeValue());
					} else if (nodeValue.equals("locality")) {
						address.setCity(exprNode.getNodeValue());
					} else if (nodeValue.equals("route")) {
						address.setStreetName(exprNode.getNodeValue());
					} else if (nodeValue.equals("street_number")) {
						address.setStreetNumber(exprNode.getNodeValue());
					} else if (nodeValue.equals("country")) {
						address.setCountry(exprNode.getNodeValue());
					} else if (nodeValue.equals("postal_code")) {
						address.setZipCode(exprNode.getNodeValue());
					}
				}
			}
			String latitudeExpr = "./geometry/location/lat/text()";
			String longitudeExpr = "./geometry/location/lng/text()";
			String locationTypeExpr = "./geometry/location_type/text()";

			exprNode = (Node) xpath.evaluate(locationTypeExpr, resultNode,
					XPathConstants.NODE);
			if (exprNode != null) {
				nodeValue = exprNode.getNodeValue();
				address.setAddressGranularityLevel(nodeValue);
			}

			exprNode = (Node) xpath.evaluate(latitudeExpr, resultNode,
					XPathConstants.NODE);
			if (exprNode != null) {
				nodeValue = exprNode.getNodeValue();
				address.setLatitude(Double.valueOf(nodeValue));
			}

			exprNode = (Node) xpath.evaluate(longitudeExpr, resultNode,
					XPathConstants.NODE);
			if (exprNode != null) {
				nodeValue = exprNode.getNodeValue();
				address.setLongitude(Double.valueOf(nodeValue));
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Exception occurred", ex);
		}
		return address;
	}
	
	
	public List<DistanceBean> getDistance() throws GeocodingServiceException {
		List<DistanceBean> distanceBean = new ArrayList<DistanceBean>();
		try {
			handleResponseStatus();
			DistanceBean distance = null;
			String resultExpr = "/DistanceMatrixResponse";
			XPath xpath = XPathFactory.newInstance().newXPath();
			NodeList results = (NodeList) xpath.evaluate(resultExpr, doc,
					XPathConstants.NODESET);
			for (int i = 0; i < results.getLength(); i++) {
				Node resultNode = (Node) results.item(i);
				distance = populateDistanceBean(xpath, resultNode);
				distanceBean.add(distance);
			}
		} catch (GeocodingServiceException ex) {
			throw ex;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error(
					"Exception occurred while reading address list from response",
					ex);
		}
		return distanceBean;
	}
	
	
	private DistanceBean populateDistanceBean(XPath xpath, Node resultNode) {
		DistanceBean distanceBean = new DistanceBean();

		try {
			
			Node addressResultChildNode = null;
			String nodeName = null;
			NodeList addressResultChildNodes = resultNode.getChildNodes();
			for (int index = 0; ++index < addressResultChildNodes.getLength();) {
				addressResultChildNode = addressResultChildNodes.item(index);
				nodeName = addressResultChildNode.getNodeName();

				if (nodeName.equals("origin_address")) {
					distanceBean.setOriginAddress(addressResultChildNode.getTextContent());
				}
				if (nodeName.equals("destination_address")) {
					distanceBean.setDestAddress(addressResultChildNode.getTextContent());
				}
				
				if(nodeName.equals("row"))
				{
					Node rowChildNode = null;
					String rowNodeNames = null;
					NodeList rowNodeChildList = addressResultChildNode.getChildNodes();
					for(int rowIndex = 0;++rowIndex < rowNodeChildList.getLength();)
					{
						rowChildNode = rowNodeChildList.item(rowIndex);
						rowNodeNames = rowChildNode.getNodeName();
						//System.out.println("Inside Rows : "+rowNodeNames);
						
						if(rowNodeNames.equals("element"))
						{
							Node elementChildNode = null;
							String elementNodeNames = null;
							NodeList elementNodeChildList = rowChildNode.getChildNodes();
							for(int elementIndex = 0;++elementIndex < elementNodeChildList.getLength();)
							{
								elementChildNode = elementNodeChildList.item(elementIndex);
								elementNodeNames = elementChildNode.getNodeName();
								
								if(elementNodeNames.equals("distance"))
								{
									Node distanceChildNode = null;
									String distanceNodeNames = null;
									NodeList distanceNodeChildList = elementChildNode.getChildNodes();
									for(int distanceIndex = 0;++distanceIndex < distanceNodeChildList.getLength();)
									{
										distanceChildNode = distanceNodeChildList.item(distanceIndex);
										distanceNodeNames = distanceChildNode.getNodeName();
										if(distanceNodeNames.equals("text"))
										{
											distanceBean.setDistance(distanceChildNode.getTextContent());
										}
									}
								}
								
								if(elementNodeNames.equals("duration"))
								{
									Node durationChildNode = null;
									String durationNodeNames = null;
									NodeList durationNodeChildList = elementChildNode.getChildNodes();
									for(int durationIndex = 0;++durationIndex < durationNodeChildList.getLength();)
									{
										durationChildNode = durationNodeChildList.item(durationIndex);
										durationNodeNames = durationChildNode.getNodeName();
										if(durationNodeNames.equals("text"))
										{
											distanceBean.setEstimatedTime(durationChildNode.getTextContent());
										}
									}
								}
							}
						}
						
					}
				}
			}
			
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Exception occurred", ex);
		}
		return distanceBean;
	}


	private String getResponseStatus() {
		try {
			return getValue(STATUS_ELEM);
		} catch (XPathExpressionException e) {
			logger.error("XPathExpressionException occurred :" + e);
		}
		return null;
	}

	private String getValue(String expression) throws XPathExpressionException {
		XPath xpath = XPathFactory.newInstance().newXPath();
		Node result = (Node) xpath.evaluate(expression, doc,
				XPathConstants.NODE);
		if (result != null) {
			return result.getNodeValue();
		}
		return null;
	}

	private void handleResponseStatus() throws GeocodingServiceException {
		String responseStatus = getResponseStatus();
		if (responseStatus.equals(GeocodeResponseCodes.INVALID_REQUEST
				.toString())) {
			throw new GeocodingServiceException(
					ErrorCode.ERR_RESPONSE_STATUS_INVALID_REQUEST);
		} else if (responseStatus.equals(GeocodeResponseCodes.OVER_QUERY_LIMIT
				.toString())) {
			throw new GeocodingServiceException(
					ErrorCode.ERR_RESPONSE_STATUS_OVER_QUERY_LIMIT);
		} else if (responseStatus.equals(GeocodeResponseCodes.REQUEST_DENIED
				.toString())) {
			throw new GeocodingServiceException(
					ErrorCode.ERR_RESPONSE_STATUS_REQUEST_DENIED);
		} else if (responseStatus.equals(GeocodeResponseCodes.ZERO_RESULTS
				.toString())) {
			throw new GeocodingServiceException(
					ErrorCode.ERR_RESPONSE_STATUS_ZERO_RESULTS);
		}
	}
}
