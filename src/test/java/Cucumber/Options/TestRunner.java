package Cucumber.Options;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/java/FeatureFile", 
		plugin="json:target/jsonReports/Cucumber-report.json",
        glue= {"StepDefination"})
		//tags={"@addPlaceApi","@deletePlaceApi"})
public class TestRunner {
}

//mvn compile
//mvn test
//mvn test -Dcucumber.filter.tags="@deletePlaceApi"

