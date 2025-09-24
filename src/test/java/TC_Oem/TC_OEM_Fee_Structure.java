package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Fee_Structure extends Base{
	
	
	@Test
	public void LMD_330_Fees_Structure_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ========================");		
		PO_OEM_Fee.Add_Fee_Structure();
		System.out.println("============================ Oem Add Fee Structure Successfully ========================");	
		PO_OEM_Fee.Edit_Fee_Structure();
		System.out.println("============================ Oem Edit Fee Structure Successfully ========================");	
		PO_OEM_Fee.Delete_Fee_Structure();
		System.out.println("============================ Oem Delete Fee Structure Successfully ========================");	
	}

}
