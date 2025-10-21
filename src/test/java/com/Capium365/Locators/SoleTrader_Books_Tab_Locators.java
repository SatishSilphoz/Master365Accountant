package com.Capium365.Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class SoleTrader_Books_Tab_Locators {
	
	@FindBy(xpath="//input[@formcontrolname='transactionAmount']")
	@CacheLookup
	public WebElement TransactionAmount;
	
	@FindBy(xpath="The record has been added successfully.']")
	public WebElement  SucessMsg;
	
	@FindBy(xpath="//input[@placeholder='Search']")
	@CacheLookup
	public WebElement BooksSearchBar;
}
