package Hooks2;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class RunningMulBeforeAndAfterHook
{
    @Before(order =1)
    public void beforeHook1()
    {
        System.out.println("---Running Before order hooke 1---");
    }
    @Before(order=2)
    public void beforeHook2()
    {
        System.out.println("---running before hook 2--");
    }
    @After(order = 1)
    public void afterHook1()
    {
        System.out.println("---running after order Hook 1");
    }
    @After
    public void afterHook2()
    {
        System.out.println("---running after order HOOK 2");
    }
}
