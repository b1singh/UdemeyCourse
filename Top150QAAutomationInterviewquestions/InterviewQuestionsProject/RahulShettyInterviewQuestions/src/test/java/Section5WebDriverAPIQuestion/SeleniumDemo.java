package Section5WebDriverAPIQuestion;

import java.io.File;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumDemo {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.co.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// handle the thiird window only
		Set<String>myset=driver.getWindowHandles();
		Iterator<String>itr=myset.iterator();
		String firstwindow=itr.next();
		String secondWindow=itr.next();
		String thirdWindow=itr.next();
		driver.switchTo().window(thirdWindow);
		// hanlde the http certificate
		DesiredCapabilities des=new DesiredCapabilities();
		des.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
		// check checkbox is selected
		driver.findElement(By.name("checkbox")).isSelected();
		// check element is visible or hidden
		driver.findElement(By.id("12")).isDisplayed();
		// enter caps lock letter in text filed
		driver.findElement(By.id("12")).sendKeys(Keys.SHIFT,"hello");
		// mouse over on web element
		Actions action1=new Actions(driver);
		WebElement ele=driver.findElement(By.xpath("//a"));
		action1.moveToElement(ele).build().perform();
		// find total no of links
		driver.findElements(By.tagName("a")).size();
		// explicit wait
		Wait w=new WebDriverWait(driver, Duration.ofSeconds(10));
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("")));
		
		TakesScreenshot takescreen=(TakesScreenshot)driver;
		File src= takescreen.getScreenshotAs(OutputType.FILE);
		
		
	}

}
