package com.Capium365.Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class SoleTrader_Books_SelfEmployeedbusiness_Locators {
	
	@FindBy(xpath="//input[@placeholder='Search']")
	@CacheLookup
	public WebElement BooksSearchBar;

}
