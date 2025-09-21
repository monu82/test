package Login;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://mvnrepository.com/artifact/commons-io/commons-io/2.16.1");
		driver.manage().window().maximize();
		TakesScreenshot sch=(TakesScreenshot)driver;
		File type=sch.getScreenshotAs(OutputType.FILE);
		File store=new File("C:/Users/Monu singh/OneDrive/Desktop/ss file/sn1.png");
		FileUtils.copyFile(type, store);

	}

}
