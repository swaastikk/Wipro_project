package runner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
  features = "src/test/resources/features",
  glue = {"steps"},
  monochrome = true,
  plugin = {"html:target/cucumber-html-report"}
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
