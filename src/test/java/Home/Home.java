package Home;

import Excel.Excelvals;
import driver.DriverSetup;
import org.openqa.selenium.WebDriver;
import Locators.Locators;
import Screenshot.screenShot;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.time.Duration;
import java.util.Scanner;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Home {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Setup ExtentReports for logging and reporting ---
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        ExtentTest test = extent.createTest("E-Commerce Automation Test");

        // Browser setup
        Scanner sc = new Scanner(System.in);
        String browser = sc.nextLine();
        ChromeOptions co = new ChromeOptions();
        co.addArguments("--disable-notifications");

        WebDriver driver = DriverSetup.getWebDriver(browser);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            // Search for product using Excel data
            test.info("Entering data from Excel into search box");
            Locators.inputBox(driver).sendKeys(Excelvals.getData());

            test.info("Clicking search button");
            Locators.Search(driver).click();
            screenShot.screenShotCapture(driver);

            // Select first product
            test.info("Selecting first item");
            Locators.firstItem(driver).click();
            Locators.switchingToChildHanle(driver);

            // Add first product to cart
            test.info("Adding first product to cart");
            Locators.addToCart(driver).click();
            test.pass("Initial Order Amount: " + Locators.totalAmount(driver));
            screenShot.screenShotCapture(driver);

            //closing driver
            DriverSetup.driverClose();
            Locators.switchingToParentHandle(driver);

            //Select second product
            test.info("Selecting second item");
            Locators.secondItem(driver).click();
            Locators.switchingToChildHanle(driver);

            // Add second product to cart
            test.info("Adding second product to cart");
            Locators.addToCart(driver).click();
            test.info("Sum of Products: " + Locators.Prices(driver));
            test.info("GST: " + Locators.gst(driver));
            test.info("Total Amount: " + Locators.totalAmount(driver));
            screenShot.screenShotCapture(driver);

            // Validate cart amount
            test.pass("Validating amount");
            Locators.amountValidation(driver);

            // Write results back to Excel
            test.info("Writing data to Excel");
            Excelvals.writeData(Locators.Prices(driver) + Locators.gst(driver));
            Excelvals.writeData(Locators.totalAmount(driver));

            test.pass("Test completed successfully");
        } catch (Exception e) {
            // Handle failures
            test.fail("Test failed due to: " + e.getMessage());
        } finally {
            // Cleanup
            DriverSetup.driverQuit();
            extent.flush();
        }
    }
}
