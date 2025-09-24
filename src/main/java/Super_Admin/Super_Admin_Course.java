package Super_Admin;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Course extends abstractClass{

//	private static int counter = 1;
	private static final String COUNTER_FILE_PATH = "counter.txt";
	private WebDriver driver;

	public Super_Admin_Course(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
	@FindBy(xpath = "//*[@id=\"#kt_app_sidebar_menu\"]/div[6]/a/span[2]")
	WebElement Course_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Course']")
	WebElement Add_Course_BTN;
	
	public void Add_Course() throws InterruptedException
	{
		Thread.sleep(2000);
		Course_Link.click();
		Add_Course_BTN.click();
	}
	
	
//	====================== Add Course Section 1 ============================
	
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Nqr Code']")
	WebElement Input_NQR_Code;
	
	@FindBy(xpath = "//input[@placeholder='Enter Nsqc']")
	WebElement Input_NSQC;
	
	@FindBy(xpath = "//input[@placeholder='Enter Valid Till Date']")
	WebElement Input_Today_Date;
	
	@FindBy(xpath = "//select[@name='level_id']")
	WebElement Open_LEVEL_DropDown;
	
	@FindBy(xpath = "//option[@value='38817eca-6493-496a-aaf1-f6a60a7805b7']")
	WebElement Select_Level_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Date']")
	WebElement Input_Approved_Date;
		
	public void Add_Course_Sec1() throws InterruptedException
	{
		 try {
	            int counter = getCounterFromFile();
	            String incrementedValue = "Test" + counter + "3422";
	            Input_NQR_Code.clear();
	            Input_NQR_Code.sendKeys(incrementedValue);
	            Thread.sleep(1000); 
	            counter++;
	            saveCounterToFile(counter);
	        } catch (Exception e) {
	            e.printStackTrace(); 
	        } finally {

	        }
		Input_Name.sendKeys("Test Demo");
		Input_NSQC.sendKeys("3215sdfs5");
		Input_Today_Date.sendKeys(DatePicker());
		Open_LEVEL_DropDown.click();
		Thread.sleep(300);
		Select_Level_Option.click();	
		Input_Approved_Date.sendKeys(DateMonth()+ "2021");
	}
	
//	====================== Add Course Section 2 ============================
	
	@FindBy(xpath = "//select[@name='course_awarding_bodies']")
	WebElement Open_Awarding_Bodies_DropDown;
	
	@FindBy(xpath = "//option[@value='335c7b38-5c4e-4521-9b9a-05932430f405']")
	WebElement Select_Awarding_Bodies_Option;
	
	@FindBy(xpath = "//select[@name='organisation_type_id']")
	WebElement Open_Organisation_DropDown;
	
	@FindBy(xpath = "//option[@value='1504bc9b-1870-4aa8-b0e0-2f0c072fa339']")
	WebElement Select_Organisation_Option;
	
	@FindBy(xpath = "//select[@name='course_certifying_bodies']")
	WebElement Open_Certifying_Bodies_DropDown;
	
	@FindBy(xpath = "//option[@value='33cf3997-107b-4eda-8fb6-19adddb1bc00']")
	WebElement Select_Certifying_Bodies_Option;
	
	@FindBy(xpath = "//select[@name='propsed_occupation_id']")
	WebElement Open_Proposed_Occupation_DropDown;
	
	@FindBy(xpath = "//option[@value='144f1525-5e4e-4ccc-85cb-b8171b344983']")
	WebElement Select_Proposed_Occupation_Option;
	
	@FindBy(xpath = "//select[@name='qualification_type_id']")
	WebElement Open_Qualification_Type_DropDown;
	
	@FindBy(xpath = "//option[@value='98751b38-90da-474e-befd-2064d874f0c3']")
	WebElement Select_Qualification_Type_Option;
	
	@FindBy(xpath = "//select[@name='qualification_by_applicability_id']")
	WebElement Open_Qualification_By_Applicability_DropDown;
	
	@FindBy(xpath = "//option[@value='c2fa15a6-910f-46f1-b322-f8e885f4c2d2']")
	WebElement Select_Qualification_By_Applicability_Option;
	
	
	
	public void Add_Course_Sec2() throws InterruptedException
	{
		Open_Awarding_Bodies_DropDown.click();
		Thread.sleep(200);
		Select_Awarding_Bodies_Option.click();
		Open_Organisation_DropDown.click();
		Thread.sleep(200);
		Select_Organisation_Option.click();
		Open_Certifying_Bodies_DropDown.click();
		Thread.sleep(200);
		Select_Certifying_Bodies_Option.click();
		Open_Proposed_Occupation_DropDown.click();
		Thread.sleep(200);
		Select_Proposed_Occupation_Option.click();
		Open_Qualification_Type_DropDown.click();
		Thread.sleep(200);
		Select_Qualification_Type_Option.click();
		Open_Qualification_By_Applicability_DropDown.click();
		Thread.sleep(200);
		Select_Qualification_By_Applicability_Option.click();	
	}
	
//	====================== Add Course Section 3 ============================
	
	@FindBy(xpath = "//textarea[@placeholder='Enter description']")
	WebElement Input_Description;
	
	@FindBy(xpath = "//select[@name='category_id']")
	WebElement Open_Course_Category_DropDown;
	
	@FindBy(xpath = "//option[@value='88fb7415-1251-47d7-8f54-c1b4512ef2e1']")
	WebElement Select_Course_Category_Option;
	
	@FindBy(xpath = "//input[@placeholder='Choose Thumbnail']")
	WebElement Upload_Image;
	
	@FindBy(xpath = "//input[@placeholder='Choose Qualification File']")
	WebElement Upload_Qualification_File;
	
	@FindBy(xpath = "//input[@placeholder='Enter Adopted Qualification']")
	WebElement Input_Adopted_Qualification;
	
	@FindBy(xpath = "//select[@class='form-select form-select-solid mb-3 mb-lg-0']")
	WebElement Open_Course_Type_DropDown;
	
	@FindBy(xpath = "//option[@value='GRANTED']")
	WebElement Select_Course_Type_Option;
	
	public void ADD_Course_Sec3() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("scroll(0, 600)");
		Input_Description.sendKeys("Test Demo Description");
		Open_Course_Category_DropDown.click();
		Thread.sleep(200);
		Select_Course_Category_Option.click();
		Upload_Image.sendKeys("D:\\manual\\testing_Images\\TestImage.jpg");
		Upload_Qualification_File.sendKeys("D:\\manual\\\\testing_Images\\TestImage.jpg");
		Input_Adopted_Qualification.sendKeys("Test Data");
		Open_Course_Type_DropDown.click();
		Thread.sleep(200);
		Select_Course_Type_Option.click();
	}
	
//	====================== Add Course Section 4 ============================
	
	@FindBy(xpath = "//input[@placeholder='Enter Maximum Hours']")
	WebElement Input_Maximum_Hours;
	
	@FindBy(xpath = "//input[@placeholder='Enter Minimum Hours']")
	WebElement Input_Minimum_Hours;

	@FindBy(xpath = "//input[@placeholder='Enter Total Days']")
	WebElement Input_Total_Days;
	
	public void ADD_Course_Sec4()
	{
		Input_Maximum_Hours.sendKeys("500");
		Input_Minimum_Hours.sendKeys("390");
		Input_Total_Days.sendKeys("67");
	}
	
//	====================== Add Course Section 5 ============================
	
	@FindBy(xpath = "//input[@placeholder='Enter Theory Hours']")
	WebElement Input_Theory_Hours;
	
	@FindBy(xpath = "//input[@placeholder='Enter Practical Hours']")
	WebElement Input_Practical_Hours;
	
	@FindBy(xpath = "//input[@placeholder='Enter Employability Skills']")
	WebElement Input_Employability_Skills_Hours;
	
	@FindBy(xpath = "//input[@placeholder='Enter OJT Hours']")
	WebElement Input_OJT_Hours;
	
	@FindBy(xpath = "//input[@placeholder='Enter Progression Pathway']")
	WebElement Input_Progression_Pathway_Hours;

	@FindBy(xpath = "//button[@class='btn btn-primary btn-sm']")
	WebElement Add_Training_Delivery_Hours_BTN;
	
	
	public void ADD_Course_Sec5()
	{
		Input_Theory_Hours.sendKeys("150");
		Input_Practical_Hours.sendKeys("100");
		Input_Employability_Skills_Hours.sendKeys("56");
		Input_OJT_Hours.sendKeys("25");
		Input_Progression_Pathway_Hours.sendKeys("133");
		Add_Training_Delivery_Hours_BTN.click();
	}
	
//	====================== Add Course Section 6 ============================
	
	@FindBy(xpath = "//input[@placeholder='Enter Criteria 1']")
	WebElement Input_Criteria_1;
	
	@FindBy(xpath = "//input[@placeholder='Enter Criteria 2']")
	WebElement Input_Criteria_2;
	
	@FindBy(xpath = "//input[@placeholder='Enter Experience']")
	WebElement Input_Experience;
	
	@FindBy(xpath = "//input[@placeholder='Enter Training Qualification']")
	WebElement Input_Training_Qualification;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/form/div[6]/div/div[2]/div/div[5]/button")
	WebElement Add_Eligibility_Criteria_BTN;
	
	
	
	@FindBy(xpath = "//input[@placeholder='Enter National Occupation Standards']")
	WebElement Input_National_Occupation_Standards;
	
	@FindBy(xpath = "//input[@placeholder='Enter NOS Code']")
	WebElement Input_NOS_Code;
	
	@FindBy(xpath = "//input[@placeholder='Enter Estimated Size (Hours)']")
	WebElement Input_Estimated_Size_Hours;
	
	@FindBy(xpath = "//input[@placeholder='Enter NOS Credit']")
	WebElement Input_NOS_Credit;
	
	@FindBy(xpath = "//input[@placeholder='Enter Level']")
	WebElement Input_Level;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/form/div[6]/div/div[4]/div/div/div[7]/button")
	WebElement Add_Learning_Module_BTN;
	
	
	
	
	public void ADD_Course_Sec6()
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("scroll(0, 600)");
		Input_Criteria_1.sendKeys("123");
		Input_Criteria_2.sendKeys("123");
		Input_Experience.sendKeys("123");
		Input_Training_Qualification.sendKeys("150");
		Add_Eligibility_Criteria_BTN.click();
		
		Input_National_Occupation_Standards.sendKeys("Test Demo");
		Input_NOS_Code.sendKeys("Test124");
		Input_Estimated_Size_Hours.sendKeys("213");
		Input_NOS_Credit.sendKeys("15");
		Input_Level.sendKeys("1");
		Add_Learning_Module_BTN.click();
	}
	
//	====================== Add Course Section 7 ============================
	
	@FindBy(xpath = "//input[@placeholder='Enter Document Name']")
	WebElement Input_Document_Name;
	
	@FindBy(xpath = "//input[@name='supportingDocument']")
	WebElement Upload_Supporting_Documents;
	
	@FindBy(xpath = "//button[normalize-space()='Add Document']")
	WebElement Add_Supporting_Documents_BTN;	
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/form/div[8]/button")
	WebElement Course_Submit_BTN;
	
	public void ADD_Course_Sec7() throws InterruptedException
	{
		Input_Document_Name.sendKeys("Test Document");
		Upload_Supporting_Documents.sendKeys("D:\\manual\\testing_Images\\TestImage.jpg");
		Add_Supporting_Documents_BTN.click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		Thread.sleep(900);
		js.executeScript("scroll(0, 250)");
		Course_Submit_BTN.click();
		Thread.sleep(800);
		System.out.println(Capture_Validation_Message.getText());
	}
	
//	============================== Edit Course =======================
	
	@FindBy(xpath = "//*[@id=\"kt_table_users\"]/tbody/tr[1]/td[10]/a")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//div[@data-popper-placement='bottom-end']//div//a[contains(text(),'Edit')]")
	WebElement Select_Edit_Option;
	
//	@FindBy(xpath = "")
	
	
	
	
	public void Edit_Course() throws InterruptedException
	{
		Search_Course.sendKeys("Test Demo");
		Action_DropDown.click();
		Thread.sleep(300);
		Select_Edit_Option.click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		Thread.sleep(900);
		js.executeScript("scroll(0, 1500)");
		Course_Submit_BTN.click();
		System.out.println("==================== Submit form with edit details sucessfully ======================");
		Thread.sleep(800);
		System.out.println(Capture_Validation_Message.getText());
		Search_Course.sendKeys("Test Demo");
		Action_DropDown.click();
		Thread.sleep(300);
		Select_Edit_Option.click();
		Input_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Name.sendKeys("Test Edit Demo");
//		JavascriptExecutor js = (JavascriptExecutor)driver;
		Thread.sleep(900);
		js.executeScript("scroll(0, 1500)");
		Course_Submit_BTN.click();
	}
	
	
	
	
//	============================== InActive Course ======================
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Course;
	
	@FindBy(xpath = "//*[@id=\"kt_table_users\"]/tbody/tr[1]/td[9]/div/input")
	WebElement Select_Status;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	
	
	public void InActive_Course() throws InterruptedException
	{
		Thread.sleep(4000);
		Search_Course.sendKeys("Test Edit Demo");
		Select_Status.click();
		Thread.sleep(800);
		System.out.println(Capture_Validation_Message.getText());
	}
	
}
