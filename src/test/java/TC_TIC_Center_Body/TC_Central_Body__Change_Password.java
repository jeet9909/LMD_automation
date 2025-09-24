package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body__Change_Password extends Base {

	@Test
	public void LMD_841_TIC_Central_Body_ChangePassword() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_TIC_ChangePassword.Confirm_Login("jitendrayadavnetsolitsolutions@gmail.com", "Oem@123");
		System.out.println("=======================  TIC Central Body Login successfully =========================");
		PO_TIC_ChangePassword.Change_Password("Oem@123", "Dev@1234", "Dev@1234");
		System.out.println("=======================  TIC Central Body Password Updated successfully =========================");
		PO_Central_Body.TCI_Central_Body_Logout();
		System.out.println("============================ TIC Central Body Logout Successfully ========================");

		PO_TIC_ChangePassword.Confirm_Login("jitendrayadavnetsolitsolutions@gmail.com", "Dev@1234");
		System.out.println("=======================  TIC Central Body Login with Updated Password successfully =========================");
		PO_TIC_ChangePassword.Change_Password("Dev@1234", "Oem@123", "Oem@123");
		System.out.println("=======================  TIC Central Body Password Updated successfully =========================");
		PO_Central_Body.TCI_Central_Body_Logout();
		System.out.println("============================ TIC Central Body Logout Successfully ========================");

		PO_TIC_ChangePassword.Confirm_Login("jitendrayadavnetsolitsolutions@gmail.com", "Oem@123");
		System.out.println("=======================  TIC Central Body Login successfully =========================");
		PO_Central_Body.TCI_Central_Body_Logout();
		System.out.println("============================ TIC Central Body Logout Successfully ========================");
	}

}
