package logouttestenvdetails.pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class LogoutTestEnvDetails {
	public WebDriver driver;
	@BeforeClass
	public void preCondition() {
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/logged-in-successfully/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	@AfterClass
	public void postCondition() {
		driver.close();
	}

}



