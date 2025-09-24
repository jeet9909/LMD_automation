package New_Full_Center_Create_Flow;

import java.text.BreakIterator;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;
import dev.failsafe.CircuitBreaker;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class Center_Login_From_mail extends abstractClass {

	private WebDriver driver;
	public String Final_Center_URL;
	public String Final_UserName;
	public String Final_Password;
	public String Final_CenterCode;

	public Center_Login_From_mail(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	============================= Get Cred From mail to Login into Center ================

	@FindBy(xpath = "//input[@placeholder='Enter your inbox here']")
	WebElement Input_mailId;

	@FindBy(xpath = "//*[@id=\"ifinbox\"]")
	WebElement Iframe_InBox;

	@FindBy(xpath = "//div[normalize-space()='Training Center Credentials']")
	WebElement Open_Credentials_Mail;

	@FindBy(xpath = "//*[@id=\"ifmail\"]")
	WebElement IFrame_Mail_Body;

	@FindBy(xpath = "//body//main//div//div//div//div//div//div//ul//li[1]")
	WebElement Capture_Center_URL;

	@FindBy(xpath = "//body//main//div//div//div//div//div//div//ul//li[2]")
	WebElement Capture_Center_UserName;

	@FindBy(xpath = "//body//main//div//div//div//div//div//div//ul//li[3]")
	WebElement Capture_Center_Password;

	@FindBy(xpath = "//body//main//div//div//div//div//div//div//ul//li[4]")
	WebElement Capture_Center_CenterCode;

	public void Get_Cred_From_Mail() {
		try 
		{
			int counter = getCounterFromFile();
			counter--;
			String incrementedValue = "testsuer" + counter + Keys.ENTER;
			Input_mailId.clear();
			Input_mailId.sendKeys(incrementedValue + Keys.ENTER);
			Thread.sleep(1000);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
//		Input_mailId.sendKeys("testsuer56" + Keys.ENTER);
		driver.switchTo().frame(Iframe_InBox);
		Wait_For_element(Open_Credentials_Mail);
		Open_Credentials_Mail.click();
		driver.switchTo().defaultContent();

		driver.switchTo().frame(IFrame_Mail_Body);
		String Center_URL = Capture_Center_URL.getText();
//		System.out.println(Center_URL);
		String Center_UserName = Capture_Center_UserName.getText();
//		System.out.println(Center_UserName);
		String Center_Password = Capture_Center_Password.getText();
//		System.out.println(Center_Password);
		String Center_CenterCode = Capture_Center_CenterCode.getText();
//		System.out.println(Center_CenterCode);
		driver.switchTo().defaultContent();

//		=================== Split Center User Name ===================     
		String Arr_Center_URL[] = Center_URL.split(" ");
//        System.out.println(Center_UserName);
		System.out.println(Arr_Center_URL[2]);
		Final_Center_URL = Arr_Center_URL[2];

//		=================== Split Center User Name ===================     
		String Arr_Center_UserName[] = Center_UserName.split(" ");
//            System.out.println(Center_UserName);
		System.out.println(Arr_Center_UserName[1]);
		Final_UserName = Arr_Center_UserName[1];

//		=================== Split Center Password Name ===================
		String Arr_Center_Password[] = Center_Password.split(" ");
//          System.out.println(Center_UserName);
		System.out.println(Arr_Center_Password[1]);
		Final_Password = Arr_Center_Password[1];

//		=================== Split Center CenterCode Name ===================
		String Arr_Center_Code[] = Center_CenterCode.split(" ");
//        System.out.println(Center_UserName);
		System.out.println(Arr_Center_Code[2]);
		Final_CenterCode = Arr_Center_Code[2];
	}

//	============================ Login into Center through Mail ===================================

	@FindBy(xpath = "//div[normalize-space()='Provide center code, email and password to access']")
	WebElement Verify_Center_Login_page;

	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Input_Center_Email;

	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_Center_Password;

	@FindBy(xpath = "//input[@placeholder='Enter Center Code']")
	WebElement Input_Center_Code;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement Center_Login_Submit_BTN;

	public void Center_Login_From_Mail() {
		driver.get(Final_Center_URL);
		System.out.println(Verify_Center_Login_page.getText());
		Input_Center_Email.sendKeys(Final_UserName);
		Input_Center_Password.sendKeys(Final_Password);
		Input_Center_Code.sendKeys(Final_CenterCode);
		Center_Login_Submit_BTN.click();
	}

//	========================= Center Profile Add ====================

	@FindBy(xpath = "//button[normalize-space()='Complete Profile']")
	WebElement Center_Complete_Profile_BTN;

	@FindBy(xpath = "//input[@name='bank_name']")
	WebElement Input_Bank_Name;

	@FindBy(xpath = "//input[@name='bank_account_no']")
	WebElement Input_Bank_Account_Number;

	@FindBy(xpath = "//input[@name='favour_name']")
	WebElement Input_Favour_Name;

	@FindBy(xpath = "//input[@name='ifsc_code']")
	WebElement Input_Bank_IFSC_Code;

	@FindBy(xpath = "//input[@name='branch_name']")
	WebElement Input_Branch_name;

	@FindBy(xpath = "//button[normalize-space()='save']")
	WebElement Center_Bank_Save_BTN;

	public void Profile_Bank_Tab() throws InterruptedException {
		Wait_For_element(Center_Complete_Profile_BTN);
		Center_Complete_Profile_BTN.click();
		Thread.sleep(900);
		Wait_For_element(Input_Bank_Name);
		Input_Bank_Name.sendKeys("Test Demo Bank");
		Wait_For_element(Input_Bank_Account_Number);
		try {
			int counter = getCounterFromFile();
			counter--;
			String incrementedValue = "12345" + counter + "7869";
//	            Input_NQR_Code.clear();
			Input_Bank_Account_Number.sendKeys(incrementedValue);
			Thread.sleep(1000);
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
//		Input_Bank_Account_Number.sendKeys("1234567869");
		Wait_For_element(Input_Favour_Name);
		Input_Favour_Name.sendKeys("Test Demo Person");
		Wait_For_element(Input_Bank_IFSC_Code);
		Input_Bank_IFSC_Code.sendKeys("PUNB0006700");
		Wait_For_element(Input_Branch_name);
		Input_Branch_name.sendKeys("Test Demo Branch Name");
		Thread.sleep(1000);
		Wait_For_element(Center_Bank_Save_BTN);
		Center_Bank_Save_BTN.click();
		Validation_Message();
	}

//		============================== Premises & Infrastructure ============

	@FindBy(xpath = "//input[@name='service_center_open_area']")
	WebElement Input_Center_Open_Area;

	@FindBy(xpath = "//input[@name='service_center_close_area']")
	WebElement Input_Cenetr_Closed_Area;

	@FindBy(xpath = "//input[@placeholder='Enter Machinery Type']")
	WebElement Input_Machinery_Type;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div[2]/form/div/div[2]/div/div[2]/div[2]/input")
	WebElement Input_Machinery_Make;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div[2]/form/div/div[2]/div/div[2]/div[3]/input")
	WebElement Input_Tentative_Cost;

	@FindBy(xpath = "//input[@name='model']")
	WebElement Input_Machinery_Model;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div[2]/form/div/div[2]/div/div[2]/div[5]/button")
	WebElement Machinery_Add_BTN;

	@FindBy(xpath = "//input[@placeholder='Enter Furniture Type']")
	WebElement Input_Furniture_Type;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div[2]/form/div/div[3]/div/div[2]/div[2]/input")
	WebElement Input_Furniture_Make;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/form/div[2]/form/div/div[3]/div/div[2]/div[3]/input")
	WebElement Input_Furniture_Tentative;

	@FindBy(xpath = "//input[@name='nos']")
	WebElement Input_NOS;

	@FindBy(xpath = "(//button[@type='button'][normalize-space()='Add'])[2]")
	WebElement Furniture_Add_BTN;

	@FindBy(xpath = "//button[normalize-space()='save']")
	WebElement Premises_Infrastructure_Save_BTN;

	public void Profile_PremisesAndInfrastructure_Tab() throws InterruptedException {
		Wait_For_element(Input_Center_Open_Area);
		Input_Center_Open_Area.sendKeys("3214");
		Wait_For_element(Input_Cenetr_Closed_Area);
		Input_Cenetr_Closed_Area.sendKeys("254");
		Wait_For_element(Input_Machinery_Type);
		Input_Machinery_Type.sendKeys("Test Machinery");
		Wait_For_element(Input_Machinery_Make);
		Input_Machinery_Make.sendKeys("Teast Data");
		Wait_For_element(Input_Tentative_Cost);
		Input_Tentative_Cost.sendKeys("254");
		Wait_For_element(Input_Machinery_Model);
		Input_Machinery_Model.sendKeys("Test Demo Model");
		Wait_For_element(Machinery_Add_BTN);
		Machinery_Add_BTN.click();
		Wait_For_element(Input_Furniture_Type);
		Input_Furniture_Type.sendKeys("Test Demo Furniture");
		Wait_For_element(Input_Furniture_Make);
		Input_Furniture_Make.sendKeys("Furniture Material");
		Wait_For_element(Input_Furniture_Tentative);
		Input_Furniture_Tentative.sendKeys("265");
		Wait_For_element(Input_NOS);
		Input_NOS.sendKeys("125");
		Thread.sleep(500);
		Wait_For_element(Furniture_Add_BTN);
		Furniture_Add_BTN.click();
		Wait_For_element(Premises_Infrastructure_Save_BTN);
		Premises_Infrastructure_Save_BTN.click();
		Validation_Message();
	}

//		============================== Payment Details Tab =======================

	@FindBy(xpath = "//input[@id='online']")
	WebElement Select_Transaction_Mode;

	@FindBy(xpath = "//input[@name='transaction_number']")
	WebElement Input_Transaction_Number;

	@FindBy(xpath = "//input[@name='transaction_date']")
	WebElement Input_Todays_Date;

	@FindBy(xpath = "//input[@placeholder='Choose Thumbnail']")
	WebElement Upload_Image;

	@FindBy(xpath = "//button[normalize-space()='save']")
	WebElement Payment_Tab_Save_BTN;

	public void Profile_Payment_Tab() throws InterruptedException {
		Wait_For_element(Select_Transaction_Mode);
		Select_Transaction_Mode.click();
		Wait_For_element(Input_Transaction_Number);
		try {
			int counter = getCounterFromFile();
			counter--;
			String incrementedValue = "21577" + counter + "582145";
			Input_Transaction_Number.sendKeys(incrementedValue);
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		Wait_For_element(Input_Todays_Date);
		Input_Todays_Date.sendKeys(DatePicker());
		Wait_For_element(Upload_Image);
		Upload_Image.sendKeys(Path());
		Wait_For_element(Payment_Tab_Save_BTN);
		Payment_Tab_Save_BTN.click();
		Validation_Message();
	}

//	================================== Uopload Documens ==================

	@FindBy(xpath = "//div[normalize-space()='Documents']")
	WebElement Document_Tab_Link;

	@FindBy(xpath = "//input[@name='Addharcard']")
	WebElement Upload_Aaddhar_Card;

	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement Document_Tab_Save_BTN;

	public void Document_Tab() throws InterruptedException {
		Wait_For_element(Document_Tab_Link);
		Document_Tab_Link.click();
		Wait_For_element(Upload_Aaddhar_Card);
		Upload_Aaddhar_Card.sendKeys(Path());
		Wait_For_element(Document_Tab_Save_BTN);
		Document_Tab_Save_BTN.click();
		Validation_Message();
	}

//	============================== Request Assement ===============

	@FindBy(xpath = "//div[@id='#kt_app_sidebar_menu']//div[1]//a[1]")
	WebElement DashBoard_Link;

	@FindBy(xpath = "//h1[normalize-space()='Premises Preparation']")
	WebElement Verify_Preparation_Displays;
	
	@FindBy(xpath = "//button[normalize-space()='Apply for Assessment']")
	WebElement Apply_Assessment_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, apply!']")
	WebElement Yes_Assessment_Approve_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Applied_OK_BTN;

	public void Request_Assement() {
		Wait_For_element(DashBoard_Link);
		DashBoard_Link.click();
		Wait_For_element(Verify_Preparation_Displays);
		if (Verify_Preparation_Displays.getText().equals(Verify_Preparation_Displays.getText())) {
			
			System.out.println(Verify_Preparation_Displays.getText());
			Wait_For_element(Apply_Assessment_BTN);
			Apply_Assessment_BTN.click();
			Wait_For_element(Yes_Assessment_Approve_BTN);
			Yes_Assessment_Approve_BTN.click();
			Wait_For_element(Applied_OK_BTN);
			Applied_OK_BTN.click();
		}else {
			System.out.println(" Apply Button is not displayed");
		}
	}
	
//	======================== Assessment Approval from OEM Panel ===========================
	
	
	
}
