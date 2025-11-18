package testsuit;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class ForgotPasswordTest extends BaseTest {

    String baseUrl = "= https://opensource-demo.orangehrmlive.com/";

    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }


    @Test
    public void userShouldNavigateToForgotPasswordPageSuccessfully() {

        //Click forgot password link
        driver.findElement(By.xpath("//p[text()='Forgot your password? ']")).click();

        //Verify Reset password text
        String expectedText = "Reset Password";
        String actualText = driver.findElement(By.xpath("//h6[text()='Reset Password']")).getText();
//        Assert.assertEquals(expectedText,actualText);

        //Click Cancel button
        driver.findElement(By.xpath("//button[text()=' Cancel ']")).click();

        //Verify Login Text After Cancel
        String expectedLogin = "Login";
        String actualLogin = driver.findElement(By.xpath("//h5[text()=' Login ']")).getText();
//        Assert.assertEquals(expectedLogin, actualLogin);

    }

    @After
    public void tearDown(){
//        closeBrowser();
    }
}
