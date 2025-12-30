package com.LocatorEdge;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class LocatorDemo1 {
		@Test
		   public void  IDLocatorExample() {
			System.setProperty("webdriver.Edge.driver",":\\SeleniumCompletePrograms\\CaseStudyforLocators\\EdgeBrowserJars\\msedgedriver.exe");//key value pair
			EdgeDriver driver = new EdgeDriver();
			driver.get("https://www.easycalculation.com/date-day/age-calculator.php");
			driver.manage().window().maximize();
			driver.findElement(By.id("i21")).sendKeys("19");
			driver.findElement(By.id("i22")).sendKeys("09");
			driver.findElement(By.id("i23")).sendKeys("2002");
			//driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/table/tbody/tr[10]/td/input[1]")).click();//obselete x path
			driver.findElement(By.xpath("//input[@name='but']")).click();//relative xpath
		
}
}
