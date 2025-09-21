package Login;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class SSL {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
				ChromeOptions option = new ChromeOptions();
				option.setAcceptInsecureCerts(true);
				ChromeDriver driver = new ChromeDriver(option);
				String url = "http://expired.badssl.com";
				driver.get(url);
				System.out.println(driver.getTitle());
				driver.manage().window().maximize();
				Thread.sleep(2000);
				


	}

}
 