package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.CheckoutElements;

public class CheckoutPage extends Base_Class implements CheckoutElements {
	
	@FindBy(xpath = cart_xpath)
	private WebElement cart;
	
    @FindBy(xpath=placeOrder_xpath)
    private WebElement placeOrder;
    
    @FindBy(id=name_id)
    private WebElement name;
    
    @FindBy(id=country_id)
    private WebElement country;
    
    @FindBy(id=city_id)
    private WebElement city;
    
    @FindBy(id=creditCard_id)
    private WebElement creditCard;
    
    @FindBy(id=month_id)
    private WebElement month;
    
    @FindBy(id=year_id)
    private WebElement year;
    
    @FindBy(xpath=purchase_xpath)
    private WebElement purchase;
    
    @FindBy(xpath=ok_xpath)
    private WebElement ok;
    
    @FindBy(xpath=logout_xpath)
    private WebElement logout;
    
    public CheckoutPage() {
   	 PageFactory.initElements(driver, this);
    }
    
    public void purchasedProducts() throws InterruptedException {
    	clickElement(cart);
    	implicitWait(30);
    	screenShot("Laptop");
    	clickElement(placeOrder);
        implicitWait(20);
    	passInput(name, "Sabari");
    	passInput(country,"India");
    	passInput(city,"chennai");
    	passInput(creditCard,"123456789");
    	passInput(month,"December");
    	passInput(year,"2025");
    	explicitWait(30, purchase);
    	clickElement(purchase);
    	System.out.println("Thank you for Purchase");
    	screenShot("Order Details");
    	explicitWait(30,ok);
    	clickElement(ok);
    	implicitWait(30); 	
    	clickElement(logout);
    	
    	
    }

		
	}
    
