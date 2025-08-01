package orangeHRMpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class supportpage {
	//constructor
			private WebDriver driver;
			
			public supportpage(WebDriver driver)
			{
				this.driver = driver;
			}
			//Locators or pagee elements
//			private By popupCloseButton = By.xpath("//button[@aria-label='Close']"); // Adjust if needed
			private By manda= By.xpath("//p[@class='oxd-userdropdown-name']");
			private By support= By.xpath("//a[normalize-space()='Support']");
			private By gettingStartedText = By.xpath("//h6[normalize-space()='Getting Started with OrangeHRM']");
			//ACtionMethods
//			public void closePopupIfPresent() {
//				// TODO Auto-generated method stub
//				 try {
//			            driver.findElement(popupCloseButton).click();
//			        } catch (Exception e) {
//			            // Ignore if not present
//			        }
//				
//			}
			public void mandauserclk() {
				driver.findElement(manda).click();
			}
			public void supportclk() {
				driver.findElement(support).click();
			}
			public boolean isGettingStartedTextVisible() {
		        return driver.findElement(gettingStartedText).isDisplayed();
		    }

}
