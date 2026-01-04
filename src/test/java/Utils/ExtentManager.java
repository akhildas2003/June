package Utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	public static ExtentReports getExtentReport() {

		if (extent == null) {

			String timestamp = new SimpleDateFormat("20260104_101426").format(new Date());

			String reportPath = System.getProperty("user.dir") + File.separator + "ExtentReports" + File.separator
					+ "ExtentReport_" + timestamp + ".html";

			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			spark.config().setReportName("Wikipedia Automation Report");
			spark.config().setDocumentTitle("Test Execution Report");

			extent = new ExtentReports();
			extent.attachReporter(spark);

			extent.setSystemInfo("Project", "Wikipedia Automation");
			extent.setSystemInfo("Tester", "Akhil Das");
			extent.setSystemInfo("Framework", "Selenium + TestNG");
			extent.setSystemInfo("Browser", "Chrome");
			extent.setSystemInfo("OS", "Windows");
		}
		return extent;
	}
}
