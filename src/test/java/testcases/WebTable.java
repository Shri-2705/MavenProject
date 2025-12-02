package testcases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:/Java Software/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://demoqa.com/webtables");

		List<WebElement> rows = driver.findElements(By.className("rt-tr-group"));
		System.out.println("No of Rows are: " + rows.size());

		List<WebElement> rowsWithData = driver
				.findElements(By.xpath("//div[@class='rt-td' and normalize-space(text()) != '']"));
		System.out.println("No of rows with data is: " + rowsWithData.size());

		List<WebElement> cols = driver.findElements(By.xpath("//div[@class='rt-td' and text()][2]"));
		System.out.println("Data in column 2 is: ");

		for (int i = 0; i < cols.size(); i++) {

			System.out.println(cols.get(i).getText());
		}

		driver.findElement(By.id("searchBox")).sendKeys("Alden");
		List<WebElement> rowsWithData2 = driver
				.findElements(By.xpath("//div[@class='rt-td' and normalize-space(text()) != '']"));
		System.out.println("No of rows with data after search is : " + rowsWithData2.size());

	}

}
