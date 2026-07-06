package pomPackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BasePackage.DriverFactory;

public class PomPizzaHutPage extends DriverFactory{
	PomPizzaHut ph = new PomPizzaHut();
	 WebDriverWait wait;
	 //Constructor
	 public PomPizzaHutPage(WebDriver driver) {
		    this.driver = driver;
		    PageFactory.initElements(driver, this);
		    wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		}
	 //Initializing more pom elements
	 	@FindBy(xpath="//input[@id='checkout__name']")
	    WebElement customerName;

	    @FindBy(xpath="//input[@id='checkout__phone']")
	    WebElement customerPhone;

	    @FindBy(xpath="//input[@id='checkout__email']")
	    WebElement customerEmail;
	    //Methods
	  public void enterLocation(String location){
	        driver.findElement(ph.addressInput).sendKeys(location);
	        try {
		    	Thread.sleep(5000);
		    	driver.findElement(ph.firstLocation).click();
		    	Thread.sleep(5000);
		    	try {
					driver.findElement(ph.confirmLocation).click();
				} catch (Exception e) {
					// TODO: handle exception
				} 
		    	System.out.println("Location added and proceed to next steps successfully ");
			} catch (Exception e) {
				// TODO: handle exception
				System.err.println("some error in location adding proceeding to next steps");
			}
		    List<WebElement> locationUnavailablepupup=driver.findElements(ph.unavailableLocationPopup);
		    if(!locationUnavailablepupup.isEmpty()) {
		    	locationUnavailablepupup.get(0).click();
		    }
		    List<WebElement> availablelocation=driver.findElements(ph.availableLocation);
		    if(!availablelocation.isEmpty()) {
		    	availablelocation.get(0).click();
		    }
	    }
	    public void clickPizzaTab(){
	        wait.until(ExpectedConditions.elementToBeClickable(ph.pizzasTab));
	        driver.findElement(ph.pizzasTab).click();
	    }
	    public void addPizza(){
	        wait.until(ExpectedConditions.elementToBeClickable(ph.firstPizzaAdd));
	        driver.findElement(ph.firstPizzaAdd).click();
	    }
	    public void clickDrinks(){
	        wait.until(ExpectedConditions.elementToBeClickable(ph.drinksTab));
	        driver.findElement(ph.drinksTab).click();
	    }
	    public void clickCheckout(){
	    	driver.findElement(ph.checkout).click();
	    }
	    public void enterCustomerDetails(String name,String phone,String email){
	        customerName.sendKeys(name);
	        customerPhone.sendKeys(phone);
	        customerEmail.sendKeys(email);

	    }

	}


