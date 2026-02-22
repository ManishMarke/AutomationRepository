package utilities;

import java.io.File;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static final String REPORT_PATH = System.getProperty("user.dir") 
            + File.separator + "Reports" 
            + File.separator + "ExtentReport.html";

    // Private constructor to prevent instantiation
    private ExtentReportManager() {}

    public static ExtentReports getInstance() {

        if (extent == null) {
            createInstance();
        }
        return extent;
    }

    private static void createInstance() {

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH);

        sparkReporter.config().setReportName("Automation Test Report");
        sparkReporter.config().setDocumentTitle("Test Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Tester", "Manish Marke");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
    }
}
