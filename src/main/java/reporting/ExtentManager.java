package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {
	
	public static ExtentReports  extent;
	
	
	public static ExtentReports getInstance() {
		if(extent == null) {
			ExtentSparkReporter reporter = new ExtentSparkReporter("reports/extent-report.html");
			reporter.config().setDocumentTitle("Automation Reporter");
			reporter.config().setReportName("Project Automation Report");
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			
		}
		return extent;
		

	}

}
