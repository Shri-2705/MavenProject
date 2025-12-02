package PageFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	  WebDriver driver;

	    @FindBy(name = "username")
	    WebElement userName;

	    @FindBy(name = "password")
	    WebElement passWord;

	    @FindBy(xpath = "//*[@id='Catalog']/form/p[1]")
	    WebElement messageText;

	    @FindBy(name = "signon")
	    WebElement loginButton;

	    public Login(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public String getLoginText() {
	        return messageText.getText();
	    }

	    public void setUserName(String strUserName) {
	        userName.sendKeys(strUserName);
	    }

	    public void setPassword(String strPassword) {
	        passWord.clear();
	        passWord.sendKeys(strPassword);
	    }

	    public void clickLogin() {
	        loginButton.click();
	    }

	    public void loginToApplication(String strUserName, String strPassword) {
	        setUserName(strUserName);
	        setPassword(strPassword);
	        clickLogin();
	    }
	}