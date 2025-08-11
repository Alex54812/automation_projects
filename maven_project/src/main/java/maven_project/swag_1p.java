package maven_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class swag_1p {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\alexb\\OneDrive\\Desktop\\selenium driver\\chromedriver-win32\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement user=driver.findElement(By.id("user-name"));
		user.click();
		user.sendKeys("standard_user");
		Thread.sleep(2000);
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		pass.click();
		pass.sendKeys("secret_sauce");
		Thread.sleep(2000);
		WebElement log=driver.findElement(By.id("login-button"));
		log.click();
		Thread.sleep(2000);
		WebElement item=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
		item.click();
		Thread.sleep(2000);
		WebElement cart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
		cart.click();
		Thread.sleep(2000);
		WebElement check=driver.findElement(By.id("checkout"));
		check.click();
		Thread.sleep(2000);
		WebElement first=driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
		first.click();
		first.sendKeys("Alex");
		Thread.sleep(2000);
		WebElement last=driver.findElement(By.xpath("//*[@id=\"last-name\"]"));
		last.click();
		last.sendKeys("Biju");
		Thread.sleep(2000);
		WebElement zip=driver.findElement(By.xpath("//*[@id=\"postal-code\"]"));
		zip.click();
		zip.sendKeys("12345");
		Thread.sleep(2000);
		WebElement con=driver.findElement(By.id("continue"));
		con.click();
		Thread.sleep(2000);
		WebElement fin=driver.findElement(By.id("finish"));
		fin.click();
		Thread.sleep(2000);

	}

}
