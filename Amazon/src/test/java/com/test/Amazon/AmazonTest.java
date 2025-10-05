package com.test.Amazon;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://www.amazon.in/");
		WebElement search = driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
		search.sendKeys("Samsung");
		WebElement table = driver.findElement(By.xpath("//div[@class=\"left-pane-results-container\"]"));
		wait.until(ExpectedConditions.visibilityOf(table));
		List<WebElement> rows = driver.findElements(By.xpath("//div[@role=\"row\"]"));
		for (int i = 0; i < rows.size(); i++) {
			if (rows.get(i).getText().contains(" s24 ultra 5g mobile")) {
				rows.get(i).click();
				break;
			}
		}
		driver.quit();
	}

}
