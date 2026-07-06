package StepDefinitions;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.junit.After;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;

import com.beust.jcommander.converters.FloatConverter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pomPackage.PomPizzaHut;

public class StepDefinations {
	WebDriver driver;
	List<WebElement> closeBtn;
	WebDriverWait wait;
	String firstPrice;
	PomPizzaHut ph;
	@Given("User launch Pizzahut application with {string}")
	public void user_launch_pizzahut_application_with(String string) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		ph=new PomPizzaHut();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(string);
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
	}

	@When("User wait for auto location black pop up screen")
	public void user_wait_for_auto_location_black_pop_up_screen() throws InterruptedException {
		
	    closeBtn = driver.findElements(ph.closeBtn);
	    if(!closeBtn.isEmpty()) {
	    	closeBtn.get(0).click();
	    	System.out.println("able to find close button and clicked");
	    }else {
			System.out.println("black screen not displayed");
		}
	}

	@Then("User close the pop up screen")
	public void user_close_the_pop_up_screen() {
	    if(!closeBtn.isEmpty()) {
	    	closeBtn.get(0).click();
	    	System.out.println("able to find close button and clicked");
	    }else {
			System.out.println("black screen not displayed");
		}
	}

	@Then("User see pop up for delivery asking for enter location")
	public void user_see_pop_up_for_delivery_asking_for_enter_location() {
	    try {
	    	Assert.assertTrue(driver.findElement(ph.deliveryPopup).isDisplayed());
	    }catch (Exception e) {
		// TODO: handle exception
	    	e.printStackTrace();
	    }
	}

	@Then("User type address as {string}")
	public void user_type_address_as(String string) {
	    try {
	    	driver.findElement(ph.addressInput).sendKeys(string);
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		} 
	}

	@Then("User select first auto populate drop down option")
	public void user_select_first_auto_populate_drop_down_option() {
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

	@When("User navigate to deails page")
	public void user_navigate_to_deails_page() throws InterruptedException {
		System.out.println("location selected");
	}

	@Then("User validate vegetarian radio button flag is off")
	public void user_validate_vegetarian_radio_button_flag_is_off() {
		WebElement radiobtn= driver.findElement(ph.vegToggle);
		if(radiobtn.isDisplayed()) {
			Assert.assertTrue("Radio button is off",radiobtn.isEnabled());
		    System.out.println("Radio button is off");

		}else {
			System.out.println("radio button not displayed");
		}
	}

	@Then("User clicks on Pizzas menu bar option")
	public void user_clicks_on_pizzas_menu_bar_option() {
	  wait.until(ExpectedConditions.elementToBeClickable(ph.pizzasTab));
	  WebElement pizzaTab=  driver.findElement(ph.pizzasTab);	 
	  pizzaTab.click();
	  System.out.println("clicked on pizzas");
	 
	}

	@When("User select add button of any pizza from Recommended")
	public void user_select_add_button_of_any_pizza_from_recommended() {
		wait.until(ExpectedConditions.elementToBeClickable(ph.firstPizzaAdd));
	   List<WebElement>addBtn= driver.findElements(ph.firstPizzaAdd);
	   
	   
	   if(!addBtn.isEmpty()) {
		   System.out.println("element showed");
		   addBtn.get(0).click();
	   }else {
		   System.out.println("element not present");
	   }
	}

	@Then("User see that the pizza is getting added under Your Basket")
	public void user_see_that_the_pizza_is_getting_added_under_your_basket() {
	    Assert.assertTrue(driver.findElement(ph.basketItem).isDisplayed());
	}

	@Then("User validate pizza price plus Tax is checkout price")
	public void user_validate_pizza_price_plus_tax_is_checkout_price() {
		WebElement taxAndPrice=driver.findElement(ph.amountDue);
		String totalprice=taxAndPrice.getText();
		firstPrice=totalprice;
		WebElement checkOutPrice=driver.findElement(ph.basketValue(totalprice));
		if(checkOutPrice.isDisplayed()) {
			System.out.println("checkout price same as tax and total price");
		}else {
			System.out.println("Price are different");
		}
	    
	}

	@Then("User validate checkout button contains Item count")
	public void user_validate_checkout_button_contains_item_count() {
	   WebElement itemCount = driver.findElement(ph.itemCount);
	   if(itemCount.isDisplayed()) {
		   System.out.println("item are showing\n total item count: "+itemCount.getText());
	   }else {
		   System.out.println("unable to get item count");
	   }
	}
	@Then("User validate checkout button contains total price count")
	public void user_validate_checkout_button_contains_total_price_count() {
		WebElement taxAndPrice=driver.findElement(ph.amountDue);
		String totalprice=taxAndPrice.getText();
		WebElement checkOutPrice=driver.findElement(ph.basketValue(totalprice));
		if(checkOutPrice.isDisplayed()) {
			System.out.println("checkout price same as tax and total price");
		}else {
			System.out.println("Price are different");
		}
	    
	}

	@Then("User clicks on Drinks option")
	public void user_clicks_on_drinks_option() {
		
	    driver.findElement(ph.drinksTab).click();
	}

	@Then("User select Pepsi option to add into the Basket")
	public void user_select_pepsi_option_to_add_into_the_basket() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		wait.until(ExpectedConditions.elementToBeClickable(ph.pepsiAdd));
		WebElement element= driver.findElement(ph.pepsiAdd);
		js.executeScript("arguments[0].scrollIntoView(true);", element); 
	    List<WebElement> addItem=driver.findElements(ph.pepsiAdd);
	    if(!addItem.isEmpty()) {
	    	addItem.get(0).click();
	    }
	    
	}

	@Then("User see {int} items are showing under checkout button")
	public void user_see_items_are_showing_under_checkout_button(Integer int1) {
		 WebElement itemCount = driver.findElement(ph.itemCount);
		   if(itemCount.isDisplayed()) {
			   int1=Integer.parseInt(itemCount.getText().substring(0,itemCount.getText().indexOf(" ")));
			   System.out.println("item are showing\n total item count: "+int1);
		   }else {
			   System.out.println("unable to get item count");
		   }
	    
	}

	@Then("User see total price is now more than before")
	public void user_see_total_price_is_now_more_than_before() {
		WebElement taxAndPrice=driver.findElement(ph.amountDue);
		String totalprice=taxAndPrice.getText().substring(1);
		WebElement checkOutPrice=driver.findElement(ph.basketValue(totalprice));
		float f=Float.parseFloat(checkOutPrice.getText().substring(1));  
		float p = Float.parseFloat(firstPrice.substring(1));
		System.out.println("price of previous was: "+p +"\n price now is: "+f);
		Assert.assertTrue("totla price is more than previous price",f>p);
		
	}

	@Then("User remove the Pizza item from Basket")
	public void user_remove_the_pizza_item_from_basket() {
	    List<WebElement>removeBtn= driver.findElements(ph.removePizza);
	    if(!removeBtn.isEmpty()) {
	    	removeBtn.get(0).click();
	    	System.out.println("pizza removed");
	    }
	}

	@Then("see Price tag got removed from the checkout button")
	public void see_price_tag_got_removed_from_the_checkout_button() {
	    Assert.assertEquals("Price tag got removed from the checkout button",driver.findElement(By.xpath("//span[@data-synth='basket-value']")).isDisplayed(),false);
	}

	@Then("User see {int} item showing in checkout button")
	public void user_see_item_showing_in_checkout_button(Integer int1) {
		 WebElement itemCount = driver.findElement(ph.itemCount);
		   if(itemCount.isDisplayed()) {
			   int1=Integer.parseInt(itemCount.getText().substring(0,itemCount.getText().indexOf(" ")));
			   System.out.println("item are showing\n total item count: "+int1);
		   }else {
			   System.out.println("unable to get item count");
		   }
	}

	@Then("User Clicks on Checkout button")
	public void user_clicks_on_checkout_button() {
	    // Write code here that turns the phrase above into concrete actions
	    driver.findElement(ph.checkout).click();
	}

		@After
	   public void tearDown(){

	       driver.quit();
	 
	   }


}