package pageElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponents {

	protected WebDriver driver;
	protected WebDriverWait wait;

	protected AbstractComponents(WebDriver driver) {
		this.driver = driver;
	}

	protected WebElement elementStore(By elem) {
		try {
			wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			return wait.until(ExpectedConditions.presenceOfElementLocated(elem));
		} catch (Exception e) {
			throw new org.openqa.selenium.NoSuchElementException("Element not found " + elem, e);
		}
	}

	protected List<WebElement> elementsStore(By elems){
		try{
			wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(elems));
		} catch (Exception e) {
			throw new org.openqa.selenium.NoSuchElementException("Elements not found " + elems, e);
		}
	}

	protected void clickElement(WebElement elem) {
			try {
				elem.click();
			} catch (Exception e) {
				wait = new WebDriverWait(driver, Duration.ofSeconds(5));
				wait.until(ExpectedConditions.elementToBeClickable(elem));
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", elem);
			}

	}

	protected WebElement waitUsingElement(By elem) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(elem));
	}

	protected boolean waitUsingAttribute(WebElement elem, String attr, String value) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		return wait.until(ExpectedConditions.attributeToBe(elem, attr, value));
	}


}