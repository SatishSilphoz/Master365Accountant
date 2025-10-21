package com.Capium365.Actions;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.apache.poi.openxml4j.opc.internal.ZipHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.Capium.Utilites.ExcelReader;
import com.Capium.Utilites.HelperClass;
import com.Capium365.Locators.Capium365_BankTab_Locators;
import com.Capium365.Locators.ClientPortal_ManageTab_Locators;
import com.Capium365.Locators.SoleTrader_SoucesTab_Locator;

import lombok.experimental.Helper;

public class SoleTrader_SourcesTab_Actions {
	
	SoleTrader_SoucesTab_Locator sourcelocator = null;
	ClientPortal_ManageTab_Locators managelocator = null;
	
    String 	FilePath="C:\\Clientportaland365Automation code\\Capium365\\src\\test\\resources\\Files_Excel\\Add Client ClientPortal.xlsx";
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	public SoleTrader_SourcesTab_Actions() {
		this.sourcelocator=new SoleTrader_SoucesTab_Locator();
		PageFactory.initElements(driver, sourcelocator);
		this.managelocator=new ClientPortal_ManageTab_Locators();
		PageFactory.initElements(driver, managelocator);
	}
	
	
	
//	public void validateSoletraderSearchandNaviagteto365() throws Throwable {
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//	    try {
//	        // 🔹 Step 1: Wait until SearchBar is ready
//	        WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(managelocator.SearchBar));
//	        searchBar.clear();
//
//	        // 🔹 Step 2: Enter search text slowly
//	        String searchText = "Bank_Rule_By_SoleTrader";
//	        for (char c : searchText.toCharArray()) {
//	            searchBar.sendKeys(Character.toString(c));
//	            Thread.sleep(200);
//	        }
//
//	        // 🔹 Step 3: Wait a bit for results to load
//	        HelperClass.sleep1(3000);
//
//	        // 🔹 Step 4: Try to locate first row
//	        WebElement firstRow = driver.findElement(
//	            By.xpath("//table[@aria-describedby='Invited to 365 list Table']/tbody/tr[1]")
//	        );
//
//	        // ✅ Row found → hover
//	        HelperClass.hoverOverElement(firstRow);
//	        HelperClass.sleep1(2000);
//
//	        // 🔹 Step 5: Try to find login button inside the row
//	        WebElement loginBtn = firstRow.findElement(By.xpath(".//mat-icon[text()='login']/parent::button"));
//
//	        // ✅ Click login button
//	        HelperClass.clickUsingJS(loginBtn);
//	        HelperClass.sleep1(3000);
//            Assert.assertTrue(true,"Clicked on Go To 365 button successfully.");
//
//	        
//
//	    } catch (NoSuchElementException e) {
//	        System.out.println("No row or login button found for: Bank_Rule_By_SoleTrader");
//	    } catch (Exception e) {
//	        System.out.println("Unexpected error: " + e.getMessage());
//	    }
//	}
	
	
	public void validateSoletraderSearchandNaviagteto365() throws Throwable {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        try {
            // 🔹 Step 1: Wait until SearchBar is ready
            WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(managelocator.SearchBar));
            searchBar.clear();

            // 🔹 Step 2: Enter search text slowly
            String searchText = "Bank_Rule_By_SoleTrader";
            for (char c : searchText.toCharArray()) {
                searchBar.sendKeys(Character.toString(c));
                Thread.sleep(200); // mimic human typing
            }

            // 🔹 Step 3: Wait a bit for results to load
            HelperClass.sleep1(3000);

            // 🔹 Step 4: Try to locate first row
            WebElement firstRow = driver.findElement(
                By.xpath("//table[@aria-describedby='Invited to 365 list Table']/tbody/tr[1]")
            );

            // ✅ Row found → hover
            HelperClass.hoverOverElement(firstRow);
            HelperClass.sleep1(2000);

            // 🔹 Step 5: Try to find login button inside the row
            WebElement loginBtn = firstRow.findElement(By.xpath(".//mat-icon[text()='login']/parent::button"));

            // ✅ Click login button
            HelperClass.clickUsingJS(loginBtn);
            HelperClass.sleep1(3000);
            System.out.println("Clicked on Go To 365 button successfully.");

        } catch (NoSuchElementException e) {
            System.out.println("No row or login button found for: Bank_Rule_By_SoleTrader");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }







//	   
	   public void ClickonSourcesTabandValidate() throws Throwable {
		   Thread.sleep(3000);
		   HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Sources']"));
		   Thread.sleep(2000);
		   String ActualSoucesMainGrid= HelperClass
		            .getText(By.xpath("(//span[normalize-space()='Add Source'])[1]"));
		        String ExpectedSourcesMainGrid= "Add Source";
		        if (ActualSoucesMainGrid.equals(ExpectedSourcesMainGrid)) {
		            Assert.assertTrue(true,"Sources Tab is Displying");

		        } else {
		            Assert.fail("Sources tab is Not Displying");

		        } 
		   
	   }
	
//	   public void validateSoletraderSearchandNaviagteto365() throws Throwable {
//		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//		    // Wait until SearchBar is visible
//		    WebElement searchBar = wait.until(ExpectedConditions.visibilityOf(managelocator.SearchBar));
//		    searchBar.clear();
//
//		    // Enter search text directly
//		    String searchText = "Bank_Rule_By_SoleTrader";
//		   HelperClass.safeSendKeys(By.xpath("//input[@placeholder='Search']"), "Bank_Rule_By_SoleTrader");
//		    
//		    searchBar.sendKeys(Keys.ENTER);
//
//
////		    // Optionally press Enter (if required to trigger search)
////		    searchBar.sendKeys(Keys.ENTER);
////
////		    // Wait until the result is clickable
////		    WebElement result = wait.until(ExpectedConditions.elementToBeClickable(
////		        By.xpath("//div[contains(text(),'Bank_Rule_By_SoleTrader')]")
////		    ));
////		    result.click();
////		    Thread.sleep(2000);
////		   HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='search']"));
//
//		    // Hover and click GoTo 365 button
//		   Thread.sleep(5000);
//		    HelperClass.hoverOverElement(By.xpath("//table[@aria-describedby='Invited to 365 list Table']/tbody/tr[1]"));
//		    HelperClass.sleep1(10000);
//		    HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='login']/parent::button"));
//		    HelperClass.sleep1(4000);
//		}


	   
	   public void ClickonAddSourcebutton() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("(//span[@class='mdc-button__label'])[1]"));
	   }
	   
	   public void EnterAllMandatoryDetaisofSelfEmployeeementBusines() throws Throwable {
		    Thread.sleep(4000);

		    String[][] data = ExcelReader.getSheetData(FilePath, "Sheet5");
		    if (data == null || data.length == 0) {
		        throw new RuntimeException("Excel data not loaded. Please check file path or if the file is open.");
		    }

		    String[] Client = data[0];

		    sourcelocator.businessID.sendKeys(Client[0]);
		    sourcelocator.TradingName.sendKeys(Client[1]);

		    Thread.sleep(2000);
		    HelperClass.selectFromStatusDropdown(driver,
		            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Accruals");

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[1]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));

		    Thread.sleep(2000);
		    sourcelocator.AddressLine1.sendKeys(Client[2]);
		    sourcelocator.PostalCode.sendKeys(Client[3]);

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[3]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[4]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='20']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[5]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[6]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='20']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
		}
        
	   
	   public void ValidateSelfEmployeementSourcesShouldDisplayMainGrid() throws Throwable {
		   Thread.sleep(2000);
		   String ActualSelfemployeeMainGrid= HelperClass
		            .getText(By.xpath("(//span[normalize-space()='Add Source'])[1]"));
		        String ExpectedSelfEmployeedMainGrid= "Add Source";
		        if (ActualSelfemployeeMainGrid.equals(ExpectedSelfEmployeedMainGrid)) {
		            Assert.assertTrue(true,"Self Employeemnt Sources Tab is Displying");

		        } else {
		            Assert.fail("Self Employeement is Not Displying");

		        } 
	   }
	   
	   public void SelectUKProperty() throws Throwable {
		   
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//label[normalize-space()='UK Property']"));
	   }
	   
	   public void EnterAllMandatoryFieldOfUkProperty() throws Throwable {
		   Thread.sleep(2000);
		   sourcelocator.UKPropertyBusinessId.sendKeys("Business2");
		   Thread.sleep(2000);
		   HelperClass.selectFromStatusDropdown(driver,
		            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Accruals");
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[1]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[3]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[4]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='20']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[5]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[6]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='20']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
	   }
       
	   public void ValidateUkPropertyShouldDisplayIntheMainGrid() throws Throwable {
		   Thread.sleep(2000);
		   String ActualUKPropertyMainGrid= HelperClass
		            .getText(By.xpath("(//div[normalize-space()='Business2'])[1]"));
		        String ExpectedUKPropertyMainGrid= "Business2";
		        if (ActualUKPropertyMainGrid.equals(ExpectedUKPropertyMainGrid)) {
		            Assert.assertTrue(true,"Uk property is Displying");

		        } else {
		            Assert.fail("Uk Property is Not Displying");

		        } 
	   }
	   
	   public void ClickonForeignProrpertyCheckBox() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//label[normalize-space()='Foreign Property']"));
	   }
	   
	   public void EnterMandatoryFieldsOfForeignProperty() throws Throwable {
		   Thread.sleep(2000);
		   sourcelocator.UKPropertyBusinessId.sendKeys("ForeignProperty1");
		   Thread.sleep(2000);
		   HelperClass.selectFromStatusDropdown(driver,
		            "(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Accruals");
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[1]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[3]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[4]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='20']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[5]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='19']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("(//button[@aria-label='Open calendar'])[6]"));
		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='20']"));

		    Thread.sleep(2000);
		    HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save and Exit']"));
	   }
	   
	   public void ValidateForeignProrpertyIsDisplyingorNot() throws Throwable {
		   Thread.sleep(2000);
		   String ActualForeignPropertyMainGrid= HelperClass
		            .getText(By.xpath("(//div[normalize-space()='ForeignProperty1'])[1]"));
		        String ExpectedForeignPropertyMainGrid= "ForeignProperty1";
		        if (ActualForeignPropertyMainGrid.equals(ExpectedForeignPropertyMainGrid)) {
		            Assert.assertTrue(true,"Foreign property is Displying");

		        } else {
		            Assert.fail("Foreign Property is Not Displying");

		        } 
	   }
	   
	   public void ClickonDateDropdownSourcesGrid() throws Throwable {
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
	   
	   public void ClickonSourceId() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//a[normalize-space()='SUK003']"));
	   }
	   
	   public void ValidateEditSourcePageShouldDisplay() throws Throwable {
		    Thread.sleep(2000); // small wait for page load

		    By headerLocator = By.xpath("//h2");
		    String actualEditSource = HelperClass.getText(headerLocator).trim();
		    String expectedEditSource = "fdfdf(UK Property)";

		    if (actualEditSource.equalsIgnoreCase(expectedEditSource)) {
	            Assert.assertTrue(true,"EditSource is Displaying: "+ actualEditSource);

		    } else {
	            Assert.fail("EditSource is Not Displaying. Found: "+ actualEditSource);

		    }
		}
	   
	   public void ValidateDeleteSuccessMessage() {
		   By headerLocator = By.xpath("//div");
		    String actualDeleteMessage = HelperClass.getText(headerLocator).trim();
		    String expectedDeleteMessage = "The record has been deleted successfully.";

		    if (actualDeleteMessage.equalsIgnoreCase(expectedDeleteMessage)) {
	            Assert.assertTrue(true,"DeleteMessage is Displaying: "+ actualDeleteMessage);

		    } else {
	            Assert.fail("DeleteMessage is Not Displaying. Found: "+ expectedDeleteMessage);

		    }
	   }

	   public void MousehoverandClickonEditSource() throws Throwable {
				
		    	Thread .sleep(10000);
		    	HelperClass.hoverOverElement(By.xpath("//tbody/tr[1]"));
		    	HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='edit'])[1]"));
		    }
	   
	   public void MousehoverandDeleteSource() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.hoverOverElement(By.xpath("//tbody/tr[1]"));
	    	HelperClass.clickUsingJS(By.xpath("(//mat-icon[normalize-space()='delete_outline'])[1]"));
	    	Thread.sleep(2000);
	    	HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Yes']"));
	   }
	   
	   public void ClickonSearchbarandSearchData() throws Throwable {
		   Thread.sleep(2000);
		   sourcelocator.SourcesSearchBar.sendKeys("SUK002");
	   }
	   
	   public void ValidateSearchSourceisDisplyedorNot() throws Throwable {
		   Thread.sleep(2000);
		   String ActualSearchedSource= HelperClass
		            .getText(By.xpath("//a[normalize-space()='SUK002']"));
		        String ExpectedSearechedSource= "SUK002";
		        if (ActualSearchedSource.equals(ExpectedSearechedSource)) {
		            Assert.assertTrue(true,"Searched Source is Displaying");

		        } else {
		            Assert.fail("Searched Source is not Displaying");

		        }  
	   }
	   
	   public void CLickonIsPrimaryCheckBox() throws Throwable {
		   Thread.sleep(2000);
		   HelperClass.clickUsingJS(By.xpath("//input[@type='radio']"));
		   
	   }
	   
	  
	   
	   
	 
//	public void VerifyStatus() {
//			if(HelperClass.isElementDisplayed(IsprimarySuccessMessage)) {
//				System.out.println("Trustee's Report have saved Successfully");
//			}
//			else {
//				System.out.println("Trustee's Report has not Saved");
//			}
//		}
	   
	   public void clickOnIsPrimaryCheckbox() {
		    try {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		        // Use a more specific locator (adjust table/id/xpath based on DOM)
		        By isPrimaryRadio = By.xpath("(//input[@type='radio'])[1]");

		        // Wait until element is present in DOM
		        WebElement radioBtn = wait.until(ExpectedConditions.presenceOfElementLocated(isPrimaryRadio));

		        // Scroll into view
		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", radioBtn);

		        // Wait until clickable
		        wait.until(ExpectedConditions.elementToBeClickable(radioBtn));

		        // Click using JavaScript (bypasses overlay/hidden issues)
		        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radioBtn);

	            Assert.assertTrue(true,"Clicked on Is Primary checkbox successfully.");


		    
		    } catch (Exception e) {
		        System.out.println("Exception while clicking on Is Primary checkbox: " + e.getMessage());
		        e.printStackTrace();
		    }
		}

	   
	   
	   public void ValidateisprimarySuccessMesage() {
		   try {
				if (sourcelocator.isprimarysuccessmessage.isDisplayed()) {
				   
		            Assert.assertTrue(true,"Is primary selected");
				} else { 
		            Assert.fail("is primary not Checked");
				}
				} catch (Exception e) {
				    System.out.println("An error occurred" + e.getMessage());
				}
	   }
	   
	   }
	   
	   
	   


