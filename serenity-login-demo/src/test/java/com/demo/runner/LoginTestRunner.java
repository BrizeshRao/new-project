package com.demo.runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Entry point for Maven Surefire.
 * Serenity intercepts execution, collects evidence, and generates the HTML report.
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = "com.demo.steps",
        tags      = "not @wip",
        plugin    = {
                "pretty",
                "json:target/cucumber-reports/cucumber.json"
        }
)
public class LoginTestRunner {
    // intentionally empty – JUnit uses the annotations above
}
