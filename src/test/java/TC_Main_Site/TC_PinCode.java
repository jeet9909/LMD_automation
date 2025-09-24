package TC_Main_Site;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_PinCode extends Base{
	
	@Test
	public void Pincode_Inquiry() throws InterruptedException
	{
		driver.get("http://192.168.0.231/lmd-website-nilesh/tic-inquiry");
		
		PO_Pincode.Inquiry_details();
		
		PO_Pincode.Inquiry_Form_Pincode();
		
		PO_Pincode.Inquiry_Form_After_Pincode();
	}

}
