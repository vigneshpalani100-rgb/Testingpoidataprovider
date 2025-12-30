package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample2 {
	
	ChromeDriver driver;
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	@Test(expectedExceptions = {NoSuchElementException.class})
	public void sampletest() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		driver.findElement(By.id("ta123")).sendKeys("My name is RajKumar");
		
		
	}

}
