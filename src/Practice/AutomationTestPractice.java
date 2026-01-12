package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class AutomationTestPractice {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver= new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		// First Name
		driver.findElement(By.id("name")).sendKeys("Pichi");
		//Email
		driver.findElement(By.id("email")).sendKeys("Rs9@gmail.com");
		//Phone
		driver.findElement(By.id("phone")).sendKeys("9849391403");
		//Address
		driver.findElement(By.id("textarea")).sendKeys("Kakinada");
		//Gender
		driver.findElement(By.id("female")).click();
		//Days
		//driver.findElement(By.id("Thursday")).click();
		List<WebElement> days=driver.findElements(By.xpath("//input[@type='checkbox' and @class='form-check-input']")); ////input[@type='checkbox' and contains(@class, 'form-check-input')]
		System.out.println(days.size());
		for(int i=2 ;i<days.size();i++)
		{
		days.get(i).click();
		}
		//Country
		Select Country = new Select(driver.findElement(By.id("country")));
		Country.selectByValue("india");
		//Colors
		Select Colors = new Select(driver.findElement(By.id("colors")));
		Colors.selectByValue("red");
		//Sorted List
		Select Animals = new Select(driver.findElement(By.id("animals")));
		Animals.selectByValue("rabbit");	


	}
    }

