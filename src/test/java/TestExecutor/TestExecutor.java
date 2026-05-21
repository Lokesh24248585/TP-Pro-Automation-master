package TestExecutor;

import org.testng.TestListenerAdapter;
import org.testng.TestNG;





import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class TestExecutor {
	private static Logger logger = LogManager.getLogger(TestExecutor.class.getName());

	public static Logger getLogger() {
		return logger;
	}

	public static void main(String argc[]) {
		try {
			TestNG tng = new TestNG();
			tng.setDefaultSuiteName("Test Run by TP-Pro");
			tng.setThreadCount(2);
			TestListenerAdapter tla = new TestListenerAdapter();
			tng.addListener(tla);
			tng.run();
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
			logger.error("Error log message", ex);
			ex.printStackTrace();
		}
	}
}