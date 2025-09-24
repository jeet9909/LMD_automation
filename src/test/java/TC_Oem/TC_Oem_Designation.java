package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Oem_Designation extends Base{
	
	@Test
	public void LMD_71_Designation_Master() throws InterruptedException
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth/");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  TIC Central Body Login successfully =========================");
		PO_OEM_Designation.Add_Designation();
		
		PO_OEM_Designation.Edit_Designation();
		
		PO_OEM_Designation.Delete_Designation();
		
	}

}
