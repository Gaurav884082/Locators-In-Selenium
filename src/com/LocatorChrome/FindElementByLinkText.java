package com.LocatorChrome;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FindElementByLinkText {
	@Test
	public void IDLocatorExample() {
		System.setProperty("webdriver.chrome.driver", "C:\\SeleniumCompletePrograms\\CaseStudyforLocators\\ChromeBrowserJars\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.easycalculation.com/index.php");
		
		int Total = 0;
		
        driver.findElement(By.linkText("Age Calculator")).click();
		
		List<WebElement>links =  driver.findElements(By.xpath("//a"));
		int linkCount = links.size();
		Total = Total + links.size();
		System.out.println("Number Of Links" + linkCount);
		
		for(int i =1 ; i <=10;  i++) {
			System.out.println(links.get(i).getText());
		}
		//Find all images
		List<WebElement> images=driver.findElements(By.tagName("img"));
		System.out.println("Total Images:" + images.size());
		//Print First 5 image links
		
		System.out.println("First 5 Image Links:");
        for (int i = 0; i < 5 && i < images.size(); i++) {
            String imageLink = images.get(i).getAttribute("src");
            System.out.println("Image " + (i + 1) + ": " + imageLink);
        }
		
           driver.manage().window().maximize();
//           driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[2]/div[1]/ul/li[1]/a")).click();
           driver.findElement(By.id("i21")).sendKeys("19");
           driver.findElement(By.id("i22")).sendKeys("09");
           driver.findElement(By.id("i23")).sendKeys("2002");
           driver.findElement(By.name("but")).click();

          System.out.println("Your age is " + driver.findElement(By.name("val")).getAttribute("value"));
           System.out.println("Your Age in Days: " + driver.findElement(By.id("r4")).getAttribute("value"));
           System.out.println("Your Age in Hours: " + driver.findElement(By.id("r3")).getAttribute("value"));
           System.out.println("Your Age in Minutes: " + driver.findElement(By.id("r2")).getAttribute("value"));
           driver.findElement(By.xpath("/html/body/div[3]/div[1]/div[6]/div[3]/form/table/tbody/tr[10]/td/input[2]")).click();
		driver.quit();
	}
}
