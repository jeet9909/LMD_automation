package TC_Super_Admin;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Super_Admin_Cities extends Base{
	
	
	@Test
	public void LMD_78_City_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/super-admin/auth");
		
		PO_Superadmin.Login("super_admin", "superadmin@123");
		System.out.println("======================== Super Admin Login Successfully ===========================");
		PO_SuperAdmin_City.Add_Cities();
		System.out.println("======================== Super Admin Add City Successfully ===========================");
		PO_SuperAdmin_City.Edit_Cities();
		System.out.println("======================== Super Admin Edit City Successfully ===========================");
		PO_SuperAdmin_City.Delete_Cities();
		System.out.println("======================== Super Admin Delete City Successfully ===========================");
		PO_SP_Caste.Super_Admin_Logout();
		System.out.println("======================== Super Admin Logout Successfully ===========================");
	}

}
