package BasePackage;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    protected static WebDriver driver;

    public WebDriver initializeDriver(String url) {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(url);

        return driver;
    }

    public void quitBrowser() {

        if(driver!=null)

            driver.quit();

    }
    public void screenshot(String filename) {
		File file=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(file, new File(System.getProperty("user.dir")+"\\src\\test\\java\\screenshots\\"+filename+".jpg"));
		}catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
			}
		
		}
	public static String takeScreenshot(String tname) {
		String timestamp = new SimpleDateFormat("DD-MM-YYYY:hh.mm.ss").format(new Date());
		TakesScreenshot screenshot =  (TakesScreenshot) driver;
		File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
		String destFilePath = System.getProperty("user.dir")+"\\"+tname+"_"+timestamp+".png";
		File destFile = new File(destFilePath);
		srcFile.renameTo(destFile);
		return destFilePath;
		
	}

}