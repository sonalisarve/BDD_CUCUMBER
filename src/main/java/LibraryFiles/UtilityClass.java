package LibraryFiles;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class UtilityClass
{
    //This method is used to get test data from property File
    //need to provide key name as input
    //@Author Name:@Sonali
    public static String getPFData(String key) throws IOException {
        FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\LibraryFiles\\PropertyFile.properties");
        //Open PropertyFile
        Properties pObj=new Properties();
        pObj.load(file);
        String value = pObj.getProperty(key);
        return value;
    }
}
