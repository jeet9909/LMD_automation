package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Employee_Master extends Base{
	
	
	@Test
	public void LMD_71_Employee_Master() throws InterruptedException
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ========================");
		PO_OEM_Employee.Add_oem_Employee();
		System.out.println("============================ Oem Add Employee Successfully ========================");
		PO_OEM_Employee.EMP_Enter_Basic_Details();
		System.out.println("============================ Oem EMP_Enter_Basic_Details Successfully ========================");
		PO_OEM_Employee.EMP_Enter_Work_Information();
		System.out.println("============================ Oem EMP_Enter_Work_Information Successfully ========================");
		PO_OEM_Employee.EMP_Enter_Personal_Information();
		System.out.println("============================ Oem EMP_Enter_Personal_Information Successfully ========================");
		PO_OEM_Employee.EMP_Enter_Login_Information();
		System.out.println("============================ Oem EMP_Enter_Login_Information Successfully ========================");
		PO_OEM_Employee.Edit_OEM_Employee();
		System.out.println("============================ Oem Edit Employee Successfully ========================");
		PO_OEM_Employee.Delete_OEM_Employee();
		System.out.println("============================ Oem Delete Employee Successfully ========================");
	}

}
