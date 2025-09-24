package TC_Super_Admin;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Super_Admin_Districts extends Base{
	
	@Test
	public void LMD_77_Distrit_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/super-admin/auth");
		
		PO_Superadmin.Login("super_admin", "superadmin@123");
		System.out.println("======================== Super Admin Login Successfully ===========================");
		PO_SuperAdmin_District.Super_Admin_ADD_District();
		System.out.println("======================== Super Admin Add District Successfully ===========================");
		PO_SuperAdmin_District.Super_Admin_Edit_District();
		System.out.println("======================== Super Admin Edit District Successfully ===========================");
		PO_SuperAdmin_District.Super_Admin_Delete_District();
		System.out.println("======================== Super Admin Delete District Successfully ===========================");
		PO_SP_Caste.Super_Admin_Logout();
		System.out.println("======================== Super Admin Logout Successfully ===========================");
	}

}
