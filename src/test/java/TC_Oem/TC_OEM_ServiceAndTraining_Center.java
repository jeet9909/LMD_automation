package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_ServiceAndTraining_Center extends Base{
	
	@Test
	public void LMD_308_OEM_ServiceAndTraining_Center_CURD() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth/");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=============================== Oem Login Successfully ===============================");
		PO_OEM_ServiceCenter.Add_Service_Center();
		System.out.println("=============================== Oem Add_Service_Center Successfully ===============================");
		PO_OEM_ServiceCenter.Add_Organization_Details_Tab();
		System.out.println("=============================== Oem Add_Organization_Details_Tab Successfully ===============================");
		PO_OEM_ServiceCenter.ADD_Payment_DetailsTab();
		System.out.println("=============================== Oem ADD_Payment_DetailsTab Successfully ===============================");
		PO_OEM_ServiceCenter.ADD_Bank_Details_Tab();
		System.out.println("=============================== Oem ADD_Bank_Details_Tab Successfully ===============================");
		PO_OEM_ServiceCenter.ADD_Premises_Infrastructure_Tab();
		System.out.println("=============================== Oem ADD_Premises_Infrastructure_Tab Successfully ===============================");
		PO_OEM_ServiceCenter.Add_Required_Documents_Tab();
		System.out.println("=============================== Oem Add_Required_Documents_Tab Successfully ===============================");
		PO_OEM_ServiceCenter.Edit_Serivce_And_Training_Center();
		System.out.println("=============================== Oem Edit_Serivce_And_Training_Center Successfully ===============================");
		PO_OEM_ServiceCenter.Service_And_Training_Center_Req_Hold();
		System.out.println("=============================== Oem Service_And_Training_Center_Req_Hold Successfully ===============================");
		PO_OEM_ServiceCenter.Request_rejected();
		System.out.println("=============================== Oem Request_rejected Successfully ===============================");
	}

}
