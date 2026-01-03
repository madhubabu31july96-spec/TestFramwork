package com.test.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstTest {

	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://surli.cc/riulfy");
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("nav-link-accountList-nav-line-1")).click();
	
		driver.findElement(By.id("ap_email_login")).sendKeys("7569641300");
		
		driver.findElement(By.xpath("//input[contains(@type,'submit')]")).click();
		driver.findElement(By.id("ap_password")).sendKeys("jeevan143");
		driver.findElement(By.id("signInSubmit")).click();
		
		WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));
		
		WebElement otp = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("auth-mfa-otpcode")));

		//System.out.println("Please enter OTP manually...");

		Thread.sleep(20000);
		
		WebElement submit =driver.findElement(By.id("auth-signin-button"));
		submit.click();
		




		
	}

}
