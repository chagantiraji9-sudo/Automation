package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;



public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		Select title = new Select(driver.findElement(By.id("user_title")));
		Thread.sleep(4000);
		//BY Index 
		title.selectByIndex(1);
		//by visibletest
		title.selectByVisibleText("Master");
	    //by value 
		title.selectByValue("Lady");
		//by value
		title.selectByContainsVisibleText("Duke");
		
		driver.findElement(By.id("user_firstname")).sendKeys("ammu");
		
		driver.findElement(By.id("user_surname")).sendKeys("chaganti");
		
		driver.findElement(By.id("user_phone")).sendKeys("9804900000");
		
		//year
		Select year = new Select(driver.findElement(By.id("user_dateofbirth_1i")));
		year.selectByIndex(12);
		//month
		Select month = new Select(driver.findElement(By.id("user_dateofbirth_2i")));
		month.selectByContainsVisibleText("August");
		//date
		Select date = new Select(driver.findElement(By.id("user_dateofbirth_3i")));
		date.selectByValue("9");
		//Radio Button
		driver.findElement(By.id("licencetype_t")).click();
		// License Period
	    Select License_Period = new Select(driver.findElement(By.id("user_licenceperiod")));
	    License_Period.selectByIndex(18);
	    // Occupation
	    Select Occupation= new Select(driver.findElement(By.id("user_occupation_id")));
	    Occupation.selectByValue("7");
	    // Address Street
	    driver.findElement(By.id("user_address_attributes_street")).sendKeys("main road no 3");
	    //city
	    driver.findElement(By.id("user_address_attributes_city")).sendKeys("vizag");
	    // Country
	    driver.findElement(By.id("user_address_attributes_county")).sendKeys("India");
	    // Post Code
	    driver.findElement(By.id("user_address_attributes_postcode")).sendKeys("96963");
	    //Email
	    driver.findElement(By.id("user_user_detail_attributes_email")).sendKeys("nanna@email.com");
	    //Password
	    driver.findElement(By.id("user_user_detail_attributes_password")).sendKeys("pichi_123");
	    //confirm password
	    driver.findElement(By.id("user_user_detail_attributes_password_confirmation")).sendKeys("pichi_123");
	    //create button
	    driver.findElement(By.name("submit")).click();
	    // Email
	    driver.findElement(By.id("email")).sendKeys("nanna@email.com");
	    // Password
	    driver.findElement(By.id("password")).sendKeys("pichi_123");
	    // Login
	    driver.findElement(By.name("submit")).click();
	    // Request Quotation
	    driver.findElement(By.id("newquote")).click();
	    
	    driver.findElement(By.xpath("//*[@id=\"quotation_breakdowncover\"]")).click();

		driver.findElement(By.xpath("//*[@id=\"quotation_windscreenrepair_t\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"quotation_incidents\"]")).sendKeys("9");
		driver.findElement(By.xpath("//*[@id=\"quotation_vehicle_attributes_registration\"]")).sendKeys("9567");
		driver.findElement(By.xpath("//*[@id=\"quotation_vehicle_attributes_mileage\"]")).sendKeys("80");
		driver.findElement(By.xpath("//*[@id=\"quotation_vehicle_attributes_value\"]")).sendKeys("0304");
		
		


	}

}
