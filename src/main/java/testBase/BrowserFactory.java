package testBase;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.remote.RemoteWebDriver;
import utilities.PropHandler;

public class BrowserFactory {

	protected WebDriver driver;
	protected ChromeOptions co;
	protected EdgeOptions eo;


	public WebDriver createBrowserInstance(String browserName) throws MalformedURLException {

		co = new ChromeOptions();
		eo = new EdgeOptions();

		switch (browserName.toLowerCase()) {

			case "chrome":
				co.addArguments("--window-size=1920,1080");
				co.addArguments("--headless=new");
				co.addArguments("--disable-extensions");
				co.addArguments("--disable-cookies");
				co.addArguments("--disable-infobars");
				co.addArguments("--disable-popup-blocking");

				WebDriverManager.chromedriver().clearDriverCache();
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver(co);
				break;

			case "edge":
				eo.addArguments("-private");

				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver(eo);
				break;

			case "remote":
				co.addArguments("--disable-extensions");
				co.addArguments("--disable-cookies");
				co.addArguments("--disable-infobars");
				co.addArguments("--disable-popup-blocking");
				co.addArguments("--start-maximized");

				driver = new RemoteWebDriver(new URL("http://localhost:4444"),co);
				break;

			default:
				System.out.println("Invalid browser name");

		}

		return driver;
	}

}