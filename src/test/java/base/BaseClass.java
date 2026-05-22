package base;

import io.cucumber.java.*;
import org.apache.log4j.Logger;
import utils.*;

import java.util.List;
import java.util.Map;

public class BaseClass {

    public static List<Map<String, String>> testData;

    // Logger declaration
    public static Logger logger = Logger.getLogger(BaseClass.class);

    @BeforeAll
    public static void setupReport() {

        // Initialize Logger
        LogInitializer.initializeLogger();

        // Initialize Extent Report
        ExtentSparkReporterManager.getInstance();

        logger.info("====================================");
        logger.info("Framework Execution Started");
        logger.info("====================================");
    }

    @Before
    public void initDriver(Scenario scenario) {

        logger.info("====================================");
        logger.info("Scenario Started : " + scenario.getName());

        // Create Extent Test
        ExtentSparkReporterManager.createTest(scenario.getName());

        // Initialize Driver
        DriverFactory.initDriver();

        logger.info("Browser Launched Successfully");
    }

    @After
    public void tearDown(Scenario scenario) {

        logger.info("Scenario Status : " + scenario.getStatus());

        if (scenario.isFailed()) {

            logger.error("Scenario Failed : " + scenario.getName());

            String path = ScreenshotUtil.captureScreenshot(
                    DriverFactory.getDriver(),
                    scenario.getName()
            );

            if (path != null && !path.isEmpty()) {

                ExtentSparkReporterManager.getTest()
                        .fail("Test Failed")
                        .addScreenCaptureFromPath(path);

                logger.info("Screenshot Captured Successfully");

            } else {

                ExtentSparkReporterManager.getTest()
                        .fail("Screenshot not captured");

                logger.error("Screenshot Capture Failed");
            }
        } else {

            logger.info("Scenario Passed : " + scenario.getName());
        }

        DriverFactory.quitDriver();

        logger.info("Browser Closed");
        logger.info("====================================");
    }

    @AfterAll
    public static void flush() {

        ExtentSparkReporterManager.flushReport();

        logger.info("====================================");
        logger.info("Framework Execution Completed");
        logger.info("====================================");
    }
}