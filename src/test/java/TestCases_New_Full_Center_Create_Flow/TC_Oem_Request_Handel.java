package TestCases_New_Full_Center_Create_Flow;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Oem_Request_Handel extends Base{
	
	@Test
	public void TC_Request_Approved() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_Req_Handel.Request_Approved();
		
		PO_OEM_Req_Handel.Assessment_Schedule();
		
		PO_OEM_Req_Handel.Assessment_Approval();
		
		PO_OEM_Req_Handel.Verify_Request_Display_in_Active_List();
		
	}

}
