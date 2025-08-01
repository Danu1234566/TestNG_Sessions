package practicesession;

import org.testng.annotations.Test;

public class Demo1
{
@Test(priority=0)
void xyz()
{
	System.out.println("This is first method");
}
	@Test(priority=1)
void def()
{
	System.out.println("This is Second method");
}
	@Test(priority=-2)
void ghi()
{
	System.out.println("This is Third method");
}
	@Test(priority=3)
void abc()
{
	System.out.println("This is fourth method");
}
}
