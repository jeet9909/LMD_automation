package Oem;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OEM_Change_Password {
	
	private WebDriver driver;

	public OEM_Change_Password(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

	
//	=================== OEM Login ====================================
	
	@FindBy(xpath = "//input[@placeholder=\"Enter Email\"]")
	WebElement Enter_Email;
	
	@FindBy(xpath = "//input[@placeholder=\"Enter Password\"]")
	WebElement Enter_Password;
	
	@FindBy(xpath = "//button[@id=\"kt_sign_in_submit\"]")
	WebElement Submit_BTN;
	
	@FindBy(xpath = "//h1[normalize-space()=\"Dashboard\"]")
	WebElement Verify_Dashboad;
	
	public void Login(String Email, String Pass) throws InterruptedException
	{
		Enter_Email.sendKeys(Email);
		Enter_Password.sendKeys(Pass);
		Submit_BTN.click();
		Thread.sleep(2000);
		System.out.println("Verify that page redirects to " + Verify_Dashboad.getText());
		Thread.sleep(2000);
	}
}
