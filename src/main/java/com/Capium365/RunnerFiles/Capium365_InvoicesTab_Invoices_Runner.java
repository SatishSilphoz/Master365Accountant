package com.Capium365.RunnerFiles;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "C:\\Clientportaland365Automation code\\Capium365\\src\\test\\resources\\Capium365FeatureFiles\\Capium365_InvoicesTab_Invoices.feature",
	    glue = "com.Capium365.StepDefination",
	    tags = "@InvoicePage",
	    plugin = {
	        "pretty",
	        "html:target/cucumber-reports/CucumberReport.html",
	        "json:target/cucumber-reports/CucumberReport.json",
	        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	    },
	    monochrome = true
	)
public class Capium365_InvoicesTab_Invoices_Runner extends AbstractTestNGCucumberTests{

}
