package tiyagolfclub;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class membership {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver","C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create a new instance of the ChromeDriver.
		WebDriver driver = new ChromeDriver();
		//navigate to the automation demo site page using GET method.
	     driver.get("https://themewagon.github.io/TiyaGolfClub/index.html#");
	 	// maximize the window
	     driver.manage().window().maximize();
	     //locate the membership icon path
		    WebElement membership =driver.findElement(By.xpath("//*[@id=\"navbarNav\"]/ul/li[3]/a"));
		    membership.click();
		    WebElement FullName = driver.findElement(By.xpath("//*[@id=\"full-name\"]"));
	        FullName.sendKeys("favasahammad");
	      
	        WebElement Email =driver.findElement(By.xpath("//*[@id=\"email\"]"));
	         Email.sendKeys("favasahammad2244@gmail.com");
	         WebElement message =driver.findElement(By.xpath("//*[@id=\"message\"]"));
	        message.sendKeys("goodluck");
	        WebElement submit = driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div/div[3]/form/button"));
		    submit.click();
	}
	

}
