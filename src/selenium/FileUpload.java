package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
        WebElement SingleFileInput = driver.findElement(By.id("singleFileInput"));
        String filepath = "C:\\Users\\Ammu1\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-11-13 201020.png";
        SingleFileInput.sendKeys(filepath);
      
        WebElement MultipleFileInput = driver.findElement(By.id("multipleFileInput"));
        String filepath1 = "C:\\Users\\Ammu1\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-11-13 201020.png";
        String filepath2 = "C:\\Users\\Ammu1\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-11-12 195222.png";
        MultipleFileInput.sendKeys(filepath1);
        MultipleFileInput.sendKeys(filepath2);
        
	}

}
