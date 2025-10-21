package com.Capium365.Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Capium.Utilites.HelperClass;
import com.Capium365.Locators.Capium365_BankTab_Locators;
import com.Capium365.Locators.SoleTrader_Books_RuleTab_Locators;

public class SoleTrader_Books_RuleTab_Actions {
	
	
	SoleTrader_Books_RuleTab_Locators BooksRuleLocator=null;
	
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	public SoleTrader_Books_RuleTab_Actions() {
		this.BooksRuleLocator=new SoleTrader_Books_RuleTab_Locators();
		PageFactory.initElements(driver, BooksRuleLocator);
	}
	
	
	public void EnterAllMandatoryDetails() throws Throwable {
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//div[normalize-space()='SAVINGS ACCOUNT 1 (0000)']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));
		Thread.sleep(2000);
		BooksRuleLocator.RuleNameTextBox.sendKeys("AutomationruleMatching");
		Thread.sleep(4000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"//ng-select[@formcontrolname='field']", "Amount");
		
		Thread.sleep(2000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"//ng-select[@formcontrolname='condition']", "equals");
		Thread.sleep(2000);
		BooksRuleLocator.RuleValueBox.clear();
		Thread.sleep(2000);
		BooksRuleLocator.RuleValueBox.sendKeys("70");
		Thread.sleep(2000);
		BooksRuleLocator.RuleDescription.sendKeys("des-1");
		Thread.sleep(2000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"(//ng-select[@formcontrolname='accountId'])[1]", "1000-Sales");
		Thread.sleep(2000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"(//ng-select[@formcontrolname='taxId'])[1]", "Exempt(0.00%)");
		Thread.sleep(2000);
		BooksRuleLocator.RuleAmount.sendKeys("70");
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='delete_outline'])[2]"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
		
		
	}
	
	public void EnterAllMandatoryDrtailsForMoneyOutRules() throws Throwable {
	    WebDriver driver = HelperClass.getDriver();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    // 1. Select Transaction Account
	    HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));
	    WebElement accountOption = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[normalize-space()='SAVINGS ACCOUNT 1 (0000)']")
	    ));
	    accountOption.click();

	    // Close the dropdown
	    HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));

	    // 2. Enter Rule Name
	    wait.until(ExpectedConditions.visibilityOf(BooksRuleLocator.RuleNameTextBox))
	        .sendKeys("MoneyOutRulesMatching");

	    // 3. Select Field = Amount
	    HelperClass.selectFromCustomDropdown(driver,
	        "//ng-select[@formcontrolname='field']", "Amount");

	    // 4. Select Condition = equals
	    HelperClass.selectFromCustomDropdown(driver,
	        "//ng-select[@formcontrolname='condition']", "equals");

	    // 5. Enter Rule Value
	    wait.until(ExpectedConditions.visibilityOf(BooksRuleLocator.RuleValueBox)).clear();
	    BooksRuleLocator.RuleValueBox.sendKeys("70");

	    // 6. Enter Rule Description
	    BooksRuleLocator.RuleDescription.sendKeys("des-1");

	    // 7. Select Account Name
	    HelperClass.selectFromCustomDropdown(driver,
	        "(//ng-select[@formcontrolname='accountId'])[1]",
	        "4170-Computer Equipment Leased - Cost b/fwd");

	    // 8. Select Tax Id
	    HelperClass.selectFromCustomDropdown(driver,
	        "(//ng-select[@formcontrolname='taxId'])[1]",
	        "Exempt(0.00%)");

	    // 9. Enter Rule Amount
	    BooksRuleLocator.RuleAmount.sendKeys("70");

	    // 10. Delete Icon click
	    HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='delete_outline'])[2]"));

	    // 11. Save and Exit
	    WebElement saveAndExit = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//span[normalize-space()='Save and Exit']")
	    ));
	    saveAndExit.click();
	    Thread.sleep(20000);
	}

}
