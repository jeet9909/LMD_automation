package TC_Super_Admin;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Super_Admin_Zones extends Base{
	
	@Test
	public void LMD_75_Zone_master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/super-admin/auth");
		
		PO_Superadmin.Login("super_admin", "superadmin@123");
		System.out.println("======================== Super Admin Login Successfully ===========================");
		PO_SUperAdmin_Zones.Add_Zones();
		System.out.println("======================== Super Admin Add Zone Successfully ===========================");
		PO_SUperAdmin_Zones.Edit_Zones();
		System.out.println("======================== Super Admin Edit Zone Successfully ===========================");
		PO_SUperAdmin_Zones.Delete_Zones();
		System.out.println("======================== Super Admin Delete Zone Successfully ===========================");
		PO_Superadmin.Logout_SuperAdmin();
		System.out.println("======================== Super Admin Logout Successfully =============================");
	}

}
