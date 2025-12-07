package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.SearchandBrowseProducts;

public class SearchandBrowsepage extends Base_Class implements SearchandBrowseProducts {
	
	@FindBy(xpath=laptops_xpath)
	private WebElement laptops;
	
    @FindBy(linkText=sonylaptop_linkText)
    private WebElement sonylaptop;
    
    @FindBy(xpath=addToCart_xpath)
    private WebElement addToCart;
    
    public SearchandBrowsepage() {
    	PageFactory.initElements(driver, this);
    }

	public void BrowseProducts() throws InterruptedException {
		
		clickElement(laptops);
		
		clickElement(sonylaptop);
		
		explicitWait(10, addToCart);
	
		clickElement(addToCart);
		
		Thread.sleep(3000);
	
	    getAlertText();
	   
		acceptAlert();
		
		
		
		
		
            	 
             }
             
         }