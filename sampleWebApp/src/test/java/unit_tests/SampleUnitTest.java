package unit_tests;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

import myapp.MyAppController;

public class SampleUnitTest {

    @Test
    public void testHealthEndpoint() {

        MyAppController controller = new MyAppController();

        String response = controller.health();

        assertEquals("DeployX API is running!", response);
    }
}