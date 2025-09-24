package Resource;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import Abstract.abstractClass;
import Main_Site.Pincode;
import Main_Site.TIC_Inquiry_Form;
import Main_Site.TIC_Service_And_Training_Center_Request;
import Main_Site.Training_Center_Inquiry;
import Main_Site.Training_Center_Registration;
import New_Full_Center_Create_Flow.Center_Login_From_mail;
import New_Full_Center_Create_Flow.Oem_Request_Handel;
import Oem.OEM_Agreements;
import Oem.OEM_Batch_Management;
import Oem.OEM_Change_Password;
import Oem.OEM_Documents;
import Oem.OEM_Employee;
import Oem.OEM_Equipment;
import Oem.OEM_Fee_Structure;
import Oem.OEM_ServiceAndTraining_Center;
import Oem.OEM_Trainings;
import Oem.Oem_Department;
import Oem.Oem_Designation;
import Oem.Roles;
import Regional_Partner.Regional_Partner_login;
import Super_Admin.SuperAdmin;
import Super_Admin.SuperAdmin_State;
import Super_Admin.Super_Admin_Caste;
import Super_Admin.Super_Admin_Cities;
import Super_Admin.Super_Admin_Constituency;
import Super_Admin.Super_Admin_Course;
import Super_Admin.Super_Admin_Districts;
import Super_Admin.Super_Admin_PinCode;
import Super_Admin.Super_Admin_Zones;
import TIC_Center_Body.Center_Body_Roles;
import TIC_Center_Body.Central_Body_Department;
import TIC_Center_Body.Central_Body_Designation;
import TIC_Center_Body.Central_Body_Employees;
import TIC_Center_Body.Central_Body__Change_Password;

public class Base {

	public WebDriver driver;	
	public Roles po;
	public abstractClass PO_abstract;
	public SuperAdmin PO_Superadmin;
	public SuperAdmin_State PO_SP_State;
	public Center_Body_Roles PO_Central_Body;
	public Super_Admin_Caste PO_SP_Caste;
	public Central_Body_Designation PO_TIC_Deg;
	public Central_Body_Department PO_TIC_Dep;
	public Central_Body_Employees PO_TIC_Employee;
	public Super_Admin_Zones PO_SUperAdmin_Zones;
	public Regional_Partner_login PO_Regional_partners;
	public Super_Admin_Cities PO_SuperAdmin_City;
	public Super_Admin_Districts PO_SuperAdmin_District;
	public Super_Admin_PinCode PO_SuperAdmin_PinCode;
	public Super_Admin_Constituency PO_SuperAdmin_constituency;
	public Super_Admin_Course PO_SuperAdmin_Course;
	public Central_Body__Change_Password PO_TIC_ChangePassword;
	public OEM_Change_Password PO_OEM_ChangePassword;
	public TIC_Inquiry_Form PO_Main_Inquiry;
	public Oem_Designation PO_OEM_Designation;
	public Oem_Department PO_OEM_Department;
	public OEM_Fee_Structure PO_OEM_Fee;
	public OEM_Trainings PO_OEM_Training;
	public OEM_Employee PO_OEM_Employee;
	public OEM_Documents PO_OEM_Documents;
	public OEM_Agreements PO_OEM_Agreement;
	public OEM_ServiceAndTraining_Center PO_OEM_ServiceCenter;
	public TIC_Service_And_Training_Center_Request PO_WebSite_Service_Form;
	public OEM_Batch_Management PO_OEM_Batch_Manag;
	public Oem_Request_Handel PO_OEM_Req_Handel;
	public Center_Login_From_mail PO_Center_Login_Mail;
	public Pincode PO_Pincode;
	public Training_Center_Inquiry PO_Training_Center_Inquiry;
	public Training_Center_Registration PO_Training_Center_Mail;
	public OEM_Equipment PO_OEM_Equick;
	
	
	@SuppressWarnings("deprecation")
	@BeforeSuite
	public void Invoke()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		JavascriptExecutor js = (JavascriptExecutor) driver;
	}
	
	@BeforeClass
	public void pageobject()
	{
		po = new Roles(driver);
		PO_abstract = new abstractClass();
		PO_Superadmin = new SuperAdmin(driver);
		PO_SP_State = new SuperAdmin_State(driver);
		PO_Central_Body = new Center_Body_Roles(driver);
		PO_SP_Caste = new Super_Admin_Caste(driver);
		PO_TIC_Deg = new Central_Body_Designation(driver);
		PO_TIC_Dep= new Central_Body_Department(driver);
		PO_TIC_Employee = new Central_Body_Employees(driver);
		PO_SUperAdmin_Zones = new Super_Admin_Zones(driver);
		PO_Regional_partners = new Regional_Partner_login(driver);
		PO_SuperAdmin_City = new Super_Admin_Cities(driver);
		PO_SuperAdmin_District = new Super_Admin_Districts(driver);
		PO_SuperAdmin_PinCode = new Super_Admin_PinCode(driver);
		PO_SuperAdmin_constituency = new Super_Admin_Constituency(driver);
		PO_TIC_ChangePassword = new Central_Body__Change_Password(driver);
		PO_OEM_ChangePassword = new OEM_Change_Password(driver);
		PO_SuperAdmin_Course = new Super_Admin_Course(driver);
		PO_Main_Inquiry = new TIC_Inquiry_Form(driver);
		PO_OEM_Designation = new Oem_Designation(driver);
		PO_OEM_Department = new Oem_Department(driver);
		PO_OEM_Fee = new OEM_Fee_Structure(driver);
		PO_OEM_Training = new OEM_Trainings(driver);
		PO_OEM_Employee = new OEM_Employee(driver);
		PO_OEM_Documents = new OEM_Documents(driver);
		PO_OEM_Agreement = new OEM_Agreements(driver);
		PO_OEM_ServiceCenter = new OEM_ServiceAndTraining_Center(driver);
		PO_WebSite_Service_Form = new TIC_Service_And_Training_Center_Request(driver);
		PO_OEM_Batch_Manag = new OEM_Batch_Management(driver);
		PO_OEM_Req_Handel = new Oem_Request_Handel(driver);
		PO_Center_Login_Mail = new Center_Login_From_mail(driver);
		PO_Pincode = new Pincode(driver);
		PO_Training_Center_Inquiry = new Training_Center_Inquiry(driver);
		PO_Training_Center_Mail = new Training_Center_Registration(driver);
		PO_OEM_Equick = new OEM_Equipment(driver);
		
	}
	
	@AfterSuite
	public void Close()
	{
		driver.quit();
	}
}
