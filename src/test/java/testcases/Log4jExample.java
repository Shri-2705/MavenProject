
package testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Log4jExample {

	Logger log = LogManager.getLogger(Log4jExample.class);

	@Test
	public void login() {
		log.info("Opening browser...");
		WebDriver driver = new ChromeDriver();

		log.info("Navigating to Google");
		driver.get("https://www.google.com");

		log.info("Entering data in search");
		driver.findElement(By.xpath("//*[@id=\"APjFqb\"]")).sendKeys("selenium");

		log.info("Login test completed");
		driver.quit();
	}
}