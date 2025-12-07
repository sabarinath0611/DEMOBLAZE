package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.base.Base_Class;
import com.utility.ReadExcelData;

public class runnerClass   {
	
public static void main(String[] args) throws InterruptedException  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		String search = ReadExcelData.readData(5, 0);
	
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys(search);
		
		driver.findElement(By.xpath("//button[@title='Search']")).click();
		
		
		
		}

}
