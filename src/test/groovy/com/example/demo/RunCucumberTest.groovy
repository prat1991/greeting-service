package com.example.demo

import org.junit.platform.suite.api.IncludeEngines
import org.junit.platform.suite.api.SelectClasspathResource
import org.junit.platform.suite.api.Suite

// Surefire runs this class (name ends in "Test"); it hands the features to Cucumber.
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
class RunCucumberTest {
}
