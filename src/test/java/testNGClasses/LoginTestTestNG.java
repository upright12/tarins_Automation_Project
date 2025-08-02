package testNGClasses;

import config.BaseClass;
import config.CommonUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import java.io.IOException;

public class LoginTestTestNG {

    @BeforeMethod
    public void launchDriver() throws IOException {
        BaseClass.setDriver(); // open the browser
    }

    @Test
    public void enterUserName() throws IOException {
    WebElement userName = BaseClass.getDriver().findElement(By.xpath("//input[@id = 'username-44']"));
    userName.sendKeys("Bashir");
    }

    @Test
    public void enterPassword(){
      try{
          WebElement pass = BaseClass.getDriver().findElement(By.xpath("//input[@id = 'user_password-44']"));
          pass.sendKeys("Bashir_12");
      } catch (Exception e) {
          System.out.println(e);
      }
        System.out.println("Hello");
    }

    @AfterMethod
    public void screenShot() throws IOException {
        CommonUtility.screenShot();
    }

    @AfterMethod
    public void captureScreenShotOnFailure(){

    }

}
