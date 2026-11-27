package logouttestdetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutTestDetails {

    WebDriver driver;

    @FindBy(xpath = "//a[contains(text(),'Log out')]")
    WebElement logoutBtn;

    public LogoutTestDetails(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void logout() {
        logoutBtn.click();
    }
}