package Regional_Partner;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Regional_Partner_login extends abstractClass{

	
	private WebDriver driver;

	public Regional_Partner_login(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
//	==================================== Regional partner Login =========================
	
	
	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Enter_Email;
	
	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Enter_Password;
	
	@FindBy(xpath = "//button[@id='kt_sign_in_submit']")
	WebElement Regional_Login_Submit_BTN;
	
	public void Regional_Login()
	{
		Enter_Email.sendKeys("ranjeetpandeynetsolitsolution@gmail.com");
		Enter_Password.sendKeys("Oem@123");
		Regional_Login_Submit_BTN.click();
		
	}
	
//	=================================== Regional Parther Service And Training Centers =================== 
	
	@FindBy(xpath = "//span[normalize-space()='Service And Training Centers']")
	WebElement Service_Traning_Center_link;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[1]/div[2]/div/button[1]")
	WebElement Service_Training_Center_list_Export_BTN;
	
	
	public void Regional_Service_Training_Centers() throws InterruptedException
	{
		Thread.sleep(800);
		Service_Traning_Center_link.click();
		Thread.sleep(800);
		Service_Training_Center_list_Export_BTN.click();
	}
	
//	================================== Regional Partner Filters =========================
	
	@FindBy(xpath = "//button[normalize-space()='Filter']")
	WebElement Filter_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[1]/div[2]/div/div/div[3]/div[1]/select")
	WebElement Select_Status_DropDown;
	
	@FindBy(xpath = "//option[@value='REQUESTED']")
	WebElement Select_Requested_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[1]/div[2]/div/div/div[3]/div[2]/select")
	WebElement Select_Centres_DropDown;
	
	@FindBy(xpath = "//option[@value='SERVICE_CENTER']")
	WebElement Select_Service_Center_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[1]/div[2]/div/div/div[3]/div[3]/select")
	WebElement Select_Transaction_Mode_DropDown;
	
	@FindBy(xpath = "//option[@value='ONLINE']")
	WebElement Select_online_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Apply']")
	WebElement Apply_Filter_Btn;
	
	@FindBy(xpath = "//td[normalize-space()='Simone Serrano']")
	WebElement Data_After_Filter;
	
	public void Regional_Partners_List_Filter() throws InterruptedException 
	{
		Filter_BTN.click();
		Thread.sleep(300);
		Select_Status_DropDown.click();
		Select_Requested_Option.click();
		Thread.sleep(200);
		Select_Centres_DropDown.click();
		Select_Service_Center_Option.click();
		Select_Transaction_Mode_DropDown.click();
		Thread.sleep(200);
		Select_online_Option.click();
		Thread.sleep(200);
		Apply_Filter_Btn.click();
		Thread.sleep(3000);
		System.out.println(Data_After_Filter.getText());
	}
	
	
	@FindBy(xpath = "//*[@id=\"kt_table_department\"]/tbody/tr/td[14]/a")
	WebElement Select_Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='View']")
	WebElement Select_View_option;
	
	@FindBy(xpath = "//h1[normalize-space()='Service And Training Center View']")
	WebElement Verify_List_view;
	
	public void Check_Filter_Work() throws InterruptedException
	{
		if (Data_After_Filter.getText().equals("Simone Serrano")) {
			System.out.println("================= Filter is applyed Successfully ===============");
			Select_Action_DropDown.click();
			Select_View_option.click();
			Thread.sleep(1000);
		}
		else
		{
			System.out.println("================ Filter is not applyed =======================");
		}
	}
	
	
//	======================================== Regional Partner Logout ======================
	
	@FindBy(xpath = "//*[@id=\"kt_app_header_wrapper\"]/div[2]/div[2]/div[1]")
	WebElement Logout_Icon;
	
	@FindBy(xpath = "//a[normalize-space()='Sign Out']")
	WebElement Logout_BTN;

	public void Regional_Partner_Logout()
	{
		Logout_Icon.click();
		Logout_BTN.click();
	}
	
//	======================================= Add Regional Partner =======================
	
	@FindBy(xpath = "//span[normalize-space()='Regional partners']")
	WebElement Regional_Partner_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Regional Partner']")
	WebElement Add_Regional_Partner;
	
	public void GOTO_Regional()
	{
		Wait_For_element(Regional_Partner_Link);
		Regional_Partner_Link.click();
		
	}
	
//	============= Regional Partner Details =============
	
	@FindBy(xpath = "//input[@placeholder='Enter Service Center Name']")
	WebElement Input_Service_Center_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Year of Establishment']")
	WebElement Input_Year_Of_Establishment;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter Address']")
	WebElement Input_Address;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Input_PinCode;
	
//	============== Bank Details ==============
	
	@FindBy(xpath = "//input[@placeholder='Enter Bank Name']")
	WebElement Input_Enter_Bank_name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Bank AC No']")
	WebElement Input_Bank_Account;
	
	@FindBy(xpath = "//input[@placeholder='Enter Favour Name']")
	WebElement Input_Favour_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter IFSC Code']")
	WebElement Input_IFSC_Code;
	
	@FindBy(xpath = "//input[@placeholder='Enter Branch Name']")
	WebElement Input_Bank_Branch_Name;
	
//	============ Owner Details ================
	
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_Owner_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Contact Number']")
	WebElement Input_Contact_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Input_Owner_Email;
	
	@FindBy(xpath = "//input[@placeholder='Enter Designation']")
	WebElement Input_Owner_Designation;
	
	@FindBy(xpath = "//input[@placeholder='Enter Age']")
	WebElement Input_Owner_Age;
	
	@FindBy(xpath = "//input[@placeholder='Enter Qualification']")
	WebElement Input_Owner_Qualification;
	
	@FindBy(xpath = "//input[@placeholder='Enter Experience']")
	WebElement Input_Owner_Experience;
	
	@FindBy(xpath = "//input[@value='Yes']")
	WebElement Select_Authorization_Yes;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement Add_Owner_BTN;
	
	@FindBy(xpath = "//button[@data-kt-zones-modal-action='submit']")
	WebElement Regional_Partner_Submit_BTN;
	
	public void Add_Regional_Partner() throws InterruptedException
	{
		Wait_For_element(Add_Regional_Partner);
		Add_Regional_Partner.click();
//		======== Regional partner Details =====
		Wait_For_element(Input_Service_Center_Name);
		Input_Service_Center_Name.sendKeys("Test Regional Partner");
		Wait_For_element(Input_Year_Of_Establishment);
		Input_Year_Of_Establishment.sendKeys("2022");	
		Wait_For_element(Input_Address);
		Input_Address.sendKeys("Test Demo Address");
		Wait_For_element(Input_PinCode);
		Input_PinCode.sendKeys("395010");
		Thread.sleep(800);
		Input_PinCode.sendKeys(Keys.ARROW_DOWN);
		Input_PinCode.sendKeys(Keys.ENTER);
//		============ Bank Detials =============
		Wait_For_element(Input_Enter_Bank_name);
		Input_Enter_Bank_name.sendKeys("Test Bank");
		Wait_For_element(Input_Bank_Account);
		try 
		{
			int counter = getCounterFromFile();
			counter--;
			String incrementedValue = "123654" + counter + "654";
//			Input_mailId.clear();
			Input_Bank_Account.sendKeys(incrementedValue);
			Thread.sleep(1000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Input_Favour_Name);
		Input_Favour_Name.sendKeys("Test Demo Person");
		Wait_For_element(Input_IFSC_Code);
		Input_IFSC_Code.sendKeys("PUNB0006700");
		Wait_For_element(Input_Bank_Branch_Name);
		Input_Bank_Branch_Name.sendKeys("Test Demo Branch Name");
//		======== Owner Details ================
		Wait_For_element(Input_Owner_Name);
		Input_Owner_Name.sendKeys("TEst Owner");
		Wait_For_element(Input_Contact_Number);
		Input_Contact_Number.sendKeys("6543216548");
		Wait_For_element(Input_Owner_Email);
		try {
			int Count = getcountRegionalOwner();
			String incrementedRegionalPatrner = "regionalpatner" + Count + "@yopmail.com";
			Input_Owner_Email.sendKeys(incrementedRegionalPatrner);
			Thread.sleep(1000);
			Count ++;
			savecountRegionalOwner(Count);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Input_Owner_Designation);
		Input_Owner_Designation.sendKeys("Test Designation");
		Wait_For_element(Input_Owner_Age);
		Input_Owner_Age.sendKeys("52");
		Wait_For_element(Input_Owner_Qualification);
		Input_Owner_Qualification.sendKeys("Test BCA");
		Wait_For_element(Input_Owner_Experience);
		Input_Owner_Experience.sendKeys("12");
		Wait_For_element(Select_Authorization_Yes);
		Select_Authorization_Yes.click();
		Wait_For_element(Add_Owner_BTN);
		Add_Owner_BTN.click();
		Wait_For_element(Regional_Partner_Submit_BTN);
		Regional_Partner_Submit_BTN.click();
		Validation_Message();
		
		User_logout();
	}
	
//	================================== Regionla Login From mail With Given Creds ===============
	
	@FindBy(xpath = "//input[@placeholder='Enter your inbox here']")
	WebElement Input_Regional_user_Email;
	
	@FindBy(xpath = "//iframe[@id='ifinbox']")
	WebElement Iframe_Of_Mail_Index;
	
	@FindBy(xpath = "//div[normalize-space()='Regional Partner Panel Credentials']")
	WebElement Open_Creds_mail;
	
	@FindBy(xpath = "//iframe[@id='ifmail']")
	WebElement Iframe_Mail_Body;
	
	@FindBy(xpath = "//li[2]")
	WebElement Capture_Owner_Email;
	
	@FindBy(xpath = "//li[3]")
	WebElement Capture_Owner_Password;
	
//	======================= Login to Regional Portal ============
	
	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Input_Regional_Email;
	
	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_Regional_Password;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement User_Regional_Login_Submit_BTN;
	
	@FindBy(xpath = "//h1[normalize-space()='Dashboard']")
	WebElement Verify_Login_Successfully;
	
//	============ Regional Logout From Mail TAsk ==============
	
	
	
	public void Regional_Login_From_mail() throws InterruptedException
	{
		Wait_For_element(Input_Regional_user_Email);
		try {
			int Count = getcountRegionalOwner();
			Count --;
			String incrementedRegionalPatrner = "regionalpatner" + Count;
			Input_Regional_user_Email.clear();
			Input_Regional_user_Email.sendKeys(incrementedRegionalPatrner + Keys.ENTER);
			Thread.sleep(1000);
//			savecountRegionalOwner(Count);
		} catch (Exception e) {
			e.printStackTrace();
		}
//		Input_Regional_user_Email.sendKeys("regionalpatner" + Keys.ENTER);
		driver.switchTo().frame(Iframe_Of_Mail_Index);
		Open_Creds_mail.click();
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(Iframe_Mail_Body);
		String Regional_User_Email = Capture_Owner_Email.getText();
		String Regional_User_Password = Capture_Owner_Password.getText();
		driver.switchTo().defaultContent();
//		=================== Seprate VAlues From mail ===================
		
		String Arr_Regional_user_Email[] = Regional_User_Email.split(" ");
//      System.out.println(Center_UserName);
		System.out.println(Arr_Regional_user_Email[1]);
		String Final_Regional_User_Email =  Arr_Regional_user_Email[1];
		
		String Arr_Regional_user_Password[] = Regional_User_Password.split(" ");
		System.out.println(Arr_Regional_user_Password[1]);
		String Final_Regional_User_Password = Arr_Regional_user_Password[1];
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/regional-partner/auth");
		
		Wait_For_element(Input_Regional_Email);
		Input_Regional_Email.sendKeys(Final_Regional_User_Email);
		Wait_For_element(Input_Regional_Password);
		Input_Regional_Password.sendKeys(Final_Regional_User_Password);
		Wait_For_element(User_Regional_Login_Submit_BTN);
		User_Regional_Login_Submit_BTN.click();
		
		Wait_For_element(Verify_Login_Successfully);
		System.out.println(Verify_Login_Successfully.getText());
		
		User_logout();
	}
	
//	====================================== Edit Regional Partner & Add New Owner ==============
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	public void Edit_Regional_Owner() throws InterruptedException
	{
		Searh_Fun("Test Regional Partner");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
//		=========== Add New Owner While Editing ===========
		Wait_For_element(Input_Owner_Name);
		Input_Owner_Name.sendKeys("TEst Owner");
		Wait_For_element(Input_Contact_Number);
		Input_Contact_Number.sendKeys("6543216548");
		Wait_For_element(Input_Owner_Email);
		try {
			int Count = getcountRegionalOwner();
			String incrementedRegionalPatrner = "regionalpatner" + Count + "@yopmail.com";
			Input_Owner_Email.sendKeys(incrementedRegionalPatrner);
			Thread.sleep(1000);
			Count ++;
			savecountRegionalOwner(Count);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Input_Owner_Designation);
		Input_Owner_Designation.sendKeys("Test Designation");
		Wait_For_element(Input_Owner_Age);
		Input_Owner_Age.sendKeys("52");
		Wait_For_element(Input_Owner_Qualification);
		Input_Owner_Qualification.sendKeys("Test BCA");
		Wait_For_element(Input_Owner_Experience);
		Input_Owner_Experience.sendKeys("12");
		Wait_For_element(Select_Authorization_Yes);
		Select_Authorization_Yes.click();
		Wait_For_element(Add_Owner_BTN);
		Add_Owner_BTN.click();
		Wait_For_element(Regional_Partner_Submit_BTN);
		Regional_Partner_Submit_BTN.click();
		Validation_Message();
		
		User_logout();
	}
	
//	======================== Deactive the Status Of Reagional Partner ============
	
	@FindBy(xpath = "//td[@role='cell']//input[@type='checkbox']")
	WebElement Status_Deactive_Radio;
	
	
	public void Deactive_Status()
	{
		Searh_Fun("Test Regional Partner");
		Wait_For_element(Status_Deactive_Radio);
		Status_Deactive_Radio.click();
		
	}
	
}
