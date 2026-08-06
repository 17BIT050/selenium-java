package com.framework.tests;

import com.framework.listeners.ExtentTestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

@Listeners(ExtentTestListener.class)
public class BaseTest {

    /*
     * ThreadLocal creates container threads. Each thread running a test method gets its own
     * separate instance of WebDriver and SoftAssert, preventing thread collisions in parallel mode.
     */
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<SoftAssert> softAssertThreadLocal = new ThreadLocal<>();

    // Thread-safe getter methods
    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static SoftAssert getSoftAssert() {
        return softAssertThreadLocal.get();
    }

    /*
     * @BeforeSuite: Runs ONCE before all tests in the entire suite have run.
     * WHY USED: Global environment setups like initializing DB connections or global reporting configs.
     */
    @BeforeSuite
    public void beforeSuite() {
        System.out.println(">>> [TestNG @BeforeSuite] Global Framework Execution Starting...");
    }

    /*
     * @BeforeTest: Runs ONCE before any test method inside the <test> tag in testng.xml is run.
     * WHY USED: Module-level setups like test environment or security token generation.
     */
    @BeforeTest
    public void beforeTest() {
        System.out.println(">> [TestNG @BeforeTest] Initializing Test Module Configuration...");
    }

    /*
     * @BeforeClass: Runs ONCE before the first test method in the current class is invoked.
     * WHY USED: Class-level setups like loading test data files or initializing shared objects.
     */
    @BeforeClass
    public void beforeClass() {
        System.out.println("> [TestNG @BeforeClass] Loading Test Class Resources...");
    }

    /*
     * @BeforeMethod: Runs BEFORE EVERY individual test method (@Test).
     * WHY USED: Spawns a fresh browser instance for every test to guarantee test isolation.
     */
    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // Runs headless for speed and CI compatibility
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        // Assign thread-isolated driver and SoftAssert instances
        driverThreadLocal.set(new ChromeDriver(options));
        softAssertThreadLocal.set(new SoftAssert());
    }

    /*
     * @AfterMethod: Runs AFTER EVERY individual test method (@Test).
     * WHY USED: Cleans up browser processes and removes ThreadLocal memory references to prevent leaks.
     */
    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove(); // Removes driver reference for current thread
        }
        softAssertThreadLocal.remove(); // Removes SoftAssert reference
    }

    /*
     * @AfterClass: Runs ONCE after all the test methods in the current class have run.
     * WHY USED: Releasing class-level memory or closing local dataset connections.
     */
    @AfterClass
    public void afterClass() {
        System.out.println("> [TestNG @AfterClass] Cleaning Class Level Resources...");
    }

    /*
     * @AfterTest: Runs ONCE after all test methods inside the <test> tag in testng.xml have run.
     * WHY USED: Post-module teardowns or summary logging.
     */
    @AfterTest
    public void afterTest() {
        System.out.println(">> [TestNG @AfterTest] Test Execution Cycle Complete.");
    }

    /*
     * @AfterSuite: Runs ONCE after all tests in the entire suite have completed.
     * WHY USED: Final housekeeping, like flushing Extent HTML reports or sending email alerts.
     */
    @AfterSuite
    public void afterSuite() {
        System.out.println(">>> [TestNG @AfterSuite] Flushing Extent Reports & Tearing Down Suite.");
    }
}