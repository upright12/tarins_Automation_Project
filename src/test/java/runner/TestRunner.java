package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        // format={"pretty","json:path/to/json_repot.json"},
        features = "C:\\Users\\islam\\OneDrive\\Documents\\Afjaal Ahmed\\TarinMavenProject\\src\\main\\java\\features\\login\\login.feature",
        glue="stepDefinition"
        //   tags= "@smoke,@regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
