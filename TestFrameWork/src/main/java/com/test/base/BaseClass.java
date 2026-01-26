package com.test.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	WebDriver driver;
	Properties prop;
	FileInputStream fis;
	
	@BeforeTest
	public void setup() throws IOException {
		
		driver = new ChromeDriver();
		prop = new Properties();
		
		if(driver==null) {
			fis =  new FileInputStream("D:\\Java_Practice\\TestFrameWork\\src\\main\\resources\\config.properties");

			prop.load(fis);
		}
		
		
		String browserName = prop.getProperty("browser");

		if (browserName.equalsIgnoreCase("chrome")) {

		    WebDriverManager.chromedriver().setup();
		    driver = new ChromeDriver();

		} if (browserName.equalsIgnoreCase("firefox")) {

		    WebDriverManager.firefoxdriver().setup();
		    driver = new FirefoxDriver();

		} else if (browserName.equalsIgnoreCase("edge")) {

		    WebDriverManager.edgedriver().setup();
		    driver = new EdgeDriver();
		}

		driver.get(prop.getProperty("testurl"));




		
	}
	
	@AfterTest
	public void teardown() {
		
		
		driver.close();
	}
	
	

	
	
		
		
	
}
