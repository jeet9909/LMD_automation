package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Equipment extends Base{

	
	@Test
	public void LMD_1446_Equipment_Master() throws InterruptedException
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth/");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  Oem Login successfully =========================");
		PO_OEM_Equick.Oem_Add_Equipment();
		System.out.println("=======================  Oem Add Equipment successfully =========================");
		PO_OEM_Equick.OEM_Edit_Equipment();
		System.out.println("=======================  OEM Edit Equipmentsuccessfully =========================");
		PO_OEM_Equick.OEM_Delete_Equipment();
		System.out.println("=======================  OEM Delete Equipment successfully =========================");
	}
}
