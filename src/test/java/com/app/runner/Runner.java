package com.app.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src/test/java/com/app/feature"},
  glue = "com.app.stepdefinition",
  plugin= {
		  
		  "pretty"
  },
  publish=true,
monochrome =true,
dryRun = true
		)

public class Runner extends AbstractTestNGCucumberTests   {

}
