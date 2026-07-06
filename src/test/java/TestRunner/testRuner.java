package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"./src/test/java/featurePackage/pizzahut.feature"},glue = "StepDefinitions" , monochrome=true, plugin = {
        "html:target/cucumber-reports/report.html"})
public class testRuner {

}
