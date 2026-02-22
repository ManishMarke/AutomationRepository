package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import pages.Homepage;
import utilities.BaseClass;
import utilities.Listener;
import utilities.ObjectRepo;


public class sampleTest extends BaseClass {   //inheritance 

	@Test(priority=0)
	public void simpleTest() {
//		Homepage hp = new Homepage(driver);
//		hp.validateHomepageContent();
		Listener.getTest().log(Status.PASS, "Test Passed : simpleTest");
	}
	
	@Test(priority=1)
	public void simpleTest2() {
//		Homepage hp = new Homepage(driver);
//		hp.validateHomepageContent();
		Listener.getTest().log(Status.FAIL, "Test Failed : simpleTest2");
	}
	
	@Test(priority=2)
	public void simpleTest3() {
//		Homepage hp = new Homepage(driver);
//		hp.validateHomepageContent();
		Listener.getTest().log(Status.INFO, "Test Step for : simpleTest3");
	}
}
