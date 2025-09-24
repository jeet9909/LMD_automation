package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Oem_Department extends abstractClass{

	
	private WebDriver driver;

	public Oem_Department(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================================ Add Department =====================
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Department_Name;
	
	@FindBy(xpath = "//input[@name='is_assessor']")
	WebElement Is_Assecor_CheckBox;
	
	@FindBy(xpath = "//button[@data-kt-departments-modal-action='submit']")
	WebElement Department_Submit_BTN;
	
	public void Add_Department() throws InterruptedException 
	{
		Input_Department_Name.sendKeys("Test Department");
		Department_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	======================== EDIt Department ====================
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Box;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	public void Edit_Department() throws InterruptedException
	{
		Search_Box.sendKeys("Test Department");
		Action_DropDown.click();
		Thread.sleep(300);
		Select_Edit_Option.click();
		Input_Department_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Department_Name.sendKeys("Test Automation Department");
		Department_Submit_BTN.click();
		Validation_Message();
	}
	
//	============================== Delete Department ===========================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Delete_Ok_BTN;
	
	
	public void Delete_Department() throws InterruptedException
	{
		Search_Box.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Search_Box.sendKeys("Test Automation Department");
		Action_DropDown.click();
		Thread.sleep(200);
		Select_Delete_Option.click();
		Confirm_Delete_BTN.click();
		Confirm_Delete_Ok_BTN.click();
	}
}
