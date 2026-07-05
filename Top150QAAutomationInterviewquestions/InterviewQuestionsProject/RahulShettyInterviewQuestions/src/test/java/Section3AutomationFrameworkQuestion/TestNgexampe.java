package Section3AutomationFrameworkQuestion;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNgexampe {
	
	@Parameters({"url"})
	@Test()
	public void getUrl(String url) {
		System.out.println(url);
		
		
	}
	@Test(dataProvider = "test")
	public void login(String username,String password)
	{
		System.out.println(username+" "+password);
	}
	@DataProvider(name="test")
	public Object[][] getData(){
		Object[][] obj=new Object[2][2];
		obj[0][0]="singhb";
		obj[0][1]="world";
		
		obj[1][0]="singhb123";
		obj[1][1]="world";
		return obj;
	
	}
	
	
	
	
	
	
	
	
	

}
