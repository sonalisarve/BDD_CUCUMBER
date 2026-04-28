package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
    @CucumberOptions(
            features={"@target/FailedScenarioFiles/failed.txt"},
            glue={"Steps","Hooks"},
            publish = true,
            plugin={"pretty","html:Reports/cucumber-reports/SampleReports.html"}
    )
    public class LoginRunner2_executeonlyFailedTC  extends AbstractTestNGCucumberTests
{
    
}

