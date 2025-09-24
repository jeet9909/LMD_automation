package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Documents extends abstractClass{

	
	private WebDriver driver;

	public OEM_Documents(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
//	============================= Add Documents ==========================
	
	@FindBy(xpath = "//span[normalize-space()='Documents']")
	WebElement Documents_Links;
	
	@FindBy(xpath = "//button[normalize-space()='Add Document']")
	WebElement Add_Document_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Document_Name;
	
	@FindBy(xpath = "//select[@name='type']")
	WebElement Select_Option;
	
	@FindBy(xpath = "//button[@data-kt-documents-modal-action='submit']")
	WebElement Submit_Document_BTN;
	
	public void Add_Documents() throws InterruptedException
	{
		Documents_Links.click();
		Add_Document_BTN.click();
		Input_Document_Name.sendKeys("Test Demo Document");
		Select_Option.sendKeys("ss" + Keys.ENTER);
		Submit_Document_BTN.click();
		Validation_Message();
	}
	
// ============================ Edit Documents ========================
	
	@FindBy(xpath = "(//a[normalize-space()='Actions'])[1]")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "(//a[normalize-space()='Edit'])[1]")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "(//a[normalize-space()='Delete'])[1]")
	WebElement Select_Delete_Option;
	
	
	
	public void Edit_Documents() throws InterruptedException 
	{
		Action_DropDown.click();
		Select_Edit_Option.click();
		Input_Document_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Document_Name.sendKeys("Test Automation Data");
		Submit_Document_BTN.click();
		Validation_Message();
	}
	
//	=========================== Delete Documents =======================
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Delete_Ok_BTN;
	
	public void Delete_Documents() 
	{
		Action_DropDown.click();
		Select_Delete_Option.click();
		Confirm_delete_BTN.click();
		Confirm_Delete_Ok_BTN.click();
	}
}
