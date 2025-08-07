package ListenersUtility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listeners implements ITestListener,ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		Reporter.log("suite exection started -configure the browser",true);
	}

	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("suite exection ended -report backup",true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("testmethod exection started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("testmethod exection success",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("testmethod exection failure",true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("testmethod exection skiped",true);
	}
}
