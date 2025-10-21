package com.Capium365.Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.Capium.Utilites.HelperClass;
import com.Capium365.Locators.SoleTrader_Books_ForeignProperty_Locators;

public class SoleTrader_Books_ForeignProperty_Actions {
	
	
	SoleTrader_Books_ForeignProperty_Locators ForeignLocator = null;
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	public SoleTrader_Books_ForeignProperty_Actions() {
		this.ForeignLocator=new SoleTrader_Books_ForeignProperty_Locators();
		PageFactory.initElements(driver, ForeignLocator);
	}
	
	public void ClickonForeignProperty() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='source_enviroment']"));
		Thread.sleep(3000);
	}
	
	public void verifyForeignPropertyMainGridisDisplyed() throws Throwable {
		Thread.sleep(2000);
		String ActualBooksMainGrid= HelperClass
	            .getText(By.xpath("(//span[normalize-space()='Add Transaction'])[1]"));
	        String ExpectedBooksMainGrid= "Add Transaction";
	        if (ActualBooksMainGrid.equals(ExpectedBooksMainGrid)) {
	            Assert.assertTrue(true,"Foreign property main grid is displying");

	        } else {
	            Assert.fail("Foreign property main grid is not displying");

	        } 
	}
	
	public void ClickonSearchbarandSearchData() throws Throwable {
		   Thread.sleep(2000);
		   ForeignLocator.BooksSearchBar.sendKeys("T441");
	   }
	
	public void ValidateSearchTransactionsisDisplyedorNot() throws Throwable {
		   Thread.sleep(2000);
		   String ActualSearchedTransaction= HelperClass
		            .getText(By.xpath("//a[normalize-space()='T441']"));
		        String ExpectedSearechedTransactions= "T441";
		        if (ActualSearchedTransaction.equals(ExpectedSearechedTransactions)) {
		            Assert.assertTrue(true,"Searched Transactions is Displaying");

		        } else {
		            Assert.fail("Searched Transactions is not Displaying");

		        }  
	   }
	
	 public void ClickonTransactionId() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='T441']"));
		   Thread.sleep(2000);
		   
	   }
	   
	   public void ValdateEditTrancationPage() throws Throwable {
		   Thread.sleep(2000);
		   String ActualEditTransaction= HelperClass
		            .getText(By.xpath("//span[normalize-space()='Edit Transaction (T441)']"));
		        String ExpectedEditTransaction= "Edit Transaction (T425)";
		        if (ActualEditTransaction.equals(ExpectedEditTransaction)) {
		            Assert.assertTrue(true,"Edit Transation Page is Displaying");
		        } else {
		            Assert.fail("Edit Transaction Page is not Displaying");

		        }
		     }
	   
	   public void ClickonForeignPropertyAction() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='T441']"));
	   }
	   
	   

}
