package com.Capium365.Locators;
 
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
 
public class ClientPortal_Users_Locators {

	@FindBy(xpath = "//span[normalize-space()='Users']")  

    public WebElement UsersMenu;

	@FindBy(xpath = "(//span[normalize-space()='Add User'])[2]")  

    public WebElement AddUser;

	@FindBy(xpath = "//input[@formcontrolname='firstName']")  

    public WebElement FirstName;

	@FindBy(xpath = "(//input[@formcontrolname='email'])[1]")  

    public WebElement Email;

	@FindBy(xpath ="//span[normalize-space()='Save and Exit']")

	public WebElement UserSaveandExitButton;

	@FindBy(xpath ="//input[@formcontrolname='middleName']")

	public WebElement MiddleName;

	@FindBy(xpath ="//input[@formcontrolname='lastName']")

	public WebElement LastName;

	@FindBy(xpath ="//input[@formcontrolname='phone']")

	public WebElement Phone;

	@FindBy(xpath ="//input[@formcontrolname='address']")

	public WebElement Address;

	@FindBy(xpath ="//input[@formcontrolname='city']")

	public WebElement City;


	@FindBy(xpath ="//input[@formcontrolname='county']")

	public WebElement County;


	@FindBy(xpath ="//input[@formcontrolname='postalCode']")

	public WebElement PostalCode;

	@FindBy(xpath = "//input[@placeholder='Search']")

    public WebElement SearchBar;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")

    public WebElement Checkbox;

	@FindBy(xpath = "//a[normalize-space()='Cancel']")

    public WebElement cancelbutton;

	@FindBy(xpath = "//p[normalize-space()='Delete']")

    public WebElement footerdeletebutton;

	@FindBy(xpath = "//label[normalize-space()='Delete by selecting the box']")

    public WebElement deleteCheckBox;

	@FindBy(xpath = "//span[normalize-space()='Yes']")

    public WebElement Yesbutton;

	@FindBy(xpath = "//p[normalize-space()='Archive']")

	public WebElement FooterArchivebutton;

	@FindBy(xpath = "//p[normalize-space()='Restore']")

	public WebElement FooterRestorebutton;

}

 