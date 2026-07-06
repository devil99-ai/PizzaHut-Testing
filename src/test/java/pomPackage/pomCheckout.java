package pomPackage;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class pomCheckout {

    WebDriver driver;

    public pomCheckout(WebDriver driver){

        this.driver=driver;

        PageFactory.initElements(driver,this);

    }

    @FindBy(xpath="//span[normalize-space()='Apply Gift Card']")
    WebElement giftCard;

    @FindBy(xpath = "//span[normalize-space()='Coupon']")
    WebElement couponTab;
    
    @FindBy(xpath="//input[@placeholder='e.g. ABC1234']")
    WebElement voucher;

    @FindBy(xpath="//button[@type='submit']")
    WebElement applyVoucher;

    public void clickGiftCard(){

        giftCard.click();
        couponTab.click();

    }

    public void enterVoucher(String code){

        voucher.sendKeys(code);

    }

    public void applyVoucher(){

        applyVoucher.click();

    }

}