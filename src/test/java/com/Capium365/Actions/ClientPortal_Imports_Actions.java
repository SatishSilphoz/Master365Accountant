package com.Capium365.Actions;
 
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import com.Capium.Utilites.HelperClass;
import com.Capium365.Locators.ClientPortal_Imports_Locators;
import com.Capium365.Locators.ClientPortal_Users_Locators;
 
public class ClientPortal_Imports_Actions {
 
	ClientPortal_Imports_Locators ImportsLocator = new ClientPortal_Imports_Locators();
 
	WebDriver driver = HelperClass.getDriver();
	WebDriverWait wait = HelperClass.getWait();

 
	public ClientPortal_Imports_Actions() {
		this.ImportsLocator = new ClientPortal_Imports_Locators();
		PageFactory.initElements(driver, ImportsLocator);
	}

	public void ClickonImportsMenu() throws Throwable {
		Thread.sleep(10000);
		ImportsLocator.ImportsMenu.click();
	}
	public void ClickonClientCheckBox() throws Throwable {
		Thread.sleep(2000);
		ImportsLocator.ClientsCheckbox.click();
	}
	public void ClickonImportNextbutton() throws Throwable {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement nextBtn = wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Next']"))
		);
		nextBtn.click();
 
	}
	public void uploadExcelWithRobot() throws Exception {
		// Click on the Choose File button
		WebElement browseButton = driver.findElement(By.xpath("//button[@class='file-upload-button primary-button cursor-pointer']"));
		browseButton.click();
		Thread.sleep(2000);
 
		// Path of file to upload
		String filePath = "C:\\Users\\user\\Downloads\\Clients_04092025_0825.xlsx";
 
		// Robot logic
		Robot robot = new Robot();
 
		// Copy file path to clipboard
		StringSelection selection = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
 
		// Paste path using CTRL+V
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
 
		Thread.sleep(500);
 
		// Press ENTER
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Next']"));
		
	}
	public void ValidatteUploadSuccessList() {
	    	String ActualSuccessListText= HelperClass
		            .getText(By.xpath("//span[normalize-space()='Success List (1)']"));
		        String ExpectedSuccessListText= "Success List (1)";
		        if (ActualSuccessListText.equals(ExpectedSuccessListText)) {
		            System.out.println("SuccessList is Displaying");
		        } else {
		            System.out.println("SuccessList is not Displaying");
		        }
	    }

	public void selectImportclientCheckBox() throws Throwable {
		Thread.sleep(2000);
		ImportsLocator.importSuccessListCheckBox.click();
	}

	public void ClickonSaveandNextbutton() throws Throwable {
		Thread.sleep(3000);
		ImportsLocator.importSuccessListCheckBox.click();
		Thread.sleep(3000);
		ImportsLocator.importSaveandNextbutton.click();
	}
	
	
	public void ValidateClientImportedornot() {
		String ActualClientImportCount= HelperClass
	            .getText(By.xpath("//p[normalize-space()='Clients Imported (1)']"));
	        String ExpectedClientImportCount= "Clients Imported (1)";
	        if (ActualClientImportCount.equals(ExpectedClientImportCount)) {
	            System.out.println("Client count is Displaying");
	        } else {
	            System.out.println("Client count is not Displaying");
	        }
	}
	
	public void ValidateUserImportedornot() {
		String ActualUserImportCount= HelperClass
	            .getText(By.xpath("//p[normalize-space()='Users Imported (1)']"));
	        String ExpectedClientImportCount= "Users Imported (1)";
	        if (ActualUserImportCount.equals(ExpectedClientImportCount)) {
	            System.out.println("User count is Displaying");
	        } else {
	            System.out.println("User count is not Displaying");
	        }
	}

	public void ValidateDuplicateImportuser() {
		String ActualDuplicateListText= HelperClass
	            .getText(By.xpath("//span[normalize-space()='Duplicate List (1)']"));
	        String ExpectedDuplicateListText= "Duplicate List (1)";
	        if (ActualDuplicateListText.equals(ExpectedDuplicateListText)) {
	            System.out.println("Duplicate count is Displaying");
	        } else {
	            System.out.println("Duplicate count is not Displaying");
	        }
	}
	public void uploadExceluserWithRobot() throws Exception {
		// Click on the Choose File button
		WebElement browseButton = driver.findElement(By.xpath("//button[@class='file-upload-button primary-button cursor-pointer']"));
		browseButton.click();
		Thread.sleep(2000);
 
		// Path of file to upload
		String filePath = "C:\\Users\\user\\Downloads\\Users_04092025_1158.xlsx";
 
		// Robot logic
		Robot robot = new Robot();
 
		// Copy file path to Clipboard
		StringSelection selection = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
 
		// Paste path using CTRL+V
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
 
		Thread.sleep(500);
 
		// Press ENTER
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(2000);	
		
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Next']"));
	
	}
	public void ClickonuserscheckBox() throws Throwable {
		Thread.sleep(2000);
		ImportsLocator.userscheckbox.click();
	}
	
	public void ClickonSaveandNextbuttonUser() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[normalize-space()='Save And Next']"));
	}
	
	public void selectCheckbocfromothermodule() throws Throwable {
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("(//mat-radio-button//div//input[@tabindex='0'])[3]"));
	}
	
	public void selectclienttypeLimited() throws Throwable { 
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//span[@class='dropdown-multiselect__caret']"));
		Thread.sleep(2000);
		HelperClass.clickUsingJS(By.xpath("//div[normalize-space()='Limited']"));
		Thread.sleep(2000);
	}
	
	public void SelectClientandClickonAcceptandContinue() throws Throwable {
		Thread.sleep(3000);
		ImportsLocator.importSuccessListCheckBox.click();
		Thread.sleep(3000);
		ImportsLocator.AcceptandContinue.click();
		Thread.sleep(2000);
		ImportsLocator.Yesbutton.click();
		
	}
	
//	public void SearchClientName() throws Throwable {
//		Thread.sleep(2000);
//		ImportsLocator.searchbar.sendKeys("Syena");
//		Thread.sleep(4000);
//	}
	public void SearchClientName() throws Throwable {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

	    // Wait until SearchBar is visible & ready
	    WebElement searchBar = wait.until(ExpectedConditions.visibilityOf(ImportsLocator.searchbar));
	    searchBar.clear();

	    // Type slowly (char by char) to trigger auto-suggest
	    String searchText = "Syena";
	    for (char c : searchText.toCharArray()) {
	        searchBar.sendKeys(Character.toString(c));
	        Thread.sleep(200); // mimic human typing
	    }

	    // Wait for search result to appear
	    WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[contains(text(),'Syena')]")
	    ));

	    // Now click the result (if needed)
	    result.click();
	}

	
	public void ValidateImportClientDisplyornot() {
		String ActualSearchClient= HelperClass
	            .getText(By.xpath("(//div[normalize-space()='Syena'])[1]"));
	        String ExpectedSearchClient= "Syena";
	        if (ActualSearchClient.equals(ExpectedSearchClient)) {
	            System.out.println("Import Client is Displaying");
	        } else {
	            System.out.println("Import Client is not Displaying");
	        }
	}
	
	

	}