package practicesession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
//to verify login functionality by entering invalid credentials(test class)
//test methods
//1.open the browser and enter the url
//2.enter invalid name and invalid pass
//3.click  on login button
//4.close the browser
public class LoginDemo 
{
	WebDriver driver;
	//@BeforeClass(alwaysRun=true)
	@BeforeMethod
	//run only once
void setup() throws InterruptedException
{
	driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/login");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	
}
	@Test(priority=1, groups="regression")
void test1()
{
	driver.findElement(By.id("username")).sendKeys("abc");
	driver.findElement(By.id("password")).sendKeys("111");
}
	@Test(priority=0, dependsOnMethods= {"test1"})
void test2()
{
	driver.findElement(By.id("login")).click();
}
	//@AfterClass
@AfterMethod
void teardown()
{
	driver.close();
}
}
