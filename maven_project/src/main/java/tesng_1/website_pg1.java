package tesng_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class website_pg1 {
WebDriver driver;
long starttime;
long endtime;
long totaltime;

@BeforeSuite
public void launchbrowers()
{
	starttime=System.currentTimeMillis();
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\alexb\\OneDrive\\Desktop\\selenium driver\\chromedriver-win32\\chromedriver.exe");
	driver= new ChromeDriver();
}
@Test(priority=0)
public void opengoogle() throws InterruptedException
{
	driver.get("https://www.google.com/");
}
@Test(priority=2)
public void openbing() throws InterruptedException
{
	driver.get("https://www.bing.com/");
}
@Test(priority=1)
public void openyahoo() throws InterruptedException
{
	driver.get("https://www.yahoo.com/");
}
@AfterSuite
public void closelaunch()
{
	driver.close();
	endtime=System.currentTimeMillis();
	System.out.println("start time:"+starttime);
	System.out.println("end time:"+endtime);
	totaltime=endtime-starttime;
	System.out.println("total time is:"+totaltime);
}
}
