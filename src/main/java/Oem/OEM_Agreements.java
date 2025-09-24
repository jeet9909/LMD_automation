package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Agreements extends abstractClass{

	
	
	private WebDriver driver;

	public OEM_Agreements(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	========================= Add Agreements ====================
	
	@FindBy(xpath = "//span[normalize-space()='Agreements']")
	WebElement Agreements_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Agreement']")
	WebElement Add_Agreements_Btn;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Agreement_Name;
	
	@FindBy(xpath = "//select[@name='type']")
	WebElement Select_Type;
	
	@FindBy(xpath = "//input[@name='url']")
	WebElement Upload_PDF;
	
	@FindBy(xpath = "//button[@data-kt-agreements-modal-action='submit']")
	WebElement Agreement_Submit_BTN;
	
	public void ADD_Agreement() throws InterruptedException
	{
		String Path = System.getProperty("user.dir") + "\\TestImage.jpg";
		Agreements_Link.click();
		Add_Agreements_Btn.click();
		Input_Agreement_Name.sendKeys("Test Agreement");
		Select_Type.sendKeys("s" + Keys.ENTER);
		Upload_PDF.sendKeys(Path);
		Thread.sleep(2000);
		Agreement_Submit_BTN.click();
		Validation_Message();
	}
	
//	======================== Edit Agreements ====================
	
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
		
	public void Edit_Agreement() throws InterruptedException
	{
		Searh_Fun("Test Agreement");
		Action_DropDown.click();
		Select_Edit_Option.click();
		Input_Agreement_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Agreement_Name.sendKeys("Test Automation Agreement");
		Agreement_Submit_BTN.click();
		Validation_Message();
	}
	
//	========================== Delete Agreements ===============
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Delete_Confirm_Btn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Delete_Confirm_Ok_Btn;
	
	public void Delete_Agreement() throws InterruptedException
	{
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("Test Automation Agreement");
		Action_DropDown.click();
		Select_Delete_Option.click();
		Delete_Confirm_Btn.click();
		Delete_Confirm_Ok_Btn.click();
		Validation_Message();
	}
}
