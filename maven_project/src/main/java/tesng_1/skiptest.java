package tesng_1;

import org.testng.annotations.Test;

public class skiptest {
@Test(priority=0)
public void startthecar()
{
	System.out.println("start the car");
}
@Test(priority=4,enabled=false)
public void music()
{
	System.out.println("turn on music");
}
@Test(priority=2)
public void fristgear() 
{
	System.out.println("first gear");
}
@Test(priority=1)
public void secondgear()
{
	System.out.println("second gear");
}
}
