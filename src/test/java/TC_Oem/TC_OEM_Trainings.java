package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Trainings extends Base{

	
	@Test
	public void LMD_219_Traning_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ========================");	
		
		PO_OEM_Training.Add_Training();
		
		PO_OEM_Training.Edit_Training();
			
		PO_OEM_Training.Delete_Training();
		
	}
	
	
	
	
}
