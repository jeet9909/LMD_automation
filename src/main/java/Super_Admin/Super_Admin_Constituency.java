package Super_Admin;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Constituency extends abstractClass{
	
	private WebDriver driver;

	public Super_Admin_Constituency(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

	
//	==================================== Super Admin Add Constituency Master ==================
	
	@FindBy(xpath = "//span[normalize-space()='Constituency']")
	WebElement Constituency_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Constituency']")
	WebElement ADD_Constituency_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Enter_Contituency_Name;
	
	@FindBy(xpath = "//*[@id=\"react-select-2-input\"]")
	WebElement Enter_PinCode;
	
	@FindBy(xpath = "//button[@data-kt-constituency-modal-action='submit']")
	WebElement Submit_BTN;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	
	public void Super_Admin_ADD_Constituency() throws InterruptedException
	{
		Constituency_link.click();
		ADD_Constituency_BTN.click();
		Enter_Contituency_Name.sendKeys("Demo Test");
		Thread.sleep(1000);
		Enter_PinCode.sendKeys("395");
		Thread.sleep(2000);
		Enter_PinCode.sendKeys(Keys.ENTER);
		Submit_BTN.click();
		Validation_Message();
	}
	
//	==================================== Super Admin Edit Constituency Master ==================
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Box;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	
	
	public void Super_Admin_Edit_Constituency() throws InterruptedException

	{
		Search_Box.sendKeys("demo");
		Thread.sleep(300);
		Action_DropDown.click();
		Select_Edit_Option.click();
		Enter_Contituency_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Enter_Contituency_Name.sendKeys("Test Demo Constituency1");
		Submit_BTN.click();
		Validation_Message();
	}
	
//	==================================== Super Admin Delete Constituency Master ==================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Delete_OK_BTN;
	
	
	public void Super_Admin_Delete_Constituency()
	{
		Action_DropDown.click();
		Select_Delete_option.click();
		Yes_Delete_BTN.click();
		Delete_OK_BTN.click();
	}
}
