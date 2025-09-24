package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Agreement extends Base{
	
	@Test
	public void LMD_233_Agreement_master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth/");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  OEM Login successfully =========================");
		PO_OEM_Agreement.ADD_Agreement();
		System.out.println("=======================  OEM Add Agreement successfully =========================");
		PO_OEM_Agreement.Edit_Agreement();
		System.out.println("=======================  OEM Edit Agreement successfully =========================");
		PO_OEM_Agreement.Delete_Agreement();
		System.out.println("=======================  OEM Delete Agreement successfully =========================");
	}

}
