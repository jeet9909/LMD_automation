package TC_Super_Admin;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Super_Admin_Constituency extends Base{
	
	
	@Test
	public void LMD_74_Constituency_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/super-admin/auth");
		
		PO_Superadmin.Login("super_admin", "superadmin@123");
		System.out.println("======================== Super Admin Login Successfully ===========================");		
		PO_SuperAdmin_constituency.Super_Admin_ADD_Constituency();
		System.out.println("======================== Super Admin Add Constituency Successfully ===========================");
		PO_SuperAdmin_constituency.Super_Admin_Edit_Constituency();
		System.out.println("======================== Super Admin Edit Constituency Successfully ===========================");
		PO_SuperAdmin_constituency.Super_Admin_Delete_Constituency();
		System.out.println("======================== Super Admin Delete Counstituency Successfully ===========================");
		PO_SP_Caste.Super_Admin_Logout();
		System.out.println("======================== Super Admin Logout Successfully ===========================");
	}

}
