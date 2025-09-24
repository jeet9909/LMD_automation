package TC_Regional_Partner;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Regional_partners_List extends Base {

//	@Test
	public void LMD_1266_Regional_partners_Login() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/regional-partner/auth");

		PO_Regional_partners.Regional_Login();
		System.out.println("============================ Regional partners Login successfully ======================");
		PO_Regional_partners.Regional_Service_Training_Centers();
		System.out.println(
				"============================ Regional partners Export button working successfully ======================");
		PO_Regional_partners.Regional_Partners_List_Filter();
		System.out.println(
				"============================ Regional partners Filter Applyed successfully ======================");
		PO_Regional_partners.Check_Filter_Work();
		System.out.println("============================ Regional partners View Button Working ======================");
		PO_Regional_partners.Regional_Partner_Logout();
		System.out.println("============================ Regional partners Logout Successfully ======================");
	}

	@Test(priority = 1)
	public void LMD_224_Create_Regional_Partner() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  OEM Login successfully =========================");
		PO_Regional_partners.GOTO_Regional();

		PO_Regional_partners.Add_Regional_Partner();

	}

	@Test(priority = 2)
	public void LMD__224_Regional_Login_From_Mail() throws InterruptedException {
		driver.get("https://yopmail.com/en/");

		PO_Regional_partners.Regional_Login_From_mail();

		driver.close();
	}

	@Test(priority = 3)
	public void LMD_224_Add_Second_Owner_While_Editing() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  OEM Login successfully =========================");
		PO_Regional_partners.GOTO_Regional();

		PO_Regional_partners.Edit_Regional_Owner();
		driver.close();
	}

	@Test(priority = 4)
	public void LMD__224_Regional_Login_Second_User_From_Mail() throws InterruptedException {
		driver.get("https://yopmail.com/en/");

		PO_Regional_partners.Regional_Login_From_mail();

//		driver.close();

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  OEM Login successfully =========================");
		PO_Regional_partners.GOTO_Regional();

		PO_Regional_partners.Deactive_Status();

//		driver.close();

		driver.get("https://yopmail.com/en/");

		PO_Regional_partners.Regional_Login_From_mail();

		driver.close();
	}

}
