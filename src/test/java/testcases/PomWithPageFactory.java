package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.Home;
import pages.Login;

public class PomWithPageFactory {
	WebDriver driver;

	Login objLogin;
	Home objHomePage;

	@BeforeTest
	public void setup() {
		System.setProperty("webdriver.chrome.driver",
				"C:/Java Software/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://petstore.octoperf.com/actions/Account.action");
	}

	@Test
	public void test_HomePage_Appear_Correct() {
		objLogin = new Login(driver);
		Assert.assertTrue(objLogin.getLoginText().contains("Please enter"));

		objLogin.loginToApplication("j2ee", "j2ee");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("WelcomeContent")));

		objHomePage = new Home(driver);
		Assert.assertTrue(objHomePage.getHomePageDashBoard().contains("Welcome"));
	}
}