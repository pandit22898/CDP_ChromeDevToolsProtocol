package section32;

import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v133.fetch.Fetch;

public class Chp247_ReplaceNetworkRequest {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		DevTools devTools = driver.getDevTools();
		devTools.createSession();
		devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));
		
		devTools.addListener(Fetch.requestPaused(), request ->
		{
			
			if(request.getRequest().getUrl().contains("shetty")){
				
				String newUrl = request.getRequest().getUrl().replace("=shetty", "=BadGuy");
				System.out.println(newUrl);
				devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(newUrl),  Optional.of(request.getRequest().getMethod()), Optional.empty(), Optional.empty(), Optional.empty()));
				
			}
			else {
				
				devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.of(request.getRequest().getUrl()),  Optional.of(request.getRequest().getMethod()), Optional.empty(), Optional.empty(), Optional.empty()));
				
				
			}
			
		});
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector("button[routerlink='/library'")).click();
		Thread.sleep(2000);
		
		List<WebElement> books = driver.findElements(By.xpath("//tr/td[1]"));
		
		for(WebElement book : books) {
			
			System.out.println("Book Name : " + book.getText());
		}
		
		driver.close();
		
	}

}
