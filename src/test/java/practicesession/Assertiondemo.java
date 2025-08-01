package practicesession;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertiondemo 
{
	//@Test
//void title()
//{
//	String expectedresult="OrangeORM";
//	String actualresult="OrangeHRM";
	
	//still show pass
//	if(exp.equals(act))
//	{
//		System.out.println("passed");
//	}
//	else
//	{
//		System.out.println("failed");
//	}
	//so we use this
//	Assert.assertEquals(expectedresult, actualresult);
	
	
	
	//Types of assertion
	@Test
//	void Hardassertdemo()
//	{
//		System.out.println("test 1");
//		System.out.println("test 2");
//		Assert.assertEquals(1, 1);//pass
//		Assert.assertEquals(1, 2);//fail and only above printing statements will print all below statements are ignored
//		System.out.println("test 3");
//		System.out.println("test 4");
//		
//	
//}
	void Softassertdemo()
	{
		System.out.println("test 1");
		System.out.println("test 2");
		//Assert.assertEquals(1, 1);
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1, 2);//even though it is failed it prints all statements
		System.out.println("test 3");
		System.out.println("test 4");
		sa.assertAll();//it gives actual result 
		
	}
}
