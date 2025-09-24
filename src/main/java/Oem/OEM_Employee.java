package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class OEM_Employee extends abstractClass{
	
	
	private WebDriver driver;

	public OEM_Employee(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
//	============================= Add Employee =============================
	
	@FindBy(xpath = "//span[normalize-space()='Employees']")
	WebElement Employee_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Employee']")
	WebElement Add_Employee_BTN;
	
	
	
	
	public void Add_oem_Employee()
	{
		Employee_link.click();
		Add_Employee_BTN.click();
	}
	
//	======================== Enter Basic Details Section =============================
	
	@FindBy(xpath = "//input[@placeholder='Enter First Name']")
	WebElement Input_First_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Last Name']")
	WebElement Input_Last_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Mobile No']")
	WebElement Input_Mobile_No; 
	
	@FindBy(xpath = "//input[@placeholder='Enter Email ID']")
	WebElement Input_Email_No;
	
	@FindBy(xpath = "//input[@placeholder='Enter Aadhar Card No']")
	WebElement Input_Aadhar_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Pan Card No']")
	WebElement Input_Pan_Number;
	
	public void EMP_Enter_Basic_Details()
	{
		Input_First_Name.sendKeys("Test");
		Input_Last_Name.sendKeys("Demo");
		Input_Mobile_No.sendKeys("9876543215");
		Input_Email_No.sendKeys("testuser99@yopmail.com");
		Input_Aadhar_Number.sendKeys("321654987654");
		Input_Pan_Number.sendKeys("DJUFG3215F");
	}
	
	
// ============================= Enter Work Information Section =========================
	
	@FindBy(xpath = "//input[@placeholder='Enter Enrollment No']")
	WebElement Input_Enrollment_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Employee Code']")
	WebElement Input_Employee_Code;
	
	@FindBy(xpath = "//select[@name='department_id']")
	WebElement Open_Department_DropDown;

	@FindBy(xpath = "//option[@value='af7c7acf-deff-4b2b-adcf-9199bf0dc2a6']")
	WebElement Select_Department_Option;
	
	@FindBy(xpath = "//select[@name='designation_id']")
	WebElement Open_Designation_DropDown;
	
	@FindBy(xpath = "//input[@placeholder='Enter Joining Date']")
	WebElement Input_Date;
	
	@FindBy(xpath = "//option[@value='17c6ced8-d31f-4a99-8e47-b9083b8cdb6e']")
	WebElement Select_Designation_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Experience']")
	WebElement Input_EMP_Experience;
	
	public void EMP_Enter_Work_Information()
	{
		Input_Enrollment_Number.sendKeys("Test3214");
		Input_Employee_Code.sendKeys("Test66552");
		Open_Department_DropDown.click();
		Select_Department_Option.click();
		Open_Designation_DropDown.click();
		Select_Designation_Option.click();
		Input_Date.sendKeys(DatePicker());
		Input_EMP_Experience.sendKeys("12");
	}
	
//	========================= Enter Personal Information Section ========================
	
	@FindBy(xpath = "//select[@name='gender']")
	WebElement Select_Gender_DropDown;
	
	@FindBy(xpath = "//select[@name='marital_status']")
	WebElement Select_Marital_Status;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter Address']")
	WebElement Input_Address;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[5]/div/div/div[1]/div[2]")
	WebElement Select_PinCode;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Input_PinCode;
	
	
	public void EMP_Enter_Personal_Information() throws InterruptedException
	{
		Select_Gender_DropDown.sendKeys("f" + Keys.ENTER);
		Select_Marital_Status.sendKeys("s" + Keys.ENTER);
		Input_Address.sendKeys("Test Address");
		Select_PinCode.click();
		Thread.sleep(300);
		Input_PinCode.sendKeys("395010");
		Thread.sleep(300);
		Input_PinCode.sendKeys(Keys.ENTER);
	}
	
//	===================== Enter Login Information Section =======================
	
	@FindBy(xpath = "//select[contains(@name,'role_id')]")
	WebElement Select_Role;
	
	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_Password;
	
	@FindBy(xpath = "//button[@data-kt-employees-modal-action='submit']")
	WebElement Employee_Submit_BTN;
	
	public void EMP_Enter_Login_Information() throws InterruptedException
	{
		Select_Role.sendKeys("t" + Keys.ENTER);
		Input_Password.sendKeys("Test@123");
		Thread.sleep(300);
		Employee_Submit_BTN.click();
		Validation_Message();
	}
//	============================ Edit Employee =============================
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Box;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	
	
	
	public void Edit_OEM_Employee() throws InterruptedException
	{
		Search_Box.sendKeys("Test66552");
		Action_DropDown.click();
		Select_Edit_Option.click();
		Input_First_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_First_Name.sendKeys("Automation");
		Input_Last_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Last_Name.sendKeys("Data");
		Employee_Submit_BTN.click();
		Validation_Message();
	}
	
//	============================ Delete Employee ==========================
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_Delete_Btn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Delete_OK_BTN;
	
	
	
	public void Delete_OEM_Employee()
	{
		Search_Box.sendKeys("Test66552");
		Action_DropDown.click();
		Select_Delete_Option.click();
		Confirm_Delete_Btn.click();
		Confirm_Delete_OK_BTN.click();
	}

}
