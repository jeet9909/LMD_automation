package TestCases_New_Full_Center_Create_Flow;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Service_Center_Login_From_Mail extends Base{

	
	@Test
	public void TC_Center_Login_From_Mail() throws InterruptedException
	{
		
		driver.get("https://yopmail.com/en/");
		
		PO_Center_Login_Mail.Get_Cred_From_Mail();
		
		PO_Center_Login_Mail.Center_Login_From_Mail();
		
		PO_Center_Login_Mail.Profile_Bank_Tab();
		
		PO_Center_Login_Mail.Profile_PremisesAndInfrastructure_Tab();
		
		PO_Center_Login_Mail.Profile_Payment_Tab();
		
		PO_Center_Login_Mail.Document_Tab();
		
		PO_Center_Login_Mail.Request_Assement();
		
		PO_Center_Login_Mail.Center_Login_From_Mail();
	}
}
