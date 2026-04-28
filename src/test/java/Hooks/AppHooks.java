package Hooks;

import LibraryFiles.DriverFactory;
import LibraryFiles.UtilityClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.io.IOException;

public class AppHooks {
    @Before

       public void openBrowser() throws IOException {
            System.out.println("----open  browser-----");
        String browser = UtilityClass.getPFData("browserName"); //get browsername from propertyFile
            DriverFactory.initializeBrowser(browser);       //pass browser name to initializeBrowser  method
        }
        @After
    public void closeBrowser()
        {
            System.out.println("----close browser-----");
            DriverFactory.driver.quit();  //differentclassname.VariableName/ObjectName
        }
//        @BeforeStep
//    public void beforestep()
//        {
//            System.out.println("before step");
//        }
//        @AfterStep
//    public void afterStep()
//        {
//            System.out.println("After step");
//        }
}
