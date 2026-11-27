package logintestdetails.pkg;


import logintestpagedetails.pkg.LoginPageDetails;
import org.testng.annotations.Test;

import logintestenvdetails.pkg.LoginEnvDetails;

public class LoginTestDetails extends LoginEnvDetails {
    @Test
    public void testLogin() throws InterruptedException {
        LoginPageDetails ob = new LoginPageDetails(driver);
        ob.setValues("student", "Password123");
        ob.loginBTN();
    }
}
}
