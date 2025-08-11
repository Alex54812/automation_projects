package tesng_1;

import org.testng.annotations.Test;

public class testpriority {
@Test(priority=3)
public void startthecar()
{
	System.out.println("start the car");
}
@Test(priority=2)
public void secondgear()
{
	System.out.println("second gear");
}
@Test(priority=1)
public void thirdgear()
{
	System.out.println("third gear");
}
@Test(priority=0)
public void firstgear()
{
	System.out.println("first gear");
}

}
