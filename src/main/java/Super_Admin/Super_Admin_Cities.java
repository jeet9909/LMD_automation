package Super_Admin;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Cities extends abstractClass{
	
	private WebDriver driver;

	public Super_Admin_Cities(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	============================ Add Cities ===========================
	
	@FindBy(xpath = "//span[normalize-space()='Cities']")
	WebElement Cities_link;

	@FindBy(xpath = "//button[normalize-space()='Add City']")
	WebElement Add_Cities_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Enter_Citie_name;
	
	@FindBy(xpath = "//select[@name='district_id']")
	WebElement District_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_city_form\"]/div[2]/select/option[5]")
	WebElement Select_Anantapur_District;
	
	@FindBy(xpath = "//select[@name='city_category_id']")
	WebElement City_Categories_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_city_form\"]/div[3]/select/option[2]")
	WebElement Select_Surat_Option;
	
	@FindBy(xpath = "//button[@data-kt-city-modal-action='submit']")
	WebElement City_Submit_BTN;
	
	
	
	
	public void Add_Cities()
	{
		Cities_link.click();
		Add_Cities_BTN.click();
		Enter_Citie_name.sendKeys("1Demo Test City");
		District_DropDown.click();
		Select_Anantapur_District.click();
		City_Categories_DropDown.click();
		Select_Surat_Option.click();
		City_Submit_BTN.click();
	}
	
//	========================== Edit Cities ====================
	
	@FindBy(xpath = "//*[@id=\"kt_table_city\"]/tbody/tr[1]/td[5]/a")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_table_city\"]/tbody/tr[1]/td[5]/div/div[1]/a")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	public void Edit_Cities() throws InterruptedException
	{
		Action_DropDown.click();
		Select_Edit_Option.click();
		Enter_Citie_name.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
		Enter_Citie_name.sendKeys("1Test City");
		District_DropDown.click();
		Select_Anantapur_District.click();
		City_Submit_BTN.click();
		Validation_Message();
	}
	
//	========================= Delete Cities =====================
	
	@FindBy(xpath = "//*[@id=\"kt_table_city\"]/tbody/tr[1]/td[5]/div/div[2]/a")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Verify_Delete_Ok_BTN;
	
	
	public void Delete_Cities() throws InterruptedException
	{
		Action_DropDown.click();
		Select_Delete_Option.click();
		yes_Delete_BTN.click();
		Thread.sleep(300);
		Verify_Delete_Ok_BTN.click();
		
	}
	
	
//	========================
}
