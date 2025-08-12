package pageElements;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BaseElements extends AbstractComponents {

	// DECLARATION
	private final By locator = By.xpath("//xpath");

	@FindBy(xpath = "//xpath")
	private WebElement locator2;


	// INITIALIZATION
	public BaseElements(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	// ACTION
	public String getLocator() {
		return elementStore(locator).getAttribute("content");
	}

	public HomePageElements clickOnSearch() {
		clickElement(locator2);
		return new HomePageElements(driver);
	}
}
