package com.es.surfbi.util;

import java.math.RoundingMode;
import java.text.DecimalFormat;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class FormatNumber {
	
	private static final Logger	log	= LoggerFactory.getLogger(FormatNumber.class);
	
	public static String formatValue(Double valueToFormat,String format){
		if (StringUtils.isEmpty(format)) {
			format = "##.##";
		}
		String formattedValue = "";
		try {
			DecimalFormat decimalFormat = new DecimalFormat(format);
			formattedValue = decimalFormat.format(valueToFormat);
		} catch (Exception e) {
			// TODO: handle exception
			log.info( "Unable to convert format.");
		}
		return formattedValue;
	}
	public static String formatValueWithRounding(Double valueToFormat,String format,RoundingMode mode){
		if (StringUtils.isEmpty(format)) {
			format = "##.##";
		}
		String formattedValue = "";
		try {
			DecimalFormat decimalFormat = new DecimalFormat(format);
			decimalFormat.setRoundingMode(mode);
			formattedValue = decimalFormat.format(valueToFormat);
		} catch (Exception e) {
			// TODO: handle exception
			log.info( "Unable to convert format.");
		}
		return formattedValue;
	}
	
	public static String toString(Double valueToFormat, String format){
		String formattedValue = "";
		try {
			if (StringUtils.isEmpty(format)) {
				format = "%02d";
			}
			formattedValue = String.format(format, valueToFormat);
		} catch (Exception e) {
			// TODO: handle exception
			log.info( "Unable to convert format.");
		}
		return formattedValue;
	}
	public static String toString(Integer valueToFormat, String format){
		String formattedValue = "";
		try {
			if (StringUtils.isEmpty(format)) {
				format = "%02d";
			}
			formattedValue = String.format(format, valueToFormat);
		} catch (Exception e) {
			// TODO: handle exception
			log.info( "Unable to convert format.");
		}
		return formattedValue;
	}
	
	public static double roundDecimals(Double value,String format) {
		double roundedValue = 0.0;
		try {
			DecimalFormat twoDForm = new DecimalFormat(format);
			roundedValue = Double.valueOf(twoDForm.format(value));
		} catch (Exception e) {
			// TODO: handle exception
			log.info( "Unable to convert format.");
		}
		return roundedValue;
	}
}
