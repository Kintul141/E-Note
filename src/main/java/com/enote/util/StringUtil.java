package com.enote.util;

public class StringUtil {
	public static boolean isValid(String value) {
		return (value!=null && value.trim().length()>0)?true:false;
	}
		
}
