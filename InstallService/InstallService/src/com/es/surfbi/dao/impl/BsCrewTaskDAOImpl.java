package com.es.surfbi.dao.impl;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

public class BsCrewTaskDAOImpl {
	public String constructQueryParam(Map<String, Object> dropMap) {
		StringBuilder sb = new StringBuilder();
        for (Map.Entry<?,?> entry : dropMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(String.format("%s=%s",
                urlEncodeUTF8(entry.getKey()!=null?entry.getKey().toString():""),
                urlEncodeUTF8(entry.getValue()!=null?entry.getValue().toString():"")
            ));
        }
        return sb.toString();
	}
	
	static String urlEncodeUTF8(String s) {
        try {
            return URLEncoder.encode(s, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException(e);
        }
    }
}
