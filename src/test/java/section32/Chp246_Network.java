package section32;

import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v132.network.Network;
import org.openqa.selenium.devtools.v132.network.model.Request;
import org.openqa.selenium.devtools.v132.network.model.Response;

public class Chp246_Network {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
		
		devTools.addListener(Network.requestWillBeSent(), request->
		{
			Request req = request.getRequest();
			System.out.println(req.getUrl());
			
		});
		
		
		devTools.addListener(Network.responseReceived(), response ->
		{
			Response res = response.getResponse();
			
			if(res.getStatus().toString().startsWith("4"))
			{
				
				System.out.println(res.getUrl() + " is failing with response code " + res.getStatus());
				
			}
			
		});
		
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("button[routerlink='/library'")).click();
		
		driver.close();
		
		
		

	}

}
