package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class accessnDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver test=new ChromeDriver();
		String url="https://passportindia.gov.in/AppOnlineProject/welcomeLink#";
		test.get(url);
		WebElement drop=test.findElement(By.id("dcdrLocation"));
		Select rp=new Select(drop);
		//rp.selectByIndex(2);
		//rp.selectByVisibleText("Cochin");
		rp.selectByValue("5");
		

	}

}  
