package TC_Super_Admin;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Super_Admin_Course extends Base{
	
	
	@Test
	public void LMD_5_Course_Master() throws InterruptedException
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/super-admin/auth");
		
		PO_Superadmin.Login("super_admin", "superadmin@123");
		
		PO_SuperAdmin_Course.Add_Course();
		
		PO_SuperAdmin_Course.Add_Course_Sec1();
		
		PO_SuperAdmin_Course.Add_Course_Sec2();
		
		PO_SuperAdmin_Course.ADD_Course_Sec3();
		
		PO_SuperAdmin_Course.ADD_Course_Sec4();
		
		PO_SuperAdmin_Course.ADD_Course_Sec5();
		
		PO_SuperAdmin_Course.ADD_Course_Sec6();
		
		PO_SuperAdmin_Course.ADD_Course_Sec7();
		
		PO_SuperAdmin_Course.Edit_Course();
		
		PO_SuperAdmin_Course.InActive_Course(); 
	}

}
