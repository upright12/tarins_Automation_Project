package config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {

  private static WebDriver driver;

  public static WebDriver getDriver() {
    return driver;
  }

  public static void setDriver() throws IOException {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();// this will open the browser
    loadEnv();
   driver.manage().window().maximize();
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));

  }

  public static void loadEnv() throws IOException {
    FileInputStream fis = new FileInputStream("C:\\Users\\islam\\OneDrive\\Documents\\Afjaal Ahmed\\TarinMavenProject\\src\\main\\resources\\environment.properties");

    Properties prop = new Properties();
    prop.load(fis);
    String myURL = prop.getProperty("QA_URL");

    driver.navigate().to(myURL);

  }



}
