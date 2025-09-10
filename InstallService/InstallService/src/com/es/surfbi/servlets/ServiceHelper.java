package com.es.surfbi.servlets;

import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;

public class ServiceHelper {
	private static final Logger log = LoggerFactory.getLogger(ServiceHelper.class.getName());
	
	public static Integer getInstallIdFromSession(HttpServletRequest req){
		String installIdStr = null;
		Integer installId = null;
		if(req.getSession().getAttribute("installId") != null){
			installIdStr = (String)req.getSession().getAttribute("installId");
			installId = Integer.parseInt(installIdStr);
		}
		if(installId == null){
			log.error("Install id is not available in user session.");
			req.setAttribute("msg", "Organization is not found. Please login again!!");
		}
		return installId;
	}
	
	public static Integer getUserIdFromSession(HttpServletRequest req){
		String userIdStr = null;
		Integer userId = null;
		if(req.getSession().getAttribute("userId") != null){
			userIdStr = (String)req.getSession().getAttribute("userId");
			userId = Integer.parseInt(userIdStr);
		}
		if(userId == null){
			log.error("User id is not available in user session.");
			req.setAttribute("msg", "User not found. Please login again!!.");
		}
		return userId;
	}
	
	public static String getContextFromSession(HttpServletRequest req){
		String context = null;
		
		if(req.getSession().getAttribute("context") != null){
			context = (String)req.getSession().getAttribute("context");
			
		}
		if(context == null){
			log.error("User id is not available in user session.");
			req.setAttribute("msg", "User not found. Please login again!!.");
		}
		return context;
	}
	
	public static String getDefaultContextFromSession(HttpServletRequest req){
		String context = null;
		
		if(req.getSession().getAttribute("defaultContext") != null){
			context = (String)req.getSession().getAttribute("defaultContext");
			
		}
		if(context == null){
			log.error("User id is not available in user session.");
			req.setAttribute("msg", "User not found. Please login again!!.");
		}
		return context;
	}
	
	public static String replaceFilterCondition(String query){

		/*ArrayList<String> sqlOperators = new ArrayList<String>(Arrays.asList("+","-","*","/","=","<",">","IS NULL","LIKE","BETWEEN",
												"IN","EXISTS","OR","AND","Any","SOME","ALL"));
		boolean flag;
		while(query.toLowerCase().indexOf(RWConstants.FILTER_CONDITION.toLowerCase()) != -1){
			flag = false;
			
			int indexOfFilterCondition = query.toLowerCase().indexOf(RWConstants.FILTER_CONDITION.toLowerCase());
			int indexOfWhere = query.toLowerCase().indexOf("where");
			
			String subString = query.substring(indexOfWhere + 5, indexOfFilterCondition + RWConstants.FILTER_CONDITION.length()).trim();
			
			while(subString.toLowerCase().indexOf("where") != -1){
				int subStringIndexOfWhere = subString.toLowerCase().indexOf("where");
				int subStringIndexOfFilterCondition = subString.toLowerCase().indexOf(RWConstants.FILTER_CONDITION.toLowerCase());
				subString = subString.substring(subStringIndexOfWhere + 5, subStringIndexOfFilterCondition + RWConstants.FILTER_CONDITION.length()).trim();
			}
			
			Iterator<String> itr = sqlOperators.iterator();
			while(itr.hasNext()){
				String token = itr.next();
				if(subString.toLowerCase().indexOf(token.toLowerCase()) != -1){
					query = query.substring(0, indexOfFilterCondition) + " and " + RWConstants.REPLACE_FILTER_CONDITION + query.substring(indexOfFilterCondition+RWConstants.FILTER_CONDITION.length(), query.length());//query.replace(SurfBIAdminContstants.FILTER_CONDITION, "and " + SurfBIAdminContstants.REPLACE_FILTER_CONDITION);
					flag = true;
					break;
				}
			}
			if(!flag){
				query = query.substring(0, indexOfFilterCondition) + " " + RWConstants.REPLACE_FILTER_CONDITION + query.substring(indexOfFilterCondition+RWConstants.FILTER_CONDITION.length(), query.length());
			}
		}*/
		
		query = query.replaceAll("(?)&filter_condition", "");
		
		return query;
	}
}
