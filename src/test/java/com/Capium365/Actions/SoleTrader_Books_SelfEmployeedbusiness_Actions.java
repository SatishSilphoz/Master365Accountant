package com.Capium365.Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.Capium.Utilites.HelperClass;
import com.Capium365.Locators.SoleTrader_Books_SelfEmployeedbusiness_Locators;

public class SoleTrader_Books_SelfEmployeedbusiness_Actions {
	
	SoleTrader_Books_SelfEmployeedbusiness_Locators selfempllocator = null;
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	public SoleTrader_Books_SelfEmployeedbusiness_Actions() {
		this.selfempllocator=new SoleTrader_Books_SelfEmployeedbusiness_Locators();
		PageFactory.initElements(driver, selfempllocator);
	}
	
	public void ClickonSelfEmployeedBusiness() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='badge']"));
		Thread.sleep(3000);
	}
	
	public void verifySeldEmployeedMainGridisDisplyed() throws Throwable {
		Thread.sleep(2000);
		String ActualBooksMainGrid= HelperClass
	            .getText(By.xpath("(//span[normalize-space()='Add Transaction'])[1]"));
	        String ExpectedBooksMainGrid= "Add Transaction";
	        if (ActualBooksMainGrid.equals(ExpectedBooksMainGrid)) {
	            System.out.println("Self Employeed Business Grid is Displying");
	            Assert.assertTrue(true,"Self Employeed Business Grid is Displying");

	        } else {
	            Assert.fail("Self Employeed Business Main Gird is Not Displying");
	        } 
	}
	
	public void ClickonSearchbarandSearchData() throws Throwable {
		   Thread.sleep(2000);
		   selfempllocator.BooksSearchBar.sendKeys("T425");
	   }
	
	public void ValidateSearchTransactionsisDisplyedorNot() throws Throwable {
		   Thread.sleep(2000);
		   String ActualSearchedTransaction= HelperClass
		            .getText(By.xpath("//a[normalize-space()='T425']"));
		        String ExpectedSearechedTransactions= "T425";
		        if (ActualSearchedTransaction.equals(ExpectedSearechedTransactions)) {
		            Assert.assertTrue(true,"Searched Transactions is Displaying");
		        } else {
		            Assert.fail("Searched Transactions is not Displaying");

		        }  
	   }
	
	 public void ClickonTransactionId() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='T425']"));
		   Thread.sleep(2000);
		   
	   }
	   
	   public void ValdateEditTrancationPage() throws Throwable {
		   Thread.sleep(2000);
		   String ActualEditTransaction= HelperClass
		            .getText(By.xpath("//span[normalize-space()='Edit Transaction (T425)']"));
		        String ExpectedEditTransaction= "Edit Transaction (T425)";
		        if (ActualEditTransaction.equals(ExpectedEditTransaction)) {
		            Assert.assertTrue(true,"Edit Transation Page is Displaying");
		        } else {
		            Assert.fail("Edit Transaction Page is not Displaying");

		        }
		     }
}
