package com.Capium365.Actions;
 
import java.awt.AWTException;

import java.io.IOException;

import java.time.Duration;
 
import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
 
import com.Capium.Utilites.ExcelReader;

import com.Capium.Utilites.HelperClass;

import com.Capium365.Locators.ClientPortal_Users_Locators;
 
public class ClientPortal_Users_Actions {

	ClientPortal_Users_Locators userlocator = new ClientPortal_Users_Locators();
 
	WebDriver driver = HelperClass.getDriver();

	WebDriverWait wait = HelperClass.getWait();


	String FilePath = "D:\\ClientPortal_Automation\\Capium365\\src\\test\\resources\\Files_Excel\\Add Client ClientPortal.xlsx";

	String imgpath = "D:\\Core Modules\\Capium365\\src\\test\\resources\\Images\\Capium logo.jpg";

 
	public ClientPortal_Users_Actions() {

		this.userlocator = new ClientPortal_Users_Locators();

		PageFactory.initElements(driver, userlocator);

	}


	public void ClickonUserMenu() {

	    By usersMenuLocator = By.xpath("//span[normalize-space()='Users']");
 
	    // 1️⃣ Ensure you’re in the right frame (if applicable)

	    // driver.switchTo().frame("clientPortalFrame"); // uncomment + update if needed
 
	    // 2️⃣ Wait until visible

	    WebElement usersMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(usersMenuLocator));
 
	    // 3️⃣ Extra wait until no loader/overlay is blocking (if your app has loaders)

	    // wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loading-spinner")));
 
	    // 4️⃣ Scroll into view

	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", usersMenu);
 
	    // 5️⃣ Try safe click

	    try {

	        wait.until(ExpectedConditions.elementToBeClickable(usersMenuLocator));

	        usersMenu.click();

	    } catch (Exception e) {

	        // Fallback: JS click

	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", usersMenu);

	    }

	}
 
 
	

	public void ValidateUserMainGrid() {

		String ActualUserPage= HelperClass

	            .getText(By.xpath("(//span[normalize-space()='Add User'])[2]"));

	        String ExpectedUserPage = "Add User";

	        if (ActualUserPage.equals(ExpectedUserPage)) {

	            System.out.println("User Main Grid is Displaying");

	        } else {

	            System.out.println("User Main Grid is not Displaying");

	        }

	}

	public void ClickonAddUserBtton() {

		userlocator.AddUser.click();

	}

	public void FillthemandatorydetailsinaddUserandsaveandexit()

			throws InterruptedException, AWTException, IOException {

//		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(), "//ng-select[@formcontrolname='phoneCountryId']",

//				"+91");

		String[][] data = ExcelReader.getSheetData(FilePath, "Sheet3");

		String[] Client = data[0];

		userlocator.FirstName.sendKeys(Client[0]);

		userlocator.Email.sendKeys(Client[1]);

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

		userlocator.UserSaveandExitButton.click();

		HelperClass.captureScreenshot("mandatory fields required message verified");

	}
	
	public void EnterMandatoryFieldforUser() throws Throwable {
		 

//			HelperClass.selectFromCustomDropdown(HelperClass.getDriver(), "//ng-select[@formcontrolname='phoneCountryId']",

//					"+91");

			String[][] data = ExcelReader.getSheetData(FilePath, "Sheet3");

			String[] Client = data[0];

			userlocator.FirstName.sendKeys(Client[0]);

			userlocator.Email.sendKeys(Client[1]);
			
			Thread.sleep(2000);
			HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save & Send Invite to 365']"));
			
			
			HelperClass.captureScreenshot("mandatory fields required message verified");
	}
	
public void FilltheNonmandatorydetailsinaddUserandsaveandexit()
			throws InterruptedException, AWTException, IOException {
//		HelperClass.selectFromCustomDropdown(HelperClass.getDriver(), "//ng-select[@formcontrolname='phoneCountryId']",
//				"+91");
		String[][] data = ExcelReader.getSheetData(FilePath, "Sheet4");
		String[] Client = data[0];
		userlocator.MiddleName.sendKeys(Client[0]);
		userlocator.LastName.sendKeys(Client[1]);
		userlocator.Phone.sendKeys(Client[2]);
		userlocator.Address.sendKeys(Client[3]);
		userlocator.City.sendKeys(Client[4]);
		userlocator.County.sendKeys(Client[5]);
		userlocator.PostalCode.sendKeys(Client[6]);
		
		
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
		userlocator.UserSaveandExitButton.click();
		HelperClass.captureScreenshot("mandatory fields required message verified");
	}
	
	public void ValidateErrorMessage() {
   	 String ActualSuccessMessage = HelperClass
   	            .getText(By.xpath("//p[normalize-space(text())='Please fill in all the mandatory fields.']"));
   	        String ExpectedAddNewClientPage = "Please fill in all the mandatory fields.";
   	        if (ActualSuccessMessage.equals(ExpectedAddNewClientPage)) {
   	            System.out.println("Error Message is Displaying");
   	        } else {
   	            System.out.println("Error Message is not Displaying");
   	        }
   }
	
	public void ClickonSaveandExitUser() {
	    By saveAndExitBtn = By.xpath("//span[normalize-space()='Save and Exit']//parent::button");
 
	    //Wait until the button is clickable (not just visible)
	    WebElement button = wait.until(ExpectedConditions.elementToBeClickable(saveAndExitBtn));
 
	    //Scroll into view in case it's hidden under the fold
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
 
	    //Use safeClick or fallback JS click
	    try {
	        HelperClass.safeClick(saveAndExitBtn);
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
	    }
	}
    
	
	public void SearchUserName() throws Throwable {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
 
        //Wait until SearchBar is visible & ready
        WebElement searchBar = wait.until(ExpectedConditions.visibilityOf(userlocator.SearchBar));
        searchBar.clear();
 
        //Type slowly (char by char) to trigger auto-suggest
        String searchText = "ituser";
        for (char c : searchText.toCharArray()) {
            searchBar.sendKeys(Character.toString(c));
            Thread.sleep(200); // mimic human typing
        }
        //Wait for search result to appear
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(text(),'ituser')]")   // 🔹 adjust locator if needed
        ));
	}
	
	public void ValidateUser() {
		String ActualUserPage= HelperClass
	            .getText(By.xpath("//span[normalize-space()='ituser']"));
	        String ExpectedUserPage = "ituser";
	        if (ActualUserPage.equals(ExpectedUserPage)) {
	            System.out.println("User is Displaying");
	        } else {
	            System.out.println("User is not Displaying");
	        }
	}
	
	public void ClickonSaveandSendInviteto365Foruser() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save & Send Invite to 365']"));
	}
	
	public void SelectStatusDropdownandVerify() throws Throwable {
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Invite");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td//div/a[contains(text(),'Invite')]",
				"Invite");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Active");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td//div/a[contains(text(),'Active')]",
				"Active");
		Thread.sleep(2000);
		HelperClass.selectFromStatusDropdown(HelperClass.getDriver(),
				"(//ng-select[normalize-space(@panelclass)='myPanelClass'])[1]", "Resend Invitation");
		Thread.sleep(2000);
		HelperClass.verifyStatusTypes(HelperClass.getDriver(), "//table/tbody/tr/td//div/a[contains(text(),'Resend Invitation')]",
				"Resend Invitation");
		
	}
	
	public void clickonusercheckbox() throws Throwable {
		Thread.sleep(2000);
		userlocator.Checkbox.click();
	}
	
	public void clickoncancelbutton() throws Throwable {
		Thread.sleep(2000);
		userlocator.cancelbutton.click();
	}
	
	public void ValidateEditPageshouldnotvisible() {
		String ActualUserPage= HelperClass
	            .getText(By.xpath("//p[normalize-space()='Edit']"));
	        String ExpectedUserPage = "Edit";
	        if (ActualUserPage.equals(ExpectedUserPage)) {
	            System.out.println("EditPage is Displaying");
	        } else {
	            System.out.println("EditPage  is not Displaying");
	        }
	}
	
	public void ClickonFooterdeletebutton() throws Throwable {
		Thread.sleep(2000);
		userlocator.footerdeletebutton.click();
	}
	
	public void ClickonDeleteCheckBox() throws Throwable {
		Thread.sleep(2000);
		userlocator.deleteCheckBox.click();
	}
	
	public void ClickonYesbutton() throws Throwable {
		Thread.sleep(2000);
		userlocator.Yesbutton.click();
	}
	
    public void ValidatedeleteMessage() {
    	String ActualUserPage= HelperClass
	            .getText(By.xpath("Record deleted successfully."));
	        String ExpectedUserPage = "Record deleted successfully.";
	        if (ActualUserPage.equals(ExpectedUserPage)) {
	            System.out.println("Delete Message is Displaying");
	        } else {
	            System.out.println("Delete Message is not Displaying");
	        }
    	
    }
    
    public void ClickonFooterArchivebutton() throws Throwable {
    	Thread.sleep(2000);
    	userlocator.FooterArchivebutton.click();
    	Thread.sleep(2000);
    	userlocator.Yesbutton.click();
    }
	
    public void ValidateArchiveMessage() {
    	String ActualArchiveMessage= HelperClass
	            .getText(By.xpath("//p[normalize-space(text())='Record archived successfully.']"));
	        String ExpectedArchiveMessage = "Record archived successfully.";
	        if (ActualArchiveMessage.equals(ExpectedArchiveMessage)) {
	            System.out.println("Archive Message is Displaying");
	        } else {
	            System.out.println("Archive Message is not Displaying");
	        }
    }
    
    public void ClickonFooterRestorebutton() throws Throwable {
    	Thread.sleep(2000);
    	userlocator.FooterRestorebutton.click();
    	Thread.sleep(2000);
    	userlocator.Yesbutton.click();
    }
    
    public void ValidateRestoreMessage() {
    	String ActualRestoreMessage= HelperClass
	            .getText(By.xpath("//p[normalize-space(text())='Record restored successfully.']"));
	        String ExpectedRestoreMessage = "Record restored successfully.";
	        if (ActualRestoreMessage.equals(ExpectedRestoreMessage)) {
	            System.out.println("Restore Message is Displaying");
	        } else {
	            System.out.println("Restore Message is not Displaying");
	        }
    }
}
 
 