package Service_Center;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Service_Center_Roles extends abstractClass{
	
	private WebDriver driver;

	public Service_Center_Roles(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

//	============================== Service Center Add Role ====================
	
	@FindBy(xpath = "//span[normalize-space()='Roles']")
	WebElement Role_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Role']")
	WebElement Add_Role_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_Role_Name;
	
	@FindBy(xpath = "//input[@id='select-all']")
	WebElement Check_All_Permissions;
	
	@FindBy(xpath = "//button[@data-kt-state-modal-action='submit']")
	WebElement Add_Role_Submit_BTN;
	
	public void Center_Add_Role() throws InterruptedException
	{
		Wait_For_element(Role_Link);
		Role_Link.click();
		Wait_For_element(Add_Role_BTN);
		Add_Role_BTN.click();
		Wait_For_element(Input_Role_Name);
		Input_Role_Name.sendKeys("Test Demo Role");
		Wait_For_element(Check_All_Permissions);
		Check_All_Permissions.click();
		Wait_For_element(Add_Role_Submit_BTN);
		Add_Role_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	=================================== Add Departments ====================
	
	@FindBy(xpath = "//span[normalize-space()='Departments']")
	WebElement Departments_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Department']")
	WebElement Add_Deparments_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Departmant_Name;
	
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	WebElement Input_Department_Description;
	
	@FindBy(xpath = "//button[@data-kt-departments-modal-action='submit']")
	WebElement Add_Department_Submit_BTN;
	
	public void Center_Add_Departments() throws InterruptedException
	{
		Wait_For_element(Departments_Link);
		Departments_Link.click();
		Wait_For_element(Add_Deparments_BTN);
		Add_Deparments_BTN.click();
		Wait_For_element(Input_Departmant_Name);
		Input_Departmant_Name.sendKeys("Test Demo Department");
		Wait_For_element(Input_Department_Description);
		Input_Department_Description.sendKeys("Test Demo Automation Department");
		Wait_For_element(Add_Department_Submit_BTN);
		Add_Department_Submit_BTN.click();
		Validation_Message();
	}
	
//	================================ Add Designation ================================
	
	@FindBy(xpath = "//span[normalize-space()='Designations']")
	WebElement Designation_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Designation']")
	WebElement Add_Designation_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Designation_Name;
	
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	WebElement Input_Designation_Description;
	
	@FindBy(xpath = "//select[@name='department_id']")
	WebElement Select_Test_Department;
	
	@FindBy(xpath = "//button[@data-kt-designations-modal-action='submit']")
	WebElement Add_Designation_Submit_BTN;
	
	public void Center_Add_Designation() throws InterruptedException
	{
		Wait_For_element(Designation_link);
		Designation_link.click();
		Wait_For_element(Add_Designation_BTN);
		Add_Designation_BTN.click();
		Wait_For_element(Input_Designation_Name);
		Input_Designation_Name.sendKeys("Test Designation");
		Wait_For_element(Input_Designation_Description);
		Input_Designation_Description.sendKeys("Test Demo Automation Description");
		Wait_For_element(Select_Test_Department);
		Select_Test_Department.sendKeys("Test" + Keys.ENTER);
		Wait_For_element(Add_Designation_Submit_BTN);
		Add_Designation_Submit_BTN.click();
		Validation_Message();
	}
	
//	================================== Add Employees ================================
	
	@FindBy(xpath = "//span[normalize-space()='Employees']")
	WebElement Employee_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Employee']")
	WebElement Add_Employee_BTN;
	
//	============ Enter Basic Details ===================
	
	@FindBy(xpath = "//input[@placeholder='Enter First Name']")
	WebElement Input_First_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Last Name']")
	WebElement Input_last_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Mobile No']")
	WebElement Input_Mobile_NUmber;
	
	@FindBy(xpath = "//input[@placeholder='Enter Email ID']")
	WebElement Input_Email;
	
	@FindBy(xpath = "//input[@placeholder='Enter Aadhar Card No']")
	WebElement Input_Aaddhar_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Pan Card No']")
	WebElement Input_PanCard_Name;
	
//	==============Enter Work Information================
	
	@FindBy(xpath = "//input[@placeholder='Enter Enrollment No']")
	WebElement Input_Enrollment_No;
	
	@FindBy(xpath = "//input[@placeholder='Enter Employee Code']")
	WebElement Input_Employee_Code;
	
	@FindBy(xpath = "//select[@name='department_id']")
	WebElement Select_Department_Option;
	
	@FindBy(xpath = "//select[@name='designation_id']")
	WebElement Select_Designation_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Joining Date']")
	WebElement Input_Today_Date;
	
	@FindBy(xpath = "//input[@placeholder='Enter Experience']")
	WebElement Input_Employee_Experience;
	
//	================================= Enter Personal Information =====================
	
	@FindBy(xpath = "//select[@name='gender']")
	WebElement Select_Gender_Option;
	
	@FindBy(xpath = "//select[@name='marital_status']")
	WebElement Select_Marital_Status;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter Address']")
	WebElement Input_Address;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_PinCode_DropDown;
	
//	======================= Enter Login Information======================
	
	@FindBy(xpath = "//select[@name='role_id']")
	WebElement Select_Role_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_Password;
	
	@FindBy(xpath = "//button[@data-kt-employees-modal-action='submit']")
	WebElement Add_Employee_Submit_BTN;
	
	public void Center_Add_Employee() throws InterruptedException
	{
		Wait_For_element(Employee_Link);
		Employee_Link.click();
		Wait_For_element(Add_Employee_BTN);
		Add_Employee_BTN.click();
//		======================== Enter Basic Details ============================
		Wait_For_element(Input_First_Name);
		Input_First_Name.sendKeys("Test");
		Wait_For_element(Input_last_Name);
		Input_last_Name.sendKeys("Employee");
		Wait_For_element(Input_Mobile_NUmber);
		Input_Mobile_NUmber.sendKeys("9876543216");
		Wait_For_element(Input_Email);
		try {
			int employee = getcounterFromFile();
			String incrementedValue = "testemployee" + employee + "@yopmail.com";
			String Incremented_Aadhar = "321654" + employee + "65456425";
			String Incremented_Pancard = "DAIUF325" + employee + "M";
//			=========== Enter Work Information ===========
			String Incremented_Enroll_NO = "123" + employee + "321";
			String Incremented_Emp_Code = "321" + employee + "123";
			Input_Email.sendKeys(incrementedValue);
			Wait_For_element(Input_Aaddhar_Number);
			Input_Aaddhar_Number.sendKeys(Incremented_Aadhar);
			Wait_For_element(Input_PanCard_Name);
			Input_PanCard_Name.sendKeys(Incremented_Pancard);
//			============== Enter Work Information =========
			Wait_For_element(Input_Enrollment_No);
			Input_Enrollment_No.sendKeys(Incremented_Enroll_NO);
			Wait_For_element(Input_Employee_Code);
			Input_Employee_Code.sendKeys(Incremented_Emp_Code);
			employee++;
			saveCounterToFile(employee);
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
//		======================== Enter Work Information===================
		Wait_For_element(Select_Department_Option);
		Select_Department_Option.sendKeys("test" + Keys.ENTER);
		Wait_For_element(Select_Designation_Option);
		Select_Designation_Option.sendKeys("test" + Keys.ENTER);
		Wait_For_element(Input_Today_Date);
		Input_Today_Date.sendKeys(DatePicker());
		Wait_For_element(Input_Employee_Experience);
		Input_Employee_Experience.sendKeys("12");
		
//		============== Enter Personal Information ================
		
		Wait_For_element(Select_Gender_Option);
		Select_Gender_Option.sendKeys("M" + Keys.ENTER);
		Wait_For_element(Select_Marital_Status);
		Select_Marital_Status.sendKeys("s" + Keys.ENTER);
		Wait_For_element(Input_Address);
		Input_Address.sendKeys("Test Demo Autoamtion Address");
		Wait_For_element(Select_PinCode_DropDown);
		Select_PinCode_DropDown.sendKeys("395010" + Keys.ARROW_DOWN);
		Thread.sleep(700);
		Select_PinCode_DropDown.sendKeys(Keys.ENTER);
//		======================Enter Login Information=====================
		
		Wait_For_element(Select_Role_Option);
		Select_Role_Option.sendKeys("t" + Keys.ENTER);
		Wait_For_element(Input_Password);
		Input_Password.sendKeys("Test@123");
		Wait_For_element(Add_Employee_Submit_BTN);
		Add_Employee_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	=========================== Add Employee Training =================
	
	@FindBy(xpath = "//span[normalize-space()='Employees Training']")
	WebElement Employee_Training_Link;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/div/div/div/div[1]/div/table/tbody/tr[7]/th/div/button")
	WebElement Employees_Batch_Read_More_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Apply For Batch']")
	WebElement Employee_Batch_Apply_BTN;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_Employee_From_EMP_List;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement Employee_Add_BTN;
	
	@FindBy(xpath = "//select[@name='transaction_mode']")
	WebElement Select_Transaction_Mode;
	
	@FindBy(xpath = "//input[@placeholder='Enter UTR']")
	WebElement Input_UTR_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Payment Date']")
	WebElement Input_Todays_Date;
	
	@FindBy(xpath = "//input[@placeholder='Upload Payment Proof']")
	WebElement Upload_Payment_Proof;
	
	@FindBy(xpath = "//button[@data-kt-departments-modal-action='submit']")
	WebElement Apply_Training_Submit_BTN;
	
	public void Add_Employees_Training() throws InterruptedException
	{
		Wait_For_element(Employee_Training_Link);
		Employee_Training_Link.click();
		Wait_For_element(Employees_Batch_Read_More_BTN);
		Employees_Batch_Read_More_BTN.click();
		Wait_For_element(Employee_Batch_Apply_BTN);
		Employee_Batch_Apply_BTN.click();
		Wait_For_element(Select_Employee_From_EMP_List);
		Select_Employee_From_EMP_List.sendKeys("t" + Keys.ENTER);
		Wait_For_element(Employee_Add_BTN);
		Employee_Add_BTN.click();
		Wait_For_element(Select_Transaction_Mode);
		Select_Transaction_Mode.sendKeys("o" + Keys.ENTER);
		Wait_For_element(Input_UTR_Number);
		Input_UTR_Number.sendKeys("53456");
		Wait_For_element(Input_Todays_Date);
		Input_Todays_Date.sendKeys(DatePicker());
		Wait_For_element(Upload_Payment_Proof);
		Upload_Payment_Proof.sendKeys(Path());
		Wait_For_element(Apply_Training_Submit_BTN);
		Apply_Training_Submit_BTN.click();
		Validation_Message();
		
	}
}
