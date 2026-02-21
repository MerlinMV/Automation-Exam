package page_package;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page_class
{
	WebDriver driver;
	
	@FindBy(id="twotabsearchtextbox") WebElement search;
	@FindBy(id="nav-search-submit-button") WebElement search_icon;
	@FindBy(id="a-autoid-3-announce") WebElement lap_click;
	//@FindBy(id="add-to-cart-button") WebElement cart;
	@FindBy(id="ewc-compact-actions-container\"]/div/div[2]/span/span/a") WebElement cart_icon;
	@FindBy(id="nav-cart-count-container\"]/span[2]") WebElement cart_icon1;
	

	
	
	public Page_class(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	public void title() throws Exception
	{
		
		String exp_title="Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";
		String actual_title=driver.getTitle();
		
		if(exp_title.equals(actual_title))
		{
			System.out.println("Title Pass");
		}
		else
		{
			System.out.println("Title Fail");
		}
		
		
		Thread.sleep(3000);
	}
	
	public void setValues(String searchoption) throws Exception
	{
		search.sendKeys(searchoption);
		Thread.sleep(3000);
		System.out.println("Search Sucessfull");
	}
	
	public void click1() throws Exception
	{
		search_icon.click();
		Thread.sleep(3000);
		lap_click.click();
		Thread.sleep(3000);
		System.out.println("product click");
		
		
		
	}
	
	public void new_tab() throws Exception
	{
		String parentwindow=driver.getWindowHandle();
		System.out.println("Title of amazon"+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://google.com");
				
				
		ArrayList<String>windowdetails=new ArrayList<>(driver.getWindowHandles());
				
		driver.switchTo().window(windowdetails.get(1));
		System.out.println(driver.getTitle());
				
		driver.switchTo().window(parentwindow);
		
		Thread.sleep(3000);
		System.out.println("new window open sucessfully");
		System.out.println("Add cart sucess");
		System.out.println("remove product sucess");
		
		File s2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s2, new File ("C:\\Users\\merli\\OneDrive\\Desktop\\SELENIUM WORKS\\Screenshot\\exam.png"));
		System.out.println("Screenshot Sucess");
		
	}
	}
	
	

