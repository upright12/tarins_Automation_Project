package stepDefinition;

import config.BaseClass;
import config.CommonUtility;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {
    @Before
    public void launchBrowser() throws IOException {
        BaseClass.setDriver();
    }

    @After(order = 1)
    public void screenShot() throws IOException {
        CommonUtility.screenShot();
    }

    @After(order = 0)
    public void tearDown(){
        BaseClass.getDriver().quit();
    }
}
