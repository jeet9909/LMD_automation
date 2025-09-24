package TestCases_New_Full_Center_Create_Flow;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Complete_Training_Center_Flow extends Base{
	
	@Test(priority = 1)
	public void LMD_847_Inquiry_Form() throws InterruptedException
	{
		driver.get("http://192.168.0.231/lmd-website-nilesh/tic-inquiry");
		
		PO_Training_Center_Inquiry.Inquiry_details();
		System.out.println("============================ Service Center Inquiry Request Successfully ============================");
	}
	
	@Test(priority = 2)
	public void Submit_Service_Center_Form() throws InterruptedException
	{
		driver.get("https://yopmail.com/en/");
		
		PO_Training_Center_Mail.Mail_task();
		System.out.println("============================ Successfully Registerd Service Center Through Mail ============================");
	}
	
	
	@Test(priority = 3)
	public void TC_Request_Approved() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ============================");
		PO_OEM_Req_Handel.Request_Approved();
		System.out.println("============================ Oem Service Request Approved Successfully ============================");
	}
	
	@Test(priority = 4)
	public void TC_Center_Login_From_Mail() throws InterruptedException
	{
		
		driver.get("https://yopmail.com/en/");
		
		PO_Center_Login_Mail.Get_Cred_From_Mail();
		System.out.println("============================  Capture Creds From Mail Successfully ============================");
		PO_Center_Login_Mail.Center_Login_From_Mail();
		System.out.println("============================ Center Login From Mail Successfully ============================");
		PO_Center_Login_Mail.Profile_Bank_Tab();
		System.out.println("============================ Complete Service Center Profile Bank Tab Successfully ============================");
		PO_Center_Login_Mail.Profile_PremisesAndInfrastructure_Tab();
		System.out.println("============================ Complete Service Center Profile & Infrastructure Tab Successfully ============================");
		PO_Center_Login_Mail.Profile_Payment_Tab();
		System.out.println("============================ Complete Serivce Center Profile Payment Tab Successfully ============================");
		PO_Center_Login_Mail.Document_Tab();
		System.out.println("============================ Complete Serivce Center Profile Document Tab Successfully ============================");
		PO_Center_Login_Mail.Request_Assement();
		System.out.println("============================ Successfully Request Assessment From Service Center ============================");
	}
	
	@Test(priority = 5)
	public void TC_Assessment_Approval() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ OEM Login Successfully ============================");
		PO_OEM_Req_Handel.Assessment_Schedule();
		System.out.println("============================ OEM Scheduled Assessment Successfully ============================");
		PO_OEM_Req_Handel.Assessment_Approval();
		System.out.println("============================ OEM Approved Assessment Successfully ============================");
		PO_OEM_Req_Handel.Verify_Request_Display_in_Active_List();	
		System.out.println("============================ OEM Service Center Display in Active List ============================");
	}
	
	@Test(priority = 6)
	public void Active_Center_Login()
	{
		driver.get("https://yopmail.com/en/");
		
		PO_Center_Login_Mail.Get_Cred_From_Mail();
		System.out.println("============================ Service Center Login From Mail Creds ============================");
		PO_Center_Login_Mail.Center_Login_From_Mail();
		System.out.println("============================ Check The Service Center Is successfully Active and Complete Profile Request Assessment isn Not More Displays ============================");
	}
	
	@Test(priority = 7)
	public void LMD_66_Batch_Management() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		
		PO_OEM_Batch_Manag.Add_Batch();
		
	}

}
