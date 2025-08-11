package tesng_1;

import org.testng.annotations.Test;

public class dependency_p1 {
@Test
public void highschool()
{
	System.out.println("high school");
}
@Test(dependsOnMethods="highschool")
public void highersecondaryschool()
{
	System.out.println("higher secondary school");
}
@Test(dependsOnMethods="highersecondaryschool")
public void college()
{
	System.out.println("college");
}
}
