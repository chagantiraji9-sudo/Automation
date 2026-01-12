package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		WebElement slider1 = driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
		Actions actions = new Actions(driver);
		actions.dragAndDropBy(slider1, -45, 0).perform();
		
		WebElement slider2 = driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[2]"));
		Actions action = new Actions(driver);
		action.dragAndDropBy(slider2, -125, 0).perform();
		
		
	}

}
