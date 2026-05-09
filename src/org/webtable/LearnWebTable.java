package org.webtable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnWebTable {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://cosmocode.io/automation-practice-webtable/");

//		driver.findElement(By.tagName("table"))

//		WebElement row = driver.findElement(By.xpath("//table//tr[10]"));

		List<WebElement> data = driver.findElements(By.xpath("//table//tr//td"));

		WebElement country = driver.findElement(By.xpath("//table//tr[11]//td[2]"));
		System.out.println(country.getText());

		for (WebElement values : data) {
			if (values.getText().equals("India")) {
				System.out.println(values.getText());
				break;
			}
		}

	}

}
