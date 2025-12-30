package parallelExecution;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample {

	@Test(invocationCount = 10,invocationTimeOut = 50000)
	public void printrandomnumbertest() {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver= new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.get("https://www.calculator.net/random-number-generator.html");
		
		driver.findElement(By.name("x")).click();
		String Random = driver.findElement(By.xpath("//p[@class='verybigtext']")).getText();
		
		System.out.println(Random);
		
		driver.quit();
	}
}
