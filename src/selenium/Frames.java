package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		WebElement frame = driver.findElement(By.xpath("//*[@id=\"singleframe\"]"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("raaji");
		

	}

    }
