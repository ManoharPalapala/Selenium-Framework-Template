package testBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public enum DriverFactory {

	INSTANCE;

	private final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<WebDriver>();



	public static DriverFactory getInstance() {
		return INSTANCE;
	}

	public WebDriver getDriver() {
		WebDriver driver = threadLocalDriver.get();
		if (driver == null) {
            throw new IllegalStateException("WebDriver instance not initialized");
        }
		return driver;
	}

	public void setDriver(WebDriver driverParam) {
		if (driverParam == null) {
			throw new IllegalArgumentException("WebDriver cannot be null");
		}
		threadLocalDriver.set(driverParam);
	}

	public void closeDriver() {
		 WebDriver driver = getDriver();
        driver.quit();
        threadLocalDriver.remove();
    }
	
	public String openNewTab(String URL) {
		WebDriver driver = getDriver();
		String parentTab = driver.getWindowHandle();
		WebDriver newDriver = driver.switchTo().newWindow(WindowType.TAB);
		newDriver.get(URL);
		return parentTab;
	}
	
	public void switchToParentTab(String parentTab){
		WebDriver driver = getDriver();
		driver.close();
		driver.switchTo().window(parentTab);
	}
	
}
