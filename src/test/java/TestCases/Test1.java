package TestCases;

import TestRunner.BaseTest;
import org.testng.annotations.Test;

public class Test1 extends BaseTest {

    @Test
    public void sampleTest() throws InterruptedException {
        Thread.sleep(20000);
    }
}
