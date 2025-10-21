package com.Capium365.Actions;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.Capium.Utilites.HelperClass;
import com.Capium.Utilites.Log;
import com.Capium365.Locators.Capium365_BankTab_Locators;

import lombok.experimental.Helper;

public class Capium365_BankTab_Actions {
	
	Capium365_BankTab_Locators banklocators=null;
	
	String filePath = "C:\\Users\\user\\Downloads\\image (16).png";

	
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	public Capium365_BankTab_Actions() {
		this.banklocators=new Capium365_BankTab_Locators();
		PageFactory.initElements(driver, banklocators);
	}
	
	public void clickOnBankTab() {
	    By bankTab = By.xpath("//span[normalize-space()='Bank']/ancestor::a");

	    try {
	        WebElement element = HelperClass.waitUntilClickable(bankTab);
	        HelperClass.scrollToElement(bankTab);
	        try {
	            element.click();
	            Log.info("Clicked on Bank tab successfully.");
	        } catch (Exception e) {
	            Log.warn("Normal click failed on Bank tab. Retrying with JS Click...");
	            HelperClass.clickUsingJS(element);
	        }
	    } catch (TimeoutException te) {
	        Log.error("Bank tab not found within timeout.", te);
	        throw te;
	    } catch (StaleElementReferenceException se) {
	        Log.warn("StaleElementReferenceException on Bank tab. Retrying...");
	        WebElement element = HelperClass.waitUntilClickable(bankTab);
	        element.click();
	    } catch (Exception ex) {
	        Log.error("Unexpected error while clicking Bank tab.", ex);
	        throw ex;
	    }
	}

	
	public void Verifybanktab() {
		wait.until(ExpectedConditions.visibilityOf(banklocators.addnewaccountbutn));
		banklocators.addnewaccountbutn.isDisplayed();
		System.out.println("Successfully navigated to bank tab");
	}
	
	public void Clickonexpandicon() throws Exception {
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		try {
			By arrowButton = By.xpath(
					"//div[contains(@class,'toggle-menu')]/mat-icon[normalize-space(text())='keyboard_arrow_right']");
			WebElement element = HelperClass.waitUntilClickable(arrowButton);
			HelperClass.scrollToElement(element);
			((JavascriptExecutor) HelperClass.getDriver()).executeScript("arguments[0].click();", element);
			Log.info("Clicked sidebar expand arrow.");
 
		} catch (Exception e) {
			Log.error("Failed to click sidebar expand arrow: ");
			e.printStackTrace();
		}
	}
	
	public void Validatebankaccounts() {
		banklocators.bankaccounttab.isDisplayed();
		System.out.println("bank accounts tab is displaying succesfully");
	}
	
	public void Clickonaddnewaccount() throws Exception {
        wait.until(ExpectedConditions.visibilityOf(banklocators.addnewaccountbutn));
		banklocators.addnewaccountbutn.click();
	}
	
	public void Continuewiththefollowingsteps() throws Exception {
		banklocators.bankTF.sendKeys("mock");
		banklocators.mockbankselection.click();
		banklocators.allowbutton.click();
		banklocators.truelayerusername.sendKeys("john");
		wait.until(ExpectedConditions.visibilityOf(banklocators.truelayerpassword));
		banklocators.truelayerpassword.sendKeys("doe");
		wait.until(ExpectedConditions.visibilityOf(banklocators.proceedbutton));
		banklocators.proceedbutton.click();
		banklocators.selectaccount.click();
		wait.until(ExpectedConditions.visibilityOf(banklocators.continuebutton));
		banklocators.continuebutton.click();
	}
	
	public void Deleteaccount() throws Exception {
		wait.until(ExpectedConditions.visibilityOf(banklocators.deleteicon));
		banklocators.deleteicon.click();
		wait.until(ExpectedConditions.visibilityOf(banklocators.deletepopupyes));
		WebElement popup = HelperClass.waitUntilClickable(banklocators.deletepopupyes);
		popup.click();
		
			
	}
	
	public void EntertextinthesearchtextfieldandVerifydata() throws Exception {
		wait.until(ExpectedConditions.visibilityOf(banklocators.searchTF));
		banklocators.searchTF.sendKeys("any");
		HelperClass.sleep1(2000);
		List<WebElement> referenceCells = HelperClass.getDriver().findElements(
			    By.xpath("//span[contains(text(), 'ANYVAN')]"));
			System.out.println(referenceCells);
 
			for (WebElement cell : referenceCells) {
			    String actual = cell.getText().trim();
			    if (actual.contains("ANYVAN")) {
			        Assert.assertTrue(true,"Matched:"+actual);
			    } else {
			        Assert.fail("Mismatch"+actual);
			    }
			}
	}
	
	public void Clickondatedropdown() throws Exception {
		
		 HelperClass.selectFromStatusDropdown(HelperClass.getDriver(), "//ng-select[@panelclass='myPanelClass' and contains(@class,'w-170')]", "This Year");
	}
	
	//Export
	public void exportthreedotmenu() throws Exception {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='more_vert']/ancestor::button")));
		HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='more_vert']/ancestor::button"));
		
	}
	
	public void exporttoexcel(){
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space(text())='Export to Excel']")));
		HelperClass.clickUsingJS(By.xpath("//button[normalize-space(text())='Export to Excel']"));
		
	}
		
	public void exporttocsv() throws Exception{
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space(text())='Export to CSV']")));
		HelperClass.clickUsingJS(By.xpath("//button[normalize-space(text())='Export to CSV']"));
	}
	
	public void exporttopdf(){
	
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space(text())='Export to PDF']")));
		HelperClass.clickUsingJS(By.xpath("//button[normalize-space(text())='Export to PDF']"));
		
	}
	
	public void Clickonpaginationdropdownandverifytherecordsbasedondropdownvalue() throws Exception {
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-select[@panelclass='pagination']")));
		HelperClass.safeClick(By.xpath("//mat-select[@panelclass='pagination']"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option/span[normalize-space()='10']")));
		HelperClass.safeClick(By.xpath("//mat-option/span[normalize-space()='10']"));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/thead/tr/th/div/mat-checkbox")));
		HelperClass.safeClick(By.xpath("//table/thead/tr/th/div/mat-checkbox"));
		
		String actualText = HelperClass.getText(By.xpath("//p[normalize-space(text())='10']")).trim();
		String expected = "Records: 10";
 
		if (actualText.equals(expected)) {
		    Assert.assertTrue(true,"10 records are there");
		} else {
		    Assert.fail("Text not matched. Actual:"+actualText);
		}
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='highlight_off']/ancestor::button")));
		HelperClass.safeClick(By.xpath("//mat-icon[normalize-space()='highlight_off']/ancestor::button"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-select[@panelclass='pagination']")));
			HelperClass.safeClick(By.xpath("//mat-select[@panelclass='pagination']"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option/span[normalize-space()='10']")));
			HelperClass.safeClick(By.xpath("//mat-option/span[normalize-space()='20']"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/thead/tr/th/div/mat-checkbox")));
			HelperClass.safeClick(By.xpath("//table/thead/tr/th/div/mat-checkbox"));
		
		String actualText1 = HelperClass.getText(By.xpath("//p[normalize-space(text())='20']")).trim();
		String expected1 = "Records: 20";
 
		if (actualText1.equals(expected1)) {
		    Assert.assertTrue(true,"20 records are there");
		} else {
		    Assert.fail("Text not matched. Actual:"+actualText);
		}
		
		
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='highlight_off']/ancestor::button")));
			HelperClass.safeClick(By.xpath("//mat-icon[normalize-space()='highlight_off']/ancestor::button"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-select[@panelclass='pagination']")));
			HelperClass.safeClick(By.xpath("//mat-select[@panelclass='pagination']"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option/span[normalize-space()='10']")));
			HelperClass.safeClick(By.xpath("//mat-option/span[normalize-space()='100']"));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/thead/tr/th/div/mat-checkbox")));
			HelperClass.safeClick(By.xpath("//table/thead/tr/th/div/mat-checkbox"));
		
		
		String actualText2 = HelperClass.getText(By.xpath("//p[normalize-space(text())='10']")).trim();
		String expected2 = "Records: 100";
 
		if (actualText2.equals(expected2)) {
		    Assert.assertTrue(true,"100 records are there");
		} else {
		    Assert.fail("Text not matched. Actual:"+actualText);
		}
		
		}
	
	
	
	public void Clickoneachpagenumber() throws Exception {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='2']//parent::button")));
		HelperClass.safeClick(By.xpath("//span[normalize-space()='2']//parent::button"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='3']//parent::button")));
		HelperClass.safeClick(By.xpath("//span[normalize-space()='3']//parent::button"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='4']//parent::button")));
		HelperClass.safeClick(By.xpath("//span[normalize-space()='4']//parent::button"));
	}
	
	public void verifyprevioudbuttonisdisabledwheneverthefirstpagenumberishighlighted() {
		
		WebElement previousButton = HelperClass.getDriver().findElement(
			    By.xpath("//button[normalize-space(@class)='mat-focus-indicator paginator-arrow paginator-previous mat-button mat-button-base previous-disabled']")
			);
 
			String classValue = previousButton.getAttribute("class");
			System.out.println(classValue);
			if (classValue.contains("disabled") || classValue.contains("next-disabled")) {
			    Assert.assertTrue(true,"previous button is in disabled state");
			} else {
			    Assert.fail("previous button is in enabled state");
			}
		
		
	}
	
	public void verifynextbuttonisdisabledwheneverthelastpagenumberishighlighted() throws Exception {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-select[@panelclass='pagination']")));
		HelperClass.safeClick(By.xpath("//mat-select[@panelclass='pagination']"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option/span[normalize-space()='100']")));
		HelperClass.safeClick(By.xpath("//mat-option/span[normalize-space()='100']"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='5']//parent::button")));
		HelperClass.safeClick(By.xpath("//span[normalize-space()='5']//parent::button"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(@class, 'paginator-next')]")));
		WebElement nextButton = HelperClass.getDriver().findElement(
			    By.xpath("//button[contains(@class, 'paginator-next')]")
			);
 
			String classValue = nextButton.getAttribute("class");
			System.out.println(classValue);
			if (classValue.contains("disabled") || classValue.contains("next-disabled")) {
			    Assert.assertTrue(true,"Next button is in disabled state");
			} else {
			    Assert.fail("Next button is in enabled state");
			}
 
 
		
	}
		
	public void clickongotoTFandchangethepage() throws Exception {
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		 HelperClass.waitUntilVisible(HelperClass.getWait(), banklocators.gotoTF);
		 HelperClass.clickUsingJS( banklocators.gotoTF);
		
		wait.until(ExpectedConditions.visibilityOf(banklocators.gotoTF));
		 banklocators.gotoTF.clear();
		 banklocators.gotoTF.sendKeys("2"+Keys.ENTER);
		// banklocators.gotoTF.sendKeys(Keys.ENTER);
		
		 wait.until(ExpectedConditions.visibilityOf(banklocators.gotoTF));
		 banklocators.gotoTF.clear();
		 banklocators.gotoTF.sendKeys("3"+Keys.ENTER);
		 //banklocators.gotoTF.sendKeys(Keys.ENTER);
		
		 wait.until(ExpectedConditions.visibilityOf(banklocators.gotoTF));
		 banklocators.gotoTF.clear();
		 banklocators.gotoTF.sendKeys("4"+Keys.ENTER);
		 //banklocators.gotoTF.sendKeys(Keys.ENTER);
		
	}
	
	public void gotosettingsandclickonbusiness() throws Exception {
		
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='settings_outline']/ancestor::a")));
		HelperClass.safeClick(By.xpath("//mat-icon[normalize-space()='settings_outline']/ancestor::a"));
		
		 banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space(text())='My Business']")));
		 HelperClass.safeClick(By.xpath("//button[normalize-space(text())='My Business']"));
		
	}
	
	public void Comparethebankaccountsinbanktabandbussinesstab() throws Exception {
		HelperClass.scrollToElement(By.xpath("//p[normalize-space()='Bank Details']"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Bank Details']")));
		
		WebElement businessbankfield1 = HelperClass.getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[normalize-space(@formcontrolname)='accountName'])[1]")));
        String transactionaccountbusiness = businessbankfield1.getAttribute("value").trim();
        System.out.println("Transaction account captured: " + transactionaccountbusiness);
        
        WebElement businessbankfield2 = HelperClass.getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[normalize-space(@formcontrolname)='accountName'])[2]")));
        String sbibusiness = businessbankfield2.getAttribute("value").trim();
        System.out.println("sbi captured: " + transactionaccountbusiness);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Bank']/ancestor::a")));
        HelperClass.clickUsingJS( By.xpath("//span[text()='Bank']/ancestor::a"));
        HelperClass.sleep1(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[text()='keyboard_arrow_right' and @data-mat-icon-type='font']")));
        HelperClass.clickUsingJS( By.xpath("//mat-icon[text()='keyboard_arrow_right' and @data-mat-icon-type='font']"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@title='TRANSACTION ACCOUNT 1 (0000)']")));
        String actualText1 = HelperClass.getText(By.xpath("//span[@title='TRANSACTION ACCOUNT 1 (0000)']")).trim();
        String expected1 = transactionaccountbusiness;
 
        if (actualText1.contains(expected1)) {
        	 Assert.assertTrue(true,"'Transaction account1' matched");
        } else {
	    Assert.fail("Transaction account1. Actual:"+ actualText1);
        }
        
        String actualText2 = HelperClass.getText(By.xpath("//span[@title='sbi (3257)']")).trim();
        String expected2 = sbibusiness;
 
        if (actualText2.contains(expected2)) {
        	 Assert.assertTrue(true,"'sbi bank account' matched");
        } else {
	    Assert.fail("sbi account. not matched Actual:"+ actualText2);
        }
 
		
	}
	
	public void clickonrefreshaccount() throws Exception {
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		 HelperClass.waitUntilVisible(HelperClass.getWait(), banklocators.refreshaccount);
		 HelperClass.clickUsingJS( banklocators.refreshaccount);
	}
	
	public void verifyheaders() throws Exception {
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'top-list')]")));
		String actualText = HelperClass.getText(By.xpath("//div[normalize-space(text())='Money In :']")).trim();
		String expected = "Money In";
 
		if (actualText.contains(expected)) {
		    Assert.assertTrue(true,"'money in' header is there");
		} else {
		    Assert.fail("Money in header is not there. Actual:"+ actualText);
		}
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'top-list')]")));
		String actualText1 = HelperClass.getText(By.xpath("//div[normalize-space(text())='Money Out :']")).trim();
		String expected1 = "Money Out";
 
		if (actualText1.contains(expected1)) {
		    Assert.assertTrue(true,"'Money out' header is there");
		} else {
		    Assert.fail("Money out header is not there. Actual:"+ actualText1);
		}
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'top-list')]")));
		String actualText2 = HelperClass.getText(By.xpath("//div[normalize-space(text())='Bank Balance :']")).trim();
		String expected2 = "Bank Balance";
 
		if (actualText2.contains(expected2)) {
		    Assert.assertTrue(true,"'Bank Balance' header is there");
		} else {
		    Assert.fail("Bank Balance header is not there. Actual:"+ actualText2);
		}
	
	}
	
	public void Clickoncheckboxforidandexporttoexcel() throws Exception {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@aria-describedby='Bankfeed Table']/tbody")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/thead/tr/th/div/mat-checkbox")));
		HelperClass.safeClick(By.xpath("//table/thead/tr/th/div/mat-checkbox"));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Excel']/ancestor::button")));
		HelperClass.safeClick(By.xpath("//p[normalize-space()='Excel']/ancestor::button"));
		
	}
	
	public void Clickoncheckboxforidandexporttocsv() throws Exception {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='CSV']/ancestor::button")));
		HelperClass.safeClick(By.xpath("//p[normalize-space()='CSV']/ancestor::button"));	
	}
	
	public void Clickoncheckboxforidandexporttopdf() throws Exception {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()='PDF']/ancestor::button")));
		HelperClass.safeClick(By.xpath("//p[normalize-space()='PDF']/ancestor::button"));
		
	}
	
	public void entertextinsearchtextfieldandverify() throws Exception {
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='search']/ancestor::a")));
		 HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='search']/ancestor::a"));
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search']/ancestor::mat-form-field[contains(@class,'mini')]")));
		 HelperClass.safeSendKeys(By.xpath("(//input[@placeholder='Search'])[1]"), "transac");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@title='TRANSACTION ACCOUNT 1 (0000)']")));
		 String actualText = HelperClass.getText(By.xpath("//span[@title='TRANSACTION ACCOUNT 1 (0000)']")).trim();
			String expected = "TRANSAC";
	
			if (actualText.contains(expected)) {
			    Assert.assertTrue(true,"Found the bank");
			} else {
			    Assert.fail("Text not matched. Actual:"+ actualText);
			}
	}
	
	public void Clickoncrossmarkinsearchtextfieldandverifythedataiscleared() throws Exception {
		banklocators=PageFactory.initElements(HelperClass.getDriver(), Capium365_BankTab_Locators.class);
		 HelperClass.waitUntilVisible(HelperClass.getWait(), banklocators.searchiconinexpandarrow);
		 HelperClass.clickUsingJS( banklocators.searchiconinexpandarrow);
		 wait.until(ExpectedConditions.visibilityOf(banklocators.searchTFinexpandarrow));
		 banklocators.searchTFinexpandarrow.click();
		 wait.until(ExpectedConditions.visibilityOf(banklocators.searchTFinexpandarrow));
		 banklocators.searchTFinexpandarrow.sendKeys("transac");
		
		 String fieldValue = banklocators.searchTFinexpandarrow.getAttribute("value");
		    if (fieldValue.isEmpty()) {
		        Assert.assertTrue(true,"Search field is empty after clearing.");
		    } else {
		        Assert.fail("Search field is NOT empty. Value:"+ fieldValue);
		    }
		}
	
	public void Clickoncheckboxandclcikoncrossmark() throws Exception {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@aria-describedby='Bankfeed Table']/tbody")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/thead/tr/th/div/mat-checkbox")));
		HelperClass.safeClick(By.xpath("//table/thead/tr/th/div/mat-checkbox"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='highlight_off']/ancestor::button")));
		HelperClass.safeClick(By.xpath("//mat-icon[normalize-space()='highlight_off']/ancestor::button"));
	}
	
	public void ClickonBankRulesMenu() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='assured_workload']"));
		Thread.sleep(3000);
	}
	
	public void ValidateBankRulesMainGrid() throws Throwable {
		Thread.sleep(2000);
		String actualRuletext = HelperClass.getText(By.xpath("(//span[normalize-space()='Create Rule'])[1]"));
		String expectedRuleText = "Create Rule";

		if (actualRuletext.equals(expectedRuleText)) {
			
			Assert.assertTrue(true,"Rules Main Grid Is Displying");
		} else {
			 Assert.fail("Rules Main Grid Is not Displying. Found:"+ actualRuletext);
		}
	}
	
	public void ClickonCreateRule() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Create Rule'])[1]"));
	}
	
	public void EnterAllMandatoryDetails() throws Throwable {
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//div[normalize-space()='TRANSACTION ACCOUNT 1 (0000)']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));
		Thread.sleep(2000);
		banklocators.RuleNameTextBox.sendKeys("AutomationruleMatching");
		Thread.sleep(4000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"//ng-select[@formcontrolname='field']", "Amount");
		
		Thread.sleep(2000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"//ng-select[@formcontrolname='condition']", "equals");
		Thread.sleep(2000);
		banklocators.RuleValueBox.clear();
		Thread.sleep(2000);
		banklocators.RuleValueBox.sendKeys("70");
		Thread.sleep(2000);
		banklocators.RuleDescription.sendKeys("des-1");
		Thread.sleep(2000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"(//ng-select[@formcontrolname='accountId'])[1]", "1000-Sales");
		Thread.sleep(2000);
		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(),
				"(//ng-select[@formcontrolname='taxId'])[1]", "Exempt(0.00%)");
		Thread.sleep(2000);
		banklocators.RuleAmount.sendKeys("70");
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='delete_outline'])[2]"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
		
		
	}
	
	public void ValidateRuleSuccessMessage() {
		String ActualRuleSuccessMessage = HelperClass
   	            .getText(By.xpath("(//div[normalize-space()='AutomationruleMatching'])[1]"));
   	        String ExpectedRuleSuccessMessage = "AutomationruleMatching";
   	        if (ActualRuleSuccessMessage.equals(ExpectedRuleSuccessMessage)) {
   	         Assert.assertTrue(true,"Rule is Created");
   	        } else {
   	         Assert.fail("Rule is not Created");
   	        }
	}
	
	public void ClickonMoneyOutRuleMenu() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//p[normalize-space()='Money Out Rules']"));
	}
	
	public void ValidateMoneyoutRulesMainGrid() {
		String ActualMoneyOutRules = HelperClass
   	            .getText(By.xpath("//mat-header-cell[normalize-space()='Money Out Rules']"));
   	        String ExpectedMoneyOutRules= "Money Out Rules";
   	        if (ActualMoneyOutRules.equals(ExpectedMoneyOutRules)) {
   	         Assert.assertTrue(true,"MoneyOutRules main Grid Is Displying");
   	        } else {
   	         Assert.fail("MOneyOutRules Main Grid Is Not Displying");
   	        }
	}
	
	public void EnterAllMandatoryDrtailsForMoneyOutRules() throws Throwable {
	    WebDriver driver = HelperClass.getDriver();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    // 1. Select Transaction Account
	    HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));
	    WebElement accountOption = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[normalize-space()='TRANSACTION ACCOUNT 1 (0000)']")
	    ));
	    accountOption.click();

	    // Close the dropdown
	    HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));

	    // 2. Enter Rule Name
	    wait.until(ExpectedConditions.visibilityOf(banklocators.RuleNameTextBox))
	        .sendKeys("MoneyOutRulesMatching");

	    // 3. Select Field = Amount
	    HelperClass.selectFromCustomDropdown(driver,
	        "//ng-select[@formcontrolname='field']", "Amount");

	    // 4. Select Condition = equals
	    HelperClass.selectFromCustomDropdown(driver,
	        "//ng-select[@formcontrolname='condition']", "equals");

	    // 5. Enter Rule Value
	    wait.until(ExpectedConditions.visibilityOf(banklocators.RuleValueBox)).clear();
	    banklocators.RuleValueBox.sendKeys("70");

	    // 6. Enter Rule Description
	    banklocators.RuleDescription.sendKeys("des-1");

	    // 7. Select Account Name
	    HelperClass.selectFromCustomDropdown(driver,
	        "(//ng-select[@formcontrolname='accountId'])[1]",
	        "4170-Computer Equipment Leased - Cost b/fwd");

	    // 8. Select Tax Id
	    HelperClass.selectFromCustomDropdown(driver,
	        "(//ng-select[@formcontrolname='taxId'])[1]",
	        "Exempt(0.00%)");

	    // 9. Enter Rule Amount
	    banklocators.RuleAmount.sendKeys("70");

	    // 10. Delete Icon click
	    HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='delete_outline'])[2]"));

	    // 11. Save and Exit
	    WebElement saveAndExit = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//span[normalize-space()='Save and Exit']")
	    ));
	    saveAndExit.click();
	    Thread.sleep(20000);
	}

	
	public void ValidateMoneyOutRuleisCreatedornot() {
		String ActualMoneyOutRulesText = HelperClass
   	            .getText(By.xpath("//mat-header-cell[normalize-space()='MoneyOutRulesMatching']"));
   	        String ExpectedMoneyOutRulesText= "MoneyOutRulesMatching";
   	        if (ActualMoneyOutRulesText.equals(ExpectedMoneyOutRulesText)) {
   	         Assert.assertTrue(true,"Rule is Created");
   	        } else {
      	         Assert.fail("Rules is Not Created.");

   	        }
	}
	
	public void SearchRules() throws Throwable {
		Thread.sleep(2000);
		banklocators.SearchBar.sendKeys("AutomationruleMatching");
	}
	
	public void SearchMoneyOutRule() throws Throwable {
		Thread.sleep(2000);
		banklocators.SearchBar.sendKeys("MoneyOutRulesMatching");
	}
	
	public void ValdiateSearchRule() throws Throwable {
		Thread.sleep(2000);
		String ActualSeaechData = HelperClass
   	            .getText(By.xpath("(//div[normalize-space()='AutomationruleMatching'])[1]"));
   	        String ExpectedSearchdata= "AutomationruleMatching";
   	        if (ActualSeaechData.equals(ExpectedSearchdata)) {
      	         Assert.assertTrue(true,"Rule is Displying");

   	        } else {
   	         Assert.fail("Rules is Not Dispalying.");
   	        }
	}
	
	public void SelectRuleStatusDropdownandVerify() throws Throwable {
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//mat-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Active");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//mat-table/mat-row/mat-cell//div/span[normalize-space()='Active']",
				"Active");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//mat-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Archived");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//mat-table/mat-row/mat-cell//div/span[normalize-space()='Archived']",
				"Archived");	
	}
	
	public void ClickonDateDropdownforRulesGrid() throws Throwable {
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "All Time");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "This Week");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Last Week");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "This Month");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Last Month");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "This Quarter");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Last Quarter");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "This Year");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Last Year");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Custom");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "This Financial Year");
		Thread.sleep(2000);
	}
	
	public void MousehverandEdittheRule() throws Throwable {
		
	    	Thread .sleep(10000);
	    	HelperClass.hoverOverElement(By.xpath("(//mat-table/mat-row)[2]"));
	    	HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='edit'])[2]"));
	    }
	
	public void MousehoverandDeleteRule() throws Throwable {
		Thread.sleep(2000);
		HelperClass.hoverOverElement(By.xpath("(//mat-table/mat-row)[2]"));
		HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='delete_outline'])[2]"));
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Yes']"));
		Thread.sleep(3000);
	}
		
	public void ValidateSuccessMessage() {
		String ActualDeleteSuccessMessaged = HelperClass
	            .getText(By.xpath("//p[normalize-space(text())='The record has been deleted successfully."));
	        String ExpectedDeleteAddNewClientPaged = "The record has been deleted successfully.";
	        if (ActualDeleteSuccessMessaged.equals(ExpectedDeleteAddNewClientPaged)) {
	            Assert.assertTrue(true,"Delete Success Message is Displaying");
	        } else {
	            Assert.fail("Delete Succes Message is not Displaying");
	        }   
	}
	
	public void ValidateEditRulePage() throws Throwable {
		Thread.sleep(2000);
		String ActualEditRulePage = HelperClass
   	            .getText(By.xpath("//span[normalize-space()='Edit Rule']"));
   	        String ExpectedEditRulePage= "Edit Rule";
   	        if (ActualEditRulePage.equals(ExpectedEditRulePage)) {
   	         Assert.assertTrue(true,"Edit Rule Page is Displying");
   	        } else {
   	         Assert.fail("Edit Rule Page is Not Displying");
   	        }
	}
	
	public void MousehoverandArchiveRule() throws Throwable {
		Thread.sleep(2000);
		HelperClass.hoverOverElement(By.xpath("(//mat-table/mat-row)[2]"));
		HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='archive'])[2]"));
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Yes']"));
		Thread.sleep(3000);
	}
	
	public void MousehoverandClickonUnarchivebutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.hoverOverElement(By.xpath("(//mat-table/mat-row)[2]"));
		HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='unarchive']"));
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Yes']"));
		Thread.sleep(3000);
	}
	
	public void MousehoverandClickonQueryTransaction() throws Throwable {
		Thread.sleep(2000);
		HelperClass.hoverOverElement(By.xpath("//tbody//tr[2]"));
		HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='more_vert'])[3]"));
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Query Transaction'])[1]"));
	}
	
	public void validatequeryPage() throws Throwable {
		Thread.sleep(2000);
		String ActualQueryTab = HelperClass
   	            .getText(By.xpath("//p[normalize-space()='Query']"));
   	        String ExpectedQuerytab= "Query";
   	        if (ActualQueryTab.equals(ExpectedQuerytab)) {
   	         Assert.assertTrue(true,"Query tab is Displying");
   	        } else {
   	         Assert.fail("Query tab is Not Displying");
   	        }
	}
	
	public void ValidateArchiveSuccessMessage() throws Throwable {
		Thread.sleep(2000);
		String ActualArchiveMessage = HelperClass
	            .getText(By.xpath("//p[normalize-space(text())='The record has been archived successfully."));
	        String ExpectedArciveMessage = "The record has been archived successfully.";
	        if (ActualArchiveMessage.equals(ExpectedArciveMessage)) {
	   	         Assert.assertTrue(true,"Record Archived SuccessFully");
	        } else {
	   	         Assert.fail("Record not Archived");

	        }  
	}
	
	public void ValidateRestoreSuccessMessage() throws Throwable {
		Thread.sleep(2000);
		String ActualRestoreMessage = HelperClass
	            .getText(By.xpath("//p[normalize-space(text())='The record has been restored successfully."));
	        String ExpectedRestoreMessage = "The record has been restored successfully.";
	        if (ActualRestoreMessage.equals(ExpectedRestoreMessage)) {
	            Assert.assertTrue(true,"Record Restore SuccessFully");
	        } else {
	            Assert.fail("Record not Restore");
	        } 
	}
	
	public void ClickonCopyFooterButton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='content_copy']"));
	}
	
	public void ValidateCopySuccessMessage() throws Throwable {
		Thread.sleep(2000);
		String ActualCopyMessage = HelperClass
	            .getText(By.xpath("//p[normalize-space(text())='The record has been copied successfully."));
	        String ExpectedCopyMessage = "The record has been copied successfully.";
	        if (ActualCopyMessage.equals(ExpectedCopyMessage)) {
	            Assert.assertTrue(true,"Copied SuccessFully");

	        } else {
	            Assert.fail("Rule is not Copied");
	        } 
	}
	
	public void ClickonFooterDeletebutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//p[normalize-space()='Delete']"));
	}
	
	public void ClikonFooterExcelbutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//p[normalize-space()='Excel']"));
	}
	
	public void ClickonFooterCsvButton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//p[normalize-space()='CSV']"));
	}
	
	public void ClickonFooterPdfbutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//p[normalize-space()='PDF']"));
	}
	
	public void ClickonFooterArchivebutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//p[normalize-space()='Archive']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Yes']"));
		Thread.sleep(3000);
	}
	
	public void ClickonFooterRestorebutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//p[normalize-space()='Restore']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Yes']"));
	}
	
	public void Clickonbankrulecheckbox() throws Throwable {
	  Thread.sleep(2000);
//	    HelperClass.clickUsingJS(By.xpath("//mat-row[2]//mat-checkbox//input"));
	  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-table//mat-row[2]/mat-cell/div/mat-checkbox")));
	    WebElement web= driver.findElement(By.xpath("//mat-table//mat-row[2]/mat-cell/div/mat-checkbox"));
	    //HelperClass.clickWithRetry(web, driver, wait);
	    web.click();
	}
	
	public void ClickonSearchbarandSearch() throws Throwable {
		Thread.sleep(3000);
		banklocators.BankMainGridSearchBar.sendKeys("T1465");
		Thread.sleep(4000);
		
	}
	
    
	public void SelectId() throws Throwable {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Wait until the checkbox is visible
	    WebElement checkbox = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//table/thead/tr/th/div/mat-checkbox/div")));

	    // Wait until it is clickable
	    wait.until(ExpectedConditions.elementToBeClickable(checkbox));

	    // Optional: Scroll to checkbox to ensure visibility
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);

	    // Try click
	    try {
	        checkbox.click();
	    } catch (ElementClickInterceptedException e) {
	        // If normal click fails, use JS click
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
	    }

	    // Click Create Journal button
	    WebElement createJournalBtn = wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//p[normalize-space()='Create Journal']")));
	    createJournalBtn.click();
	    Thread.sleep(2000);
	}



	
//	public void Createjournal() throws Throwable {
//		Thread.sleep(3000);
//		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
//				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[8]", "1000-Sales");
//		Thread.sleep(2000);
//		banklocators.AddJournalDescription.sendKeys("Des-1");
//		Thread.sleep(2000);
//	}
	public void Createjournal() throws Throwable {
	    WebDriver driver = HelperClass.getDriver();

	    // ✅ Scroll into view and click dropdown
	    WebElement dropdown = driver.findElement(By.xpath("(//ng-select[normalize-space(@panelclass)='myPanelClass'])[8]"));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown);
	    HelperClass.clickUsingJS(dropdown);   // if you have clickUsingJS method
	    Thread.sleep(2000);

	    // ✅ Select option
	    HelperClass.selectFromStatusDropdown(driver,
	            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[8]", "1000-Sales");
	    Thread.sleep(2000);

	    // ✅ Scroll and send description
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", banklocators.AddJournalDescription);
	    banklocators.AddJournalDescription.sendKeys("Des-1");
	    Thread.sleep(2000);
	}
	
	public void CreateJournalForEditTransaction() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Create Journal'])[1]"));
	}
	
	public void CreatejournalFromEditTrnsactionID() throws Throwable {
		 WebDriver driver = HelperClass.getDriver();

		    //Scroll into view and click dropdown
		    WebElement dropdown = driver.findElement(By.xpath("(//ng-select[normalize-space(@panelclass)='myPanelClass'])[7]"));
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown);
		    HelperClass.clickUsingJS(dropdown);   // if you have clickUsingJS method
		    Thread.sleep(2000);

		    //Select option
		    HelperClass.selectFromStatusDropdown(driver,
		            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[7]", "1000-Sales");
		    Thread.sleep(2000);

		    //Scroll and send description
		    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", banklocators.AddJournalDescription);
		    banklocators.AddJournalDescriptionforCreateJournal.sendKeys("rtg");
		    Thread.sleep(2000);
		    
		    HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Reconcile'])[1]"));
	}

	
	public void ClickonReconcilebutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Reconcile']"));
	}
	
	public void ClickonJournaltab() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Journal'])[1]"));
	}
	
	public void SelectReconcilebuttonandVerify() throws Throwable {
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(driver,
	            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[3]", "Reconciled");
	    Thread.sleep(3000);
	    
	    String ActualReconcileData= HelperClass
	            .getText(By.xpath("//a[normalize-space()='T1465']"));
	        String ExpectedReconcileData= "T1465";
	        if (ActualReconcileData.equals(ExpectedReconcileData)) {
	            Assert.assertTrue(true,"Recociled Transaction is displaying");

	        } else {
	            Assert.fail("Reconciled Transaction is not Displaying");
	        }  
	}
	
	public void VerifyJournalInmainGrid() throws Throwable {
		Thread.sleep(2000);
	    String ActualGridJournal= HelperClass
	            .getText(By.xpath("//span[normalize-space()='Manual']"));
	        String ExpectedGridJournal= "Manual";
	        if (ActualGridJournal.equals(ExpectedGridJournal)) {
	            Assert.assertTrue(true,"Journal  is displaying");
	        } else {
	            Assert.fail("journal is not Displaying");
	        }  
	}
	
	public void SelectReconcileButtonandVerifyForEditTransactionPAge() throws Throwable {
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(driver,
	            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[3]", "Reconciled");
	    Thread.sleep(3000);
	    
	    String ActualReconcileData= HelperClass
	            .getText(By.xpath("//a[normalize-space()='T1656']"));
	        String ExpectedReconcileData= "T1656";
	        if (ActualReconcileData.equals(ExpectedReconcileData)) {
	            Assert.assertTrue(true,"Recociled Transaction is displaying");
	        } else {
	            Assert.fail("Reconciled Transaction is not Displaying");
	        }  
	}
	
	public void ClickonRuleofReconcileTransactions() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='BFJNL090']"));
	}
	
	public void ClickonPublishbutton() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Publish']"));
	}
	
	public void ClickonTaskandJournalMenuinBk() throws Throwable {
		Thread.sleep(3000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Tasks']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='Journals']"));
	}
    
	public void Verifyjournalinbk() throws Throwable {
		Thread.sleep(2000);
		banklocators.Journalstartdate.clear();
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//a[@class='btn btn-azure input-sm']"));
		Thread.sleep(3000);
		String ActualJournaldata= HelperClass
	            .getText(By.xpath("//td[normalize-space()='MR JOHN SMITH']"));
	        String ExpectedJournalData= "T1465";
	        if (ActualJournaldata.equals(ExpectedJournalData)) {
	            Assert.assertTrue(true,"Journal is Displying in Bookkeeping");
	        } else {
	            Assert.fail("Journal is not Displying in Bookkeping");
	        } 
	}
	
	public void ClickonAddJournalfromaingrid() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//a[@title='Create New Journal'])[1]"));
		
	}
	
	public void VerifyAddJournalisDisplyingornot() throws Throwable {
		Thread.sleep(2000);
		String ActualAddJournal= HelperClass
	            .getText(By.xpath("//span[normalize-space()='Add Journal']"));
	        String ExpectedAddJournal= "Add Journal";
	        if (ActualAddJournal.equals(ExpectedAddJournal)) {
	            Assert.assertTrue(true,"Add Jounrla Page is Displying");
	        } else {
	            Assert.fail("Add Journal Page is Not Displying");
	        } 
	}
	
	public void ClickonAddRuleFromMainGrid() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//a[@title='Add Rule'])[1]"));
	}
	
	public void VerifyCreateRulePageShouldDisplay() throws Throwable {
		Thread.sleep(2000);
		String ActualCreateRule= HelperClass
	            .getText(By.xpath("//span[normalize-space()='Create Rule']"));
	        String ExpectedCreateRule= "Create Rule";
	        if (ActualCreateRule.equals(ExpectedCreateRule)) {
	            Assert.assertTrue(true,"Create Rule is Displying");
	        } else {
	            Assert.fail("Create Rule Page is Not Displying");

	        } 
	}
	
	public void CLickonSearchbarandsearchforuploadreceipt() throws Throwable {
		Thread.sleep(3000);
		banklocators.BankMainGridSearchBar.sendKeys("T1601");
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='T1601']"));
		Thread.sleep(2000);
	}
	
	public void ClickonSearchbarandSearchforUplaodInvoice() throws Throwable {
		Thread.sleep(2000);
		banklocators.BankMainGridSearchBar.sendKeys("T1686");
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='T1686']"));
	}
	
	public void ClickonSearchbarandSearchforCreateJournal() throws Throwable {
		Thread.sleep(2000);
		banklocators.BankMainGridSearchBar.sendKeys("T1656");
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='T1656']"));
	}
	public void UploadreceiptFromMatchTab() throws Throwable {
		HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Upload Receipts'])[1]"));
		Thread.sleep(3000);

			Robot robot = new Robot();

			StringSelection selection = new StringSelection(filePath);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);

			Thread.sleep(500);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
	
	public void UploadInvoiceFromMatchTab() throws Throwable {
		HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Upload Invoices'])[1]"));
		Thread.sleep(3000);

			Robot robot = new Robot();

			StringSelection selection = new StringSelection(filePath);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);

			Thread.sleep(500);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
	
	
	public void ClickonuploadreceiptLink() {
		 try {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		        By us001Link = By.xpath("//a[normalize-space()='US-001']");

		        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(us001Link));
		        link.click();

		        System.out.println("Clicked on US-001 link successfully.");
		    } catch (TimeoutException e) {
		        System.out.println("Timeout: US-001 link not clickable within 20 seconds.");
		        e.printStackTrace();
		    } catch (Exception e) {
		        System.out.println("Exception while clicking on US-001 link: " + e.getMessage());
		        e.printStackTrace();
		    }
	}
	
	public void EnterTotalNetbeforeDiscount() throws Throwable {
		Thread.sleep(2000);
		banklocators.TotalNet.clear();
		Thread.sleep(2000);
		banklocators.TotalNet.sendKeys("20");
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
	}
	
	public void EnterTotalNetBeforediacountforInvoice() throws Throwable {
		Thread.sleep(2000);
		banklocators.TotalNet.clear();
		Thread.sleep(2000);
		banklocators.TotalNet.sendKeys("0.89");
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
	}
	
	public void ValidateMatchTransactionForInvoice() {
		String ActualMatchMessageforinvoice= HelperClass
	            .getText(By.xpath("//span[normalize-space()='The total of selected invoices matches the amount in the bank transaction']"));
	        String ExpectedMatchMessageForInvoice= "The total of selected invoices matches the amount in the bank transaction";
	        if (ActualMatchMessageforinvoice.equals(ExpectedMatchMessageForInvoice)) {
		        Assert.assertTrue(true,"Match Invoice  is Displying");
	        } else {
	            Assert.fail("Match invoice is Not Displying");

	        } 
	}
	
	
	public void ValidateMatchTransaction() throws Throwable {
		Thread.sleep(2000);
		String ActualMatchMessage= HelperClass
	            .getText(By.xpath("//span[normalize-space()='The total of selected receipts matches the amount in the bank transaction']"));
	        String ExpectedMatchMessage= "The total of selected receipts matches the amount in the bank transaction";
	        if (ActualMatchMessage.equals(ExpectedMatchMessage)) {
	            Assert.assertTrue(true,"Match receipt  is Displying");  
	        } else {
	            Assert.fail("Match receipt is Not Displying");

	        } 
	}
	}
	
    
	

 
 
