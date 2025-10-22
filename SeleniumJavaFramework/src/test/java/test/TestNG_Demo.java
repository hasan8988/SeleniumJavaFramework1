package test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNG_Demo {

	static WebDriver driver = null;
	
	@BeforeTest
	public void setUpTest() {
		WebDriverManager.firefoxdriver().setup();
		driver = new FirefoxDriver();
	}
	
	@Test
	public static void googleSearch() {
				
		driver.get("http://google.com/");
		driver.findElement(By.id("APjFqb")).sendKeys("book ");
		//driver.findElement(By.className("gNO89b")).sendKeys(Keys.RETURN);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	@AfterTest
	public void tearDownTest() throws InterruptedException {
		driver.close();
		System.out.println("Test Completed Successfully");
	}

}
