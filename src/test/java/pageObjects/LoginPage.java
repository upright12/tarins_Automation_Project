package pageObjects;

import config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class LoginPage {

    // Constructor is a special method that takes the class name
    // It helps us to initialize the variable while we create an object
WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

   private By imageElement = By.xpath("//a[@href = 'https://uprightforum.tech/login/']");
       // designed by Bashir
       public void clickOnIamge(){
          driver.findElement(imageElement).click();
       }


       // designed by Tarin
     public void checkingImage(){
      boolean imageCheck =     driver.findElement(imageElement).isDisplayed();
         Assert.assertEquals(imageCheck, true);
     }



}
