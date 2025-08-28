package com.RedBusAutomation;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchFunctionalityTest {
	
	public static void main(String[] args) throws InterruptedException {
		
		//launch browser
		//---this launch browser in maximized mode
		ChromeOptions coptn =new ChromeOptions();
		coptn.addArguments("start-maximized");
		
		WebDriver driver = new ChromeDriver(coptn);
		driver.get("https://www.redbus.in/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		Actions action = new Actions(driver);
		Actions action1 = new Actions(driver);
		
//		driver.manage().window().maximize();
		By fromLocation = By.xpath("//div[contains(@class,'labelCityWrapper')]/child::div[text()='From']");
		WebElement fromBus = wait.until(ExpectedConditions.visibilityOfElementLocated(fromLocation));
//		WebElement fromBus =driver.findElement(fromLocation);
		fromBus.click();

		Thread.sleep(2000);
		
		WebElement fromBusText = driver.switchTo().activeElement();// give me the textbox
		fromBusText.sendKeys("mumbai");
		Thread.sleep(2000);
		action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
		
		
		
		By toLocation = By.xpath("//div[contains(@class,'labelCityWrapper')]/child::div[text()='To']");
		WebElement toBus = wait.until(ExpectedConditions.visibilityOfElementLocated(toLocation));
//		WebElement toBus =driver.findElement(toLocation);
		toBus.click();
		
		Thread.sleep(2000);
		
		WebElement toBusText = driver.switchTo().activeElement();// give me the textbox
		toBusText.sendKeys("pune");
		Thread.sleep(2000);
		action1.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
		
		
		
		
//		driver.findElement(By.xpath("//div[contains(@class,'labelCityWrapper')]/child::div[text()='To']")).click();
		
	}

}
