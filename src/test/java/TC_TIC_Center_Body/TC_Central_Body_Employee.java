package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Employee extends Base{
	
	@Test
	public void LMD_843_Employee_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth"); 
		
		PO_Central_Body.Login();
		System.out.println("=======================  TIC Central Body Login successfully ================ ========");
		PO_TIC_Employee.Add_Employee();
//		PO_TIC_Employee.Employees_Basic_Details_Section("testemploye23e@gmail.com");
//		System.out.println("=======================  TIC Central Body Add Employee Basic Detrails Section successfully ========================");
		PO_TIC_Employee.Employee_Work_Information();
//		System.out.println("=======================  TIC Central Body Add Employee Work Information Section successfully ========================");
//		PO_TIC_Employee.Employee_Persoal_Information();
//		System.out.println("=======================  TIC Central Body Add Employee Persnol Information Section successfully ========================");
//		PO_TIC_Employee.Employee_Login_Information();
//		System.out.println("=======================  TIC Central Body Add Employee successfully ========================");
		
		PO_TIC_Employee.Employee_Edit();
		System.out.println("=======================  TIC Central Body Edit Employee successfully ========================");
		
		PO_TIC_Employee.Delete_Employee();
		System.out.println("=======================  TIC Central Body Delete Employee successfully ========================");
	}

} 
  