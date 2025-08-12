package uiScripts;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.*;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogEntries;

import testBase.Base;

public class MultiExecution_T_C extends Base {


//	List<String> x = Arrays.asList('Postdoctoral Researcher', 'Postdoctoral Research Associate', 'Post-Doctoral Researcher', 'Postdoctoral Researcher, Tseng Lab, University of California, Los Angeles', 'Research Scientist/POSTDOCTORAL RESEARCHER', 'Postdoctoral Research Fellow', 'POSTDOCTORAL RESEARCHER-Wanniarachchi', 'Nuclear Safety/DOE Safety Basis Engineer', 'Postdoctoral Research Scientist', 'Postdoctoral Research Assoicate');
//
//	public static void main(String[] args) throws Throwable {
//		MultiExecution_T_C m = new MultiExecution_T_C();
//
//
//	}

	public String urlProtocolType(WebDriver driver, String URL) throws Throwable {
		String replacedUrl = URL.replace("https","http");
		driver.get(replacedUrl);
		java.net.URL url = new URL(driver.getCurrentUrl());
		return url.getProtocol();
	}

	public int networkStatus(String URL) {

		int statusCode = 0;
		try {
			URL url = new URL(URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			statusCode = connection.getResponseCode();
			connection.disconnect();
		} catch (Exception e) {
			System.out.println("Network Status Failed$");
		}
		return statusCode;
	}

	public String consoleResult() {

		String msg = "null";
		LogEntries logs = driver.manage().logs().get("browser");

		for (org.openqa.selenium.logging.LogEntry entry : logs) {
			if (entry.getLevel() == Level.SEVERE) {
				msg = entry.getMessage();
			}
		}
		return msg;
	}

	public void scrollDown() {
//			js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//	      jsExecutor.executeScript("window.scrollBy(0,350)", "");
		new Actions(driver).scrollByAmount(0, 1000).perform();
	}

	public Set<String> duplicateChecker(List<String> input) {
		Set<String> inputSetForDuplicates = new HashSet<>();
		Set<String> outputSetForDuplicates = new HashSet<>();
		for (String x : input) {
			if (!(inputSetForDuplicates.contains(x))) {
				inputSetForDuplicates.add(x);
			} else {
				outputSetForDuplicates.add(x);
			}

		}
		return outputSetForDuplicates;
	}


}
