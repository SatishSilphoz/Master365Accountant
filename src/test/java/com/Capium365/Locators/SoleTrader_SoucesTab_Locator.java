package com.Capium365.Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class SoleTrader_SoucesTab_Locator {
	
	@FindBy(xpath="//input[@formcontrolname='selfEmpId']")
	@CacheLookup
	public WebElement businessID;
	
	
	@FindBy(xpath="//input[@formcontrolname='tradingName']")
	@CacheLookup
	public WebElement TradingName;
	
	@FindBy(xpath="//input[@formcontrolname='addressLine1']")
	@CacheLookup
	public WebElement AddressLine1;
	
	@FindBy(xpath="//input[@formcontrolname='postCode']")
	@CacheLookup
	public WebElement PostalCode;
	
	@FindBy(xpath="//input[@formcontrolname='selfEmpId']")
	@CacheLookup
	public WebElement UKPropertyBusinessId;
    
	@FindBy(xpath="//input[@placeholder='Search']")
	@CacheLookup
	public WebElement SourcesSearchBar;
	
	@FindBy(xpath="//div/p[normalize-space()='The selected source is marked as primary successfully and will be used in all the upcoming transactions as default source of income and expense.']")
	public WebElement isprimarysuccessmessage;
}
