package test_package;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base_package.Base_class;
import page_package.Page_class;

public class Test_class extends Base_class
{
	@Test
	public void display() throws Exception
	{
	
		
		Page_class obj=new Page_class(driver);
		obj.title();
		Thread.sleep(3000);
		obj.setValues("Laptop");
		Thread.sleep(3000);
		obj.click1();
		Thread.sleep(3000);
		obj.new_tab();
		Thread.sleep(3000);
				
	}
	
	
	
}
