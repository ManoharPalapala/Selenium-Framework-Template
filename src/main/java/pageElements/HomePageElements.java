package pageElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageElements extends AbstractComponents {

	private final By homeElement = By.xpath("//xpath");

	public HomePageElements(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}

	public String getHomeContent() {
		return elementStore(homeElement).getAttribute("content");
	}

}
