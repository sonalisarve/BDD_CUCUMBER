package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions (
        features ={"C:\\Users\\admin\\IdeaProjects\\BDD_CUCUMBER\\src\\test\\java\\Features\\REx3_Product_EtoE.feature"},
        glue = {"Steps","Hooks"},
//        tags = "@Regression",
        //Run multiple test case using tags
        //tags="@SanityTest or @SmokeTest or @PerformanceTest",
//        tags="@SmokeTest and @Regression",
       // tags="not @SmokeTest",
        publish = true,
        //dryRun = true,
//      plugin={"pretty","html:Reports/cucumber-reports/SampleReports.html"},
        plugin={"rerun:target/FailedScenarioFiles/failed.txt"}
)
public class LoginRunner extends AbstractTestNGCucumberTests
{
}
