package Abstract;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class abstractClass{

	private static final WebDriver driver = null;

	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Message;
	
//	@FindBy(xpath = "//div[contains(text(),'Designation Updated Successfully')]")
	@FindBy(xpath = "//*[@class='Toastify__toast-container Toastify__toast-container--top-right']//div//button")
	WebElement validation_Remove;
	
	public void Validation_Message() throws InterruptedException
	{
		
		Thread.sleep(800);
		System.out.println(Capture_Message.getText());
		Thread.sleep(200);
		validation_Remove.click();
	}

//	======================== Image Path ====================
	
	public String Path()
	{
		String Path = System.getProperty("user.dir")+"\\TestImage.jpg";
		return Path;
	}
//	===================== Search Box ============
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement search_Box;

private WebDriver driver2;
	
	public void Searh_Fun(String data)
	{
		search_Box.sendKeys(data);
	}

	public String DatePicker()
	{
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Date today = Calendar.getInstance().getTime();
		String date = dateFormat.format(today);
		
		return date;
	
		
	}
	
	public String DateYear()
	{
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/yyyy");
		Date today = Calendar.getInstance().getTime();
		String date = dateFormat.format(today);
		
		return date;
	
		
	}
	
	public String DateMonth()
	{
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM");
		Date today = Calendar.getInstance().getTime();
		String date = dateFormat.format(today);
		
		return date;
		
	}
	
//	======================================= Unique Field data =============================
	
	protected static int getCounterFromFile() {
        try {
            if (Files.exists(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\counter.txt"))) {        
                String counterValue = new String(Files.readAllBytes(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\counter.txt"))).trim();
                return Integer.parseInt(counterValue);  
            } else {    
                return 1;
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            return 1;  
        }
    }
	
	protected static void saveCounterToFile(int counter) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\\\Users\\\\netsol\\\\Jeet-eclipse-workspace\\\\LMD_Automation\\\\counter.txt"))) {
            writer.write(String.valueOf(counter));
        } catch (IOException e) {
            e.printStackTrace(); 
        }
    }
	
//	=================================== Wait for Element ======================

	public WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));
	
	public void Wait_For_element(WebElement Element)
	{
		wait.until(ExpectedConditions.visibilityOf(Element));
	}
	
	
//	======================================= Center Employuee Autoincremnt code =============================
	
	protected static int getcounterFromFile() {
        try {
            if (Files.exists(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\employee.txt"))) {        
                String counterValue = new String(Files.readAllBytes(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\employee.txt"))).trim();
                return Integer.parseInt(counterValue);  
            } else {    
                return 1;
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            return 1;  
        }
    }
	
	protected static void savecounterToFile(int counter) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\\\Users\\\\netsol\\\\Jeet-eclipse-workspace\\\\LMD_Automation\\\\employee.txt"))) {
            writer.write(String.valueOf(counter));
        } catch (IOException e) {
            e.printStackTrace(); 
        }
    }
	
//	================================ Regional Partner Incremeted Valus ============
	
	protected static int getcountRegionalOwner() {
        try {
            if (Files.exists(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\employee.txt"))) {        
                String counterValue = new String(Files.readAllBytes(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\count.txt"))).trim();
                return Integer.parseInt(counterValue);  
            } else {    
                return 1;
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            return 1;  
        }
    }
	
	protected static void savecountRegionalOwner(int Count) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\\\Users\\\\netsol\\\\Jeet-eclipse-workspace\\\\LMD_Automation\\\\count.txt"))) {
            writer.write(String.valueOf(Count));
        } catch (IOException e) {
            e.printStackTrace(); 
        }
    }
	
//	=============================== User Logout =======================
	
	@FindBy(xpath = "//*[@id=\"kt_app_header_wrapper\"]/div[2]/div[2]/div[1]")
	WebElement Site_Logo_For_Logout;
	
	@FindBy(xpath = "//a[normalize-space()='Sign Out']")
	WebElement SignOut_Link;
	
	@FindBy(xpath = "//h1[@class='text-gray-900 fw-bolder mb-3']")
	WebElement Verify_User_Logout_Successfully;
	
	public void User_logout() throws InterruptedException
	{
		Thread.sleep(1000);
		Wait_For_element(Site_Logo_For_Logout);
		Site_Logo_For_Logout.click();
		Wait_For_element(SignOut_Link);
		SignOut_Link.click();
		Wait_For_element(Verify_User_Logout_Successfully);
		System.out.println(Verify_User_Logout_Successfully.getText());
	}
	
	
//	==================================== Training Center Unique field ============
	
	protected static int getcountfor_training_Cen() {
        try {
            if (Files.exists(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\training_Center.txt"))) {        
                String counterValue = new String(Files.readAllBytes(Paths.get("C:\\Users\\netsol\\Jeet-eclipse-workspace\\LMD_Automation\\training_Center.txt"))).trim();
                return Integer.parseInt(counterValue);  
            } else {    
                return 1;
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            return 1;  
        }
    }
	
	protected static void save_countfor_training_Cen(int training_Center) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\\\Users\\\\netsol\\\\Jeet-eclipse-workspace\\\\LMD_Automation\\\\training_Center.txt"))) {
            writer.write(String.valueOf(training_Center));
        } catch (IOException e) {
            e.printStackTrace(); 
        }
    }
}
                                