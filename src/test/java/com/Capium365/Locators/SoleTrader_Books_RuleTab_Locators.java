package com.Capium365.Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class SoleTrader_Books_RuleTab_Locators {
     
	
	@FindBy(xpath="//input[@formcontrolname='ruleName']")
	@CacheLookup
	public WebElement RuleNameTextBox;
	
	@FindBy(xpath="//input[@formcontrolname='value']")
	@CacheLookup
	public WebElement RuleValueBox;
	
	@FindBy(xpath="(//input[@formcontrolname='description'])[1]")
	@CacheLookup
	public WebElement RuleDescription;
	
	@FindBy(xpath="(//input[@formcontrolname='amount'])[1]")
	@CacheLookup
	public WebElement RuleAmount;
}
