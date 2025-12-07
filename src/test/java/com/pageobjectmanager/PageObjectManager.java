package com.pageobjectmanager;

import com.pageobjectmodel.CheckoutPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchandBrowsepage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	private static com.pageobjectmodel.CheckoutPage CheckoutPage = null;
	private FileReaderManager fileReader;
	private LoginPage loginPage;
	private static PageObjectManager pageObjectManager;
	private static SearchandBrowsepage searchandBrowsepage;
	
	public FileReaderManager getFileReader() {
		if(fileReader == null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}
	
	public static PageObjectManager getPageObjectManager() {
		if(pageObjectManager == null) {
			pageObjectManager= new PageObjectManager();
		}
		return pageObjectManager;
		
	}

	public static SearchandBrowsepage getSearchandBrowsepage() {
		if(searchandBrowsepage == null) {
			searchandBrowsepage= new SearchandBrowsepage();
		}
		return searchandBrowsepage;
	}

    public LoginPage getLoginPage() {
	   if(loginPage== null) {
		   loginPage = new LoginPage();
	   }
		return loginPage;
	}
    


	public static CheckoutPage getCheckoutPage() {
		if(CheckoutPage==null) {
			CheckoutPage = new CheckoutPage();
		}
    	return CheckoutPage;
    }
	



	
     
	
	
	
	
}
