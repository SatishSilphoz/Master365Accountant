package com.Capium365.Locators;
 
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
 
public class ClientPortal_Imports_Locators {
 
	
	@FindBy(xpath = "//span[normalize-space()='Imports']")  
    public WebElement ImportsMenu;
	@FindBy(xpath = "(//input[@type='radio'])[1]")  
    public WebElement ClientsCheckbox;
	@FindBy(xpath = "//span[normalize-space()='Next']")  
    public WebElement importNextbutton;
	@FindBy(xpath = "(//input[@class='mdc-checkbox__native-control'])[2]")  
    public WebElement importSuccessListCheckBox;
	@FindBy(xpath = "//span[normalize-space()='Save And Next']")  
    public WebElement importSaveandNextbutton;
	@FindBy(xpath = "(//input[@type='radio'])[2]")  
    public WebElement userscheckbox;
	@FindBy(xpath = "//span[normalize-space()='Accept And Continue']")  
    public WebElement AcceptandContinue;
	
	@FindBy(xpath = "//span[normalize-space()='Yes']")  
    public WebElement Yesbutton;
	
	@FindBy(xpath = "//input[@placeholder='Search']")  
    public WebElement searchbar;

}