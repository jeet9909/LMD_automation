package Main_Site;

import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Abstract.abstractClass;

public class Training_Center_Registration extends abstractClass{

	
	private WebDriver driver;

	public Training_Center_Registration(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================================= Add Service center From Website ======================
	
	@FindBy(xpath = "//input[@id='login']")
	WebElement Input_Mail;
	
	@FindBy(xpath = "//iframe[@id='ifmail']")
	WebElement Iframe;
	
	@FindBy(xpath = "(//a[normalize-space()='Click here'])[1]")
	WebElement Open_Attached_Link;
	
//	========== Add Details in hayasa website ======
	
	@FindBy(xpath = "//input[@id='mobile_no']")
	WebElement Input_Mobile_Number;
	
	@FindBy(xpath = "//input[@id='establishment_year']")
	WebElement Input_Establishment_Year;
	
	@FindBy(xpath = "//select[@id='nature_business_id']")
	WebElement Select_Nature_OF_Business;
	
	@FindBy(xpath = "//input[@id='telephone_no']")
	WebElement Input_Telephone_Number;
	
	@FindBy(xpath = "//input[@id='contact_person_name']")
	WebElement Input_Contact_Person_Name;
	
	@FindBy(xpath = "//input[@id='owner_age']")
	WebElement Input_Owner_Age;
	
	@FindBy(xpath = "//input[@id='owner_qualification']")
	WebElement Input_Owner_Qualification;
	
	@FindBy(xpath = "//input[@id='owner_experience']")
	WebElement Input_Owner_Experience;
	
	@FindBy(xpath = "//select[@id='owner_document']")
	WebElement Select_Owner_Document;
	
	@FindBy(xpath = "//input[@id='owner_attachment']")
	WebElement Upload_Owner_Attachment;
	
//	@FindBy(xpath = "//a[@id='addOwner']")
	@FindBy(xpath = "//*[@id=\"addOwner\"]")
	WebElement Add_Owner_BTN;
	
//	@FindBy(xpath = "//input[@id='valid_first_form']")
	@FindBy(xpath = "//input[@value='Save & Continue']")
	WebElement Save_And_Countinue_BTN;
	
	@FindBy(xpath = "//input[@id='otp_verify']")
	WebElement Input_OTP;
	
	@FindBy(xpath = "//input[@value='SUBMIT']")
	WebElement Submit_OTP_BTN;
	
	@FindBy(xpath = "//input[@name='term_condition']")
	WebElement Term_Condition_CheckBox;
	
//	@FindBy(xpath = "//a[normalize-space()='Pay Now']")
	@FindBy(xpath = "//*[@id='paynow']")
	WebElement Pay_Now_BTN;
	
	
//	==================== payment Methos ================
	
	@FindBy(xpath = "(//input[@name='card[number]'])[1]")
	WebElement Input_Card_Number;

	@FindBy(xpath = "//input[@placeholder='MM / YY']")
	WebElement Input_Expiry_Date;
	
	@FindBy(xpath = "//input[@placeholder='***']")
	WebElement Input_CVV;
	
	@FindBy(xpath = "(//input[@name='card[name]'])[1]")
	WebElement Input_CardHolder_Name;
	
	@FindBy(xpath = "//button[@id='pay-now']")
	WebElement Razor_pay_Now_BTN;
	
	@FindBy(xpath = "//button[@id='submit-action']")
	WebElement Razor_Ammount_Pay_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Success']")
	WebElement Payment_Success_BTN;
	
	@FindBy(xpath = "//*[@id='proceed-button']")
	WebElement Send_AnyWay_BTN;
	
//	================== Payment Success Message ========
	
	@FindBy(xpath = "//h2[normalize-space()='Your payment was successful']")
	WebElement Verify_Payment_Success_Message;
	
	@FindBy(xpath = "//*[@id=\"file-preview0\"]/img")
	WebElement Verify_iamge_Displays;
	
	
	
	@FindBy(xpath = "//div[contains(text(),'Thank You for Your Inquiry – Welcome to Nirbhar Ka')]")
	WebElement Match_Inquiryu_Mail;
	
	public void Mail_task() throws InterruptedException
	{
		try {
			int training_Center = getcountfor_training_Cen();
			training_Center--;
			String incrementedValue = "traininguser" + training_Center + Keys.ENTER;
//	            Input_NQR_Code.clear();
			Input_Mail.sendKeys(incrementedValue);
			Thread.sleep(1000);
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
		
//		Input_Mail.sendKeys(Keys.LEFT_CONTROL + "a");
//		Input_Mail.sendKeys("testsuer" + counter + Keys.ENTER);
				
		driver.switchTo().frame(Iframe);
		if (Match_Inquiryu_Mail.getText().equals(Match_Inquiryu_Mail.getText())) {
			
			Match_Inquiryu_Mail.click();
		}
		Open_Attached_Link.click();
		driver.switchTo().defaultContent();
		
		ArrayList<String> tabs = new ArrayList<String> (driver.getWindowHandles());
	    driver.switchTo().window(tabs.get(1));
	    
//	    ============ Adding Details =======
	    Input_Mobile_Number.sendKeys("6549873214" + Keys.TAB);
	    Thread.sleep(3000);
	    Wait_For_element(Input_Establishment_Year);
	    Input_Establishment_Year.sendKeys("2022");
	    Select_Nature_OF_Business.sendKeys("pp" + Keys.ENTER);
	    Input_Telephone_Number.sendKeys("9876543215");
	    Input_Contact_Person_Name.sendKeys("Demo Person");
	    Thread.sleep(3000);
	    Input_Owner_Age.sendKeys("52");
	    Input_Owner_Qualification.sendKeys("Test Qualification");
	    Input_Owner_Experience.sendKeys("12");
	    Select_Owner_Document.sendKeys("a" + Keys.ENTER);
	    Upload_Owner_Attachment.sendKeys(Path());
	    wait.until(ExpectedConditions.visibilityOf(Verify_iamge_Displays));
//	    Wait_For_element(Add_Owner_BTN);
	    Thread.sleep(2000);
	    Add_Owner_BTN.click();
	    JavascriptExecutor jse = (JavascriptExecutor)driver;
	    jse.executeScript("arguments[0].scrollIntoView()", Save_And_Countinue_BTN);
	    Wait_For_element(Save_And_Countinue_BTN);
//	    wait.until(ExpectedConditions.eleme(Save_And_Countinue_BTN));
	    Thread.sleep(2500);
	    Save_And_Countinue_BTN.click();
	    Wait_For_element(Input_OTP);
	    Thread.sleep(1500);
	    Input_OTP.sendKeys("123456");
	    Thread.sleep(2000);
	    Wait_For_element(Submit_OTP_BTN);
	    Submit_OTP_BTN.click();
	    Thread.sleep(4000);
	    jse.executeScript("arguments[0].scrollIntoView()", Term_Condition_CheckBox);
	    Thread.sleep(1500);
	    Wait_For_element(Term_Condition_CheckBox);
	    Term_Condition_CheckBox.click();
	    Thread.sleep(2000);
	    Pay_Now_BTN.click();
	    Wait_For_element(Input_Card_Number);
	    Input_Card_Number.sendKeys("5341092889612432");
	    Input_Expiry_Date.sendKeys("1230");
	    Input_CVV.sendKeys("123");
	    Input_CardHolder_Name.sendKeys("Test name");
	    Razor_pay_Now_BTN.click();
	    Wait_For_element(Razor_Ammount_Pay_BTN);
	    Razor_Ammount_Pay_BTN.click();
	    Wait_For_element(Payment_Success_BTN);
	    Payment_Success_BTN.click();
	    Thread.sleep(2000);
	    Wait_For_element(Send_AnyWay_BTN);
	    Send_AnyWay_BTN.click();
	    Wait_For_element(Verify_Payment_Success_Message);
	    System.out.println(Verify_Payment_Success_Message.getText());
	    
	    driver.close();
	    driver.switchTo().window(tabs.get(0));
	}
}
