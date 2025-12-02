package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Home {
	WebDriver driver;
	By homePageUserName = By.xpath("//*[@id=\"WelcomeContent\"]");

	public Home(WebDriver driver) {
		this.driver = driver;
	}

	public String getHomePageDashBoard() {
		return driver.findElement(homePageUserName).getText();
	}
}
