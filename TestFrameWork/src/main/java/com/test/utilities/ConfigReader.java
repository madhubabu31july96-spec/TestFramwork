package com.test.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	
	
	
	public static void loadProperties() throws IOException {
		
		FileInputStream fis =  new FileInputStream("D:\\Java_Practice\\TestFrameWork\\src\\main\\resources\\config.properties");
		
	    Properties prop = new Properties();
	    prop.load(fis);
	    

		
		
	}
	

	public static void locProperties() throws IOException {
		
		FileInputStream fis =  new FileInputStream("D:\\Java_Practice\\TestFrameWork\\src\\main\\resources\\loc.properties");
		
	    Properties prop = new Properties();
	    prop.load(fis);
	    

		
		
	}
	
	
	
	
	
	
	
	
	

}
