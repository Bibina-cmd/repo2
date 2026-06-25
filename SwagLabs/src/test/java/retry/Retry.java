package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {//retry mechanisum is used to re-exicute failed testcase
	// to do retry mechanisum testNG provide interface is called iretryanalyzer
	int counter = 0;
	int retrylimit = 2;// how many times re exicute failed testcases
	public boolean retry(ITestResult result){//itestresult is a interface provide testNG-> result fetch
	
	if (counter < retrylimit) {
		counter ++; // execute
		return true; //re execution
	}
	return false;// execution stop
	
	}

}
