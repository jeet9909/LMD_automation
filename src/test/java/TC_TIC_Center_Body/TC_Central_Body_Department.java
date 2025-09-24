package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Department extends Base{
	
	@Test
	public void LMD_844_Department_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
		
		
		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");
		Thread.sleep(1000);
		PO_TIC_Dep.Central_Body_Add_Department();
		System.out.println("============================ TIC Central Body Add Department Successfully ========================");
		PO_TIC_Dep.Central_Body_Edit_Department();
		System.out.println("============================ TIC Central Body Edit Department Successfully ========================");
		PO_TIC_Dep.Central_Body_Delete_Department();
		System.out.println("============================ TIC Central Body Delete Department Successfully ========================");
		PO_Central_Body.TCI_Central_Body_Logout();
		System.out.println("============================ TIC Central Body Logout Successfully ========================");
		
	}

}
