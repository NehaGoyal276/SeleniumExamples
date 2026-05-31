package testcases;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestFullPageScreenshot {
	
	public static void main(String[] args) throws IOException {
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://way2automation.com");
		driver.manage().window().maximize();
		File pagescreenshot = driver.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(pagescreenshot, new File("./screenshot/page.jpg"));
		//Full page screenshot
		File fullpage = driver.getFullPageScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(pagescreenshot, new File("./screenshot/fullpage.jpg"));
	}

}
