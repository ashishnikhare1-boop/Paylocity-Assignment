package base;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.TestContext;

public class BaseHooks {
    public static final TestContext TEST_CONTEXT = new TestContext();

    @Before
    public void setUp() {
        TEST_CONTEXT.startBrowser();
    }

    @After
    public void tearDown() {
        TEST_CONTEXT.closeBrowser();
    }
}
