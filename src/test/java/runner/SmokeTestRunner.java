package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/signup.html",
                "json:target/cucumber-reports/signup.json"
        },
        tags = "@smoke",
        monochrome = true
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {
}