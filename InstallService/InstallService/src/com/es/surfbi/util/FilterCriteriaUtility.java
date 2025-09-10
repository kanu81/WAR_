package com.es.surfbi.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import com.es.surfbi.dto.FilterCriteria;
import com.es.surfbi.dto.FilterDTO;
import com.fcs.surfbi.generic.ws.client.dto.Config;


public class FilterCriteriaUtility {
	public static final String OPERATOR_IN = "IN";
	public static final String OPERATOR_BETWEEN = "BETWEEN";
	public static final String OPERATOR_EQ_PATTERN = "EQ_PATTERN";
	public static final String OPERATOR_GRETER_THAN = "GT";
	public static final String OPERATOR_LESS_THAN = "LT";
	public static final String OPERATOR_GRETER_THAN_EQUAL = "GTE";
	public static final String OPERATOR_LESS_THAN_EQUAL = "LTE";
	public static final String OPERATOR_NOT_IN = "NIN";
	public static final String OPERATOR_EQUAL = "EQ";
	public static final String OPERATOR_DATE_BETWEEN = "DATEBETWEEN";
	public static final String OPERATOR_OR = "OR";
	public static final String OPERATOR_AND = "AND";
	public static final String SPLIT_OPERATOR = "#";
	public static final String TYPE_STRING = "String";
	public static final String TYPE_INTEGER = "Integer";
	public static final String TYPE_DOUBLE = "Double";
	public static final String TYPE_BOOLEAN = "Boolean";
	public static final String TYPE_FLOAT = "Float";
	public static final String TYPE_LONG = "Long";

	
	

	/**
	 * 
	 * @param filterInputParams
	 * @param filterInputParamsNamesWithOperators
	 * @param renameFilterInputParams
	 * @return
	 */
	public static FilterCriteria getPreparedFilterCriteria(Map<String, String> filterInputParams , Map<String, String>filterInputParamsNamesWithOperators,Map<String, String> renameFilterInputParams,Config config ) {
	
		return getPreparedFilterCriteria(null, filterInputParams, filterInputParamsNamesWithOperators, renameFilterInputParams,null,null,config);
	}
	
	/**
	 * 
	 * @param filterInputParams
	 * @return
	 */
	public static FilterCriteria getPreparedFilterCriteria(Map<String, String> filterInputParams,Config config  ) {
		
		return getPreparedFilterCriteria(null, filterInputParams,null,null,null,null,config);
	}
	
		/**
		 * 
		 * @param filterInputParams
		 * @param filterInputParamsNamesWithOperators
		 * @return
		 */
	public static FilterCriteria getPreparedFilterCriteria(Map<String, String> filterInputParams,Map<String, String>filterInputParamsNamesWithOperators,Config config  ) {
		
		return getPreparedFilterCriteria(null, filterInputParams,filterInputParamsNamesWithOperators,null,null,null,config);
	}
	
	/**
	 * 
	 * @param filterInputParams
	 * @param filterInputParamsOperatorsOrRenameAttributes
	 * @param isRenameAttribute
	 * @return
	 */
	public static FilterCriteria getPreparedFilterCriteria(Map<String, String> filterInputParams,Map<String, String>filterInputParamsOperatorsOrRenameAttributes ,Boolean isRenameAttribute,Config config ) {
		if(isRenameAttribute==null || !isRenameAttribute) {
		return getPreparedFilterCriteria(null, filterInputParams,filterInputParamsOperatorsOrRenameAttributes,null,null,null,config);
		}else {
			
			return getPreparedFilterCriteria(null, filterInputParams,null,filterInputParamsOperatorsOrRenameAttributes,null,null,config);
		}
	}


	
	
	
	
	/**
	 * Adds FilterDto to FilterCriteria  
	 * @param fc Accepts FilterCriteria Object or null  
	 * @param filterInputParams inputParameters as map key contains "filter name" and value contains "input value"
	 * @param filterInputParamsOperators accepts a map or null if we want to place custom operators then add those custom operators 
	 * as input "param name" as "key" and "operator" as "value"  otherwise it provides default "IN" OPERATOR
	 * @param renameFilterInputParams accepts a map or null if we want to change attribute name which is not satisfied by inputParamNames
	 * then add those inputParamNames as key and that attribute name as value 
	 * @param ignoreFilterInputParam accepts input param name those are not to include in filter but are available in input params
	 * @return a FilterCriteria Object which contains all filters
	 */
	public static FilterCriteria getPreparedFilterCriteria(FilterCriteria fc , Map<String, String> filterInputParams , Map<String, String>filterInputParamsNamesWithOperators,Map<String, String> renameFilterInputParams,Set<String> ignoreFilterInputParams,Set<String> forceSpecialCharsSingleSelect,Config config) {
		if(fc==null) {
		fc = new FilterCriteria();
		}
		if(ignoreFilterInputParams==null)
		{
			ignoreFilterInputParams= new HashSet<>();
			
		}
		if(forceSpecialCharsSingleSelect==null) {
			forceSpecialCharsSingleSelect= new HashSet<>();
		}
		Set<String> filterInputParamsKeySet =new HashSet<>();
		Set<String> renameFilterInputParamsSet =new HashSet<>();
		Set<String> filterInputParamsOperatorsSet = new HashSet<>();
		if(filterInputParams!=null) {
			filterInputParamsKeySet=	filterInputParams.keySet();
		}
		
		if(renameFilterInputParams!=null) {
			renameFilterInputParamsSet= renameFilterInputParams.keySet();
					
		}
		
		if(filterInputParamsNamesWithOperators!=null) {
			filterInputParamsOperatorsSet =	filterInputParamsNamesWithOperators.keySet();
		}
		
		if(filterInputParamsKeySet!=null&& filterInputParamsKeySet.size()>0) {
		for (String inputParam : filterInputParamsKeySet) {
			if(!ignoreFilterInputParams.contains(inputParam)) {
			FilterDTO filterDTO = new FilterDTO();
			if(renameFilterInputParamsSet.contains(inputParam)) {
				filterDTO.setAttribbuteName(renameFilterInputParams.get(inputParam));	
			}else {
				filterDTO.setAttribbuteName(inputParam);	
			}
			
			if(filterInputParamsOperatorsSet.contains(inputParam)) {
				filterDTO.setOperator(filterInputParamsNamesWithOperators.get(inputParam));	
			}else {
				filterDTO.setOperator(OPERATOR_IN);	
			}
			
			String inputValue =	filterInputParams.get(inputParam);

			if(inputValue!=null && !inputValue.isEmpty()) {
			if(forceSpecialCharsSingleSelect.contains(inputParam)) {
				filterDTO.addValue(inputValue);
				if(filterInputParamsNamesWithOperators.get(inputParam)!=null && !filterInputParamsNamesWithOperators.get(inputParam).equalsIgnoreCase(FilterCriteriaUtility.OPERATOR_NOT_IN )
						&&!filterInputParamsNamesWithOperators.get(inputParam).equalsIgnoreCase(FilterCriteriaUtility.OPERATOR_BETWEEN )
						&&!filterInputParamsNamesWithOperators.get(inputParam).equalsIgnoreCase(FilterCriteriaUtility.OPERATOR_NOT_IN )
						&&!filterInputParamsNamesWithOperators.get(inputParam).equalsIgnoreCase(FilterCriteriaUtility.OPERATOR_DATE_BETWEEN)
						) {
				filterDTO.setOperator(OPERATOR_IN);
				}
			}else {
					String[] valueArr  = inputValue .split(SPLIT_OPERATOR);
					for (String value : valueArr) {
						filterDTO.addValue(value);
					}
			}

			fc.addFilter(filterDTO);
			}
			
		}
		}
		}
		
		return fc;
	}
	private static FilterDTO getTypeStringFilter(String[] valArr, String filterName, String operator) {
		// TODO Auto-generated method stub
		FilterDTO fdto = new  FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		
		if(valArr!=null && valArr.length>0) {
		for (String val : valArr) {
			try {
			fdto.addValue(val);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		}
		return fdto;
	}
	
	/**
	 * 
	 * @param fc
	 * @param filterInputParams
	 * @param filterInputParamsNamesWithOperators
	 * @param renameFilterInputParams
	 * @param ignoreParams
	 * @return
	 */
	public static FilterCriteria getPreparedFilterCriteriaIgnoringFewInputs(FilterCriteria fc , Map<String, String> filterInputParams , Map<String, String>filterInputParamsNamesWithOperators,Map<String, String> renameFilterInputParams , Set<String> ignoreParams,Config config) {
		if(ignoreParams!=null &&ignoreParams.size()>0) {
			for (String ignoreParamName : ignoreParams) {
				
				filterInputParams.remove(ignoreParamName);
				}
		}
		return getPreparedFilterCriteria(fc,filterInputParams,filterInputParamsNamesWithOperators,renameFilterInputParams,null,null,config);
	}
	
	public static void main(String[] args) {
		
		getISODateBetweenTwoDatesFilterDto("02-12-2018", "02-13-2018", "fromDate", ISODate.MONTH_DAY_FORMAT, ISODate.defaultTimeZone, new Config());
		

	}
	
	/**
	 * 
	 * @param fc accepts null or existing FilterCriteria Object   
	 * @param filterInputParams accepts a map contains filter name as key and filter values as values (multiple values With # separator)
	 * @param filterInputParamNamesWithOperators accepts null or map contains filterName as key and Operator as value 
	 * @param renameFilterInputParamNames accepts null or a map contains filter name as key and rename filter name as value
	 * @param ignoreFilterInputParams accepts null or a set that contains the filters that should not be included in filter
	 * @param dataTypeMultiParam accepts null or a map that contains filter name as key and data type of filter value as value in String Format
	 * @param config accepts config object
	 * @return FilterCriteria contains prepared FilterCriteria with inputed details htere is no chance of returning null
	 */
	public static FilterCriteria getPreparedFilterCriteriaBasedOnDataType(FilterCriteria fc,Map<String, ?> filterInputParams, Map<String, String> filterInputParamNamesWithOperators,Map<String, String> renameFilterInputParamNames, Set<String> ignoreFilterInputParams,Map<String, String> dataTypeMultiParam, Config config) {
		if (fc == null) {
			fc = new FilterCriteria();
		}
		
		filterInputParams = removeIgnoredParams(filterInputParams, ignoreFilterInputParams);
		filterInputParams = renameFilterNames(filterInputParams, renameFilterInputParamNames);
		if (dataTypeMultiParam == null) {
			dataTypeMultiParam = new HashMap<>();
		}
		
		Set<String> filterNamesSet = new HashSet<>();
		if (filterInputParams != null) {
			filterNamesSet = filterInputParams.keySet();
		}

		for (String filterName : filterNamesSet) {
			FilterDTO filterDto =null;
			Object obj = filterInputParams.get(filterName);
			String operator = OPERATOR_IN;
			if(filterInputParamNamesWithOperators!=null && filterInputParamNamesWithOperators.containsKey(filterName)) {
				operator= filterInputParamNamesWithOperators.get(filterName);
			}
			
			if (obj instanceof String) {
				String val = (String) obj;
				String [] valArr = val.split(AppConstants.SPLIT_DELIMETER);
				String type = dataTypeMultiParam.get(filterName);
				
				
				if(type!=null) {
					
				if (TYPE_INTEGER.equalsIgnoreCase(type)) {
					
					
					filterDto= getTypeIntFilter(valArr,filterName,operator);
				}else if(TYPE_FLOAT.equalsIgnoreCase(type)) {
					filterDto= getTypeFloatFilter(valArr, filterName, operator);
				}else if(TYPE_DOUBLE.equalsIgnoreCase(type)) {

					filterDto= getTypeDoubleFilter(valArr, filterName, operator);
				}else if(TYPE_LONG.equalsIgnoreCase(type)) {

					filterDto= getTypeLongFilter(valArr, filterName, operator);
				}else if(TYPE_BOOLEAN.equalsIgnoreCase(type)) {

					filterDto= getTypeBooleanFilter(valArr, filterName, operator);
				} else {

					filterDto= getTypeStringFilter(valArr, filterName, operator);
				}	
			}else {
				//type null
				filterDto= getTypeStringFilter(valArr, filterName, operator);
				
			}
			}
				else {
				// add Filter directly
					filterDto= getObjectFilter(obj, filterName, operator);
					
			}
			
			fc.addFilter(filterDto);
		}

		return fc;
	}

	private static FilterDTO getObjectFilter(Object obj, String filterName, String operator) {
		FilterDTO fdto = new  FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		fdto.addValue(obj);
		return fdto;
	}

	private static FilterDTO getTypeIntFilter(String[] valArr, String filterName, String operator) {
		FilterDTO fdto = new  FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		
		if(valArr!=null && valArr.length>0) {
		for (String val : valArr) {
			try {
			fdto.addValue(Integer.parseInt(val));
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		}
		return fdto;
	}
	
	private static FilterDTO getTypeFloatFilter(String[] valArr, String filterName, String operator) {
		// TODO Auto-generated method stub
		FilterDTO fdto = new  FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		
		if(valArr!=null && valArr.length>0) {
		for (String val : valArr) {
			try {
			fdto.addValue(Float.parseFloat(val));
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		}
		return fdto;
	}
	private static FilterDTO getTypeDoubleFilter(String[] valArr, String filterName, String operator) {
		// TODO Auto-generated method stub
		FilterDTO fdto = new  FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		
		if(valArr!=null && valArr.length>0) {
		for (String val : valArr) {
			try {
			fdto.addValue(Double.parseDouble(val));
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		}
		return fdto;
	}
	
	private static FilterDTO getTypeLongFilter(String[] valArr, String filterName, String operator) {
		// TODO Auto-generated method stub
		FilterDTO fdto = new  FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		
		if(valArr!=null && valArr.length>0) {
		for (String val : valArr) {
			try {
			fdto.addValue(Long.parseLong(val));
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		}
		return fdto;
	}
	private static FilterDTO getTypeBooleanFilter(String[] valArr, String filterName, String operator) {
		FilterDTO fdto = new  FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		
		if(valArr!=null && valArr.length>0) {
		for (String val : valArr) {
			try {
			fdto.addValue(Boolean.parseBoolean(val));
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		}
		return fdto;
	}
	private static Map<String, ?> renameFilterNames(Map<String, ?> filterInputParams,
			Map<String, String> renameFilterInputParamNames) {
		if(renameFilterInputParamNames!=null  && filterInputParams!=null) {
		Set<String>	renameFilterSet =	renameFilterInputParamNames.keySet();
		Map<String, Object> filterParams = new HashMap<>();
		for (String inputParamName : renameFilterSet) {
			if(filterInputParams.containsKey(inputParamName)) {
			filterParams.put(renameFilterInputParamNames.get(inputParamName).toString(),filterInputParams.remove(inputParamName));
			}
		}
		Set<String> inputParamsKeySet = filterInputParams.keySet();
		for (String inputKey : inputParamsKeySet) {
		filterParams.put(inputKey, filterInputParams.get(inputKey));
		}
		return filterParams;
		}else {
			
			return filterInputParams;
		}
	}
	/**
	 *  
	 * @param filterInputParams contains input filters filter name as key and value as value
	 * @param ignoreFilterInputParams accepts a set contains filterNames which should not be included in filter criteria
	 * @return returns a map contains actual filters after removing  "ignoring filters"
	 */
	public static Map<String, ?> removeIgnoredParams(Map<String, ?> filterInputParams,
			Set<String> ignoreFilterInputParams) {
		if(ignoreFilterInputParams!=null && filterInputParams!=null)
		{
			for (String input : ignoreFilterInputParams) {
				if(filterInputParams!=null && filterInputParams.containsKey(input)) {
					filterInputParams.remove(input);
				}
			}
		}
		return filterInputParams;
	}
	public static FilterDTO getISODatesFilterDto(String fDate, String filterName, String operator, String fromFormat,String timeZone, Config config) {
		FilterDTO fdto = new FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(operator);
		fdto.addValue(getFormatedDateValue(fDate, fromFormat, ISODate.ISODateFormat, timeZone, config));
		if (operator.equalsIgnoreCase(OPERATOR_BETWEEN)) {
			String[] endDateArr = getFormatedDateValue(fDate, fromFormat, ISODate.ISODateFormat, timeZone, config)
					.split("T");
			if (endDateArr.length > 0) {
				fdto.addValue(endDateArr[0] + AppConstants.ISO_MAX_TIME);
			}
		}
	return fdto;
	}
	
	public static FilterDTO getISODateBetweenTwoDatesFilterDto(String fDate,String tDate, String filterName,String fromFormat,String timeZone, Config config) {
		if(timeZone == null) {
			timeZone = ISODate.defaultTimeZone;
		}
		FilterDTO fdto = new FilterDTO();
		fdto.setAttribbuteName(filterName);
		fdto.setOperator(OPERATOR_BETWEEN);
		fdto.addValue(getFormatedDateValue(fDate, fromFormat, ISODate.ISODateFormat, timeZone, config));
		
			String[] endDateArr = getFormatedDateValue(tDate, fromFormat, ISODate.ISODateFormat, timeZone, config)
					.split(AppConstants.ISO_T_DELIMETER);
			if (endDateArr.length > 0) {
				fdto.addValue(endDateArr[0] + AppConstants.ISO_MAX_TIME);
			}
	return fdto;
	}
//	public static FilterDTO getDatesFilterDto(String fDate, String filterName, String operator, String fromFormat,String toFormat,
//		String timeZone, Config config) {
//		FilterDTO fdto = new FilterDTO();
//		fdto.setAttribbuteName(filterName);
//		fdto.setOperator(operator);
//		String date = getFormatedDateValue(fDate, fromFormat,toFormat, timeZone, config);
//		fdto.addValue(date);
//		if(operator.equalsIgnoreCase(OPERATOR_DATE_BETWEEN)) {
//			fdto.addValue(addDays(date,toFormat,timeZone,1,config));
//		}
//		return fdto;
//	}
//	private static String addDays(String date, String toFormat, String timeZone,Integer noOfDays, Config config) {
//		SimpleDateFormat sdf = new SimpleDateFormat(toFormat);
//		sdf.setTimeZone(TimeZone.getTimeZone(timeZone));
//		try {
//			return sdf.format(ISODate.addDays(sdf.parse(date), noOfDays, timeZone));
//		} catch (ParseException e) {
//			e.printStackTrace();
//		}
//		return AppConstants.EMPTY_STRING;
//	}

	private static String getFormatedDateValue(String date, String fromFormat, String toFormat,String timeZone,Config config) {
		/*if(timeZone==null)
		{
		timeZone=ISODate.defaultTimeZone;
		}
		SimpleDateFormat sdf = new SimpleDateFormat(fromFormat);
		SimpleDateFormat toSdf = new SimpleDateFormat(toFormat);
		sdf.setTimeZone(TimeZone.getTimeZone(timeZone));
		toSdf.setTimeZone(TimeZone.getTimeZone(timeZone));
			try {
				Date parsedFDate = sdf.parse(date);
				return toSdf.format(parsedFDate);
			} catch (ParseException e) {
				e.printStackTrace();
			}*/
		return ISODate.convertBetweenFormats(date, fromFormat, toFormat);
	}	
	
	
}
