package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Documents extends Base{
	
	
	@Test 
	public void LMD_72_Department_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth/");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  TIC Central Body Login successfully =========================");
		
		PO_OEM_Documents.Add_Documents();
		
		PO_OEM_Documents.Edit_Documents();
		
		PO_OEM_Documents.Delete_Documents();
		
	}

}
