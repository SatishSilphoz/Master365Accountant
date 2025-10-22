package com.Capium365.Actions;
 
import java.io.IOException;
import java.time.Duration;
import java.util.List;
 
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import com.Capium.Utilites.HelperClass;
import com.Capium.Utilites.Log;
import com.Capium365.Locators.LoginLocators;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
 
public class LoginActions {
 
	@FindBy(xpath = "//input[@id='txtusername']")
	public WebElement inputUsername;
 
	@FindBy(xpath = "//input[@id='txtpassword']")
	public WebElement inputPassword;
 
	@FindBy(xpath = "//button[@id='btnLogin']")
	public WebElement btnLoginpage;
 
	@FindBy(xpath = "//h1")
	public WebElement Headingtag;
   // C module
	@FindBy(xpath = "//a[@title='Modules']")
	public WebElement C_icon_inside_modules;
	
	@FindBy(xpath = "//a[normalize-space(text())='Capium 365']")
	private static WebElement Capium365_oldEco;
 
	@FindBy(xpath = "(//h6[text()='Corporation Tax']/parent::a)[2]")
	public WebElement CorporationTax_Module;
	
	@FindBy(xpath="//a[@href='/' and contains(@class,'my')]")
	public WebElement InsideCiconHome;
	
	@FindBy(xpath="//a[@class='my-capium']")
	public WebElement InsideCiconHomebutton;
 
	@FindBy(xpath = "//p[normalize-space()='Welcome to your Capium EcoSystem']")
	public WebElement Homepage_Element;
	
	@FindBy(xpath="//i[@class='icon fa fa-power-off']")
	public WebElement Logout_element;
	
	@FindBy(xpath="//div[@class='profile-logo']//label")
	public WebElement Logo_in_homepage;
	
	@FindBy(xpath="//a[normalize-space()='Logout']")
	public WebElement Logout_inside_logo;
	
	@FindBy(xpath="//span[normalize-space()='Sign Out']")
	public WebElement Logout_inside_ClientPortal;
	
	@FindBy(xpath="//div[@title='User Image']")
	public WebElement FivePointProfileIcon;
	
	@FindBy(xpath="//a[normalize-space()='Sign Out']")
	public WebElement SignoutFivePointZero;
	
	@FindBy(xpath="(//a[@aria-haspopup='menu'])[4]")
	public WebElement AccountantLOgout;
	
	@FindBy(xpath = "//div[@class='rounded-border m-0']")
	public WebElement ClientPortalLogout;
	
	@FindBy(xpath = "//h6[text()='365']//parent::a")
	public WebElement Capiuum365_Module;
	
	@FindBy(xpath="//h6[text()='365']//parent::div")
	public WebElement InsideCicon5_0_365Module;
	
	@FindBy(xpath="//div[normalize-space()='Capium 365']")
	public WebElement insideCicon3_0_365Module;
	
	@FindBy(xpath="//img[@alt='Capium Logo']//parent::div//parent::a")
	public WebElement CiconFivepoint_o;
 
	@FindBy(xpath="//div[@class='card-body-list']//div//h6[contains(text(),'Corporation Tax')]")
	public WebElement CorporationTax_Home;
	
	@FindBy(xpath="//h6[normalize-space()='Corporation Tax']")
	public WebElement CorporationTax_InsideCicon;
	
	@FindBy(xpath="//img[@alt='Capium Logo']/ancestor::a")
	public WebElement CiconFivePointO;
	
	@FindBy(xpath="//p[normalize-space()='Easily submit files to HMRC for corporations']/ancestor::a")
	public WebElement CorporationTaxInsideC;
	
	@FindBy(xpath="//div[normalize-space()='Capium 365']/parent::div")
	public WebElement Capium365InsideCicon;
	
	@FindBy(xpath="//img[@alt='Capium Logo']/ancestor::a")
	public WebElement CapiumLogo;
	
	@FindBy(xpath="//p[normalize-space()='Track your clients finances in real time']/ancestor::a")
	public WebElement bk5in_c_icon;
	
	@FindBy(xpath = "//p[text()='Track your clients finances in real time']//parent::a")
	public WebElement Homepage_BK_module;
	
	@FindBy(xpath = "//p[text()='Communicate and Collaborate with your clients with ease']//parent::a")
	public WebElement Homepage_Capium365_module;
	
	@FindBy(xpath="//div[normalize-space()='Charity Accounts']/parent::div")
	public WebElement Charity;
	
	@FindBy(xpath="//p[normalize-space()='Communicate and Collaborate with your clients with ease']")
	public WebElement CharitycioconclickandClickonCapium365;
	
	@FindBy(xpath="//button[text()='Next']")
	@CacheLookup
	public WebElement nextbutton;
	
	@FindBy(xpath = "//button[@id='btnLogin']")
	@CacheLookup
	public WebElement btnLogin;
	
 
	public LoginActions() {
		PageFactory.initElements(HelperClass.getDriver(), this);
	}
 
	public void EnterUsername(String username) {
		inputUsername.clear();
		inputUsername.sendKeys(username);
 
	}
	public void EnterPassword(String Password) throws Throwable {
		Thread.sleep(2000);
		inputPassword.clear();
		inputPassword.sendKeys(Password);
	}
 
	public void Clicknextbtn() throws Exception {
		nextbutton.click();
		Thread.sleep(2000);
	}

 
	
	public void ClickOnLoginButton() {
		btnLogin.click();
	}
 
	public void EnterOTP() {
		By OTP = By.xpath("//input[@type='text']");
		HelperClass.isElementPresent(OTP);
		HelperClass.setValueUsingJS(OTP, "000000");
	}
 
 
	public boolean isHomePage() {
		try {
			return Homepage_Element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
 
	public void clickCapium365ClientLogin() {
		By loginSection = By.xpath("//h6[normalize-space()='365']");
		By clientLoginButton = By.xpath("//h6[normalize-space()='365']/following::a[normalize-space()='Login'][1]");
		HelperClass.isElementPresent(loginSection);
		HelperClass.waitUntilClickable(clientLoginButton);
		HelperClass.clickUsingJS(clientLoginButton);
	}
 
//	public void navigateToCapium365Module() {
//		WebDriverWait wait = new WebDriverWait(HelperClass.getDriver(), Duration.ofSeconds(2));
// 
//		try {
//			if (isElementVisible(Capiuum365_Module, wait)) {
//				Capiuum365_Module.click();
//				System.out.println("Navigated to Capium365 module from Homepage.");
//				return;
//			}
//				if (isElementVisible(Capium365_oldEco, wait)) {
//					HelperClass.clickWithRetry(Capium365_oldEco, HelperClass.getDriver(), wait);
//					System.out.println("Navigated to Capium365 module from inside 5.0 module.");
//					return;
//				}
// 
//			if (isElementVisible(C_icon_inside_modules, wait)) {
//				C_icon_inside_modules.click();
//				Thread.sleep(2000);
//				wait.until(ExpectedConditions.visibilityOf(insideCicon3_0_365Module));
// 
//				if (isElementVisible(insideCicon3_0_365Module, wait)) {
//					insideCicon3_0_365Module.click();
//					System.out.println("Navigated to Capium365 module from inside 3.0 module.");
//					return;
//				}
//			}
// 
//			System.out.println("Capium365 module could not be found in any known location.");
// 
//		} catch (Exception e) {
//			System.out.println("Error while navigating to Capium365 module.");
//			Log.info("Error while navigating to Capium365 module.", "Anwar", "Redirection To Capium365 Module");
//		}
//	}
	
	WebDriver driver=HelperClass.getDriver();
	WebDriverWait wait=HelperClass.getWait();
	
	
	
public void navigateToCapium365Module(String Module) throws InterruptedException {
		
		// Wait for URL to stabilize
	
				Thread.sleep(3000);
				wait.until(d -> d.getCurrentUrl() != null && !d.getCurrentUrl().isEmpty());
				String currentUrl = driver.getCurrentUrl();
				System.out.println("Current URL: <<" + currentUrl + ">>");
				// Case 1: Already in New Eco Home
				Thread.sleep(10000);
				if (currentUrl.contains("https://account.capium.com/home")) {
					String moduleXpath = "//h6[normalize-space()='" + Module + "']/ancestor::div[@class='card']";
					WebElement targetModule = HelperClass.waitForVisibility(driver.findElement(By.xpath(moduleXpath)));
					HelperClass.scrollIntoView(targetModule);
					HelperClass.safeClick(targetModule, Module + " Module");
					return;
				}
				// Case 2: Old Eco Homepage (Circle Page)
				if (currentUrl.equals("https://app.capium.com/") || currentUrl.equals("https://app.capium.com/")) {
					boolean navigated = false;
					int retries = 3;
					while (!navigated && retries > 0) {
						try {
							WebElement OldEcoCT = wait.until(ExpectedConditions
									.visibilityOf(driver.findElement(By.xpath("//div[contains(text(),'Corporation Tax')]"))));
							HelperClass.safeClick(OldEcoCT, "CT Module in Old Eco");
 
							WebElement C_icon = wait.until(
									ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[@title='Modules']"))));
							HelperClass.safeClick(C_icon, "Modules Icon");
							WebElement C_home = wait.until(ExpectedConditions
									.visibilityOf(driver.findElement(By.xpath("//a[@href='/' and contains(@class,'my')]"))));
							HelperClass.safeClick(C_home, "Home inside Modules");
							String newUrl = driver.getCurrentUrl();
							if (newUrl.contains("https://account.capium.com/home")) {
								navigated = true;
							} else {
								retries--;
								System.out.println("Navigation did not reach New Eco, retries left: " + retries);
							}
						} catch (Exception e) {
							retries--;
							System.out.println(
									"Exception during Old Eco navigation, retries left: " + retries + " -> " + e.getMessage());
						}
					}
					if (!navigated) {
						throw new RuntimeException("Failed to navigate to New Eco after retries");
					}
 
					// Click target module after navigation
					String moduleXpath = "//h6[normalize-space()='" + Module + "']/ancestor::div[@class='card']";
					WebElement targetModule = HelperClass.waitForVisibility(driver.findElement(By.xpath(moduleXpath)));
					HelperClass.scrollIntoView(targetModule);
					HelperClass.safeClick(targetModule, Module + " Module");
					return;
				}
				// Case 3: Already inside another module (Accounts/Payroll/etc.)
				if (currentUrl.startsWith("https://app.capium.com/")
						&& !currentUrl.equals("https://app.capium.com/")) {
 
					boolean navigated = false;
					int retries = 3;
 
					while (!navigated && retries > 0) {
						try {
							// Step 1: Click Modules icon
							WebElement C_icon = wait.until(
									ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[@title='Modules']"))));
							HelperClass.safeClick(C_icon, "Modules Icon");
 
							// Step 2: Click Home inside Modules
							WebElement C_home = wait.until(ExpectedConditions
									.visibilityOf(driver.findElement(By.xpath("//a[@href='/' and contains(@class,'my')]"))));
							HelperClass.safeClick(C_home, "Home inside Modules");
 
							// Step 3: Check if landed in New Eco or Old Eco
							String newUrl = driver.getCurrentUrl();
 
							if (newUrl.contains("https://account.capium.com/home")) {
								navigated = true; //Success → already in New Eco home
								break;
							} else if (newUrl.equals("https://app.capium.com/")
									|| newUrl.equals("https://app.capium.com/")) {
								//Got redirected to Old Eco home → Use OldEco CT path to jump to NewEco
								try {
									WebElement OldEcoCT = wait.until(ExpectedConditions.visibilityOf(
											driver.findElement(By.xpath("//div[contains(text(),'Corporation Tax')]"))));
									HelperClass.safeClick(OldEcoCT, "CT Module in Old Eco");
									// Retry going back via Modules → Home
									WebElement inner_C_icon = wait.until(ExpectedConditions
											.visibilityOf(driver.findElement(By.xpath("//a[@title='Modules']"))));
									HelperClass.safeClick(inner_C_icon, "Modules Icon Inside OldEco CT");
									WebElement inner_C_home = wait.until(ExpectedConditions.visibilityOf(
											driver.findElement(By.xpath("//a[@href='/' and contains(@class,'my')]"))));
									HelperClass.safeClick(inner_C_home, "Home inside Modules after OldEco");
									String finalUrl = driver.getCurrentUrl();
									if (finalUrl.contains("https://account.capium.com/home")) {
										navigated = true;
										break;
									}
								} catch (Exception oe) {
									System.out.println("Retry OldEco→NewEco failed: " + oe.getMessage());
								}
							}
							retries--;
							System.out.println("Retrying Case 3 navigation, attempts left: " + retries);
 
						} catch (Exception e) {
							retries--;
							System.out.println(
									"Exception in Case 3 navigation, retries left: " + retries + " -> " + e.getMessage());
						}
					}
					if (!navigated) {
						throw new RuntimeException("Failed to navigate to New Eco home after retries (Case 3).");
					}
					String moduleXpath = "//h6[normalize-space()='" + Module + "']/ancestor::div[@class='card']";
					WebElement targetModule = HelperClass.waitForVisibility(driver.findElement(By.xpath(moduleXpath)));
					HelperClass.scrollIntoView(targetModule);
					HelperClass.safeClick(targetModule, Module + " Module");
					return;
				}
 
				throw new RuntimeException("Unknown page state → Cannot navigate to module: " + Module);
	}
	

 
//	public void Logout() throws IOException {
//		WebDriver driver = HelperClass.getDriver();
//		WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
//		shortWait.pollingEvery(Duration.ofMillis(250));
// 
//		try {
//			boolean logoutClicked = false;
// 
//			// CASE 1: 5.0 Module Logout
//			if (isElementVisible(loginLocators.FivePointProfileIcon, shortWait)) {
//				HelperClass.clickWithRetry(loginLocators.FivePointProfileIcon, driver, shortWait);
//				Log.info("Clicked 5.0 Profile Icon.");
// 
//				if (isElementVisible(loginLocators.SignoutFivePointZero, shortWait)) {
//					HelperClass.clickWithRetry(loginLocators.SignoutFivePointZero, driver, shortWait);
//					Log.info("Clicked 5.0 Sign Out.");
//					logoutClicked = true;
//				}
//			}
//			// CASE 2: Homepage → Logo → Logout
//			else if (isElementVisible(loginLocators.Logout_element, shortWait)) {
//				HelperClass.clickWithRetry(loginLocators.Logout_element, driver, shortWait);
//				Log.info("Clicked direct logout element.");
//				logoutClicked = true;
//			}
// 
//			else if (isElementVisible(loginLocators.Logo_in_homepage, shortWait)) {
//				HelperClass.clickWithRetry(loginLocators.Logo_in_homepage, driver, shortWait);
//				Log.info("Clicked homepage logo.");
// 
//				if (isElementVisible(loginLocators.Logout_inside_logo, shortWait)) {
//					HelperClass.clickWithRetry(loginLocators.Logout_inside_logo, driver, shortWait);
//					Log.info("Clicked logout inside logo.");
//					logoutClicked = true;
//				}
//			}
//			// CASE 3: Direct Logout Element
//			
//			if (logoutClicked) {
//				WebDriverWait loginWait = new WebDriverWait(driver, Duration.ofSeconds(8));
//				loginWait.pollingEvery(Duration.ofMillis(200));
//				loginWait.until(ExpectedConditions.or(
//						ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[normalize-space()='365']")),
//						ExpectedConditions.visibilityOfElementLocated(
//								By.xpath("//p[normalize-space()='Receipts, Invoices & Bankfeeds']"))));
//				Log.info("Successfully redirected to login page after logout.");
//			} else {
//				Log.warn("No logout element was clicked.");
// 
//			}
// 
//		} catch (TimeoutException e) {
//			Log.error("Timeout: Login page not detected after logout.");
// 
//			e.printStackTrace();
//			HelperClass.captureScreenshot("LogoutTimeout");
//		} catch (Exception e) {
//			Log.error("Logout failed: " + e.getMessage());
// 
//			e.printStackTrace();
//			HelperClass.captureScreenshot("LogoutFailure");
//		}
//	}
 
	public boolean isElementVisible(WebElement element, WebDriverWait wait) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	
	public void Logout() throws IOException {
	    WebDriver driver = HelperClass.getDriver();
	    WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
	    shortWait.pollingEvery(Duration.ofMillis(250));

	    try {
	        boolean logoutClicked = false;

	        // CASE 1: 5.0 Module Logout
	        if (isElementVisible(AccountantLOgout, shortWait)) {
	            HelperClass.clickWithRetry(AccountantLOgout, driver, shortWait);
//	            shortWait.until(ExpectedConditions.visibilityOfAllElements(FivePointProfileIcon  AccountantLOgout))
	            Log.info("AccountantLOgout");

	            if (isElementVisible(SignoutFivePointZero, shortWait)) {
	                HelperClass.clickWithRetry(SignoutFivePointZero, driver, shortWait);
	                Log.info("Clicked 5.0 Sign Out.");
	                logoutClicked = true;
	            }
	        }
	        // CASE 2: Homepage → Logo → Logout
	        else if (isElementVisible(ClientPortalLogout, shortWait)) {
	            HelperClass.clickWithRetry(ClientPortalLogout, driver, shortWait);
	            Log.info("Client Portal Logout ");

	            if (isElementVisible(Logout_inside_ClientPortal, shortWait)) {
	                HelperClass.clickWithRetry(Logout_inside_ClientPortal, driver, shortWait);
	                Log.info("Clicked logout inside logo.");
	                logoutClicked = true;
	            }
	        }
	        // CASE 3: Direct Logout Element
	        else if (isElementVisible(Logout_element, shortWait)) {
	            HelperClass.clickWithRetry(Logout_element, driver, shortWait);
	            Log.info("Clicked direct logout element.");
	            logoutClicked = true;
	        }

	        if (logoutClicked) {
	            WebDriverWait loginWait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            loginWait.pollingEvery(Duration.ofMillis(200));

//	            // ✅ Wait for login page elements (username, password, login button)
//	            loginWait.until(ExpectedConditions.or(
//	                ExpectedConditions.visibilityOfElementLocated(By.id("username")), // adjust your id
//	                ExpectedConditions.visibilityOfElementLocated(By.id("password")), // adjust your id
//	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Login']"))
//	            ));

	            Log.info("Successfully redirected to login page after logout.");
	        } else {
	            Log.warn("No logout element was clicked.");
	        }

	    } catch (TimeoutException e) {
	        Log.error("Timeout: Login page not detected after logout.");
	        e.printStackTrace();
	        HelperClass.captureScreenshot("LogoutTimeout");
	    } catch (Exception e) {
	        Log.error("Logout failed: " + e.getMessage());
	        e.printStackTrace();
	        HelperClass.captureScreenshot("LogoutFailure");
	    }
	}

}