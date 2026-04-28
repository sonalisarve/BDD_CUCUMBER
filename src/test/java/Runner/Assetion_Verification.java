package Runner;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assetion_Verification {
    @Test
    public void m1() {
        String actResult = "Hi";
        String expResult = "Hi";
        Assert.assertEquals(actResult, expResult, "act and exp result is mismatch");
    }

    @Test
    public void m2_AssetNotEquals() {
        String actResult = "Hiii";
        String expresult = "Hello";
        Assert.assertNotEquals(actResult, expresult, "act and exp result are same");
    }
    @Test
    public void m3_assertTrue()
    {
        boolean actText=true;
        Assert.assertTrue(actText,"Failed: act result is false");
    }
    @Test
    public void m4_assertFalse()
    {
        boolean actText=false;
        Assert.assertFalse(actText,"Failed:act result is true");
    }
}

