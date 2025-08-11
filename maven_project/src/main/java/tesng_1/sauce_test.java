package tesng_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;



public class sauce_test {
	WebDriver driver;
	long starttime;
	long endtime;
	long totaltime;
	@BeforeSuite
	public void launch()
	{
		starttime=System.currentTimeMillis();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\alexb\\OneDrive\\Desktop\\selenium driver\\chromedriver-win32\\chromedriver.exe");
		driver= new ChromeDriver();
	}
	@Test(priority=0)
	public void openurl() throws InterruptedException
	{
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}
	@Test(priority=1)
	public void login() throws InterruptedException
	{
		WebElement user=driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
		user.click();
		user.sendKeys("standard_user");
		Thread.sleep(2000);
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		pass.click();
		pass.sendKeys("secret_sauce");
		Thread.sleep(2000);
		WebElement log=driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
		log.click();
		Thread.sleep(2000);
		
	}
	@Test(priority=2)
	public void addtocart() throws InterruptedException
	{
		WebElement add=driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]"));
		add.click();
		Thread.sleep(2000);
	}
	@Test(priority=3)
	public void gotocart() throws InterruptedException
	{
		WebElement go=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
		go.click();
		Thread.sleep(2000);
    }
	@Test(priority=4)
	public void checkout() throws InterruptedException
	{
		WebElement check=driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
		check.click();
		Thread.sleep(2000);
	}
	@Test(priority=5)
	public void info() throws InterruptedException
	{
		WebElement firstname=driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
		firstname.click();
		firstname.sendKeys("Alex");
		Thread.sleep(2000);
		WebElement lastname=driver.findElement(By.xpath("//*[@id=\"last-name\"]"));
		lastname.click();
		lastname.sendKeys("Biju");
		Thread.sleep(2000);
		WebElement zip=driver.findElement(By.xpath("//*[@id=\"postal-code\"]"));
		zip.click();
		zip.sendKeys("12345");
		Thread.sleep(2000);
		WebElement checks=driver.findElement(By.xpath("//*[@id=\"continue\"]"));
		checks.click();
		Thread.sleep(2000);
	}
	@Test(priority=6)
	public void finish() throws InterruptedException
	{
		WebElement fin=driver.findElement(By.xpath("//*[@id=\"finish\"]"));
		fin.click();
		Thread.sleep(2000);
	}
	@AfterSuite
	public void close()
	{
		driver.close();
		endtime=System.currentTimeMillis();
		totaltime=endtime-starttime;
		System.out.println("total time is:"+totaltime);
	}

}
