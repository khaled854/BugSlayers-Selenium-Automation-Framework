package Utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TestNG Listener for capturing screenshots on test failures
 * Implements professional test reporting with automatic screenshot capture
 * 
 * @author Bug_Slayers Team
 * @version 1.0
 */
public class TestListener implements ITestListener {

    private static final String SCREENSHOT_FOLDER = "test-output/screenshots/";

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║  🚀 Starting Test: " + result.getName());
        System.out.println("║  📦 Class: " + result.getTestClass().getName());
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        long duration = (result.getEndMillis() - result.getStartMillis()) / 1000;
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║  ✅ TEST PASSED: " + result.getName());
        System.out.println("║  ⏱️  Duration: " + duration + " seconds");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        long duration = (result.getEndMillis() - result.getStartMillis()) / 1000;
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║  ❌ TEST FAILED: " + result.getName());
        System.out.println("║  ⏱️  Duration: " + duration + " seconds");
        System.out.println("║  📸 Capturing screenshot...");
        
        // Capture screenshot
        String screenshotPath = captureScreenshot(result);
        if (screenshotPath != null) {
            System.out.println("║  ✅ Screenshot saved: " + screenshotPath);
        } else {
            System.out.println("║  ⚠️  Could not capture screenshot");
        }
        
        System.out.println("║  🐛 Error: " + result.getThrowable().getMessage());
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║  ⏭️  TEST SKIPPED: " + result.getName());
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║           🎯 PHPTRAVELS AUTOMATION TEST SUITE 🎯              ║");
        System.out.println("║                    Bug_Slayers Team                            ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("║  📅 Start Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        System.out.println("║  📦 Suite: " + context.getName());
        System.out.println("║  🧪 Total Tests: " + context.getAllTestMethods().length);
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
        
        // Create screenshots directory
        createScreenshotDirectory();
    }

    @Override
    public void onFinish(ITestContext context) {
        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();
        int total = passed + failed + skipped;
        
        double passRate = total > 0 ? (passed * 100.0 / total) : 0;
        
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║                   📊 TEST EXECUTION SUMMARY 📊                 ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        System.out.println("║  📅 End Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        System.out.println("║  ⏱️  Total Duration: " + ((context.getEndDate().getTime() - context.getStartDate().getTime()) / 1000) + " seconds");
        System.out.println("║");
        System.out.println("║  📈 Results:");
        System.out.println("║     ✅ Passed:  " + passed + " (" + String.format("%.1f%%", passRate) + ")");
        System.out.println("║     ❌ Failed:  " + failed);
        System.out.println("║     ⏭️  Skipped: " + skipped);
        System.out.println("║     📊 Total:   " + total);
        System.out.println("║");
        
        if (passRate == 100.0) {
            System.out.println("║  🎉 SUCCESS: All tests passed! 🎉");
        } else if (passRate >= 80.0) {
            System.out.println("║  ⚠️  WARNING: Some tests failed");
        } else {
            System.out.println("║  🚨 CRITICAL: Many tests failed - review required");
        }
        
        System.out.println("║");
        System.out.println("║  📁 Reports:");
        System.out.println("║     📄 HTML Report: test-output/index.html");
        System.out.println("║     📸 Screenshots: test-output/screenshots/");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Captures screenshot and saves it to test-output/screenshots/
     * 
     * @param result TestNG test result containing test context
     * @return Path to saved screenshot or null if capture failed
     */
    private String captureScreenshot(ITestResult result) {
        try {
            // Get WebDriver from test instance
            Object testInstance = result.getInstance();
            WebDriver driver = null;
            
            // Try to get driver from base test class
            try {
                driver = (WebDriver) testInstance.getClass().getField("driver").get(testInstance);
            } catch (Exception e) {
                // If direct field access fails, try getDeclaredField
                try {
                    driver = (WebDriver) testInstance.getClass().getSuperclass().getDeclaredField("driver").get(testInstance);
                } catch (Exception ex) {
                    System.out.println("║  ⚠️  Could not access WebDriver instance");
                    return null;
                }
            }
            
            if (driver == null) {
                return null;
            }
            
            // Take screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            
            // Create filename with timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String testName = result.getName().replaceAll("[^a-zA-Z0-9]", "_");
            String fileName = testName + "_" + timestamp + ".png";
            
            // Create target path
            Path targetPath = Paths.get(SCREENSHOT_FOLDER + fileName);
            
            // Copy screenshot to target location
            Files.copy(srcFile.toPath(), targetPath);
            
            return fileName;
            
        } catch (Exception e) {
            System.out.println("║  ⚠️  Screenshot capture error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Creates screenshots directory if it doesn't exist
     */
    private void createScreenshotDirectory() {
        try {
            Path path = Paths.get(SCREENSHOT_FOLDER);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
                System.out.println("║  📁 Created screenshots directory: " + SCREENSHOT_FOLDER);
            }
        } catch (IOException e) {
            System.out.println("║  ⚠️  Could not create screenshots directory: " + e.getMessage());
        }
    }
}
