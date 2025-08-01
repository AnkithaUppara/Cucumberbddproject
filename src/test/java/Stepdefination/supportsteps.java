package Stepdefination;


	import org.testng.Assert;

import orangeHRMpages.supportpage;
import io.cucumber.java.en.*;

	public class supportsteps extends BaseClass {

	    private supportpage sp;

	    @When("I close any popup if present")
	    public void i_close_any_popup_if_present() {
//	        sp = new supportpage(driver); // Initialize here
//	        sp.closePopupIfPresent();
	      
	    }

	    @When("I click the profile dropdown")
	    public void i_click_the_profile_dropdown() {
	    	sp = new supportpage(driver);
	    	sp.mandauserclk();
	    }

	    @When("I click on Support link")
	    public void i_click_on_support_link() {
	        sp.supportclk();
	    }

	    @Then("I should see text {string}")
	    public void i_should_see_text(String expectedText) {
	        Assert.assertTrue(sp.isGettingStartedTextVisible(),
	                "Expected text was not found: " + expectedText);
	    }
	}
