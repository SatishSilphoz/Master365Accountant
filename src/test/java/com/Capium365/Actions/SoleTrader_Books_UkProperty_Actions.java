package com.Capium365.Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.Capium.Utilites.HelperClass;
import com.Capium365.Locators.SoleTrader_Books_RuleTab_Locators;
import com.Capium365.Locators.SoleTrader_Books_UkPropertyTab_Locators;

public class SoleTrader_Books_UkProperty_Actions {
	
	SoleTrader_Books_UkPropertyTab_Locators BooksUkPropertyLocator=null;
	
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	public SoleTrader_Books_UkProperty_Actions() {
		this.BooksUkPropertyLocator=new SoleTrader_Books_UkPropertyTab_Locators();
		PageFactory.initElements(driver, BooksUkPropertyLocator);
	}
	
	
	public void ClickonUkProperty() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='real_estate_agent']"));
		Thread.sleep(3000);
	}
	
	public void verifybooksMainGridisDisplyed() throws Throwable {
		Thread.sleep(2000);
		String ActualBooksMainGrid= HelperClass
	            .getText(By.xpath("(//span[normalize-space()='Add Transaction'])[1]"));
	        String ExpectedBooksMainGrid= "Add Transaction";
	        if (ActualBooksMainGrid.equals(ExpectedBooksMainGrid)) {
	            Assert.assertTrue(true,"Books Main Gird is Displying");
	        } else {
	            Assert.fail("Books Main Gird is Not Displying");
	        } 
	}

}
