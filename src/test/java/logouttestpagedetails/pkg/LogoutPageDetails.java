package logouttestpagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPageDetails {

    WebDriver driver;

    @FindBy(linkText = "Log out")
    WebElement logoutBtn;

    // Constructor
    public LogoutPageDetails(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Logout action
    public void clickLogout() throws InterruptedException {
        Thread.sleep(2000);
        logoutBtn.click();
    }
}