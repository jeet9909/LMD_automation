package New_Full_Center_Create_Flow;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Abstract.abstractClass;

public class Oem_Request_Handel extends abstractClass{

	private WebDriver driver;

	public Oem_Request_Handel(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.setDriver(driver);
	}
	
//	==================================== Center Request From Site Approved =========================
	
	@FindBy(xpath = "//span[normalize-space()='Service And Training Centers Approval']")
	WebElement Service_Training_Center_List;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_BTN;
	
	@FindBy(xpath = "//a[normalize-space()='Hold']")
	WebElement Select_Hold_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Rejected']")
	WebElement Select_Rejected_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Approved']")
	WebElement Select_Approved_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Approve it!']")
	WebElement Yes_Approved_IT_BTN;
	
	@FindBy(xpath = "//div[normalize-space()='Your request has been approved.']")
	WebElement Capture_Approved_Message;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Request_Approved_OK_BTN;
	
	public void Request_Approved()
	{
		Wait_For_element(Service_Training_Center_List);
		Service_Training_Center_List.click();
		
		try 
		{
			int counter = getCounterFromFile();
			counter--;
			String incrementedValue = "testsuer" + counter + Keys.ENTER;
//	            Input_NQR_Code.clear();
			Searh_Fun(incrementedValue);
			Thread.sleep(1000);
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
		Wait_For_element(Action_BTN);
		Action_BTN.click();
		Wait_For_element(Select_Approved_Option);
		Select_Approved_Option.click();
		Wait_For_element(Yes_Approved_IT_BTN);
		Yes_Approved_IT_BTN.click();
		wait.until(ExpectedConditions.visibilityOf(Capture_Approved_Message));
		System.out.println(Capture_Approved_Message.getText());
		Wait_For_element(Request_Approved_OK_BTN);
		Request_Approved_OK_BTN.click();
	}
	
//	======================= Assessment Schedule ================================
	
	@FindBy(xpath = "//span[normalize-space()='Assessment Approvals']")
	WebElement Assessment_Approval_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Filter']")
	WebElement Assessment_Filter_Object;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Schedule']")
	WebElement Select_Schedule_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Schedule It!']")
	WebElement Yes_Schedule_IT_BTN;
	
	@FindBy(xpath = "//select[@name='assessment_emp_id']")
	WebElement Select_Assign_Assessor_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Valid Till Date']")
	WebElement Enter_Date;
	
	@FindBy(xpath = "//input[@placeholder='Enter Valid Till Time']")
	WebElement Input_Time;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Asessor_Schedule_Submit_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Scheduled_Validation_OK_BTN;
	
	public void Assessment_Schedule()
	{
		Wait_For_element(Assessment_Approval_Link);
		Assessment_Approval_Link.click();
		Wait_For_element(Assessment_Filter_Object);
		try 
		{
			int counter = getCounterFromFile();
			counter--;
			String incrementedValue = "testsuer" + counter + Keys.ENTER;
//	            Input_NQR_Code.clear();
			Searh_Fun(incrementedValue);
			Thread.sleep(1000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Schedule_Option);
		Select_Schedule_Option.click();
		Wait_For_element(Yes_Schedule_IT_BTN);
		Yes_Schedule_IT_BTN.click();
		Wait_For_element(Select_Assign_Assessor_Option);
		Select_Assign_Assessor_Option.sendKeys("a" + Keys.ENTER);
		Wait_For_element(Enter_Date);
		Enter_Date.sendKeys(DatePicker());
		Wait_For_element(Input_Time);
		Input_Time.sendKeys("12322");
		Wait_For_element(Asessor_Schedule_Submit_BTN);
		Asessor_Schedule_Submit_BTN.click();
		Wait_For_element(Scheduled_Validation_OK_BTN);
		Scheduled_Validation_OK_BTN.click();
	}
	
//	========================================== Assessment Approval ===================
	
	@FindBy(xpath = "//*[@id=\"kt_table_assessment_approval\"]/tbody/tr/td[13]")
	WebElement Verify_Assessment_Scheduled;
	
	@FindBy(xpath = "//a[normalize-space()='Approve']")
	WebElement Select_Approve_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Approve It!']")
	WebElement Yes_Approve_IT_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Assessment Report']")
	WebElement Upload_Assessment_Report;
	
	@FindBy(xpath = "//a[@class='btn btn-primary btn-sm']")
	WebElement Verify_View_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Assessment_Document_Submit_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Assessment_Approved_Ok_BTN;
	
	public void Assessment_Approval()
	{
		if (Verify_Assessment_Scheduled.isDisplayed()) {
			
			Wait_For_element(Action_BTN);
			Action_BTN.click();
			Wait_For_element(Select_Approve_Option);
			Select_Approve_Option.click();
			Wait_For_element(Yes_Approve_IT_BTN);
			Yes_Approve_IT_BTN.click();
			Wait_For_element(Upload_Assessment_Report);
			Upload_Assessment_Report.sendKeys(Path());
			Wait_For_element(Verify_View_BTN);
			Wait_For_element(Assessment_Document_Submit_BTN);
			Assessment_Document_Submit_BTN.click();
			Wait_For_element(Assessment_Approved_Ok_BTN);
			Assessment_Approved_Ok_BTN.click();			
		}
		else {
			System.out.println("========================= Assessment is not Scheduled Please Scheduled it first ========================");
			
		}
	}
	
//	========================================= Verify Center Request Is Displays in Active List ========================
	
	@FindBy(xpath = " //span[normalize-space()='Service & Training Centers']")
	WebElement Service_Training_Center_Center;
	
	@FindBy(xpath = "//button[normalize-space()='Filter']")
	WebElement Open_Filter_Option;
	
	@FindBy(xpath = "//select[@class='form-select form-select-solid fw-bolder']")
	WebElement Select_Active_Status_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Apply']")
	WebElement Apply_Filter_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_table_users\"]/tbody/tr/td[14]")
	WebElement Verify_Status_TO_Active;
	
	public void Verify_Request_Display_in_Active_List() throws InterruptedException
	{
		Wait_For_element(Service_Training_Center_Center);
		Service_Training_Center_Center.click();
		Thread.sleep(1000);
		try 
		{
			int counter = getCounterFromFile();
			counter--;
			String incrementedValue = "testsuer" + counter + Keys.ENTER;
//	            Input_NQR_Code.clear();
			Searh_Fun(incrementedValue);
			Thread.sleep(1000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Open_Filter_Option);
		Open_Filter_Option.click();
		Wait_For_element(Select_Active_Status_Option);
		Select_Active_Status_Option.sendKeys("a" + Keys.ENTER);
		Wait_For_element(Apply_Filter_BTN);
		Apply_Filter_BTN.click();
		Wait_For_element(Verify_Status_TO_Active);
		System.out.println(Verify_Status_TO_Active.getText());
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	
	
}
