package Oem;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.model.Test;

import Abstract.abstractClass;

public class OEM_ServiceAndTraining_Center extends abstractClass {

	private WebDriver driver;
//	public WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));

	public OEM_ServiceAndTraining_Center(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	================================= Add Service & Training Center ======================================

	@FindBy(xpath = "//span[normalize-space()='Service & Training Centers']")
	WebElement ServiceAndTraining_Center_link;

	@FindBy(xpath = "//button[normalize-space()='Add Service & Training Center']")
	WebElement Add_Service_Center_BTN;

	public void Add_Service_Center() {
		ServiceAndTraining_Center_link.click();
		Add_Service_Center_BTN.click();
	}

//	===================================== Organization Details Tab ============================

	@FindBy(xpath = "//input[@value='SERVICE_CENTER']")
	WebElement Select_Center_Type;

	@FindBy(xpath = "(//input[@name='name'])[1]")
	WebElement Input_Orgination_Name;

	@FindBy(xpath = "//input[@name='establishment_year']")
	WebElement Input_Year_Establishment;

	@FindBy(xpath = "//input[@name='mobile_no']")
	WebElement Input_Mobile_Number;

	@FindBy(xpath = "//select[@name='nature_business_id']")
	WebElement Select_Nature_OF_Business;

	@FindBy(xpath = "//input[@name='telephone_no']")
	WebElement Input_Telephone_Number;

	@FindBy(xpath = "(//*[@role='combobox'])[1]")
	WebElement Select_Code;

	@FindBy(xpath = "//input[@name='contact_person_name']")
	WebElement Input_Contact_person_Name;

	@FindBy(xpath = "//textarea[@name='address']")
	WebElement Input_Address;

	@FindBy(xpath = "(//*[@role='combobox'])[2]")
	WebElement Select_PinCode;

	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_Owner_Name;

	@FindBy(xpath = "//input[@placeholder='Enter Contact Number']")
	WebElement Input_Owner_Contact_Numkber;

	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Input_Owner_Email;

	@FindBy(xpath = "//input[@placeholder='Enter Designation']")
	WebElement Input_Designation;

	@FindBy(xpath = "//input[@placeholder='Enter Age']")
	WebElement Input_Age;

	@FindBy(xpath = "//input[@placeholder='Enter Qualification']")
	WebElement Input_Qulifaction;

	@FindBy(xpath = "//input[@placeholder='Enter Experience']")
	WebElement Input_Experince;

	@FindBy(xpath = "//select[@name='document_id']")
	WebElement Select_Document;

	@FindBy(xpath = "//input[@name='document_urls']")
	WebElement Upload_Document;

	@FindBy(xpath = "//input[@value='Yes']")
	WebElement Select_Authorization;

	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement Add_Owner_BTN;

	@FindBy(xpath = "//button[normalize-space()='save']")
	WebElement Submit_Organization_BTN;

	public void Add_Organization_Details_Tab() throws InterruptedException {
		Select_Center_Type.click();
		Input_Orgination_Name.sendKeys("Test Service Center");
		Input_Year_Establishment.sendKeys("2023");
		Input_Mobile_Number.sendKeys("9876543146");
		Select_Nature_OF_Business.sendKeys("pp" + Keys.ENTER);
		Input_Telephone_Number.sendKeys("9874563217");
		Select_Code.click();
		Select_Code.sendKeys("HCP" + Keys.ENTER);
		Input_Contact_person_Name.sendKeys("Demo Contact Person");
//		======================== Address =============================
		Input_Address.sendKeys("Test Demo Address");
		Select_PinCode.click();
		Thread.sleep(300);
		Select_PinCode.sendKeys("395010");
		Thread.sleep(300);
		Select_PinCode.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(300);
		Select_PinCode.sendKeys(Keys.ENTER);
//		=================== owner Details ============================
		Input_Owner_Name.sendKeys("Test Owner");
		Input_Owner_Contact_Numkber.sendKeys("9876543216");
		try {
			int counter = getCounterFromFile();
			String incrementedValue = "testowner" + counter + "@yopmail.com";
//	            Input_NQR_Code.clear();
			Input_Owner_Email.sendKeys(incrementedValue);
			Thread.sleep(1000);
			counter++;
			saveCounterToFile(counter);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
//		Input_Owner_Email.sendKeys("testowner1@yopmail.com");
		Input_Designation.sendKeys("Test Designation");
		Input_Age.sendKeys("52");
		Input_Qulifaction.sendKeys("BCA");
		Input_Experince.sendKeys("80");
		Select_Document.sendKeys("P" + Keys.ENTER);
		Select_Authorization.click();
		Upload_Document.sendKeys("D:\\manual\\testing_Images\\TestImage.jpg");
		Thread.sleep(3000);
		Add_Owner_BTN.click();
		Wait_For_element(Submit_Organization_BTN);
		Submit_Organization_BTN.click();
		Validation_Message();
	}
//	============================================== Payment Details TAb =============

	@FindBy(xpath = "//input[@value='CHEQUE']")
	WebElement Select_Transaction;

	@FindBy(xpath = "//input[@name='transaction_number']")
	WebElement Input_Transaction_Number;

	@FindBy(xpath = "//input[@name='transaction_date']")
	WebElement Input_Date;

	@FindBy(xpath = "//input[@placeholder='Choose Thumbnail']")
	WebElement Uploade_Image;

	@FindBy(xpath = "//button[normalize-space()='save']")
	WebElement Submit_Payment_BTN;

	public void ADD_Payment_DetailsTab() throws InterruptedException {
		Select_Transaction.click();
		try {
			int counter = getCounterFromFile();
			String incrementedValue = counter + counter + "Test" + counter + "3422";
//	            Input_NQR_Code.clear();
			Input_Transaction_Number.sendKeys(incrementedValue);
			Thread.sleep(1000);
			counter++;
			saveCounterToFile(counter);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
//		Input_Transaction_Number.sendKeys("321654teser54");
		Input_Date.sendKeys(DateYear() + "10");
		Uploade_Image.sendKeys("D:\\\\manual\\\\testing_Images\\\\TestImage.jpg");
		Thread.sleep(3000);
		Submit_Payment_BTN.click();
		Validation_Message();
	}

//	============================== Bank Details =================================

	@FindBy(xpath = "//input[@name='bank_name']")
	WebElement Input_Bank_Name;

	@FindBy(xpath = "//input[@name='bank_account_no']")
	WebElement Input_Bank_Account_Number;

	@FindBy(xpath = "//input[@name='favour_name']")
	WebElement Input_Fav_Name;

	@FindBy(xpath = "//input[@name='ifsc_code']")
	WebElement Input_IFSC_Code;

	@FindBy(xpath = "//input[@name='branch_name']")
	WebElement Input_Branch_Name;

	@FindBy(xpath = "//button[normalize-space()='save']")
	WebElement Submit_Bank_Detials_BTN;

	public void ADD_Bank_Details_Tab() throws InterruptedException {
		Input_Bank_Name.sendKeys("Test Bank");
		Input_Bank_Account_Number.sendKeys("3215685");
		Input_Fav_Name.sendKeys("Test Data");
		Input_IFSC_Code.sendKeys("PUNB0006700");
		Input_Branch_Name.sendKeys("Test Demo Branch");
		Submit_Bank_Detials_BTN.click();
		Validation_Message();
	}

//	=========================== Premises & Infrastructure =====================

	@FindBy(xpath = "//input[@name='service_center_open_area']")
	WebElement Input_Open_Area;

	@FindBy(xpath = "//input[@name='service_center_close_area']")
	WebElement Input_Closed_Area;

	@FindBy(xpath = "//input[@placeholder='Enter Machinery Type']")
	WebElement Input_Machinery_Type;

	@FindBy(xpath = "(//input[@placeholder='Enter Make'])[1]")
	WebElement Input_Machinery_Make_Type;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div[2]/div/div[2]/div[3]/input")
	WebElement Input_Tentative_Cost;

	@FindBy(xpath = "//input[@name='model']")
	WebElement Input_Machinery_Model;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div[2]/div/div[2]/div[5]/button")
	WebElement Input_Machinery_BTN;

	@FindBy(xpath = "//input[@placeholder='Enter Furniture Type']")
	WebElement Input_Furniture_Type;

	@FindBy(xpath = "(//input[@placeholder='Enter Make'])[2]")
	WebElement Input_Furniture_Make_Type;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div[3]/div/div[2]/div[3]/input")
	WebElement Input_Furniture_Tentive_Cost;

	@FindBy(xpath = "//input[@name='nos']")
	WebElement Input_NOS;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div[3]/div/div[2]/div[5]/button")
	WebElement Input_Furniture_Add_BTN;

	@FindBy(xpath = "//button[normalize-space()='save']")
	WebElement Input_Premises_And_Infrastructure_Save_BTN;

	public void ADD_Premises_Infrastructure_Tab() throws InterruptedException {
		Input_Open_Area.sendKeys("2541");
		Input_Closed_Area.sendKeys("251");
		Input_Machinery_Type.sendKeys("Test Data");
		Input_Machinery_Make_Type.sendKeys("Test matreial");
		Input_Tentative_Cost.sendKeys("2943");
		Input_Machinery_Model.sendKeys("Test Model");
		Input_Machinery_BTN.click();
		Input_Furniture_Type.sendKeys("Test Furniture");
		Input_Furniture_Make_Type.sendKeys("Test Type");
		Input_Furniture_Tentive_Cost.sendKeys("2540");
		Input_NOS.sendKeys("213");
		Input_Furniture_Add_BTN.click();
		Input_Premises_And_Infrastructure_Save_BTN.click();
		Validation_Message();
	}

//	====================================== Add Required Documents ==========================

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div/div[2]/table/tbody/tr[1]/td[3]/input")
	WebElement Upload_Aaddhar;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div/div[2]/table/tbody/tr[2]/td[3]/input")
	WebElement Upload_Company_Documents;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div/div[2]/table/tbody/tr[3]/td[3]/input")
	WebElement Upload_GST;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div/form/div/div/div[2]/table/tbody/tr[4]/td[3]/input")
	WebElement Upload_Service_DOC;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement Add_Required_Documents_Save_BTN;

	public void Add_Required_Documents_Tab() throws InterruptedException {
		Upload_Aaddhar.sendKeys("D:\\manual\\testing_Images\\TestImage.jpg");
		Upload_Company_Documents.sendKeys("D:\\\\manual\\\\testing_Images\\\\TestImage.jpg");
		Upload_GST.sendKeys("D:\\\\manual\\\\testing_Images\\\\TestImage.jpg");
		Upload_Service_DOC.sendKeys("D:\\\\manual\\\\testing_Images\\\\TestImage.jpg");
		Thread.sleep(3000);
		Add_Required_Documents_Save_BTN.click();
//		Validation_Message();
	}

//	=============================================== Edit Service & Training Center ========================

	@FindBy(xpath = "//*[@id=\"kt_table_users\"]/tbody/tr[1]/td[15]/a")
	WebElement Actioin_BTN;

	@FindBy(xpath = "//div[@data-popper-placement='bottom-end']//div//a[contains(text(),'Edit')]")
	WebElement Select_Edit_Option;

	@FindBy(xpath = "//div[@data-popper-placement='bottom-end']//div//a[contains(text(),'View')]")
	WebElement Select_View_Option;

	@FindBy(xpath = "//button[normalize-space()='Filter']")
	WebElement Open_Filter;

	@FindBy(xpath = "//select[@data-kt-select2='true']")
	WebElement Select_Status_Option;

	@FindBy(xpath = "//button[normalize-space()='Apply']")
	WebElement Apply_Filter;

	public void Edit_Serivce_And_Training_Center() throws InterruptedException {
		Open_Filter.click();
		Select_Status_Option.sendKeys("r" + Keys.ENTER);
		Apply_Filter.click();
		Searh_Fun("Test Service Center");
		Actioin_BTN.click();
		Select_Edit_Option.click();
		Thread.sleep(1000);
		Submit_Organization_BTN.click();
		Validation_Message();
		Submit_Payment_BTN.click();
		Validation_Message();
		Submit_Bank_Detials_BTN.click();
		Validation_Message();
		Input_Premises_And_Infrastructure_Save_BTN.click();
		Validation_Message();
		Add_Required_Documents_Save_BTN.click();
	}

//	============================================ Service and Training center Request hold and reject =======================

	@FindBy(xpath = "//span[normalize-space()='Service And Training Centers Approval']")
	WebElement Service_And_Training_Center_Approvals;

	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Actioin_DropDown;

	@FindBy(xpath = "//a[normalize-space()='Hold']")
	WebElement Select_Hold_Option;

	@FindBy(xpath = "//a[normalize-space()='Rejected']")
	WebElement Select_Rejected_Option;

	@FindBy(xpath = "//a[normalize-space()='Approved']")
	WebElement Select_Approved_Option;

	@FindBy(xpath = "//textarea[@autocapitalize='off']")
	WebElement Input_Reason_For_Hold;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Submit_Reason_BTN;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Action_Perform_Validation_OK_BTN;

	public void Service_And_Training_Center_Req_Hold() {
		Service_And_Training_Center_Approvals.click();
		Searh_Fun("Test Service Center");
		Actioin_DropDown.click();
		Select_Hold_Option.click();
		Input_Reason_For_Hold.sendKeys("Test Reason Of Hold");
		Submit_Reason_BTN.click();
		Wait_For_element(Action_Perform_Validation_OK_BTN);
		Action_Perform_Validation_OK_BTN.click();
	}

//	===================================== Service and Training Center Request Rejected =========================

	@FindBy(xpath = "//button[normalize-space()='Filter']")
	WebElement Open_Filter_BTN;

	@FindBy(xpath = "//div[@data-kt-menu='true']//div[1]//select[1]")
	WebElement Select_Request_Hold_Status;

	@FindBy(xpath = "//button[normalize-space()='Apply']")
	WebElement Apply_Filter_BTN;

	public void Request_rejected() {
		Open_Filter_BTN.click();
		Select_Request_Hold_Status.sendKeys("rr" + Keys.ENTER);
		Apply_Filter_BTN.click();
		Actioin_DropDown.click();
		Select_Rejected_Option.click();
		Input_Reason_For_Hold.sendKeys("Test Reason Of Reject");
		Submit_Reason_BTN.click();
		Wait_For_element(Action_Perform_Validation_OK_BTN);
		Action_Perform_Validation_OK_BTN.click();
	}

//	============================== Service and Training Center Request Approval =============================

	@FindBy(xpath = "//button[normalize-space()='Yes, Approve it!']")
	WebElement Approv_it_BTN;

	public void Request_Approval() throws InterruptedException {
		Service_And_Training_Center_Approvals.click();
		Searh_Fun("Test Service Center");
		Actioin_DropDown.click();
		Select_Approved_Option.click();
		Approv_it_BTN.click();
		Wait_For_element(Action_Perform_Validation_OK_BTN);
		Action_Perform_Validation_OK_BTN.click();
		Thread.sleep(1000);
		Action_Perform_Validation_OK_BTN.click();		
	}

//	============================================= View Service & Training Center ============================

//	@FindBy(xpath = "//*[@id='kt_table_users']/tbody/tr/td[4]")
	@FindBy(xpath = "//*[@id='kt_table_users']/tbody/tr")
	List<WebElement> Centers_Approved;

	@FindBy(xpath = "//*[@id='kt_table_users']/tbody/tr[1]/td[15]")
	WebElement Action_BTN;

	

	public void View_Approved_Requests() {
		ServiceAndTraining_Center_link.click();
		Searh_Fun("Test Service Center");

		// Get all the table row elements from the table

		// And iterate over them and get all the cells
		for (WebElement row : Centers_Approved) {
			
			List<WebElement> cells = row.findElements(By.tagName("td"));

			// Print the contents of each cell
			for (WebElement cell : cells) {
				
				System.out.println(cell.getText());
				if (cell.getSize() == cell.getSize())
					break;
				
					
				// Or try below code
				// System.out.println(cell.getAttribute("innerHTML"));
			}
//			System.out.println(Centers_Approved.getText());
		}
	}

}
