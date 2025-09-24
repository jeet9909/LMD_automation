package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Fee_Structure extends abstractClass{

	
	private WebDriver driver;

	public OEM_Fee_Structure(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	==================================== Add Fee Structure ==================
	
	@FindBy(xpath = "//span[normalize-space()='Fee Structures']")
	WebElement Fee_Structure_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Fee Structure']")
	WebElement Add_Fee_Structurel;
	
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_name_Fee;
	
	@FindBy(xpath = "//select[@name='type']")
	WebElement Open_Type_DropDown;
	
	@FindBy(xpath = "//option[@label='Training Center and Service Center']")
	WebElement Select_Type_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Amount']")
	WebElement Input_Amount;
	
	@FindBy(xpath = "//button[@data-kt-feesstructures-modal-action='submit']")
	WebElement Submit_Fee_Structure_BTN;
	
	public void Add_Fee_Structure() throws InterruptedException
	{
		Fee_Structure_Link.click();
		Add_Fee_Structurel.click();
		Input_name_Fee.sendKeys("Test Fee Structure");
		Open_Type_DropDown.click();
		Thread.sleep(200);
		Select_Type_Option.click();
		Input_Amount.sendKeys("3215");
		Submit_Fee_Structure_BTN.click();
		Validation_Message();
	}
//	==================================== Edit Fee Structure ======================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	
	
	public void Edit_Fee_Structure() throws InterruptedException
	{
		Searh_Fun("Test Fee Structure");
		Action_DropDown.click();
		Select_Edit_Option.click();
		Input_name_Fee.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_name_Fee.sendKeys("Test Automation Fee");
		Submit_Fee_Structure_BTN.click();
		Validation_Message();
	}
	
//	==================================== Delete Fee Structure ==========================
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Delete_ok_BTN;
	
	
	public void Delete_Fee_Structure()
	{
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("Test Automation Fee");
		Action_DropDown.click();
		Select_Delete_Option.click();
		Confirm_Delete_BTN.click();
		Confirm_Delete_ok_BTN.click();
	}
}
