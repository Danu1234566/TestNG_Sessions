package practicesession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderdemo 
{
@Test (dataProvider="getdata")
void login(String user,String pass)
{
	WebDriver driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/login");
	driver.findElement(By.id("username")).sendKeys(user);
	driver.findElement(By.id("password")).sendKeys(pass);
	
	
}
@Test
@DataProvider
Object[][] getdata()//if ur dealing with multiple data we have to go with object

{
	Object[][] data=new Object[2][2];
	data[0][0]="kavya";
	data[0][1]="abc123";
	data[1][0]="nitya";
	data[1][1]="xyz123";
	return data;
}
}
