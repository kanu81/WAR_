package com.es.surfbi.mail;

import java.util.Random;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

public class TokenGenerator 
{ 
	private static final Logger mLogger = LoggerFactory.getLogger(TokenGenerator.class.getName());
    public static void main(String[] args) 
    { 
        // Length of your password as I have choose 
        // here to be 8 
        int length = 6; 
        System.out.println(uniqueKeyGenerator(length)); 
    } 
  
    // This our Password generating method 
    // We have use static here, so that we not to 
    // make any object for it 
    static char[] uniqueKeyGenerator(int len) 
    { 
        mLogger.info("Generating password using random() : "); 
        mLogger.info("Your new password is : "); 
  
        // A strong password has Cap_chars, Lower_chars, 
        // numeric value and symbols. So we are using all of 
        // them to generate our password 
        String Capital_chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; 
        String Small_chars = "abcdefghijklmnopqrstuvwxyz"; 
        String numbers = "0123456789"; 
               // String symbols = "!@#$%^&*_=+-/.?<>)"; 
  
  
        String values = Capital_chars + Small_chars + 
                        numbers ;//+ symbols; 
  
        // Using random method 
        Random rndm_method = new Random(); 
  
        char[] password = new char[len]; 
  
        for (int i = 0; i < len; i++) 
        { 
            // Use of charAt() method : to get character value 
            // Use of nextInt() as it is scanning the value as int 
            password[i] = 
              values.charAt(rndm_method.nextInt(values.length())); 
  
        } 
        return password; 
    } 
} 