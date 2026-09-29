package com.saurabh;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features", glue = { "com.saurabh.stepdefinitions",
        "com.saurabh.hooks" }, plugin = {
                "pretty",
                "html:reports/cucumber.html",
                "json:reports/cucumber.junit",
                "json:reports/cucumber.json" }, publish = false, tags = "@ManageRecurringPayments")

// Runner for UI Tests
public class RunnerTest {
}
