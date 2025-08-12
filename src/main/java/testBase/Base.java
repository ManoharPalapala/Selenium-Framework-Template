package testBase;

import java.net.MalformedURLException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import pageElements.BaseElements;
import pageElements.HomePageElements;
import utilities.ExcelHandler;
import utilities.PropHandler;

public class Base {
	
	public WebDriver driver;
	private BrowserFactory bf = new BrowserFactory();
	public HomePageElements homePage;
	public BaseElements baseElements;
	public ExcelHandler dfh;
	public PropHandler ph;
	public SoftAssert sf;


	@Parameters({"browserName"})
	@BeforeMethod
	public void setUp(@Optional("chrome") String browserName) throws MalformedURLException {
		DriverFactory.getInstance().setDriver(bf.createBrowserInstance(browserName));
		driver = DriverFactory.getInstance().getDriver();
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		homePage = new HomePageElements(driver);
		baseElements = new BaseElements(driver);
		dfh = new ExcelHandler();
		ph = new PropHandler();
		sf = new SoftAssert();
	}


	@AfterMethod
	public void tearDown() {
		DriverFactory.getInstance().closeDriver();
	}



}

