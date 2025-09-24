package Oem;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Equipment extends abstractClass{
	
	private WebDriver driver;

	public OEM_Equipment(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	==================== Add Equipment =================
	
	@FindBy(xpath = "//span[normalize-space()='Equipment']")
	WebElement Equipment_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Equipment']")
	WebElement Add_Equipment_BTN;
	
	@FindBy(xpath = "//select[@name='equipment_type_id']")
	WebElement Select_Equipment_Option;
	
	@FindBy(xpath = "//input[@placeholder='Equipment Name']")
	WebElement Input_Equipment_Name;
	
	@FindBy(xpath = "//input[@name='required_quantity']")
	WebElement Input_Required_Quantity;
	
	@FindBy(xpath = "//input[@name='is_mandatory']")
	WebElement Check_Filed_Is_Mandatory;
	
	@FindBy(xpath = "//button[@data-kt-equipments-modal-action='submit']")
	WebElement ADD_Equipment_Submit;
	
	public void Oem_Add_Equipment() throws InterruptedException
	{
		driver.navigate().refresh();
		Thread.sleep(1000);
		Wait_For_element(Equipment_Link);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()", Equipment_Link);
		Equipment_Link.click();
		Wait_For_element(Add_Equipment_BTN);
		Add_Equipment_BTN.click();
		Wait_For_element(Select_Equipment_Option);
		Select_Equipment_Option.sendKeys("a" + Keys.ENTER);
		Wait_For_element(Input_Equipment_Name);
		Input_Equipment_Name.sendKeys("Test Data Equipment");
		Wait_For_element(Input_Required_Quantity);
		Input_Required_Quantity.sendKeys("5");
		Wait_For_element(Check_Filed_Is_Mandatory);
		Check_Filed_Is_Mandatory.click();
		Wait_For_element(ADD_Equipment_Submit);
		ADD_Equipment_Submit.click();
		Validation_Message();
	}
	
//	============================== Edit Equipment ==============================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Open_Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	public void OEM_Edit_Equipment() throws InterruptedException
	{
		Searh_Fun("Test Data Equipment");
		Wait_For_element(Open_Action_DropDown);
		Open_Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Input_Equipment_Name);
		Input_Equipment_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Wait_For_element(Input_Equipment_Name);
		Input_Equipment_Name.sendKeys("Test Automation Data");
		Wait_For_element(Check_Filed_Is_Mandatory);
		Check_Filed_Is_Mandatory.click();
		Wait_For_element(ADD_Equipment_Submit);
		ADD_Equipment_Submit.click();
		Validation_Message();
	}
	
//	============================ Delete Equipment =====================
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Validaiton_OK_BTN;
	
	public void OEM_Delete_Equipment() throws InterruptedException
	{
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE + "Test Automation Data");
		Wait_For_element(Open_Action_DropDown);
		Open_Action_DropDown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(yes_Delete_BTN);
		yes_Delete_BTN.click();
		Wait_For_element(Validaiton_OK_BTN);
		Validaiton_OK_BTN.click();
		Validation_Message();
		
		User_logout();
	}
}
