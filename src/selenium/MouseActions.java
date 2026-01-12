package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        driver.manage().window().maximize();
        //Context Click
        Actions act = new Actions(driver);
        WebElement right = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
        act.contextClick(right).perform();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span")).click();
        driver.switchTo().alert().accept();
        
	}

}
