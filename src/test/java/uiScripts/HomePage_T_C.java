package uiScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import dataProvider.DataSupplier;
import testBase.DriverFactory;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class HomePage_T_C extends MultiExecution_T_C {


	@Test(dataProvider = "supplier", dataProviderClass = DataSupplier.class)
	public void verifyFaviconNetwork(String URL) {
		driver.get(URL);
		sf.assertTrue(homePage.getHomeContent().equals("Content"),"Why it is failed?");
		sf.assertAll();
	}

}
