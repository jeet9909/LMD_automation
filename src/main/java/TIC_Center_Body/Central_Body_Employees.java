package TIC_Center_Body;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Central_Body_Employees {

	
	private WebDriver driver;

	public Central_Body_Employees(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	============================================ Add Employee Central body ===============================
	
	@FindBy(xpath = "//span[normalize-space()='Employees']")
	WebElement Employee_List;
	
	@FindBy(xpath = "//button[normalize-space()='Add Employee']")
	WebElement Add_Employee_BTN;
	
	public void Add_Employee()
	{
		Employee_List.click();
	}
	
//	======== Enter Basic Details Section ==============
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[1]/div/div[2]/input")
	WebElement Enter_First_name;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[1]/div/div[3]/input")
	WebElement Enter_Middle_Name;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[1]/div/div[4]/input")
	WebElement Enter_Last_Name;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[1]/div/div[5]/input")
	WebElement Enter_MobileNumber;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[1]/div/div[6]/input")
	WebElement Enter_Email_ID;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[1]/div/div[7]/input")
	WebElement Enter_Aadhar_Number;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[1]/div/div[8]/input")
	WebElement Enter_Pan_Card_Number;
	
	
	public void Employees_Basic_Details_Section(String Email)
	{
		
		Add_Employee_BTN.click();		
		Enter_First_name.sendKeys("Test");
		Enter_Middle_Name.sendKeys("Demo");
		Enter_Last_Name.sendKeys("Jack");
		Enter_MobileNumber.sendKeys("7383380104");
		Enter_Email_ID.sendKeys(Email);
		Enter_Aadhar_Number.sendKeys("321456559872");
		Enter_Pan_Card_Number.sendKeys("DOING2214F");
	}
	
	
//	=========== Enter Work Information Section =============
	
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[2]/input")
	WebElement Enter_Enrollment_Number;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[3]/input")
	WebElement Enter_Employee_code;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[4]/select")
	WebElement Department_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[4]/select/option[4]")
	WebElement Select_Department_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[5]/select")
	WebElement Designation_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[5]/select/option[2]")
	WebElement Select_Designation_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[6]/input")
	WebElement Enter_Date_Of_Joining;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[7]/input")
	WebElement Enter_Experince;
	
	public void Employee_Work_Information() 
	{
		Enter_Enrollment_Number.sendKeys("7788");
		Enter_Employee_code.sendKeys("8877");
		Department_DropDown.click();
		Select_Department_Option.click();
		Designation_DropDown.click();
		Select_Designation_Option.click();
		Enter_Date_Of_Joining.sendKeys("19112024");
		Enter_Experince.sendKeys("2");
		
	}
	
//	===================== Enter Personal Information Section =============
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[2]/select")
	WebElement Select_Gender_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[2]/select/option[2]")
	WebElement Select_Male_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[3]/select")
	WebElement Select_Marital_Status_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[3]/select/option[2]")
	WebElement Select_Single_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[4]/textarea")
	WebElement Enter_Address;
	
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[5]/div/div/div[2]/div")
	WebElement Select_PinCode;
	
	@FindBy(xpath = "//*[@id=\"react-select-2-input\"]")
	WebElement Enter_pinCode;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[8]/input")
	WebElement Enter_Area;
	
	
	public void  Employee_Persoal_Information() throws InterruptedException
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)", "");
		Select_Gender_DropDown.click();
		Select_Male_Option.click();
		Select_Marital_Status_DropDown.click();
		Select_Single_Option.click();
		Enter_Address.sendKeys("Demo Address");
		Select_PinCode.click();
		Enter_pinCode.sendKeys("285");
		Thread.sleep(800);
		Enter_pinCode.sendKeys(Keys.ENTER);
		Enter_Area.sendKeys("Demo Area");
		
	}
	
	
//	=============================== Enter Login Information Section ================================
	
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[4]/div/div[2]/select")
	WebElement Select_Role_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[4]/div/div[2]/select/option[2]")
	WebElement Login_Role_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[4]/div/div[3]/input")
	WebElement Enter_Password;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[2]/div/button")
	WebElement Add_Employee_Submit_BTN;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_ValidationMessage;
	
	public void Employee_Login_Information()
	{
		Select_Role_DropDown.click();
		Login_Role_Option.click();
		Enter_Password.sendKeys("Dev@123");
		Add_Employee_Submit_BTN.click();
		System.out.println(Capture_ValidationMessage.getText());
	}
	
	
//	============================ Edit Employee ======================
	
	@FindBy(xpath = "//*[@id=\"kt_table_employees\"]/tbody/tr[1]/td[10]/div/div[1]/a")
	WebElement Select_Edit_option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[2]/div/button")
	WebElement Edit_Submit_BTN;
	
	
	public void Employee_Edit()
	{
		Actions_DropDown.click();
		Select_Edit_option.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)", "");
		Edit_Submit_BTN.click();
	}
	
	
	
	
	
//	========================== Delete Employee =========================
	
	@FindBy(xpath = "//*[@id=\"kt_table_employees\"]/tbody/tr[1]/td[10]/a")
	WebElement Actions_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_table_employees\"]/tbody/tr[1]/td[10]/div/div[3]/a")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//*[@id=\"kt_app_body\"]/div[4]/div/div[6]/button[1]")
	WebElement Confim_Delete_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_app_body\"]/div[4]/div/div[6]/button[1]")
	WebElement Delete_Ok_BTN;
	
	public void Delete_Employee() throws InterruptedException
	{
		Actions_DropDown.click();
		Select_Delete_Option.click();
		Confim_Delete_BTN.click();
		Thread.sleep(800);
		Delete_Ok_BTN.click();
	}
	
}
