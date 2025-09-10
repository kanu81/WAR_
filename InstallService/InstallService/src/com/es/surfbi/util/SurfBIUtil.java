package com.es.surfbi.util;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class SurfBIUtil {
	 private static final String ALGORITHM = "AES";
	    private static final byte[] keyValue = 
	        new byte[] { 'T', 'h', 'i', 's', 'I', 's', 'A', 'S', 'e', 'c', 'r', 'e', 't', 'K', 'e', 'y' };

	     public static String encrypt(String valueToEnc) throws Exception {
	        Key key = generateKey();
	        Cipher c = Cipher.getInstance(ALGORITHM);
	        c.init(Cipher.ENCRYPT_MODE, key);
	        byte[] encValue = c.doFinal(valueToEnc.getBytes());
	        String encryptedValue = SurfBIBase64.encode(encValue);
	        return encryptedValue;
	    }

	    public static String decrypt(String encryptedValue) throws Exception {
	        Key key = generateKey();
	        Cipher c = Cipher.getInstance(ALGORITHM);
	        c.init(Cipher.DECRYPT_MODE, key);
	        byte[] decordedValue = SurfBIBase64.decode(encryptedValue);
	        byte[] decValue = c.doFinal(decordedValue);
	        String decryptedValue = new String(decValue);
	        return decryptedValue;
	    }

	    private static Key generateKey() throws Exception {
	        Key key = new SecretKeySpec(keyValue, ALGORITHM);
	        // SecretKeyFactory keyFactory = SecretKeyFactory.getInstance(ALGORITHM);
	        // key = keyFactory.generateSecret(new DESKeySpec(keyValue));
	        return key;
	    }
	    public static void main(String[] args) throws Exception {
//	    		System.out.println(" DeCRYPT : " + SurfBIUtil.decrypt("4epB]Ucdu3")) ;
	    		System.out.println(" Oracle ENCRYPT : " + SurfBIUtil.encrypt("Welcome@135")) ;
	    		System.out.println(" Oracle DeCRYPT : " + SurfBIUtil.decrypt("8gG9zoGKkr5O3HzedesRiw==")) ;
	    }
	    
	 	
		public static boolean stringCheck(String input) {
			Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
			Matcher matcher = pattern.matcher(input);
			boolean isChecked = matcher.find();
			return isChecked;
		}
		public static boolean convertToBoolean(String str) {

			if ("Y".equalsIgnoreCase(str)) {
				return true;
			} else {
				return false;
			}
		}
		
		/**
		 * 
		 * @param str
		 * @return
		 */
		public static boolean isStringNullOrEmpty(String str) {
			if(str == null) {
				return true;
			} else if(str.trim().equals("")){
				return true;
			} else {
				return false;
			}
		}
		
		public static boolean isAValidNumber(String number) 
		{
			if(number != null && number.trim().length() > 0)
			{
				try {
					Integer.parseInt(number);
					return true;
				}catch(NumberFormatException e) {
					return false;
				}
			}
			return false;
		}
		
		public static void copyfile(String srFile, String dtFile)
		{
			try{
				File f1 = new File(srFile);
				File f2 = new File(dtFile);
				InputStream in = new FileInputStream(f1);
				OutputStream out = new FileOutputStream(f2);
				
				byte[] buf = new byte[1024];
				int len;
				while ((len = in.read(buf)) > 0){
					out.write(buf, 0, len);
				}
				in.close();
				out.close();

			} catch(FileNotFoundException ex){
				System.out.println(ex.getMessage() + " in the specified directory.");  	 
			} catch(IOException e){
				System.out.println("IOException Occured while copying the file from work to Main Area");
			}
		}
		
		public static <T, E> T getKeyByValue(Map<T, E> map, E value)
		{
			if(map==null)
			{
				return null;
			}
			for (Entry<T, E> entry : map.entrySet())
			{
				if (value.equals(entry.getValue()))
				{
					return entry.getKey();
				}
			}
			return null;
		}
}
