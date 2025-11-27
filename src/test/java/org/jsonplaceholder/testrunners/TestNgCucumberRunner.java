package org.jsonplaceholder.testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "org.jsonplaceholder.stepdefinitions"
)
public class TestNgCucumberRunner extends AbstractTestNGCucumberTests {
}