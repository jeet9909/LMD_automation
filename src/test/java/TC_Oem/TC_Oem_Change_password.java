package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Oem_Change_password extends Base{

	
	@Test(priority = 1)
	public void LMD_257_Change_Password() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth/");
//		driver.get("http://192.168.11.55/khushbu/nirbhar/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  TIC Central Body Login successfully =========================");
		PO_TIC_ChangePassword.Change_Password("Oem@123!", "Test@1234", "Test@1234");
		System.out.println("=======================  TIC Central Body Password Updated successfully =========================");
		PO_Central_Body.TCI_Central_Body_Logout();
		System.out.println("============================ TIC Central Body Logout Successfully ========================");
	}
	
	@Test(priority = 2)
	public void LMD_257_Change_PassWord_ReLogin() throws InterruptedException
	{
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Test@1234");
		System.out.println("=======================  TIC Central Body Login with Updated Password successfully =========================");
		PO_TIC_ChangePassword.Change_Password("Test@1234", "Oem@123!", "Oem@123!");
		System.out.println("=======================  TIC Central Body Password Updated successfully =========================");
		PO_Central_Body.TCI_Central_Body_Logout();
		System.out.println("============================ TIC Central Body Logout Successfully ========================");

	}
	
	
	@Test(priority = 3)
	public void LMD_257_Confirm_Change_Password() throws InterruptedException
	{
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  TIC Central Body Login successfully =========================");
		PO_Central_Body.TCI_Central_Body_Logout();
		System.out.println("============================ TIC Central Body Logout Successfully ========================");
	}
	
}
