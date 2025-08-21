package section32;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;

public class Chp244_executeCdp {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		
		Map<String,Object> parameters = new HashMap<String,Object>();
		parameters.put("width",600);
		parameters.put("height", 1000);
		parameters.put("deviceScaleFactor", 50);
		parameters.put("mobile", true);
		
		driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", parameters);
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector(".navbar-toggler-icon")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.linkText("Library")).click();
		

	}

}
