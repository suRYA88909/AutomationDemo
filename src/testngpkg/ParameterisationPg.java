package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterisationPg {
	@Parameters("s")
	@Test
	public void testMethod(String s) {
		System.out.println("value="+s);
		
	}

}
