package Section5WebDriverAPIQuestion;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleThirdChildWindows {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Open new child window within the main window
        JavascriptExecutor js=((JavascriptExecutor)driver);
        // Opening all the child window
	    js.executeScript("arguments[0].click()",driver.findElement(By.id("windowButton")));
	    js.executeScript("arguments[0].click()", driver.findElement(By.id("tabButton")));
		String mainWindowHandle = driver.getWindowHandle();
        Set<String> allWindowHandles = driver.getWindowHandles();
        Iterator<String> itr=allWindowHandles.iterator();
        while(itr.hasNext()) {
        	String childWindow=itr.next();
        	if(!mainWindowHandle.equals(childWindow)) {
        		driver.switchTo().window(childWindow);
        		 System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
        	}
        }
       
        driver.switchTo().window(mainWindowHandle);
        System.out.println("return to main window");
        
	}

}
