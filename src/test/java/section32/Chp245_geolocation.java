package section32;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v133.emulation.Emulation;

public class Chp245_geolocation {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		
		Map<String,Object> parameters = new HashMap<String,Object>();
		parameters.put("latitude", 40);
		parameters.put("longitude", 3);
		parameters.put("accuracy", 1);
		
		driver.executeCdpCommand("Emulation.setGeolocationOverride", parameters);
				
		driver.get("https://www.netflix.com/");
		

	}

}
