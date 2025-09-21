package Login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findelnts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver elemnts=new ChromeDriver();
		String url="https://www.facebook.com/";
		elemnts.get(url);
		List<WebElement> link=elemnts.findElements(By.tagName("a"));
		System.out.println("total link = " + link.size());
		for(int i=0;i<link.size();i++) {
			System.out.println(link.get(i).getText());
			System.out.println(link.get(i).getAttribute("href"));
			if(link.get(i).getText().contains("Developers"))
			{
			link.get(i).click();
			}
			
		}
		
	}

}
