package com.Capium365.Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.Capium.Utilites.HelperClass;
import com.Capium365.Locators.ClientPortal_ManageTab_Locators;
import com.Capium365.Locators.SoleTrader_Books_Tab_Locators;
import com.Capium365.Locators.SoleTrader_SoucesTab_Locator;

public class SoleTrader_BooksTab_Actions {
       
	SoleTrader_Books_Tab_Locators booksLocator = null;
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	
	public SoleTrader_BooksTab_Actions() {
		this.booksLocator=new SoleTrader_Books_Tab_Locators();
		PageFactory.initElements(driver, booksLocator);

	}
	
	
	public void ClickonBooksTab() throws Throwable {
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Books']"));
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
	
	public void ClickonAddTransactions() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("( //span[normalize-space()='Add Transaction'])[1]"));
	}
	
	public void EnterTransactionsAllDetails() throws Throwable {
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(driver,
	            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[3]", "SUPERVALUE");
		Thread.sleep(2000);
		booksLocator.TransactionAmount.clear();
		Thread.sleep(2000);
		booksLocator.TransactionAmount.sendKeys("100");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(driver,
	            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[4]", "drgret");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(driver,
	            "//input[@formcontrolname='accountName']", "SAVINGS ACCOUNT 1 (0000)");	
		Thread.sleep(3000);
//		HelperClass.selectFromStatusDropdown(driver,
//	            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[5]", "4170-Computer Equipment  Leased - Cost b/fwd");
//		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
		
	}
	
	public void ValidatesuccessMessage() {
		String ActualRuleSuccessMessage = HelperClass
   	            .getText(By.xpath("(//div[normalize-space()='AutomationruleMatching'])[1]"));
   	        String ExpectedRuleSuccessMessage = "AutomationruleMatching";
   	        if (ActualRuleSuccessMessage.equals(ExpectedRuleSuccessMessage)) {
   	            
	            Assert.assertTrue(true,"Rule is Created");

   	        } else {
   	            
	            Assert.fail("Rule is not Created");

   	        }
	}
	
	public void ValidateTransactioSuccesMessage(){
		String ActualRuleSuccessMessage = HelperClass
   	            .getText(By.xpath("//p[normalize-space(text())='The record has been added successfully.']"));
   	        String ExpectedRuleSuccessMessage = "The record has been added successfully.";
   	        if (ActualRuleSuccessMessage.equals(ExpectedRuleSuccessMessage)) {
	            Assert.assertTrue(true,"Transaction is Created");

   	        } else {
	            Assert.fail("Transactio is not Created");

   	        }
		
	}
	
	public void ClickonSearchbarandSearchData() throws Throwable {
		   Thread.sleep(2000);
		   booksLocator.BooksSearchBar.sendKeys("T192");
	   }
	   
	   public void ValidateSearchTransactionsisDisplyedorNot() throws Throwable {
		   Thread.sleep(2000);
		   String ActualSearchedTransaction= HelperClass
		            .getText(By.xpath("//a[normalize-space()='T192']"));
		        String ExpectedSearechedTransactions= "T192";
		        if (ActualSearchedTransaction.equals(ExpectedSearechedTransactions)) {
		            Assert.assertTrue(true,"Searched Transactions is Displaying");

		        } else {
		            Assert.fail("Searched Transactions is not Displaying");

		        }  
	   }
	   
	   public void SelectStatusDropdownandVerify() throws Throwable {
		   Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[5]", "Unreconciled");
			Thread.sleep(2000);
			HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td/div//span[normalize-space()='Unreconciled']",
					"Unreconciled");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[5]", "Reconciled");
			Thread.sleep(2000);
			HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td/div//span[normalize-space()='Reconciled']",
					"Reconciled");	
		}
	   
	   public void ClickonDateDropdownBooksGrid() throws Throwable {
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "All Time");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "This Week");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "Last Week");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "This Month");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "Last Month");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "This Quarter");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "Last Quarter");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "This Year");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "Last Year");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "Custom");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[6]", "This Financial Year");
			Thread.sleep(2000);
		}
	   
	   public void CLickonExcelButton() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='more_vert']"));
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Export to Excel']"));
	   }
	   
	   public void ClickonCSVButton() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='more_vert']"));
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Export to CSV']"));
	   }
	   
	   public void ClickonPDFButton() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='more_vert']"));
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Export to PDF']"));
	   }
	   
	   public void ClickonuploadReceiptInvoice() throws Throwable{
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='file_upload'])[1]"));
	   }
	   
	   public void ValidatematchTabShuldDisplay() throws Throwable {
		   Thread.sleep(2000);
		   String ActualMatchTab= HelperClass
		            .getText(By.xpath("(//span[normalize-space()='Match'])[1]"));
		        String ExpectedMatchTab= "Match";
		        if (ActualMatchTab.equals(ExpectedMatchTab)) {
		            Assert.assertTrue(true,"Match Tab is Displaying");

		        } else {
		            Assert.fail("Match Tab is not Displaying");

		        } 
	   }
	   
	   public void ClickOnAddJournal() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='add'])[2]"));  
	   }
	   
	   public void ValidateAddJournalPopup() throws Throwable {
		   Thread.sleep(2000);
		   String ActualAddJournalpopup= HelperClass
		            .getText(By.xpath("//span[normalize-space()='Add Journal']"));
		        String ExpectedAddJournalpopup= "Add Journal";
		        if (ActualAddJournalpopup.equals(ExpectedAddJournalpopup)) {
		            Assert.assertTrue(true,"Journal popup  is Displaying");

		        } else {
		            Assert.fail("Jurnal popup is not Displaying");

		        } 
	   }
	   
	   public void ClickonAdRule() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='add'])[3]"));
	   }
	   
	   
	   
	   public void ValidateCreateRulePage() throws Throwable {
		   Thread.sleep(2000);
		   String ActualCreateRulePage= HelperClass
		            .getText(By.xpath("//span[normalize-space()='Create Rule']"));
		        String ExpectedCreateRulePage= "Create Rule";
		        if (ActualCreateRulePage.equals(ExpectedCreateRulePage)) {
		            Assert.assertTrue(true,"Create Rule Page is Displaying");
		        } else {
		            Assert.fail("Create Rule Page is not Displaying");

		        } 
	   }
	   
	   public void ClickonTransactionId() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='T424']"));
		   Thread.sleep(2000);
		   
	   }
	   
	   public void ValdateEditTrancationPage() throws Throwable {
		   Thread.sleep(2000);
		   String ActualEditTransaction= HelperClass
		            .getText(By.xpath("//span[normalize-space()='Edit Transaction (T424)']"));
		        String ExpectedEditTransaction= "Edit Transaction (T424)";
		        if (ActualEditTransaction.equals(ExpectedEditTransaction)) {
		            Assert.assertTrue(true,"Edit Transation Page is Displaying");
		        } else {
		            Assert.fail("Edit Transaction Page is not Displaying");

		        }
		     }
	   
}
