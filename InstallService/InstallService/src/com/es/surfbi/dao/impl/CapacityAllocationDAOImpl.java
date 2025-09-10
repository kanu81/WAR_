package com.es.surfbi.dao.impl;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.json.JsonArray;
import javax.json.JsonObject;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.es.surfbi.documents.CapacityAllocationDocument;
import com.es.surfbi.documents.CapacityAllocationParseEntity;
import com.es.surfbi.documents.OrganizationDocument;
import com.es.surfbi.dto.FilterCriteria;
import com.es.surfbi.dto.FilterDTO;
import com.es.surfbi.util.APICalling;
import com.es.surfbi.util.DocumentFactory;
import com.es.surfbi.util.ESCloudException;
import com.es.surfbi.util.ISODate;
import com.es.surfbi.util.ResourceURLs;
import com.fcs.surfbi.generic.ws.client.dto.Config;
import com.fcs.surfbi.generic.ws.client.dto.IntegrationLayerResponse;
import com.fcs.surfbi.generic.ws.client.dto.Request;
import com.fcs.surfbi.generic.ws.client.dto.Response;

public class CapacityAllocationDAOImpl {
	private static final Logger log = LoggerFactory.getLogger(CapacityAllocationDAOImpl.class);
	private static final Integer SHOW_CAPACITY_ALLOCATION_MAX_DAYS = 30;

	public List<CapacityAllocationDocument> getCapacityAllocationEntries(Map<String, String> filters, Config config,
			Boolean explode) {
		log.info(">>getCapacityAllocationEntries:" + filters);
		List<CapacityAllocationDocument> capacityAllocations = new ArrayList<CapacityAllocationDocument>();
		log.info("Filters for getCapacityAllocationEntries : " + filters);
		String resource = ResourceURLs.capacityAllocation;
		if (explode)
			resource += "/explode/category";
		if (resource != null) {
			FilterCriteria filterCriteria = new FilterCriteria();
			String cat = filters.remove("category");
			filters.put("category", cat);
			log.info("*********************after category fileters:" + filters);

			if (filters.containsKey("fromDate") || filters.containsKey("toDate")) {
				String fromDate = filters.remove("fromDate");
				String toDate = filters.remove("toDate");
				log.info(">>getCapacityAllocationEntries:dates before conversion: fromDate:" + fromDate + "   toDate:"
						+ toDate);
				if (fromDate != null && !"".equals(fromDate) && toDate != null && !"".equals(toDate)) {
					try {
						if (isValidDateFormat(ISODate.MONTH_DAY_FORMAT, fromDate)) {
							fromDate = ISODate.convertBetweenFormats(fromDate, ISODate.MONTH_DAY_FORMAT,
									ISODate.ISO_DATE_ONLY_FORMAT);
						}
						if (isValidDateFormat(ISODate.MONTH_DAY_FORMAT, toDate)) {
							toDate = ISODate.convertBetweenFormats(toDate, ISODate.MONTH_DAY_FORMAT,
									ISODate.ISO_DATE_ONLY_FORMAT);
						}

						log.info(">>getCapacityAllocationEntries:dates after conversion: fromDate:" + fromDate
								+ "   toDate:" + toDate);
						/*
						 * Date fDate = ISODate.parse(fromDate,
						 * ISODate.ISO_DATE_ONLY_FORMAT,
						 * ISODate.defaultTimeZone); Date eDate =
						 * ISODate.parse(toDate, ISODate.ISO_DATE_ONLY_FORMAT,
						 * ISODate.defaultTimeZone);
						 */

						Integer days = ISODate.getDifferenceInDays(fromDate, toDate, ISODate.ISO_DATE_ONLY_FORMAT);
						log.info(">>getCapacityAllocationEntries:no of days:" + days);
						if (days >= 0) {
							if (days > SHOW_CAPACITY_ALLOCATION_MAX_DAYS)
								days = SHOW_CAPACITY_ALLOCATION_MAX_DAYS;
							filters.put("dateRangeStartDate", fromDate);
							filters.put("noOfDays", "" + (days + 1));
						}
					} catch (Exception e) {
						log.error("Exception occured in converting dates:", e);

					}
				}
			}
			if (!filters.containsKey("isToLoadOneTimeURL")) {

				if (filters.containsKey("operatingAreaId") && filters.get("operatingAreaId") != null
						&& !filters.get("operatingAreaId").isEmpty()) {
					Request operatingAreaReq = new Request();
					operatingAreaReq.setParameter("orgName", filters.remove("operatingAreaId"));
					OrganizationDocument orgDoc = getOperatingAreas(operatingAreaReq, config);
					if (orgDoc != null) {
						filters.put("operatingAreaId", orgDoc.id);
					}

				}
			}

			filters.remove("isToLoadOneTimeURL");

			if (filters != null && filters.size() > 0) {
				FilterDTO filter = null;
				for (Map.Entry<String, String> entry : filters.entrySet()) {
					filter = new FilterDTO();
					filter.setAttribbuteName(entry.getKey());
					if ("dateRangeStartDate".equalsIgnoreCase(entry.getKey())
							|| "noOfDays".equalsIgnoreCase(entry.getKey()))
						filter.setOperator("EQ");
					else if ("orgId".equalsIgnoreCase(entry.getKey())
							|| "operatingAreaId".equalsIgnoreCase(entry.getKey()))
						// filter.setOperator("EQ_CASE_SENSITIVE");
						filter.setOperator("EQ");
					else
						filter.setOperator("IN");
					String value = entry.getValue();
					if (value != null && !"".equals(value)) {
						String[] values = value.split(ResourceURLs.PROMPT_DELIMITER);
						for (int i = 0; i < values.length; i++) {
							filter.addValue(values[i]);
						}
						filterCriteria.addFilter(filter);
					}
				}
			}
			String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null, null, null, config);
			// String queryParam = DocumentFactory.getQueryParamFromMap(filters,
			// null , null, config);
			if (queryParam != null && !queryParam.equals("")) {
				try {
					resource = resource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				} catch (UnsupportedEncodingException e) {
				}
				JsonObject output = APICalling.callGETAPI(config.getUrl() + resource, config.getTenantId() + "",
						config.getToken());
				// JsonArray list = (JsonArray) output.get("list");
				// JsonObject resourceJson = null;
				CapacityAllocationParseEntity parseEntity = (CapacityAllocationParseEntity) DocumentFactory
						.createClassObjectFromJson(output, CapacityAllocationParseEntity.class,
								config.getTenantId() + "");
				if (parseEntity != null && parseEntity.list != null && parseEntity.list.size() > 0)
					capacityAllocations.addAll(parseEntity.list);
				log.info("Object Conversion complete");
			}
		}
		log.info("<<getCapacityAllocationEntries");
		return capacityAllocations;
	}

	public static boolean isValidDateFormat(String format, String dateValue) {
		SimpleDateFormat sdfrmt = new SimpleDateFormat(format);
		sdfrmt.setLenient(false);
		try {
			Date javaDate = sdfrmt.parse(dateValue);
			// System.out.println(dateValue + " is valid date format");
		}
		/* Date format is invalid */
		catch (ParseException e) {
			// System.out.println(dateValue + " is Invalid Date format");
			return false;
		}
		/* Return true if date format is valid */
		return true;
	}

	public OrganizationDocument getOperatingAreas(Request request, Config config) {
		Map<String, String> filters = request.getParameters();
		List<OrganizationDocument> operatingAreas = new ArrayList<OrganizationDocument>();

		try {
			log.info(">> getOperatingAreas" + filters);

			String operatingAreaResource = ResourceURLs.organizations;
			FilterCriteria filterCriteria = new FilterCriteria();
			FilterDTO filter;

			filter = new FilterDTO();
			filter.setAttribbuteName("levelCode");
			filter.setOperator("EQ");
			filter.addValue("L2");
			filterCriteria.addFilter(filter);

			if (!StringUtils.isEmpty(filters.get("orgName"))) {
				filter = new FilterDTO();
				filter.setAttribbuteName("orgName");
				filter.setOperator("EQ");
				filter.addValue(filters.get("orgName"));
				filterCriteria.addFilter(filter);
			}

			if (operatingAreaResource != null) {
				String queryParam = DocumentFactory.getQueryParamFromCriteria(filterCriteria, null, config);

				if (queryParam != null && !queryParam.equals("")) {
					operatingAreaResource = operatingAreaResource + "?query=" + URLEncoder.encode(queryParam, "utf-8");
				}

				JsonObject orgoutput = APICalling.callGETAPI(config.getUrl() + operatingAreaResource,
						config.getTenantId() + "", config.getToken());
				JsonArray jsonArray = null;

				if (orgoutput != null && orgoutput.containsKey("list")) {
					jsonArray = (JsonArray) orgoutput.get("list");
					operatingAreas = (List<OrganizationDocument>) DocumentFactory.createListOfClassObjectFromJson(
							jsonArray, OrganizationDocument.class, config.getTenantId() + "");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Exception occurred while getting the operatingAreas : -" + config.getUserName() + " : "
					+ e.getMessage());
			throw new ESCloudException("Exception occurred while getting the operatingAreas");
		}

		OrganizationDocument orgDoc = null;
		if (operatingAreas != null && !operatingAreas.isEmpty())
			orgDoc = operatingAreas.get(0);

		log.info("<< getOperatingAreas.." + orgDoc != null ? orgDoc.getId() : "null");

		return orgDoc;
	}

	public IntegrationLayerResponse getCapacityAllocationEntries(Request request, Config config) {
		log.info(">>Filters for getCapacityAllocationEntries : " + request.getParameters());
		Map<String, String> filters = request.getParameters();
		if (request.getParameters().containsKey("id")) {
			filters = new HashMap<String, String>();
			filters.put("id", request.getParameters().get("id"));
		} else {
			filters = request.getParameters();
		}

		/*
		 * if (filters.get("operatingAreaId") == null ||
		 * "".equals(filters.get("operatingAreaId") ) ) { return
		 * DocumentFactory.setErrorReponseForPostRequests(new
		 * ESCloudException("Please select the zone!"), "" +
		 * config.getTenantId()); }
		 */
		return parseForCapacityAllocations(getCapacityAllocationEntries(filters, config, true), config);
	}

	private IntegrationLayerResponse parseForCapacityAllocations(List<CapacityAllocationDocument> capacityAllocations,
			Config config) {
		IntegrationLayerResponse response = new IntegrationLayerResponse();
		List<Response> responseDTOs = new ArrayList<Response>();
		response.setResponseList(responseDTOs);
		Response responseDTO = null;
		if (capacityAllocations != null && capacityAllocations.size() > 0) {
			for (CapacityAllocationDocument capacityAllocation : capacityAllocations) {
				responseDTO = new Response();
				responseDTOs.add(responseDTO);

				responseDTO.setResponseData("id", capacityAllocation.id);
				responseDTO.setResponseData("activityTypeId", capacityAllocation.activityTypeId);
				responseDTO.setResponseData("orgId", capacityAllocation.orgId);
				responseDTO.setResponseData("orgName", capacityAllocation.orgName);
				responseDTO.setResponseData("operatingAreaId", capacityAllocation.operatingAreaId);
				responseDTO.setResponseData("sourceActivityTypeCode", capacityAllocation.sourceActivityTypeCode);
				responseDTO.setResponseData("enableALLCapacityDrill",
						((capacityAllocation.category != null && "ALL".equalsIgnoreCase(capacityAllocation.category)
								&& capacityAllocation.allottedAppointmentMins != null) ? "1" : "0"));
				responseDTO.setResponseData("date", capacityAllocation.date);
				responseDTO.setResponseData("slot", capacityAllocation.slot);
				responseDTO.setResponseData("category", capacityAllocation.category);
				responseDTO.setResponseData("allottedAppointmentMins",
						capacityAllocation.allottedAppointmentMins == null ? ""
								: capacityAllocation.allottedAppointmentMins + "");
				responseDTO.setResponseData("bookedAppointmentMins", capacityAllocation.bookedAppointmentMins == null
						? "" : capacityAllocation.bookedAppointmentMins + "");

				if (capacityAllocation.allottedAppointmentMins != null
						&& capacityAllocation.allottedAppointmentMins != 0) {
					Integer allotted = capacityAllocation.allottedAppointmentMins;
					Integer booked = capacityAllocation.bookedAppointmentMins == null ? 0
							: capacityAllocation.bookedAppointmentMins;
					responseDTO.setResponseData("availableMinutes", (allotted - booked) + "");
					/*
					 * if(booked != null && allotted != null && (booked ==
					 * allotted || booked>allotted)) {
					 * responseDTO.setResponseData("visualColorIndicator",
					 * "Red"); } else {
					 * responseDTO.setResponseData("visualColorIndicator",
					 * "Green"); }
					 */

				}
				DocumentFactory.addUserDefined(capacityAllocation, responseDTO);
			}
		}
		return response;
	}

}
