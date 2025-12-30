package parallelExecution;

	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

import base.Base;
import io.github.bonigarcia.wdm.WebDriverManager;

	public class Logindemo extends Base {
		
		public WebDriver driver=null;
		
		@BeforeSuite
		public void Befores() {
			System.out.println("Before suite");
		}
		
		@AfterSuite
		public void Afters() {
			System.out.println("After suite");
		}
		
		@BeforeTest
		public void Beforet() {
			System.out.println("Before Test");
		}
		
		
		@AfterTest
		public void Aftert() {
			System.out.println("After Test");
		}
		
		
		@BeforeClass
		public void BeforeC() {
			System.out.println("Before class");
		}
		
		
		@AfterClass
		public void AfterC() {
			System.out.println("After class");
		}
		
		@AfterMethod
		public void teardown() {
			
			driver.quit();
		}

		@BeforeMethod
		public void setup() {
			System.out.println("Before method");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://tutorialsninja.com/demo/");
		}
		
		@Test(priority=1)
		public void verifyuserloginwithvalidcredentials() {
			System.out.println("test1");
			
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.linkText("Login")).click();
			driver.findElement(By.id("input-email")).sendKeys("testninja100@gmail.com");
			driver.findElement(By.id("input-password")).sendKeys("pitam@100");
			driver.findElement(By.xpath("//input[@value='Login']")).click();
			
			Assert.assertTrue(driver.findElement(By.linkText("Edit your account informationabc"))
					.isDisplayed());
			
		}
		
		@Test(priority=2,dependsOnMethods= {"verifyuserloginwithvalidcredentials"})
		public void verifyuserloginwithvalidusernameAndInvalidpassword() {
			System.out.println("test2");
			
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.linkText("Login")).click();
			driver.findElement(By.id("input-email")).sendKeys("testninja100@gmail.com");
			driver.findElement(By.id("input-password")).sendKeys("pitam@00");
			driver.findElement(By.xpath("//input[@value='Login']")).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		    String alertText = wait.until(ExpectedConditions
		        .visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-dismissible')]")))
		        .getText();

		    Assert.assertTrue(alertText.contains("Warning: No match for E-Mail Address and/or Password."));
		}
		
		@Test(priority=3)
		public void verifyuserloginwithinvalidusernameAndvalidpassword() {
					
			System.out.println("test3");
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.linkText("Login")).click();
			driver.findElement(By.id("input-email")).sendKeys("testninja00@gmail.com");
			driver.findElement(By.id("input-password")).sendKeys("pitam@100");
			driver.findElement(By.xpath("//input[@value='Login']")).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		    String alertText = wait.until(ExpectedConditions
		        .visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-dismissible')]")))
		        .getText();

		    Assert.assertTrue(alertText.contains("Warning: No match for E-Mail Address and/or Password."));
		}
		
		@Test(priority=4)
		public void verifyuserloginwithinvalidcredentials() {
			System.out.println("test4");
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.linkText("Login")).click();
			driver.findElement(By.id("input-email")).sendKeys("testninja00@gmail.com");
			driver.findElement(By.id("input-password")).sendKeys("pitam@000");
			driver.findElement(By.xpath("//input[@value='Login']")).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-dismissible')]")));
			String alertText = alert.getText();
			System.out.println("Actual alert: " + alertText); // DEBUGGING

			Assert.assertTrue(alertText.contains("Warning: No match for E-Mail Address and/or Password."), 
			    "Expected warning not found! Actual: " + alertText);
		}
		
		@Test(priority=5)
		public void verifyuserloginwithoutgivingcredentials() {
			System.out.println("test5");
			driver.findElement(By.xpath("//span[text()='My Account']")).click();
			driver.findElement(By.linkText("Login")).click();
			driver.findElement(By.id("input-email")).sendKeys("");
			driver.findElement(By.id("input-password")).sendKeys("");
			driver.findElement(By.xpath("//input[@value='Login']")).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		    String alertText = wait.until(ExpectedConditions
		        .visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-dismissible')]")))
		        .getText();

		    Assert.assertTrue(alertText.contains("Warning: No match for E-Mail Address and/or Password abc."));
		}
	}


