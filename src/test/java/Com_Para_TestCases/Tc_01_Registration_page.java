package Com_Para_TestCases;

import org.testng.annotations.Test;

import Com_Para_PageObject.Para_Registration_Page;

public class Tc_01_Registration_page extends Para_BaseClass{
	
	public Para_Registration_Page prp;
	@Test
	public void PararegistrationP() throws InterruptedException {
		prp = new Para_Registration_Page(driver);
		prp.linkreg();
		Thread.sleep(2000);
		prp.setFirstname(rb.getString("FirstName"));
	//	System.out.println("The Firstname is entered");
		log.info("The FirstName entered successfully");
		Thread.sleep(2000);
		prp.setLastname(rb.getString("LastName"));
//		System.out.println("The Lastname is entered");
		log.info("The LastName entered successfully");
		Thread.sleep(2000);
		prp.setaddress(rb.getString("Address"));
//		System.out.println("TheAddress is entered");
		log.info("The Address entered successfully");
		prp.setcity(rb.getString("city"));
//		System.out.println("The City is entered");
		log.info("The City entered successfully");
		prp.setstate(rb.getString("state"));
		log.info("The State entered successfully");
		prp.setzipcode(rb.getString("zipcode"));
		log.info("The Zipcode entered successfully");
		prp.setphonenum(rb.getString("phonenum"));
		log.info("The Phonenum entered successfully");
		prp.setssn(rb.getString("ssn"));
		log.info("The ssn entered successfully");
		
		
		prp.setusername(rb.getString("username"));
		log.info("The UserName entered successfully");
		prp.setpassword(rb.getString("password"));
		log.info("The Password entered successfully");
		prp.setCpassword(rb.getString("cpassword"));
		log.info("The ConfirmPassword entered successfully");
	}

}
