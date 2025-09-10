	package com.es.surfbi.dao.impl;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.ServiceException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;


import com.es.surfbi.archway.client.RW3Locator;
import com.es.surfbi.archway.client.RW3Soap;
import com.es.surfbi.dao.ABaseDAO;
import com.es.surfbi.dao.DataAccessFactory;
import com.es.surfbi.dao.IArchwayDAO;
import com.es.surfbi.dto.StoreHeaderDTO;
import com.es.surfbi.dto.StoreItemsDTO;
import com.es.surfbi.dto.StoreProfileArchwayDTO;
import com.es.surfbi.exception.DataAccessException;
import com.es.surfbi.query.Query;
import com.es.surfbi.util.ConnectionManager;
import com.es.surfbi.util.IXMLConstants;
import com.es.surfbi.util.ResourceURLs;


public class ArchwayDAOImpl extends ABaseDAO implements IArchwayDAO {

	private String SUCCESS = "<Response><Message>Success</Message></Response>";
	
	protected static final RW3Locator rw3locator = new RW3Locator();
	
	private static RW3Soap service;
	
	private static final String POST_ARCHWAY_TOKEN = "POST_ARCHWAY";
	
	static {
		try {
			// Archway Staging URI
			//service = rw3locator.getRW3Soap(new URL("https://demosony.corporatesvcs.com/communication/rw3.asmx"));
			
			// Archway Production URI
			//service = rw3locator.getRW3Soap(new URL("https://sony.corporatesvcs.com/communication/rw3.asmx"));
			
			System.out.println("Send to Archway URL : " + DataAccessFactory.instance().getArchwayUrl());
			if(DataAccessFactory.instance().getArchwayUrl() != null && DataAccessFactory.instance().getArchwayUrl().length() > 0)
			{
				service = rw3locator.getRW3Soap(new URL(DataAccessFactory.instance().getArchwayUrl()));
			}else {
				System.out.println("[Error :] Archway URL not configured in ROAM properties file");
			}
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (ServiceException e) {
			e.printStackTrace();
		}
	}
	
    public ArchwayDAOImpl() {
    	
	}   
    
    @Override
	public Boolean sendStoreProfile(String strXML) throws Exception {
		
		String response = service.updateRoster(strXML);
		
		System.out.println("Result : "+response);
		
		if(SUCCESS.equalsIgnoreCase(response))
		{
			return true;
		}
		
		return false;
	}
    	
	private String readFile(String fileName) throws IOException {
		
	    BufferedReader br = new BufferedReader(new FileReader(fileName));
	    try {
	        StringBuilder sb = new StringBuilder();
	        String line = br.readLine();

	        while (line != null) {
	            sb.append(line);
	            sb.append("\n");
	            line = br.readLine();
	        }
	        return sb.toString();
	    } finally {
	        br.close();
	    }
	}
    
	public static void main(String[] args) {
		
		ArchwayDAOImpl obj = new ArchwayDAOImpl();		
		try {			
			String strXML = obj.readFile("D:/archwaytest.xml");
			System.out.println("String xml : "+strXML);
			System.out.println("Final result : "+obj.sendStoreProfile(strXML));
		} catch (Exception e1) {
			e1.printStackTrace();
		}	
	}

	@Override
	public boolean updateArchway(Connection con, int storeId, String userName, int tenantId) throws DataAccessException 
	{		
		try {
			List<StoreHeaderDTO> storeHeaderDTOs= getStoreHeaderInfo(tenantId, storeId, con);
			if(storeHeaderDTOs !=null && storeHeaderDTOs.size() > 0)
			{
				DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
				DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
				Document document = documentBuilder.newDocument();
				// root element
				Element root = document.createElement(IXMLConstants.Records);
				root.setAttribute("recordCount", storeHeaderDTOs.size()+"");
				document.appendChild(root);
				for(StoreHeaderDTO storeHeaderDTO : storeHeaderDTOs)
				{
					Element store = document.createElement(IXMLConstants.Store);
					Element storeHeader = document.createElement(IXMLConstants.StoreHeader);
					Element chain = document.createElement(IXMLConstants.Chain);
					chain.appendChild(document.createTextNode(storeHeaderDTO.getChain()));
					Element Status = document.createElement(IXMLConstants.Status);
					Status.appendChild(document.createTextNode(storeHeaderDTO.getStatus()));
					Element MATSSequenceID = document.createElement(IXMLConstants.MATSSequenceID);
					MATSSequenceID.appendChild(document.createTextNode(storeHeaderDTO.getMATSSequenceID()));
					Element StoreNum = document.createElement(IXMLConstants.StoreNum);
					StoreNum.appendChild(document.createTextNode(storeHeaderDTO.getStoreNum()));
					Element StoreName = document.createElement(IXMLConstants.StoreName);
					StoreName.appendChild(document.createTextNode(storeHeaderDTO.getStoreName()));
					Element Address = document.createElement(IXMLConstants.Address);
					Address.appendChild(document.createTextNode(storeHeaderDTO.getAddress()));
					Element Address2 = document.createElement(IXMLConstants.Address2);
					Address2.appendChild(document.createTextNode(storeHeaderDTO.getAddress2()));
					Element City = document.createElement(IXMLConstants.City);
					City.appendChild(document.createTextNode(storeHeaderDTO.getCity()));
					Element State = document.createElement(IXMLConstants.State);
					State.appendChild(document.createTextNode(storeHeaderDTO.getState()));
					Element Zip = document.createElement(IXMLConstants.Zip);
					Zip.appendChild(document.createTextNode(storeHeaderDTO.getZip()));
					Element Phone = document.createElement(IXMLConstants.Phone);
					Phone.appendChild(document.createTextNode(storeHeaderDTO.getPhone()));
					Element ACV = document.createElement(IXMLConstants.ACV);
					ACV.appendChild(document.createTextNode(storeHeaderDTO.getACV()));
					Element CallTarget = document.createElement(IXMLConstants.CallTarget);
					Element Territory = document.createElement(IXMLConstants.Territory);
					Territory.appendChild(document.createTextNode(storeHeaderDTO.getTerritory()));
					Element RepFirstName = document.createElement(IXMLConstants.RepFirstName);
					RepFirstName.appendChild(document.createTextNode(storeHeaderDTO.getRepFirstName()));
					Element RepLastName = document.createElement(IXMLConstants.RepLastName);
					RepLastName.appendChild(document.createTextNode(storeHeaderDTO.getRepLastName()));
					Element TID = document.createElement(IXMLConstants.TID);
					TID.appendChild(document.createTextNode(storeHeaderDTO.getTID()));
					Element RepSTATUS = document.createElement(IXMLConstants.RepSTATUS);
					RepSTATUS.appendChild(document.createTextNode(storeHeaderDTO.getRepSTATUS()));

					//DM
					Element DM = document.createElement(IXMLConstants.DM);
					if(storeHeaderDTO.getTerritory() != null && !storeHeaderDTO.getTerritory().contains("Non Merch"))
					{
						String dmLocation = storeHeaderDTO.getDmLocation();
						//To meet MATS Requirement District is appended with #
						if ((dmLocation.startsWith("District "))) {
							dmLocation = dmLocation.replaceFirst("District ", "District #");
						}
						DM.setAttribute("Location", dmLocation);	
					} else {
						DM.setAttribute("Location", "");	
					}
					
					Element DMFirstName = document.createElement(IXMLConstants.FirstName);
					if(storeHeaderDTO.getTerritory() != null && !storeHeaderDTO.getTerritory().contains("Non Merch"))
						DMFirstName.appendChild(document.createTextNode(storeHeaderDTO.getDmFirstName()));
					Element DMLastName = document.createElement(IXMLConstants.LastName);
					if(storeHeaderDTO.getTerritory() != null && !storeHeaderDTO.getTerritory().contains("Non Merch"))
						DMLastName.appendChild(document.createTextNode(storeHeaderDTO.getDmLastName()));
					DM.appendChild(DMFirstName);
					DM.appendChild(DMLastName);

					//NFM

					Element NFM = document.createElement(IXMLConstants.NFM);
					if(storeHeaderDTO.getTerritory() != null && !storeHeaderDTO.getTerritory().contains("Non Merch"))
						NFM.setAttribute("Location", storeHeaderDTO.getRmLocation());
					else
						NFM.setAttribute("Location", "");
					Element NFMFirstName = document.createElement(IXMLConstants.FirstName);
					if(storeHeaderDTO.getTerritory() != null && !storeHeaderDTO.getTerritory().contains("Non Merch"))
						NFMFirstName.appendChild(document.createTextNode(storeHeaderDTO.getRMfisrtName()));
					Element NFMLastName = document.createElement(IXMLConstants.LastName);
					if(storeHeaderDTO.getTerritory() != null && !storeHeaderDTO.getTerritory().contains("Non Merch"))
						NFMLastName.appendChild(document.createTextNode(storeHeaderDTO.getRMlastName()));
					NFM.appendChild(NFMFirstName);
					NFM.appendChild(NFMLastName);


					//others

					Element LastCall = document.createElement(IXMLConstants.LastCall);
					Element LastUpdateDate = document.createElement(IXMLConstants.LastUpdateDate);
					Element DefaultAttentionToName = document.createElement(IXMLConstants.DefaultAttentionToName);
					Element StoreMgrFirstName = document.createElement(IXMLConstants.StoreMgrFirstName);
					Element StoreMgrLastName = document.createElement(IXMLConstants.StoreMgrLastName);
					Element SecondaryPhone = document.createElement(IXMLConstants.SecondaryPhone);

					storeHeader.appendChild(chain);
					storeHeader.appendChild(Status);
					storeHeader.appendChild(MATSSequenceID);
					storeHeader.appendChild(Status);
					storeHeader.appendChild(MATSSequenceID);
					storeHeader.appendChild(StoreNum);
					storeHeader.appendChild(StoreName);
					storeHeader.appendChild(Address);
					storeHeader.appendChild(Address2);
					storeHeader.appendChild(City);
					storeHeader.appendChild(State);
					storeHeader.appendChild(Zip);
					storeHeader.appendChild(Phone);
					storeHeader.appendChild(ACV);
					storeHeader.appendChild(CallTarget);
					storeHeader.appendChild(Territory);
					storeHeader.appendChild(RepFirstName);
					storeHeader.appendChild(RepLastName);
					storeHeader.appendChild(TID);
					storeHeader.appendChild(RepSTATUS);
					storeHeader.appendChild(DM);
					storeHeader.appendChild(NFM);
					storeHeader.appendChild(LastCall);
					storeHeader.appendChild(LastUpdateDate);
					storeHeader.appendChild(DefaultAttentionToName);
					storeHeader.appendChild(StoreMgrFirstName);
					storeHeader.appendChild(StoreMgrLastName);
					storeHeader.appendChild(SecondaryPhone);

					store.appendChild(storeHeader);

					//Store Profile
					StoreProfileArchwayDTO storeProfileDTO = storeHeaderDTO.getStoreProfileDTO();
					Element StoreProfile = document.createElement(IXMLConstants.StoreProfile);
					Element StoreType = document.createElement(IXMLConstants.StoreType);
					StoreType.appendChild(document.createTextNode(storeProfileDTO.getStoreType()));
					Element OpeningDate = document.createElement(IXMLConstants.OpeningDate);
					OpeningDate.appendChild(document.createTextNode(storeProfileDTO.getOpeningDate()));
					Element PSGamingLinearFeet = document.createElement(IXMLConstants.PSGamingLinearFeet);
					PSGamingLinearFeet.appendChild(document.createTextNode(storeProfileDTO.getPSGamingLinearFeet()));
					Element AllVideoGamingLinearFeet = document.createElement(IXMLConstants.AllVideoGamingLinearFeet);
					Element Endcapsize = document.createElement(IXMLConstants.Endcapsize);
					Endcapsize.appendChild(document.createTextNode(storeProfileDTO.getEndcapsize()));
					Element EndcapDesc = document.createElement(IXMLConstants.EndcapDesc);
					EndcapDesc.appendChild(document.createTextNode(storeProfileDTO.getEndcapDesc()));
					Element CaseDesc = document.createElement(IXMLConstants.CaseDesc);
					CaseDesc.appendChild(document.createTextNode(storeProfileDTO.getCaseDesc()));
					Element InlineDesc = document.createElement(IXMLConstants.InlineDesc);
					InlineDesc.appendChild(document.createTextNode(storeProfileDTO.getInlineDesc()));
					Element StoreSquareFootage = document.createElement(IXMLConstants.StoreSquareFootage);
					StoreSquareFootage.appendChild(document.createTextNode(storeProfileDTO.getStoreSquareFootage()));
					Element StoreEnvironment = document.createElement(IXMLConstants.StoreEnvironment);
					StoreEnvironment.appendChild(document.createTextNode(storeProfileDTO.getStoreEnvironment()));
					Element CustomerType = document.createElement(IXMLConstants.CustomerType);
					CustomerType.appendChild(document.createTextNode(storeProfileDTO.getCustomerType()));
					Element DMA = document.createElement(IXMLConstants.DMA);
					DMA.appendChild(document.createTextNode(storeProfileDTO.getDMA()));
					Element AWFedExGrdTime = document.createElement(IXMLConstants.AWFedExGrdTime);
					AWFedExGrdTime.appendChild(document.createTextNode(storeProfileDTO.getAWFedExGrdTime()));
					StoreProfile.appendChild(StoreType);
					StoreProfile.appendChild(OpeningDate);
					StoreProfile.appendChild(PSGamingLinearFeet);
					StoreProfile.appendChild(AllVideoGamingLinearFeet);
					StoreProfile.appendChild(Endcapsize);
					StoreProfile.appendChild(EndcapDesc);
					StoreProfile.appendChild(CaseDesc);
					StoreProfile.appendChild(InlineDesc);
					StoreProfile.appendChild(StoreSquareFootage);
					StoreProfile.appendChild(StoreEnvironment);
					StoreProfile.appendChild(CustomerType);
					StoreProfile.appendChild(DMA);
					StoreProfile.appendChild(AWFedExGrdTime);

					Element StoreItems = document.createElement(IXMLConstants.StoreItems);
					List<StoreItemsDTO> storeItems  = storeHeaderDTO.getStoreItemsDTO();
					if(storeItems !=null &&storeItems.size() > 0)
						for(StoreItemsDTO storeItem : storeItems)
						{
							Element Attribute = document.createElement(IXMLConstants.Attribute);
							Element AttributeCategory = document.createElement(IXMLConstants.AttributeCategory);
							AttributeCategory.appendChild(document.createTextNode(storeItem.getAttributeCategory()));
							Element Model = document.createElement(IXMLConstants.Model);
							Model.appendChild(document.createTextNode(storeItem.getModel()));
							Element Qty = document.createElement(IXMLConstants.Qty);
							Qty.appendChild(document.createTextNode(storeItem.getQty()));
							Element Comments = document.createElement(IXMLConstants.Comments);
							Comments.appendChild(document.createTextNode(storeItem.getComments()));
							Element ConsoleSerialNumber = document.createElement(IXMLConstants.ConsoleSerialNumber);
							ConsoleSerialNumber.appendChild(document.createTextNode(storeItem.getConsoleSerialNumber()));
							Element ConsoleName = document.createElement(IXMLConstants.ConsoleName);
							ConsoleName.appendChild(document.createTextNode(storeItem.getConsoleName()));
							Element FixtureSerialNumber = document.createElement(IXMLConstants.FixtureSerialNumber);
							FixtureSerialNumber.appendChild(document.createTextNode(storeItem.getFixtureSerialNumber()));
							Element FixtureName = document.createElement(IXMLConstants.FixtureName);
							FixtureName.appendChild(document.createTextNode(storeItem.getFixtureName()));

							Attribute.appendChild(AttributeCategory);
							Attribute.appendChild(Model);
							Attribute.appendChild(Qty);
							Attribute.appendChild(Comments);
							Attribute.appendChild(ConsoleSerialNumber);
							Attribute.appendChild(ConsoleName);
							Attribute.appendChild(FixtureSerialNumber);
							Attribute.appendChild(FixtureName);

							StoreItems.appendChild(Attribute);
						}

					StoreProfile.appendChild(StoreItems);
					store.appendChild(StoreProfile);
					root.appendChild(store);
				}

				// create the xml file
				//transform the DOM Object to an XML File
				TransformerFactory transformerFactory = TransformerFactory.newInstance();
				Transformer transformer = transformerFactory.newTransformer();
				DOMSource domSource = new DOMSource(document);
				StringWriter writer = new StringWriter();
				StreamResult streamResult = new StreamResult(writer);

				transformer.setOutputProperty(OutputKeys.METHOD, "xml");
				transformer.setOutputProperty(OutputKeys.INDENT, "yes");
				transformer.setOutputProperty(OutputKeys.STANDALONE, "yes");



				// If you use
				//StreamResult result = new StreamResult(System.out);
				// the output will be pushed to the standard output ...
				// You can use that for debugging 
				transformer.transform(domSource, streamResult);
				String strResult = writer.toString();

				System.out.println(strResult);

				//Call Archway Service
				//TenantLogger.info(tenantId+"","Before Calling Archway Response ");
				System.out.println(tenantId+"- Before Calling Archway Response");
				boolean status = false;
				try {
					status = sendStoreProfile(strResult);
				} catch (Exception e) {
					//TenantLogger.error(tenantId+"","Exception in while calling sendStoreProfile: "+e.getMessage() +" " + Calendar.getInstance().getTime());
					System.out.println(tenantId+"- Exception in while calling sendStoreProfile: "+e.getMessage() +" " + Calendar.getInstance().getTime());
					e.printStackTrace();
				}
				//TenantLogger.info(tenantId+"","Archway Response " + (status  == false ? "Fail" : "Pass"));
				System.out.println(tenantId+"- Archway Response " + (status  == false ? "Fail" : "Pass"));
				int count = createDataExchangeEntry(tenantId, strResult, storeId, status, userName, ResourceURLs.defaultTimeZone, con);
				//TenantLogger.info(tenantId+"","created data exchange entry : "+count);
				System.out.println(tenantId+"- created data exchange entry : "+count);

			}

		} catch (ParserConfigurationException pce) {
			pce.printStackTrace();
			//TenantLogger.error(tenantId+"","Exception in ParserConfigurationException: "+pce.getMessage() +" " + Calendar.getInstance().getTime());
			System.out.println(tenantId+"- Exception in ParserConfigurationException "+pce.getMessage() +" " + Calendar.getInstance().getTime());
		} catch (TransformerException tfe) {
			tfe.printStackTrace();
			//TenantLogger.error(tenantId+"","Exception in TransformerException: "+tfe.getMessage() +" " + Calendar.getInstance().getTime());
			System.out.println(tenantId+"- Exception in TransformerException:  "+tfe.getMessage() +" " + Calendar.getInstance().getTime());
		} catch (DataAccessException e) {
			//TenantLogger.error(tenantId+"","Exception in DataAccessException: "+e.getMessage() +" " + Calendar.getInstance().getTime());
			System.out.println(tenantId+"- Exception in DataAccessException:  "+e.getMessage() +" " + Calendar.getInstance().getTime());
		}


		return false;
	}

	@Override
	public int createDataExchangeEntry(int tenantId, String xmlContent, int storeId, boolean success, String userName, String timeZone, Connection con) 
	throws DataAccessException 
	{
		PreparedStatement pstmt = null;
		ResultSet rs = null;
			
		try {
			Query query = (Query) getQueries().get("createDataAIExchange");
			String sql = query.getQuery();
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, storeId);
			pstmt.setString(2, xmlContent);
			pstmt.setString(3, success  == false ? "Fail" : "Pass");
			pstmt.setString(4, userName);
			pstmt.setTimestamp(5, new Timestamp(getCurrentDateInJoda(timeZone)));
			pstmt.setInt(6, tenantId);
			return pstmt.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
			//TenantLogger.error(tenantId+"", e.getMessage() +" " + Calendar.getInstance().getTime());
			System.out.println(tenantId+"- SQLException in createDataExchangeEntry  "+e.getMessage() +" " + Calendar.getInstance().getTime());
			
		} catch(Exception ex){
			ex.printStackTrace();
			//TenantLogger.error(tenantId+"", ex.getMessage() +" " + Calendar.getInstance().getTime());
			System.out.println(tenantId+"- Exception in createDataExchangeEntry  "+ex.getMessage() +" " + Calendar.getInstance().getTime() +" " + Calendar.getInstance().getTime());
		}finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
		}
		return 0;
	}

	@Override
	public List<StoreHeaderDTO> getStoreHeaderInfo(int tenantId, int storeId, Connection con) throws DataAccessException 
	{
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Statement pstmt1 = null;
		ResultSet rs1 = null;
		Query query = (Query) getQueries().get("getStoreHeaderInfo");
		String sql = query.getQuery();
		
		Map<String, String> tenantPropsMap = DataAccessFactory.roamBusinessRuleMap.get(tenantId);
		String postArchway = tenantPropsMap.get(POST_ARCHWAY_TOKEN);
		if(postArchway == null || "No".equalsIgnoreCase(postArchway))
		{
			return null;
		}
	
		try {
			
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, storeId);
			rs = pstmt.executeQuery();
			List<StoreHeaderDTO> storeHeaderDTOs = new ArrayList<StoreHeaderDTO>();
			StoreHeaderDTO storeHeaderDTO = null;
			while(rs.next())
			{
				storeHeaderDTO =  new StoreHeaderDTO();
				storeHeaderDTO.setChain(rs.getString("Chain") == null ? "" : rs.getString("Chain"));
				//storeHeaderDTO.setStatus(rs.getString("Status")  == "2" ? "1" : "0");
				storeHeaderDTO.setStatus(rs.getString("Status"));
				storeHeaderDTO.setMATSSequenceID(rs.getString("MATSSequenceID")  == null ? "" : rs.getString("MATSSequenceID"));
				storeHeaderDTO.setStoreNum(rs.getString("StoreNum")  == null ? "" : rs.getString("StoreNum"));
				storeHeaderDTO.setStoreName(rs.getString("StoreName") == null ? "" : rs.getString("StoreName"));
				storeHeaderDTO.setAddress(rs.getString("Address") == null ? "" : rs.getString("Address"));
				storeHeaderDTO.setAddress2(rs.getString("Address2") == null ? "" : rs.getString("Address2"));
				storeHeaderDTO.setCity(rs.getString("City") == null ? "" : rs.getString("City"));
				storeHeaderDTO.setState(rs.getString("State") == null ? "" : rs.getString("State"));
				storeHeaderDTO.setZip(rs.getString("Zip") == null ? "" : rs.getString("Zip"));
				storeHeaderDTO.setPhone(rs.getString("Phone") == null ? "" : rs.getString("Phone"));
				storeHeaderDTO.setTerritory(rs.getString("Territory") == null ? "" : rs.getString("Territory"));
				storeHeaderDTO.setTID(rs.getString("TID") == null ? "" : rs.getString("TID"));
				String createdOn = rs.getString("openingDate") == null ? "" : rs.getString("openingDate");
				System.out.println("Opening Date : "+createdOn);
				String merchStatus = rs.getString("MERCH");
				if(merchStatus != null)
				{
				
					query = (Query) getQueries().get("getRepInfo");
					sql = query.getQuery();
					sql = sql.replace("?",rs.getString("MATSSequenceID"));
					pstmt1 = con.createStatement();
					rs1 = pstmt1.executeQuery(sql);
					
					while(rs1.next())
					{
						storeHeaderDTO.setRepFirstName(rs1.getString("RepFirstName") == null ? "" : rs1.getString("RepFirstName"));
						storeHeaderDTO.setRepLastName(rs1.getString("RepLastName") == null ? "" : rs1.getString("RepLastName"));
						storeHeaderDTO.setRepSTATUS(rs1.getString("RepSTATUS") == null ? "" : rs1.getString("RepSTATUS"));
						storeHeaderDTO.setRepId(rs1.getString("repId") == null ? "" : rs1.getString("repId"));
						storeHeaderDTO.setDmFirstName(rs1.getString("DmFirstName") == null ? "" : rs1.getString("DmFirstName"));
						storeHeaderDTO.setDmLastName(rs1.getString("DmLastName") == null ? "" : rs1.getString("DmLastName"));
						storeHeaderDTO.setDmLocation(rs1.getString("DmLocation") == null ? "" : rs1.getString("DmLocation"));
						storeHeaderDTO.setRmLocation(rs1.getString("RmLocation") == null ? "" : rs1.getString("RmLocation"));
						storeHeaderDTO.setRMfisrtName(rs1.getString("RMfisrtName") == null ? "" : rs1.getString("RMfisrtName"));
						storeHeaderDTO.setRMlastName(rs1.getString("RMLastName") == null ? "" : rs1.getString("RMLastName"));	
					}
						
				}else
				{
					storeHeaderDTO.setRepFirstName("");
					storeHeaderDTO.setRepLastName("");
					storeHeaderDTO.setRepSTATUS("");
					storeHeaderDTO.setRepId("");
					storeHeaderDTO.setDmFirstName("");
					storeHeaderDTO.setDmLastName("");
					storeHeaderDTO.setDmLocation("");
					storeHeaderDTO.setRmLocation("");
					storeHeaderDTO.setRMfisrtName("");
					storeHeaderDTO.setRMlastName("");
				}
				
				storeHeaderDTO.setACV(rs.getString("ACV") == null ? "" : rs.getString("ACV"));
				storeHeaderDTO.setStoreProfileDTO(getStoreProfileInfo(rs.getInt("MATSSequenceID"),createdOn,tenantId,con));
				storeHeaderDTO.setStoreItemsDTO(getStoreItemsInfo(rs.getInt("MATSSequenceID"),tenantId,con));
				storeHeaderDTOs.add(storeHeaderDTO);
				
			}
			//updatejobTracker(tenantId,con);
			return storeHeaderDTOs;
		} catch (SQLException e) {
			//TenantLogger.error(""+tenantId, "Exception Occured while executing query - getStoreList", e);
			System.out.println(tenantId+"- Exception Occured while executing query - getStoreList " + e.getMessage() +" " + Calendar.getInstance().getTime());
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
			ConnectionManager.instance().cleanUp(rs1, pstmt1, null);
		}
	
		return null;
	}

	@Override
	public StoreProfileArchwayDTO getStoreProfileInfo(int storeId, String createdOn,
			int tenantId, Connection con) throws DataAccessException {

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Query query = (Query) getQueries().get("getStoreProfileInfo");
		String sql = query.getQuery();
		try {
			
			pstmt = con.prepareStatement(sql);
			System.out.println("Store Id Info : "+storeId);
			pstmt.setInt(1, storeId);
			pstmt.setInt(2, storeId);
			rs = pstmt.executeQuery();
			StoreProfileArchwayDTO storeProfileDTO = new StoreProfileArchwayDTO();
			while(rs.next())
			{
				String category = rs.getString(1);
				String value = rs.getString(2);
				storeProfileDTO.setOpeningDate(createdOn);
				if("Store Type".equalsIgnoreCase(category))
				{
					storeProfileDTO.setStoreType(value == null ? "" : value);
				}else if("Opening Date".equalsIgnoreCase(category))
				{
					
					//storeProfileDTO.setOpeningDate(value == null ? "" : value);
					
					
				}else if("PS Gaming Linear Feet".equalsIgnoreCase(category))
				{
					storeProfileDTO.setPSGamingLinearFeet(value == null ? "" : value);	
				}else if("End Cap Size".equalsIgnoreCase(category))
				{
					storeProfileDTO.setEndcapsize(value == null ? "" : value);	
				}else if("Endcap Desc".equalsIgnoreCase(category))
				{
					storeProfileDTO.setEndcapDesc(value == null ? "" : value);		
				}else if("Store Square Footage".equalsIgnoreCase(category))
				{
					storeProfileDTO.setStoreSquareFootage(value == null ? "" : value);	
				}else if("Store Environment".equalsIgnoreCase(category))
				{
					storeProfileDTO.setStoreEnvironment(value == null ? "" : value);	
				}else if("Customer Type".equalsIgnoreCase(category))
				{
					storeProfileDTO.setCustomerType(value == null ? "" : value);
				}else if("FedEx Transit Time".equalsIgnoreCase(category))
				{
					storeProfileDTO.setAWFedExGrdTime(value == null ? "" : value);	
				}else if("DMA".equalsIgnoreCase(category))
				{
					storeProfileDTO.setDMA(value == null ? "" : value);	
				}
			}
			
			return storeProfileDTO;
		} catch (SQLException e) {
			//TenantLogger.error(""+tenantId, "Exception Occured while executing query - getStoreList", e);
			System.out.println(tenantId+"- Exception Occured while executing query - getStoreList " + e.getMessage() +" " + Calendar.getInstance().getTime());
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
		}
	
		return null;
	}

	@Override
	public List<StoreItemsDTO> getStoreItemsInfo(int storeId, int tenantId,
			Connection con) throws DataAccessException {

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Query query = (Query) getQueries().get("getInteracivesDetails");
		String sql = query.getQuery();
		try {
			
			pstmt = con.prepareStatement(sql);
			
			pstmt.setInt(1, storeId);
			rs=pstmt.executeQuery();
			List<StoreItemsDTO> storeItemsDTOs = new ArrayList<StoreItemsDTO>();
			StoreItemsDTO storeItemsDTO = null;
			while(rs.next())
			{
				storeItemsDTO =  new StoreItemsDTO();
				storeItemsDTO.setAttributeCategory(rs.getString("AttributeCategory")  == null ? "" : rs.getString("AttributeCategory"));
				storeItemsDTO.setComments(rs.getString("comments")  == null ? "" : rs.getString("comments"));
				storeItemsDTO.setConsoleName(rs.getString("CONSOLE_NAME")  == null ? "" : rs.getString("CONSOLE_NAME"));
				storeItemsDTO.setConsoleSerialNumber(rs.getString("CONSOLE_SNO")  == null ? "" : rs.getString("CONSOLE_SNO"));
				storeItemsDTO.setFixtureName(rs.getString("FIXTURE_NAME")  == null ? "" : rs.getString("FIXTURE_NAME"));
				storeItemsDTO.setFixtureSerialNumber(rs.getString("FIXTURE_SNO")  == null ? "" : rs.getString("FIXTURE_SNO"));
				storeItemsDTO.setModel(rs.getString("Model")  == null ? "" : rs.getString("Model"));
				storeItemsDTO.setQty(rs.getString("QTY") == null ? "" : rs.getString("QTY"));
				storeItemsDTOs.add(storeItemsDTO);
			}
			
			return storeItemsDTOs;
		} catch (SQLException e) {
			//TenantLogger.error(""+tenantId, "Exception Occured while executing query - getStoreList", e);
			System.out.println(tenantId+"- Exception Occured while executing query - getStoreList " + e.getMessage() +" " + Calendar.getInstance().getTime());
		} finally {
			ConnectionManager.instance().cleanUp(rs, pstmt, null);
		}
	
		return null;
	}

}
