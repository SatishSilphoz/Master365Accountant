
package com.Capium365.Actions;
 
import java.awt.AWTException;

import java.time.Duration;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;
import java.awt.Robot;

import java.awt.Toolkit;

import java.awt.datatransfer.StringSelection;

import java.awt.event.KeyEvent;

import java.io.IOException;
 
import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.Capium.Utilites.ExcelReader;

import com.Capium.Utilites.HelperClass;
import com.Capium.Utilites.Log;
import com.Capium365.Locators.Capium365_Users_Locators;

import com.Capium365.Locators.ClientPortal_ManageTab_Locators;

import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
 
public class ClientPortal_ManageTab_Actions {


	ClientPortal_ManageTab_Locators managelocator = new ClientPortal_ManageTab_Locators();
 
	WebDriver driver = HelperClass.getDriver();

	WebDriverWait wait = HelperClass.getWait();


	String FilePath = "D:\\ClientPortal_Automation\\Capium365\\src\\test\\resources\\Files_Excel\\Add Client ClientPortal.xlsx";

	String imgpath = "D:\\Core Modules\\Capium365\\src\\test\\resources\\Images\\Capium logo.jpg";
 
	public ClientPortal_ManageTab_Actions() {

		this.managelocator = new ClientPortal_ManageTab_Locators();

		PageFactory.initElements(driver, managelocator);

	}
 
	public void ClickonAddClientButton() {

	    By spinner = By.cssSelector("div.ngx-spinner-overlay");

	    By AddClientLocator = By.xpath("(//span[normalize-space()='Add Client'])[2]");
 
	    // 1. Wait until spinner is gone (not present OR not visible)

	    wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
 
	    // 2. Now wait until Add Client button is clickable

	    WebElement AddClientbtn = wait.until(ExpectedConditions.elementToBeClickable(AddClientLocator));
 
	    // 3. Extra safeguard: scroll into view (sometimes button is hidden by sticky headers)

	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", AddClientbtn);
 
	    // 4. Finally, click with JS to bypass overlay timing issues

	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", AddClientbtn);

	}
 
 
     

    public void VerifyAddNewClientPage() {

        String ActualAddNewClientPage = HelperClass

            .getText(By.xpath("//h2[normalize-space()='Add New Client']"));

        String ExpectedAddNewClientPage = "Add New Client";

        if (ActualAddNewClientPage.equals(ExpectedAddNewClientPage)) {

            System.out.println("Add New Client Page is Displaying");

        } else {

            System.out.println("Add New Client Page is not Displaying");

        }

    }

    public void FillthemandatorydetailsinaddClientandsaveandexit()

			throws InterruptedException, AWTException, IOException {

//		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(), "//ng-select[@formcontrolname='phoneCountryId']",

//				"+91");

		String[][] data = ExcelReader.getSheetData(FilePath, "Sheet2");

		String[] Client = data[0];

		managelocator.EnterCompanyName.sendKeys(Client[0]);

		managelocator.EnterName.sendKeys(Client[1]);

		managelocator.EnterEmail.sendKeys(Client[2]);

//		// upload file

//		WebDriver driver = HelperClass.getDriver();

//		WebElement chooseFileButton = driver.findElement(By.xpath("//div[@class='attachFile']"));

//		chooseFileButton.click();

//		Thread.sleep(2000);

//		String filePath = "C:\\Users\\user\\Downloads\\Capium logo.jpg";

//		Robot robot = new Robot();

//		StringSelection selection = new StringSelection(filePath);

//		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

//		robot.keyPress(KeyEvent.VK_CONTROL);

//		robot.keyPress(KeyEvent.VK_V);

//		robot.keyRelease(KeyEvent.VK_V);

//		robot.keyRelease(KeyEvent.VK_CONTROL);

//		Thread.sleep(500);

//		robot.keyPress(KeyEvent.VK_ENTER);

//		robot.keyRelease(KeyEvent.VK_ENTER);

//		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(), ("//ng-select[@formcontrolname='paymentDue']"),

//				"On receipt");

		managelocator.SaveandExit.click();

		HelperClass.captureScreenshot("mandatory fields required message verified");

	}

    public void ValidateSuccessMessage() {

    	try {
			if (managelocator.UserSuccessMessage.isDisplayed()) {
			    System.out.println(" Inviataion sent successfully");
			} else {
			    System.out.println("Inviataion Not Sent");
			}
			} catch (Exception e) {
			    System.out.println("An error occurred" + e.getMessage());
			}

    }

    public void ClickonSaveandSendInviteTo365() throws Throwable {

    	managelocator.SaveandsendInviteto365.click();

    	Thread.sleep(2000);

    	managelocator.ClickonYesProceedandInvite.click();

    }

    public void ValidateThreeSixtyFiveStatus() throws Throwable {

    	String Actual365Status = HelperClass

	            .getText(By.xpath("(//a[normalize-space()='Resend Invitation'])[1]"));

	        String Expected365Status = "Resend Invitation";

	        if (Actual365Status.equals(Expected365Status)) {

	            System.out.println("ResendInvitation is Displaying");

	        } else {

	            System.out.println("ResendInvitation is not Displaying");

	        }

    }

 
//    public void validateSearchandNaviagteto365() throws Throwable {
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
// 
//        //Wait until SearchBar is visible & ready
//
//        WebElement searchBar = wait.until(ExpectedConditions.visibilityOf(managelocator.SearchBar));
//
//        searchBar.clear();
// 
//        //Type slowly (char by char) to trigger auto-suggest
//
//        String searchText = "Bank_Rule_By_LImited";
//
//        for (char c : searchText.toCharArray()) {
//
//            searchBar.sendKeys(Character.toString(c));
//
//            Thread.sleep(200); // mimic human typing
//
//        }
//
//        //Wait for search result to appear
//
//        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
//
//            By.xpath("//div[contains(text(),'Bank_Rule_By_LImited')]")   
//
//        ));
//    	
////    	Thread.sleep(4000);
////    	managelocator.SearchBar.sendKeys("Bank_Rule_By_LImited_Client");
////    	Thread.sleep(4000);
////    	HelperClass.clickUsingJS(By.xpath("//mat-icon[normalize-space()='search']"));
//    	
// 
//        //Click / hover on result
//
//        //HelperClass.mouseHoverAndPerformActionnClientPortal("Invited to 365 list Table", 1, "Go To 365");
//        HelperClass.sleep1(5000);
//        HelperClass.hoverOverElement(By.xpath("//table[@aria-describedby='Invited to 365 list Table']/tbody/tr[1]"));
//        HelperClass.sleep1(4000);
//        HelperClass.clickUsingJS(By.xpath("//mat-icon[text()='login']/parent::button"));
//        HelperClass.sleep1(3000);
//    
//    }
    
//    public void validateSearchandNaviagteto365() throws Throwable {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//
//        try {
//            // 🔹 Step 1: Wait until SearchBar is ready
//            WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(managelocator.SearchBar));
//            searchBar.clear();
//
//            // 🔹 Step 2: Enter search text slowly
//            String searchText = "Bank_Rule_By_LImited";
//            for (char c : searchText.toCharArray()) {
//                searchBar.sendKeys(Character.toString(c));
//                Thread.sleep(200); // mimic human typing
//            }
//
//            //Step 3: Wait a bit for results to load
//            HelperClass.sleep1(3000);
//
//            // 🔹 Step 4: Try to locate first row
//            WebElement firstRow = driver.findElement(
//                By.xpath("//table[@aria-describedby='Invited to 365 list Table']/tbody/tr[1]")
//            );
//
//            // ✅ Row found → hover
//            HelperClass.hoverOverElement(firstRow);
//            HelperClass.sleep1(2000);
//
//            // 🔹 Step 5: Try to find login button inside the row
//            WebElement loginBtn = firstRow.findElement(By.xpath(".//mat-icon[text()='login']/parent::button"));
//
//            // ✅ Click login button
//            HelperClass.clickUsingJS(loginBtn);
//            HelperClass.sleep1(3000);
//            System.out.println("Clicked on Go To 365 button successfully.");
//
//        } catch (NoSuchElementException e) {
//            System.out.println("No row or login button found for: Bank_Rule_By_LImited");
//        } catch (Exception e) {
//            System.out.println("Unexpected error: " + e.getMessage());
//        }
//    }
    public void validateSearchAndNavigateTo365() throws Throwable {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        String searchText = "Bank_Rule_By_LImited_Client";
 
        try {
            //Type in search box
            WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(managelocator.SearchBar));
            searchBar.clear();
            for (char c : searchText.toCharArray()) {
                searchBar.sendKeys(Character.toString(c));
                Thread.sleep(100);
            }
 
            //  Wait for table rows to load
            By tableRows = By.xpath("//table[@aria-describedby='Invited to 365 list Table']//tr[contains(@class,'mat-mdc-row')]");
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tableRows, 0));
 
            // Wait until row with client name is visible
            String rowXpath =
                "//table[@aria-describedby='Invited to 365 list Table']//tr[" +
                ".//td//*[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" +
                searchText.toLowerCase() + "')]]";
 
            WebElement targetRow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(rowXpath)));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", targetRow);
            HelperClass.hoverOverElement(targetRow);
 
            // Locate login button inside that row (re-locate fresh)
            By loginBtnLocator = By.xpath(rowXpath + "//mat-icon[normalize-space(text())='login']/parent::button");
 
            // Wait for login button to be clickable
            WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginBtnLocator));
            Assert.assertTrue(loginBtn.isDisplayed(), "Login button not visible for client: " + searchText);
 
            //  Click login (try normal click first, then JS click)
            try {
                loginBtn.click();
            } catch (Exception e) {
                System.out.println("Normal click failed, using JS click...");
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);
            }
 
            // Step 6: Verify navigation (page or URL)
            wait.until(ExpectedConditions.urlContains("365"));
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("365"), "Navigation failed to client 365 page for: " + searchText);
 
            System.out.println("Successfully logged in to client: " + searchText);
 
        } catch (StaleElementReferenceException e) {
            Assert.fail("DOM refreshed — stale element encountered while clicking login for: " + searchText, e);
        } catch (Exception e) {
            Assert.fail("Unexpected error during validation for: " + searchText + " | " + e.getMessage(), e);
        }
    }
    



 
public void Validate365DashBoardMainGrid() {
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[normalize-space()='Invoices'])[2]")));
    	String Actual365DashBoard = HelperClass
	            .getText(By.xpath("(//span[normalize-space()='Invoices'])[2]"));
	        String Expected365DashBaord = "Invoices";
	        if (Actual365DashBoard.equals(Expected365DashBaord)) {
	            System.out.println("365DashBoard is Displaying");
	        } else {
	            System.out.println("365DashBoard is not Displaying");
	        }
    }
    
    
    public void ClickonEditIcon() throws Throwable {
    	Thread .sleep(10000);
    	HelperClass.hoverOverElement(By.xpath("//table/tbody/tr[1]"));
    	HelperClass.clickUsingJS(By.xpath("//tr[1]//mat-icon[normalize-space()='edit']"));
    }
    
    public void ClickonArchivebutton() throws Throwable {
    	Thread .sleep(10000);
    	HelperClass.hoverOverElement(By.xpath("//table/tbody/tr[1]"));
    	HelperClass.clickUsingJS(By.xpath("//tr[1]//mat-icon[normalize-space()='archive']"));
    }
    
    public void ValidateEditDetailsPage() {
    	String ActualEditDetailsPage = HelperClass
	            .getText(By.xpath("(//span[normalize-space()='Details'])[2]"));
	        String ExpectedEditDetailsPage = "Details";
	        if (ActualEditDetailsPage.equals(ExpectedEditDetailsPage)) {
	            System.out.println("EditDetails Page is Displaying");
	        } else {
	            System.out.println("EditDetails Page is not Displaying");
	        }
    }
    
    public void ClickonMoreVertOptions() throws Throwable {
    	Thread .sleep(10000);
    	HelperClass.hoverOverElement(By.xpath("//table/tbody/tr[1]"));
    	HelperClass.clickUsingJS(By.xpath("//tr[1]//mat-icon[normalize-space()='more_vert']"));
    	//Thread .sleep(10000);
    	//HelperClass.mouseHoverAndPerformActionnClientPortal("Invited to 365 list Table",0, "more_vert");
    }
    public void mousehoverandClickonDeleteIcon() throws Throwable {
    	Thread.sleep(10000);
    	HelperClass.hoverOverElement(By.xpath("//table/tbody/tr[1]"));
    	HelperClass.clickUsingJS(By.xpath("//tr[1]//mat-icon[normalize-space()='delete_outline']"));
    }
    
    public void ClickonnArchivebutton() throws Throwable {
    	
    	    Thread.sleep(5000); // wait for elements to load
 
    	    // Hover on first row
    	    HelperClass.hoverOverElement(By.xpath("//table/tbody/tr[1]"));
 
    	    // Check if three-dot button exists
    	    List<WebElement> threeDot = driver.findElements(By.xpath("//tr[1]//mat-icon[normalize-space()='more_vert']"));
 
    	    if (!threeDot.isEmpty()) {
    	        //If three-dot exists → click it and then Archive inside menu
    	        HelperClass.clickUsingJS(threeDot.get(0));
    	        HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Archive'])[2]"));
    	        System.out.println("Clicked archive via three-dot menu");
    	    } else {
    	        //Else → click direct archive icon
    	        HelperClass.clickUsingJS(By.xpath("//tr[1]//mat-icon[normalize-space()='archive']"));
    	        System.out.println("Clicked direct archive icon");
    	    }
    	}
 
    
    
    
    public void SelectStatusDropdownandVerify() throws Throwable {
    	Thread.sleep(10000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Invite");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td[normalize-space()='Invite']",
				"Invite");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Active");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td[normalize-space()='Active']",
				"Active");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Resend Invitation");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td[normalize-space()='Resend Invitation']",
				"Resend Invitation");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Imported");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td[normalize-space()='Imported']",
				"Imported");
	}
    
    
   public void ValidateStatusdrodown() throws Throwable {
	   Thread.sleep(10000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Active");
			Thread.sleep(2000);
			HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td[normalize-space()='Invite']/following-sibling::td[1]",
					"Active");
			Thread.sleep(2000);
			HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
					"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[2]", "Archived");
			Thread.sleep(2000);
			HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td[normalize-space()='Invite']/following-sibling::td[1]",
					"Archived");
   }
   
   public void ClickonContactLink() {
	    managelocator.ContactName.click();
   }
   
   public void ValidateConctactDetails() {
	   String ActualContactNameDeatisl= HelperClass
	            .getText(By.xpath("//strong[normalize-space()='Contact Details']"));
	        String ExpectedContactNameDeatils = "Contact Details";
	        if (ActualContactNameDeatisl.equals(ExpectedContactNameDeatils)) {
	            System.out.println("Contact Deatails PopUp is Displaying");
	        } else {
	            System.out.println("Conatct Details PopUp is not Displaying");
	        }
   }
    
   public void ClickonThreedotthenArchivebutton() throws Throwable {
	
	    	Thread .sleep(10000);
	    	HelperClass.hoverOverElement(By.xpath("//table/tbody/tr[1]"));
	    	HelperClass.clickUsingJS(By.xpath("//tr[1]//mat-icon[normalize-space()='more_vert']"));
	    	HelperClass.clickUsingJS(By.xpath("(//span[normalize-space()='Archive'])[2]"));
	    	//Thread .sleep(10000);
	    	//HelperClass.mouseHoverAndPerformActionnClientPortal("Invited to 365 list Table",0, "more_vert");
	    }
   
   public void ValidateConfirmArchivePopup() {
	   String ActualConirmArchivepopup= HelperClass
	            .getText(By.xpath("//h2[normalize-space()='Confirm Archive']"));
	        String ExpectedConfirmArchivepopup = "Confirm Archive";
	        if (ActualConirmArchivepopup.equals(ExpectedConfirmArchivepopup)) {
	            System.out.println("Archive PopUp is Displaying");
	        } else {
	            System.out.println("Archive PopUp is not Displaying");
	        }
   }
   
   public void selectcheckboxdelete() throws Throwable {
	   Thread.sleep(2000);
	   managelocator.Deletecheckbox.click();
	   Thread.sleep(2000);
	   managelocator.Yesbutton.click();
   }
   
   
   
   public void ValidateDeleteSuccessMessage() {
	   String ActualDeleteSuccessMessage = HelperClass
	            .getText(By.xpath("//p[normalize-space(text())='Record deleted successfully."));
	        String ExpectedDeleteAddNewClientPage = "Record deleted successfully.";
	        if (ActualDeleteSuccessMessage.equals(ExpectedDeleteAddNewClientPage)) {
	            System.out.println("Delete Success Message is Displaying");
	        } else {
	            System.out.println("Delete Succes Message is not Displaying");
	        }   }
   
   public void ValidateCkientAlreadyExistErrorMessage() {
	   try {
			if (managelocator.CLientAlreadymessage.isDisplayed()) {
			    System.out.println("Error Message is Displying");
			} else {
			    System.out.println("Error Message is not Displying");
			}
			} catch (Exception e) {
			    System.out.println("An error occurred" + e.getMessage());
			}
   }
   
   }
 
 