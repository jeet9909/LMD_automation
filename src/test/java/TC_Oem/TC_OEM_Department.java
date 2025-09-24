package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Department extends Base{

	
	@Test
	public void LMD_72_Department_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ========================");
		Thread.sleep(1000);
		PO_TIC_Dep.Central_Body_Add_Department();
		System.out.println("============================ Oem Add Department Successfully ========================");
		PO_OEM_Department.Edit_Department();
		System.out.println("============================ Oem Edit Department Successfully ========================");
		PO_OEM_Department.Delete_Department();
		System.out.println("============================ Oem Delete Department Successfully ========================");
	}
}
