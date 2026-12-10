package com.tui.runners;

import com.tui.retry.RetryAnalyzer;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import org.testng.annotations.Test;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.tui.steps", "com.tui.hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json",
        "junit:target/cucumber-reports/cucumber.xml"
    },
    tags = "not @draft"
)
public class RunCucumberTest extends AbstractTestNGCucumberTests {

    @Override
    @Test(
        groups = "cucumber",
        description = "Runs Cucumber Scenarios",
        dataProvider = "scenarios",
        retryAnalyzer = RetryAnalyzer.class
    )
    public void runScenario(
            PickleWrapper pickleWrapper,
            FeatureWrapper featureWrapper) {

        super.runScenario(pickleWrapper, featureWrapper);
    }
}