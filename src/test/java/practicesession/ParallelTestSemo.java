package practicesession;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelTestSemo 
{
	WebDriver driver;
	@Test
void chromelogin()
{
		driver=new ChromeDriver();
		WebDriverManager.chromedriver().setup();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/login");
		driver.findElement(By.id("username")).sendKeys("danu123");
		driver.findElement(By.id("password")).sendKeys("12345");
		
}
	@Test
	void edgelogin()
	{
		{
		    driver = new FirefoxDriver();
		    WebDriverManager.firefoxdriver().setup(); // setup should be first
		 //   System.setProperty("webdriver.edge.driver", "C:\\Users\\Admin\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		    driver.manage().window().maximize();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    driver.get("https://the-internet.herokuapp.com/login");
		    driver.findElement(By.id("username")).sendKeys("Admin");
		    driver.findElement(By.id("password")).sendKeys("admin123");
		}

	}
}
