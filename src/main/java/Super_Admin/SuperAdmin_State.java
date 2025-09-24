package Super_Admin;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class SuperAdmin_State extends abstractClass{

	private WebDriver driver;
	
	public SuperAdmin_State(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================================== Super Admin Add States ========================
	
	@FindBy(xpath = "//a[@href=\"/khushbu/nirbhar_qa/super-admin/apps/states\"]")
	WebElement States_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add State']")
	WebElement Add_State_BTN;
	
	@FindBy(xpath = "//div[@id='kt_modal_add_state_scroll']//div//select")
	WebElement Select_Zone_DropDown;
	
	@FindBy(xpath = "//option[@value='1ce76248-8c8d-45b3-a501-cb4471aa10f3']")
	WebElement Select_East_Zone;
	
	@FindBy(xpath = "//button[@data-kt-state-modal-action='submit']")
	WebElement ADD_State_Submit_BTN;
	
	
	public void Super_Admin_Add_State() throws InterruptedException
	{
		States_link.click();
		Add_State_BTN.click();
		Name_Edit.sendKeys("Demo States");
		Select_Zone_DropDown.click();
		Thread.sleep(200);
		Select_East_Zone.click();
		ADD_State_Submit_BTN.click();
	}
	
//	=================================== State Edit  State =======================
	
	
	@FindBy(xpath = "//input[@placeholder=\"Search\"]")
	WebElement Search_States;
	
	@FindBy(xpath = "//a[normalize-space()=\"Actions\"]")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()=\"Edit\"]")
	WebElement Eidt_Option;
	
	@FindBy(xpath = "//input[@placeholder=\"Name\"]")
	WebElement Name_Edit;
	
	@FindBy(xpath = "//span[@class=\"indicator-label\"]")
	WebElement Submit_Btn_Of_Edit_State;
	
	@FindBy(xpath = "//div[@class=\"Toastify\"]")
	WebElement Capture_Validation_Message;
	
	
	public void Edit_States() throws InterruptedException
	{
		Thread.sleep(1000);
		States_link.click();
		Thread.sleep(1000);
		Search_States.sendKeys("demo");
		Thread.sleep(800);
		Action_DropDown.click();
		Thread.sleep(800);
		Eidt_Option.click();
		Thread.sleep(900);
		System.out.println("State name before Edit " + Name_Edit.getText());
		Name_Edit.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Name_Edit.sendKeys("demo Edit State");
		System.out.println("State name after Edit " + Name_Edit.getText());
		Submit_Btn_Of_Edit_State.click();
		Validation_Message();
	}
	
	
//	============================ Super Admin Delete States =============================
	
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_table_state\"]/tbody/tr[1]/td[5]/div/div[2]/a")
	WebElement Select_Delete_option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_Button;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Delete_Ok;
	
	@FindBy(xpath = "//div[@id='swal2-html-container']")
	WebElement Capture_Confirm_Delete_Button;
	
	public void Super_Admin_Delete_States() throws InterruptedException
	{
		Search_BTN.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Search_BTN.sendKeys("demo Edit State");
		Thread.sleep(800);
		Action_DropDown.click();
		Select_Delete_option.click();
		Thread.sleep(300);
		Yes_Delete_Button.click();
		Thread.sleep(300);
		System.out.println(Capture_Confirm_Delete_Button.getText());
		Confirm_Delete_Ok.click();
	}
	
	
//	============================ Check All State Displays with pagination ==================================
	
	@FindBy(xpath = "//*[@id=\"kt_table_state\"]/tbody/tr[1]/td[1]")
	WebElement First_State_Name;
	
	@FindBy(xpath = "//a[normalize-space()=\"2\"]")
	WebElement Page_2;
	
	@FindBy(xpath = "//a[normalize-space()=\"3\"]")
	WebElement Page_3;
	
	@FindBy(xpath = "//*[@id=\"kt_table_state\"]/tbody/tr[10]/td[1]")
	WebElement Last_Name;
	
	public void Display_States() throws InterruptedException
	{
		Thread.sleep(1000);
		States_link.click();
		Thread.sleep(1000);
		System.out.println(First_State_Name.getText());
		Page_2.click();
		Thread.sleep(900);
		System.out.println(Last_Name.getText());
		Page_3.click();
		Thread.sleep(900);
		System.out.println(First_State_Name.getText());
		Thread.sleep(800);
		
	}
}
