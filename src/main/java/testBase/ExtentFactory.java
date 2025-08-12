package testBase;

import com.aventstack.extentreports.ExtentTest;

public enum ExtentFactory {
	
	INSTANCE;

	ThreadLocal<ExtentTest> extentTestInstacne = new ThreadLocal<ExtentTest>();
	

	public static ExtentFactory getInstance() {
		return INSTANCE;
	}
	
	public ExtentTest getExtentTest() {
		return extentTestInstacne.get();
	}
	
	public void setExtentTest(ExtentTest extentTestParam) {
		extentTestInstacne.set(extentTestParam);
	}
	
	public void removeExtentTest() {
		extentTestInstacne.remove();
	}

}
