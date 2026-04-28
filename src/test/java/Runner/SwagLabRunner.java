package Runner;

import io.cucumber.messages.types.Tag;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
        features = "C:\\Users\\admin\\IdeaProjects\\BDD_CUCUMBER\\src\\test\\java\\Features\\REx2_Product.feature",
        glue = {"Steps","Hooks"},
        publish = true,
        plugin = {"pretty","html:Reports/cucumber-reports/SwagLabReport3.html"},
        tags =""
)

public class SwagLabRunner extends AbstractTestNGCucumberTests
{

}
