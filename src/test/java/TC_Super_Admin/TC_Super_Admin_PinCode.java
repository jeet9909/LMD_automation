package TC_Super_Admin;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Super_Admin_PinCode extends Base{

	
	@Test
	public void LMD_79_Pincode_Master() throws InterruptedException
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/super-admin/auth");
		
		PO_Superadmin.Login("super_admin", "superadmin@123");
		System.out.println("======================== Super Admin Login Successfully ===========================");
		PO_SuperAdmin_PinCode.Super_Admin_Add_Pincode();
		System.out.println("======================== Super Admin Add PinCode Successfully ===========================");
		PO_SuperAdmin_PinCode.Super_Admin_Edit_PinCode();
		System.out.println("======================== Super Admin Edit PinCode Successfully ===========================");
		PO_SuperAdmin_PinCode.Super_Admin_Delete_PinCode();
		System.out.println("======================== Super Admin Delete PinCode Successfully ===========================");
		PO_SP_Caste.Super_Admin_Logout();
		System.out.println("======================== Super Admin Logout Successfully ===========================");
	}
}
