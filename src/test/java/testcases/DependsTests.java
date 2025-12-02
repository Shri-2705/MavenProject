package testcases;

import org.testng.annotations.Test;

public class DependsTests {

	@Test(dependsOnMethods = { "openBrowser" })

	public void signIn() {
		System.out.println("The user signed in successfully...");
	}

	@Test
	public void openBrowser() {
		System.out.println("The Browser is opened...");
	}

	@Test(dependsOnMethods = { "openBrowser" })

	public void logout() {
		System.out.println("The user logoutsuccessfully...");
	}

}
