package com.nt.Practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class A26ValidateIpAddress {



	    public static boolean isValidIPAddress(String ip) {
	        // Regular expression for validating IPv4 addresses
	        String ipv4Pattern = "^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";

	        // Compile the regular expression
	        Pattern pattern = Pattern.compile(ipv4Pattern);

	        // Create a Matcher object to match the input against the pattern
	        Matcher matcher = pattern.matcher(ip);

	        // Return true if the input matches the pattern, false otherwise
	        return matcher.matches();
	    }

	    public static void main(String[] args) {
	        String[] ips = {"192.168.1.1", "255.255.255.255", "127.0.0.1", "192.168.0.256", "10.0.0.", "1.1.1.1.1"};

	        for (String ip : ips) {
	            System.out.println(ip + ": " + (isValidIPAddress(ip) ? "Valid" : "Invalid"));
	        }
	    }
	
}
