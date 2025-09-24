package Main_Site;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;

import Abstract.abstractClass;

public class Pincode extends abstractClass {

	private WebDriver driver;

	public Pincode(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;

	}

	@FindBy(xpath = "//*[@id=\"type\"]")
	WebElement Open_Center_Type_DropDown;

	@FindBy(xpath = "//option[@value='SERVICE_CENTER']")
	WebElement Select_Center_Option;

	@FindBy(xpath = "//input[@id='organization_name']")
	WebElement Input_Organization_Name;

	@FindBy(xpath = "//input[@id='owner_name']")
	WebElement Input_Full_Name;

	@FindBy(xpath = "//input[@id='designation']")
	WebElement Input_designation;

	@FindBy(xpath = "//input[@id='whatsapp_no']")
	WebElement Input_Phone_Of_Center;

	@FindBy(xpath = "//input[@id='phone_no']")
	WebElement Input_Phone_No;

	@FindBy(xpath = "//input[@id='email']")
	WebElement Input_Email;

	@FindBy(xpath = "//textarea[@id='address']")
	WebElement Input_Address;

	@FindBy(xpath = "//span[@role='combobox']")
	WebElement Input_PinCode;

	@FindBy(xpath = "//input[@aria-label='Search']")
	WebElement PinCode_Search;

	@FindBy(xpath = "//select[@id='reference']")
	WebElement Open_Reference_DropDown;

	@FindBy(xpath = "//option[@value='SOCIAL_MEDIA']")
	WebElement Select_Reference_Option;

	@FindBy(xpath = "//*[@id=\"tic_inquiry\"]/div[1]/div[2]/div/div[11]")
	WebElement Open_Click;

//	@FindBy(xpath = "//input[@id='valid_first_form']")
	@FindBy(xpath = "//*[@id=\"valid_first_form\"]")
	WebElement Inquiry_Submit_BTN;

	@FindBy(xpath = "//h2[contains(text(),'About NSIC HAYASA – Nirbhar Kaushal')]")
	WebElement Verify_Home_Page;

	public void Inquiry_details() throws InterruptedException {
		Open_Center_Type_DropDown.click();
		Thread.sleep(300);
		Select_Center_Option.click();
		Input_Organization_Name.sendKeys("Test Organization Data");
		Input_Full_Name.sendKeys("Test Demo");
		Input_designation.sendKeys("Test Designation");
		Input_Phone_Of_Center.sendKeys("9876543215");
		Input_Phone_No.sendKeys("6549873214");
		try {
			int counter = getCounterFromFile();
			String incrementedValue = "testsuer" + counter + "@yopmail.com";
//	            Input_NQR_Code.clear();
			Input_Email.sendKeys(incrementedValue);
			Thread.sleep(1000);
			counter++;
			saveCounterToFile(counter);
		} catch (Exception e) {
			e.printStackTrace();
		}
//		Input_Email.sendKeys("@yopmail.com");
		Input_Address.sendKeys("Test Demo Address");

		Open_Reference_DropDown.click();
		Thread.sleep(300);
		Select_Reference_Option.click();

		Open_Click.click();
	}

	@FindBy(xpath = "//div[contains(text(),'This pincode is already occupied for TRAINING CENT')]")
	WebElement Unique_Pincode_Error;

	@FindBy(xpath = "//label[@id='pin_code_id-error']")
	WebElement Pincode_list_Empty;

	public void Inquiry_Form_Pincode() throws InterruptedException {

		int Count = 110000;
		do {
			Count = Count + 1;
			String PC = Integer.toString(Count);
			Thread.sleep(800);
			Input_PinCode.click();
			Thread.sleep(900);
			PinCode_Search.sendKeys(PC);
			Thread.sleep(2000);
//			Wait_For_element(PinCode_Search);
			PinCode_Search.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("scroll(0, 600)");
			Thread.sleep(800);
			Inquiry_Submit_BTN.click();
		}
		while (Count < 999999);
		{
			
			if (Pincode_list_Empty.getText().equals(Pincode_list_Empty.getText())) {
				
				
////				Count = Count + 1;
//				String PC = Integer.toString(Count);
//				Thread.sleep(800);
//				Input_PinCode.click();
//				Thread.sleep(900);
//				PinCode_Search.sendKeys(PC);
//				Thread.sleep(2000);
////			Wait_For_element(PinCode_Search);
//				PinCode_Search.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
//				JavascriptExecutor js = (JavascriptExecutor) driver;
//				js.executeScript("scroll(0, 600)");
//				Thread.sleep(800);
//				Inquiry_Submit_BTN.click();
			} 
		}
		

		// This will print -- 5,10,15,20,25

//			if () {
//				continue;
//			}
//			System.out.println("Count is ==> " + Count);

//		int CountOnce = 25;
//		System.out.println("<==== Next Count ====>");
		// This will not print count even once

	}
//		for(int i = 110001 ; i<= 999999 ; i++)
//		{
//			String Pc = Integer.toString(i);
//			Thread.sleep(800);
//			Input_PinCode.click();
//			Thread.sleep(900);
//			PinCode_Search.sendKeys(Pc);
//			Thread.sleep(800);
//			PinCode_Search.sendKeys(Keys.ARROW_DOWN , Keys.ENTER);
//			JavascriptExecutor js = (JavascriptExecutor)driver;
//			js.executeScript("scroll(0, 600)");
//			Thread.sleep(800);
//			Inquiry_Submit_BTN.click();
//			
//			if (Pincode_list_Empty.getText().equals(Pincode_list_Empty.getText())) {
//				System.out.println(" Done");
//				continue;
//			}else if (Unique_Pincode_Error.getText().equals(Unique_Pincode_Error.getText())) {
//				
//				continue;
//			}else {
//				break;
//			}
//
//	}

	public void Inquiry_Form_After_Pincode() throws InterruptedException {

		Thread.sleep(4000);
		System.out.println(Verify_Home_Page.getText());
	}
}
