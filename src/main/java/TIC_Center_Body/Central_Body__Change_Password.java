package TIC_Center_Body;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import Abstract.abstractClass;

public class Central_Body__Change_Password extends abstractClass{

	
	private WebDriver driver;

	public Central_Body__Change_Password(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
	@FindBy(xpath = "//div[@data-kt-menu-trigger=\"{default: 'click'}\"]//img")
	WebElement Profile_Menu_Icon;
	
	@FindBy(xpath = "//a[normalize-space()='Account Settings']")
	WebElement Select_Account_Setting_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Reset Password']")
	WebElement Reset_Password_BTN;
	
	@FindBy(xpath = "//input[@id='currentPassword']")
	WebElement Enter_Current_password;
	
	@FindBy(xpath = "//input[@id='newpassword']")
	WebElement Enter_New_password;
	
	@FindBy(xpath = "//*[@id=\"kt_signin_change_password\"]/div[1]/div[2]/div/div/div")
	WebElement Validate_Unicque_Passwor;
	
	@FindBy(xpath = "//input[@id='confirmpassword']")
	WebElement Enter_Confirm_Password;
	
	@FindBy(xpath = "//button[@id='kt_password_submit']")
	WebElement Update_password_BTN;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Validate_Validation_Message;
	
	@FindBy(xpath = "//a[@class='menu-link without-sub']//span[@class='menu-title'][normalize-space()='Dashboard']")
	WebElement Dashboard_link;
	
	public void Change_Password(String OLD_pass, String New_Pass, String Confirm_Pass ) throws InterruptedException {
		
		Thread.sleep(2000);
		Profile_Menu_Icon.click();
		Thread.sleep(300);
		Select_Account_Setting_Link.click();
		Reset_Password_BTN.click();
		Thread.sleep(1000);
		Enter_Current_password.sendKeys(OLD_pass);
		Thread.sleep(1000);
		Enter_New_password.sendKeys(New_Pass);
		Thread.sleep(1000);
		Enter_Confirm_Password.sendKeys(Confirm_Pass);
		Thread.sleep(1000);
		Update_password_BTN.click();
		Validation_Message();
		Dashboard_link.click();
		
	}
	
	
	@FindBy(xpath = "//*[@id=\"kt_login_signin_form\"]/div[2]/input")
	WebElement Email_Field_CB;
	
	@FindBy(xpath = "//*[@id=\"kt_login_signin_form\"]/div[3]/input")
	WebElement Password_Field_CB;
	
	@FindBy(xpath = "//*[@id=\"kt_sign_in_submit\"]")
	WebElement Submit_BTN_CB;

	
	public void Confirm_Login(String Email, String Pass)
	{
		Email_Field_CB.sendKeys(Email);
		Password_Field_CB.sendKeys(Pass);
		Submit_BTN_CB.click();
	}
	
}
