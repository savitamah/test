package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class day1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:/Users/Aman.Saxena/Downloads/driver/chromedriver-win64/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("checkBoxOption2")).click();
		String selectedOption = driver.findElement(By.xpath("//label[@for='benz']")).getText();
		System.out.println(selectedOption);
		WebElement dropdownToSelect= driver.findElement(By.id("dropdown-class-example"));
		Select dropdown=new Select(dropdownToSelect);
		dropdown.selectByVisibleText(selectedOption);
		String sOption=dropdown.getFirstSelectedOption().getText();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(sOption);
		driver.findElement(By.id("alertbtn")).click();
		String alertText=driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
//		if(alertText.contains(sOption)) {
//			System.out.println("Successfully executed");
//			
//		}
//		else {
//			System.out.println("Something went wrong");
//		}
		
		
		Assert.assertTrue(alertText.contains(sOption));
		System.out.println("Assertion passed");
		
		
	}

}
