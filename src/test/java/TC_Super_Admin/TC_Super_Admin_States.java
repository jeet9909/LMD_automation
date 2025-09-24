package TC_Super_Admin;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Super_Admin_States extends Base{
	
	@Test
	public void LMD_76_State_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/super-admin/auth");
		
		PO_Superadmin.Login("super_admin", "superadmin@123");
		System.out.println("======================== Super Admin Login Successfully ===========================");
		PO_SP_State.Super_Admin_Add_State();
		System.out.println("======================== Super Admin Add State Successfully ===========================");
		PO_SP_State.Edit_States();
		System.out.println("======================== Super Admin Edit State Successfully ===========================");
		PO_SP_State.Super_Admin_Delete_States();
		System.out.println("======================== Super Admin Delete State Successfully ===========================");
		PO_SP_Caste.Super_Admin_Logout();
		System.out.println("======================== Super Admin Logout Successfully ===========================");
	}

}
