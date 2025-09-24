package Super_Admin;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_PinCode extends abstractClass{

	
	private WebDriver driver;

	public Super_Admin_PinCode(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	============================ Super Admin Add Pincode =======================
	
	@FindBy(xpath = "//span[normalize-space()='PinCodes']")
	WebElement PinCode_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add PinCode']")
	WebElement Add_PinCode_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Enter Pin Code']")
	WebElement Enter_pinCode;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_pincode_form\"]/div[2]/select")
	WebElement Select_City_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_pincode_form\"]/div[2]/select/option[3]")
	WebElement Select_Raptadu_City;
	
	@FindBy(xpath = "//button[@data-kt-pincodes-modal-action='submit']")
	WebElement PinCode_Submit_BTN;
	
	
	
	public void Super_Admin_Add_Pincode() throws InterruptedException
	{
		PinCode_link.click();
		Add_PinCode_BTN.click();
		Enter_pinCode.sendKeys(Keys.BACK_SPACE + "999999");
		Select_City_DropDown.click();
		Select_Raptadu_City.click();
		PinCode_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	============================ Super Admin Edit Pincode =======================
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Box;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_option;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	public void Super_Admin_Edit_PinCode() throws InterruptedException
	{
		Search_Box.sendKeys("999999");
		Action_DropDown.click();
		Select_Edit_option.click();
		Enter_pinCode.sendKeys(Keys.LEFT_CONTROL + "a" +Keys.BACK_SPACE);
		Enter_pinCode.sendKeys("999888");
		PinCode_Submit_BTN.click();
		Validation_Message();
	}
	
//	============================ Super Admin Delete Pincode =======================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Delete_OK_BTN;
	
	
	public void Super_Admin_Delete_PinCode()
	{
		Search_Box.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Search_Box.sendKeys("999");
		Action_DropDown.click();
		Select_Delete_Option.click();
		Confirm_Delete_BTN.click();
		Delete_OK_BTN.click();
	}
	
}
