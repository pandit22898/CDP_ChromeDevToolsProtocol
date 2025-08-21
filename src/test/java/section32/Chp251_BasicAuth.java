package section32;

import java.net.URI;
import java.util.function.Predicate;

import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp251_BasicAuth {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Predicate<URI> uriPredicate = uri -> uri.getHost().contains("herokuapp");
		
		((HasAuthentication)driver).register(uriPredicate, UsernameAndPassword.of("user", "admin"));
		
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		

	}

}
