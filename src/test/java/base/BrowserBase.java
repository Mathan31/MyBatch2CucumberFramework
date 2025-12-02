package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserBase {

	public static WebDriver driver;
	public static int iBrowserType = 5;

	public WebDriver invokeBrowser() {
		if (driver == null) {
			switch (iBrowserType) {
			case 1:
				System.out.println("User option is : " + iBrowserType + ",so invoking chrome browser");
				driver = new ChromeDriver();
				break;
			case 2:
				System.out.println("User option is : " + iBrowserType + ",so invoking edge browser");
				driver = new EdgeDriver();
				break;
			case 3:
				System.out.println("User option is : " + iBrowserType + ",so invoking firefox browser");
				driver = new FirefoxDriver();
				break;
			default:
				System.out
						.println("User option is wrong : " + iBrowserType + ",so invoking the default chrome browser");
				driver = new ChromeDriver();
				break;
			}
			// To maximize the browser
			driver.manage().window().maximize();
			// To Delete the cookies
			driver.manage().deleteAllCookies();
		}
		return driver;
	}

}
