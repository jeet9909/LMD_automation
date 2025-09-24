package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Oem_Designation extends abstractClass{

	
	private WebDriver driver;


	public Oem_Designation(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
	
//	============================== Add Designation ===========================
	
	@FindBy(xpath = "//span[normalize-space()='Designations']")
	WebElement Designation_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Designation']")
	WebElement Add_Designation_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Deg_name;
	
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	WebElement Input_Deg_Description;
	
	@FindBy(xpath = "//select[@name='department_id']")
	WebElement Open_Department_DropDown;
	
	@FindBy(xpath = "//option[@value='68254883-9fae-4ad1-bd2b-95b40ed2016e']")
	WebElement Select_Department_Option;
	
	@FindBy(xpath = "//button[@data-kt-designations-modal-action='submit']")
	WebElement Desgnitaion_Submit_BTN;
	
	
	public void Add_Designation() throws InterruptedException
	{
		Designation_Link.click();
		Add_Designation_BTN.click();
		Input_Deg_name.sendKeys("Test Designation");
		Input_Deg_Description.sendKeys("Test Demo Description");
		Open_Department_DropDown.click();
		Thread.sleep(200);
		Select_Department_Option.click();
		Desgnitaion_Submit_BTN.click();
		Validation_Message();
	}
	
//	=================================== Edit Designation ====================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	
	
	public void Edit_Designation() throws InterruptedException
	{
		Searh_Fun("Test Designation");
		Action_DropDown.click();
		Select_Edit_Option.click();
		Input_Deg_name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Deg_name.sendKeys("Test Automation Designation");
		Desgnitaion_Submit_BTN.click();
		Validation_Message();
	}

//	========================== Delete Designation ===============
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_delete_Btn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Delete_Ok_BTN;
	
	
	public void Delete_Designation() throws InterruptedException
	{
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("Test Automation Designation");
		Action_DropDown.click();
		Select_Delete_Option.click();
		Confirm_delete_Btn.click();
		Thread.sleep(300);
		Confirm_Delete_Ok_BTN.click();
	}
}
