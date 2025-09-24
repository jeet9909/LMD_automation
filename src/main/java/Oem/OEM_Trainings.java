package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Trainings extends abstractClass{

	
	private WebDriver driver;

	public OEM_Trainings(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================================ Add Traing =======================
	
	@FindBy(xpath = "//span[normalize-space()='Tranings']")
	WebElement Training_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Training']")
	WebElement Add_Training_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Name;
	
	@FindBy(xpath = "//input[@placeholder='Duration']")
	WebElement Input_Duration;
	
	@FindBy(xpath = "//input[@placeholder='Fees']")
	WebElement Input_Fees;
	
	@FindBy(xpath = "//input[@placeholder='Enter Session Details']")
	WebElement Input_Session_Detials;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement ADD_Session_BTN;
	
	@FindBy(xpath = "//button[@data-kt-departments-modal-action='submit']")
	WebElement Submit_Training_BTN;
	
	public void Add_Training() throws InterruptedException
	{
		Training_link.click();
		Add_Training_BTN.click();
		Input_Name.sendKeys("Test Training");
		Input_Duration.sendKeys("251");
		Input_Fees.sendKeys("20525");
		Input_Session_Detials.sendKeys("Session Data Details");
		ADD_Session_BTN.click();
		Submit_Training_BTN.click();
		Validation_Message();
	}
	
//	=============================== Edit Training =======================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_BTN;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_BTN;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_BTN;
	
	
	
	
	
	public void Edit_Training() throws InterruptedException
	{
		Searh_Fun("Test Training");
		Action_BTN.click();
		Select_Edit_BTN.click();
		Input_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Name.sendKeys("Test Autoamation Training");
		Submit_Training_BTN.click();
		Validation_Message();
	}
	
//	============================== Delete Training =========================
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_Delete_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_app_body\"]/div[4]/div/div[6]/button[1]")
	WebElement Confirm_Delete_Ok_BTN;
	
	
	public void Delete_Training() throws InterruptedException
	{
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("Test Autoamation Training");
		Action_BTN.click();
		Select_Delete_BTN.click();
		Confirm_Delete_BTN.click();
		Thread.sleep(200);
		Confirm_Delete_Ok_BTN.click();
	}
	
	
	
}
