package config;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class CommonUtility {


    public void elementToBeClickable(WebElement element) {
        WebDriverWait obj = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(5));
        obj.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void visibilityElement(WebElement element) {
        WebDriverWait obj = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(5));
        obj.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));
    }


    public static void screenShot() throws IOException {
        TakesScreenshot ss = (TakesScreenshot) BaseClass.getDriver();
        File memoryLocation =  ss.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(memoryLocation, new File("C:\\Users\\islam\\OneDrive\\Documents\\Afjaal Ahmed\\TarinMavenProject\\src\\test\\ScreenshotFolder\\login.png"));
    }


    public void captureScreenShotOnFailure(){

    }
}