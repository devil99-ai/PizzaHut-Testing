package pomPackage;

import org.openqa.selenium.By;

public class PomPizzaHut {

    // =========================
    // Location Popup
    // =========================
    public By closeBtn = By.xpath("/html/body/div[7]/div/div/button");
    public By deliveryPopup = By.xpath("//*[@id='app']/div/div[4]/div/div/div/div[2]");
    public By addressInput = By.xpath("//*[@id='app']/div/div[4]/div/div/div/div[2]/form/div/div[1]/input");
    public By firstLocation = By.xpath("//div[text()='Lulu Mall Bengaluru']");
    public By confirmLocation = By.xpath("/html/body/div[8]/div/div/div[2]/div[2]/button");

    public By unavailableLocationPopup =
            By.xpath("//div/p/span[contains(text(),'Sorry')]");

    public By availableLocation =
            By.xpath("//div/p/span[text()='Bangalore - World Mall']");

    // =========================
    // Home/Menu Page
    // =========================
    public By vegToggle = By.xpath("//*[@role='button']");

    public By pizzasTab =
            By.xpath("//a[@data-synth='link--pizzas--side']//span[contains(text(),'Pizzas')]");

    public By drinksTab =
            By.xpath("//a[@data-synth='link--drinks--side']//span[contains(text(),'Drinks')]");

    // =========================
    // Pizza
    // =========================
    public By firstPizzaAdd =
            By.xpath("(//span[normalize-space()='Add'])[1]");

    public By basketItem =
            By.xpath("//a[normalize-space()='Click to make changes']");

    public By amountDue =
            By.xpath("//span[@class='amountdue']");
	

    public By basketValue(String totalPrice) {
        return By.xpath("//span[contains(@data-synth,'basket-value')][contains(text(),'" + totalPrice + "')]");
    }
    public By itemCount =
            By.xpath("//a/span[contains(normalize-space(),'item')]");

    // =========================
    // Drinks
    // =========================
    public By pepsiAdd =
            By.xpath("//a[7]//div[3]//div[1]//button[1]");

    // =========================
    // Basket
    // =========================
    public By removePizza =
            By.xpath("//button[contains(@class,'close')]");

    public By checkout =
            By.xpath("//span[contains(text(),'Checkout')]");

    public By minimumOrderPopup =
            By.xpath("/html/body/div[7]/div/div/div");
}