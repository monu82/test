package Login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Redif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.rediff.com/");
		driver.switchTo().frame("moneyiframe");
		List<WebElement> link=driver.findElements(By.id("nseindex"));
		for(int i=0;i<link.size();i++)
		{
			System.out.println(link.get(i).getText().contains("NSE"));
		}

	}

}
