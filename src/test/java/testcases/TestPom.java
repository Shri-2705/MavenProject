package testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.Home;
import pages.Login;

public class TestPom {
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
			objLogin =new Login(driver);
			String loginPageMessage=objLogin.getLoginText();
			System.out.println(loginPageMessage);
			Assert.assertTrue(loginPageMessage.contains("Please enter"));
			
			
			objLogin.loginToApplication("Shri_chouhan27", "1234");
			objHomePage=new Home(driver);
			Assert.assertTrue(objHomePage.getHomePageDashBoard().contains("Shri"));
		}
		
	}
