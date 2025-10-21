package com.Capium365.Locators;
 
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;
 
public class ClientPortal_ManageTab_Locators {
 
 
    @FindBy(xpath = "(//span[normalize-space()='Add Client'])[2]")  // adjust locator as per your app
    public WebElement AddClient;
    @FindBy(xpath = "//input[@formcontrolname='companyName']") 

    public WebElement EnterCompanyName;
    @FindBy(xpath = "//input[@formcontrolname='name']") 

    public WebElement EnterName;
    
    @FindBy(xpath = "//input[@formcontrolname='email']") 
    public WebElement EnterEmail;
    
    @FindBy(xpath = "//span[normalize-space()='Save and Exit']") 
    public WebElement SaveandExit;
    
    @FindBy(xpath = "//p[normalize-space(text())='The operation completed Successfully!']")
    public WebElement SuccessMessage;
    
    @FindBy(xpath = "//span[normalize-space()='Save & Send Invite to 365']")
    public WebElement SaveandsendInviteto365;
    
    @FindBy(xpath = "(//span[normalize-space()='Yes, proceed and invite'])[2]")
    public WebElement ClickonYesProceedandInvite;

    @FindBy(xpath = "//input[@placeholder='Search']")
    public WebElement SearchBar;

    @FindBy(xpath = "(//span[normalize-space()='yuoo'])[1]")
    public WebElement ContactName;

    @FindBy(xpath = "//mat-dialog-container//mat-checkbox/div//div[@class='mdc-checkbox']")
    public WebElement Deletecheckbox;

    @FindBy(xpath = "//span[normalize-space()='Yes']")
    public WebElement Yesbutton;
    
    @FindBy(xpath = "//p[normalize-space()='Client name already exists.']")
	@CacheLookup
	public WebElement CLientAlreadymessage;
    
    @FindBy(xpath = "//p[normalize-space()='The operation was completed successfully!']")
	@CacheLookup
	public WebElement UserSuccessMessage;


}

 