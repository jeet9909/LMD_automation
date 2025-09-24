package Super_Admin;

import java.sql.ClientInfoStatus;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Districts extends abstractClass{

	
	private WebDriver driver;

	public Super_Admin_Districts(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
//	======================================== Super Admin Add District ========================
	
	@FindBy(xpath = "//span[normalize-space()='Districts']")
	WebElement Districts_Links;
	
	@FindBy(xpath = "//button[normalize-space()='Add District']")
	WebElement ADD_Destrict_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Enter_District_Name;
	
	@FindBy(xpath = "//form[@id='kt_modal_add_District_form']//div//select")
	WebElement Select_State_DropDown;
	
	@FindBy(xpath = "//option[@value='8c1731a9-27d2-4037-80ff-d62d2f5ebdf9']")
	WebElement Select_Gujarat_State;
	
	@FindBy(xpath = "//button[@data-kt-districts-modal-action='submit']")
	WebElement District_Submit_BTN;
	
	
	public void Super_Admin_ADD_District() throws InterruptedException
	{
		Districts_Links.click();
		ADD_Destrict_BTN.click();
		Enter_District_Name.sendKeys("Demo Test District");
		Select_State_DropDown.click();
		Thread.sleep(200);
		Select_Gujarat_State.click();
		District_Submit_BTN.click();
	}
	
	
//	======================================= Super Admin Edit District =======================
	
	@FindBy(xpath = "//*[@id=\"kt_table_district\"]/tbody/tr[1]/td[5]/a")
	WebElement Action_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_table_district\"]/tbody/tr[1]/td[5]/div/div[1]/a")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Box;
	
	@FindBy(xpath = "//*[@id=\"6\"]/div[1]")
	WebElement Validation_message_Close;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_VAlidation_Message;
	
	public void Super_Admin_Edit_District() throws InterruptedException
	{
		Search_Box.sendKeys("Demo Test");
		Action_BTN.click();
		Select_Edit_Option.click();
		Enter_District_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Enter_District_Name.sendKeys("Test Demo State");
		District_Submit_BTN.click();
		Validation_Message();
	}
	
//	====================================== Super Admin Delete District ======================
	
	@FindBy(xpath = "//*[@id=\"kt_table_district\"]/tbody/tr/td[5]/div/div[2]/a")
	WebElement Select_delete_Btn;
	
	@FindBy(xpath = "//*[@id=\"kt_app_body\"]/div[4]/div/div[6]/button[1]")
	WebElement Yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Delete_Ok_BTN;
	
	
	public void Super_Admin_Delete_District() throws InterruptedException
	{
		Action_BTN.click();
		Select_delete_Btn.click();
		Yes_Delete_BTN.click();
		Thread.sleep(300);
		Delete_Ok_BTN.click();
		Validation_Message();
	}
}
