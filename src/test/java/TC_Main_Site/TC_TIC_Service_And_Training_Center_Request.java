package TC_Main_Site;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_TIC_Service_And_Training_Center_Request extends Base{

	
	@Test
	public void Submit_Service_Center_Form() throws InterruptedException
	{
		driver.get("https://yopmail.com/en/");
		
		PO_WebSite_Service_Form.Mail_task();
	}
}
