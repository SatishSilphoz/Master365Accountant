package com.Capium365.StepDefination;

import org.openqa.selenium.By;

import com.Capium.Utilites.HelperClass;
import com.Capium.Utilites.StepTracker;
import com.Capium365.Actions.Capium365_BankTab_Actions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Capium365_BankTab_Stepdefination {

	Capium365_BankTab_Actions bankpage = new Capium365_BankTab_Actions();

	@Given("Click on bank tab")
	public void click_on_bank_tab() throws Exception {
		bankpage.clickOnBankTab();
		StepTracker.setCurrentStep("Click on bank tab");
		
	}

	@Then("Verify bank tab")
	public void verify_bank_tab() {
		bankpage.Verifybanktab();
		StepTracker.setCurrentStep("Verify bank tab");
		
	}

	@Given("Click on expand icon")
	public void click_on_expand_icon() throws Exception {
		bankpage.Clickonexpandicon();
		StepTracker.setCurrentStep("Click on expand icon");
	}

	@Then("Validate bank accounts")
	public void validate_bank_accounts() {
		bankpage.Validatebankaccounts();
		StepTracker.setCurrentStep("Validate bank accounts");

	}

	@Given("Click on add new account")
	public void click_on_add_new_account() throws Exception {
		bankpage.Clickonaddnewaccount();
		StepTracker.setCurrentStep("Click on add new account");
	}

	@Then("Continue with the following steps")
	public void navigate_to_true_layer_page_and_select_page() throws Exception {
		bankpage.Continuewiththefollowingsteps();
		StepTracker.setCurrentStep("Continue with the following steps");
	}

	@Given("Delete account")
	public void select_bank_account() throws Exception {
		bankpage.Deleteaccount();
		StepTracker.setCurrentStep("Delete account");
	}

	@Then("Enter text in the search text field and Verify data")
	public void verify_data() throws Exception {
		bankpage.EntertextinthesearchtextfieldandVerifydata();
		StepTracker.setCurrentStep("Enter text in the search text field and Verify data");
	}

	@Given("Click on date dropdown")
	public void click_on_date_dropdown() throws Exception {
		bankpage.Clickondatedropdown();
		StepTracker.setCurrentStep("Click on date dropdown");
		Hooks.DetailsInfo("Click on date dropdown");
		//Hooks.logInfo("Click on date dropdown");

	}

	// Export
	@Given("Click on three dot menu")
	public void Click_on_three_dot_menu() throws Exception {
		bankpage.exportthreedotmenu();
		StepTracker.setCurrentStep("Click on three dot menu");
		Hooks.DetailsInfo("Click on three dot menu");
	}

	@Given("click on export to excel")
	public void click_on_export_to_excel() {
		bankpage.exporttoexcel();
		StepTracker.setCurrentStep("click on export to excel");
		Hooks.DetailsInfo("click on export to excel");
	}

	@Given("click on export to csv")
	public void click_on_export_to_csv() throws Exception {
		bankpage.exporttocsv();
		StepTracker.setCurrentStep("click on export to csv");
		Hooks.DetailsInfo("click on export to csv");
	}

	@Given("click on export to pdf")
	public void click_on_export_to_pdf() {
		bankpage.exporttopdf();
		StepTracker.setCurrentStep("click on export to pdf");
		Hooks.DetailsInfo("click on export to pdf");
	}

	@Then("verify headers")
	public void verify_headers() throws Exception {
		bankpage.verifyheaders();
		StepTracker.setCurrentStep("verify headers");
		Hooks.DetailsInfo("verify headers");
	}

	@Given("click on refresh account")
	public void click_on_refresh_account() throws Exception {
		bankpage.clickonrefreshaccount();
		StepTracker.setCurrentStep("click on refresh account");
	}

	@Given("Click on pagination dropdown and verify the records based on dropdown value")
	public void click_on_pagination_dropdown() throws Exception {
		bankpage.Clickonpaginationdropdownandverifytherecordsbasedondropdownvalue();
		StepTracker.setCurrentStep("Click on pagination dropdown and verify the records based on dropdown value");
	}

	@Then("Click on each page number")
	public void click_on_each_page_number() throws Exception {
		bankpage.Clickoneachpagenumber();
		StepTracker.setCurrentStep("Click on each page number");
	}

	@Then("verify previoud button is disabled whenever the first page number is highlighted")
	public void verify_previoud_button_is_disabled_whenever_the_first_page_number_is_highlighted() {
		bankpage.verifyprevioudbuttonisdisabledwheneverthefirstpagenumberishighlighted();
		StepTracker.setCurrentStep("verify previoud button is disabled whenever the first page number is highlighted");
	}

	@Then("verify next button is disabled whenever the last page number is highlighted")
	public void verify_next_button_is_disabled_whenever_the_last_page_number_is_highlighted() throws Exception {
		bankpage.verifynextbuttonisdisabledwheneverthelastpagenumberishighlighted();
		StepTracker.setCurrentStep("verify next button is disabled whenever the last page number is highlighted");
	}

	@Given("click on goto TF and change the page")
	public void click_on_goto_tf_an_chanage_the_page() throws Exception {
		bankpage.clickongotoTFandchangethepage();
		StepTracker.setCurrentStep("click on goto TF and change the page");
	}

	@Given("go to settings and click on business")
	public void go_to_settings_and_click_on_business() throws Exception {
		bankpage.gotosettingsandclickonbusiness();
		StepTracker.setCurrentStep("go to settings and click on business");
	}

	@Then("Compare the bank accounts in bank tab and bussiness tab")
	public void get_the_data_of_bank_account_and_store() throws Exception {
		bankpage.Comparethebankaccountsinbanktabandbussinesstab();
		StepTracker.setCurrentStep("Compare the bank accounts in bank tab and bussiness tab");

	}

	@Then("Click on check box for id and export to excel")
	public void click_on_check_box_for_id_and_export_to_excel() throws Exception {
		bankpage.Clickoncheckboxforidandexporttoexcel();
		StepTracker.setCurrentStep("Click on check box for id and export to excel");
	}

	@Then("Click on check box for id and export to csv")
	public void click_on_check_box_for_id_and_export_to_csv() throws Exception {
		bankpage.Clickoncheckboxforidandexporttocsv();
		StepTracker.setCurrentStep("Click on check box for id and export to csv");
	}

	@Then("Click on check box for id and export to pdf")
	public void click_on_check_box_for_id_and_export_to_pdf() throws Exception {
		bankpage.Clickoncheckboxforidandexporttopdf();
		StepTracker.setCurrentStep("Click on check box for id and export to pdf");
	}

	@Then("Click on check box and clcik on cross mark")
	public void click_on_check_box_and_clcik_on_cross_mark() throws Exception {
		bankpage.Clickoncheckboxandclcikoncrossmark();
		StepTracker.setCurrentStep("Click on check box and clcik on cross mark");
	}

	@Then("enter text in search text field and verify")
	public void enter_in_text_in_search_text_field_and_verify() throws Exception {
		bankpage.entertextinsearchtextfieldandverify();
		StepTracker.setCurrentStep("enter text in search text field and verify");
	}

	@Then("Click on cross mark in search text field and verify the data is cleared")
	public void click_on_cross_mark_in_search_text_field_and_verify_the_data_is_cleared() throws Exception {
		bankpage.Clickoncrossmarkinsearchtextfieldandverifythedataiscleared();
		StepTracker.setCurrentStep("Click on cross mark in search text field and verify the data is cleared");
	}
	
	@Given("Click on Bank Rules")
	public void click_on_bank_rules() throws Throwable {
	   bankpage.ClickonBankRulesMenu();
	}

	@Then("Validate Bank Rules Main Grid Should Display")
	public void validate_bank_rules_main_grid_should_display() throws Throwable {
	    bankpage.ValidateBankRulesMainGrid();
	}
	

	@Given("Click on Create Rules")
	public void click_on_create_rules() throws Throwable {
	   bankpage.ClickonCreateRule();
	}

	@Then("Validate Success Message")
	public void validate_success_message() {
	    bankpage.ValidateRuleSuccessMessage();
		
	}
	
	@Given("Enter All Mandatory Detailsrules Grid")
	public void enter_all_mandatory_detailsrules_grid() throws Throwable {
	    
		bankpage.EnterAllMandatoryDetails();
	}
	
	@Then("Click on Money Out Rules")
	public void click_on_money_out_rules() throws Throwable {
	    bankpage.ClickonMoneyOutRuleMenu();
	}

	@Then("Validate Money Out Rules Main Grid Should Display")
	public void validate_money_out_rules_main_grid_should_display() {
	    bankpage.ValidateMoneyoutRulesMainGrid();
	}
    
	
	@Then("Enter All Mandatory Details MoneyOutrules Grid")
	public void enter_all_mandatory_details_money_outrules_grid() throws Throwable {
	    bankpage.EnterAllMandatoryDrtailsForMoneyOutRules();
		
	}

	@Then("Validate Rules Should Display in the Main Grid")
	public void validate_rules_should_display_in_the_main_grid() {
	    bankpage.ValidateMoneyOutRuleisCreatedornot();
		
	}
	
	@Given("Search money In Rules")
	public void search_money_in_rules() throws Throwable {
	    bankpage.SearchRules();
	}

	@Then("Validate Rules Should Display")
	public void validate_rules_should_display() throws Throwable {
	    bankpage.ValdiateSearchRule();
	}
	
	@Given("Click on All Status dropdown and Validate")
	public void click_on_all_status_dropdown_and_validate() throws Throwable {
	    bankpage.SelectRuleStatusDropdownandVerify();
		
	}
	
	@Given("Click on Date Dropdown and Validate")
	public void click_on_date_dropdown_and_validate() throws Throwable {
	    bankpage.ClickonDateDropdownforRulesGrid();	
	    
	}
	
	@Given("MouseOver and Edit Rule")
	public void mouse_over_and_edit_rule() throws Throwable {
	   bankpage.MousehverandEdittheRule();
	}

	@Then("Validate Edit Rule Page Should Display")
	public void validate_edit_rule_page_should_display() throws Throwable {
	    bankpage.ValidateEditRulePage();
	}
	
	@Given("MouseOver and Delete Rule")
	public void mouse_over_and_delete_rule() throws Throwable {
	    bankpage.MousehoverandDeleteRule();
	}

	@Then("Validate Delete Success Message")
	public void validate_delete_success_message() {
	   bankpage.ValidateSuccessMessage();
	}
	
	@Given("Mousehover and click on Archive button")
	public void mousehover_and_click_on_archive_button() throws Throwable {
	    bankpage.MousehoverandArchiveRule();
		
	}

	@Then("Validate Archive Success mesaage")
	public void validate_archive_success_mesaage() throws Throwable {
	   bankpage.ValidateArchiveSuccessMessage();
		
	}
	
	@Given("Mousehover and click on UnArchive button")
	public void mousehover_and_click_on_un_archive_button() throws Throwable {
	    bankpage.MousehoverandClickonUnarchivebutton();
	}

	@Then("Validate UnArchive Success mesaage")
	public void validate_un_archive_success_mesaage() throws Throwable {
	    bankpage.ValidateRestoreSuccessMessage();
	}
	
	@Given("Select CheckBox rules menu")
	public void select_check_box_rules_menu() throws Throwable {
	    bankpage.Clickonbankrulecheckbox();
	}
	
	@Then("Click on Copy button")
	public void click_on_copy_button() throws Throwable {
	   bankpage.ClickonCopyFooterButton();
	}

	@Then("Validate Copy Success Message")
	public void validate_copy_success_message() throws Throwable {
	    bankpage.ValidateCopySuccessMessage();
	}

	@Then("Click on Delete buttonfooter")
	public void click_on_delete_buttonfooter() throws Throwable {
	    bankpage.ClickonFooterDeletebutton();
	    
	}

	@Then("Click on Excel button footer")
	public void click_on_excel_button_footer() throws Throwable {
	    bankpage.ClikonFooterExcelbutton();
	}

	@Then("Click on CSV button")
	public void click_on_csv_button() throws Throwable {
		bankpage.ClickonFooterCsvButton();
	   
	}

	@Then("Click on PDF button")
	public void click_on_pdf_button() throws Throwable {
	    bankpage.ClickonFooterPdfbutton();
	}

	@Then("Click on Archive button footer")
	public void click_on_archive_button_footer() throws Throwable {
		bankpage.ClickonFooterArchivebutton();
	   
	}

	@Then("Click on Restore button footer")
	public void click_on_restore_button_footer() throws Throwable {
	    bankpage.ClickonFooterRestorebutton();
	}
   
	@Then("Search money Out Rules")
	public void search_money_out_rules() throws Throwable {
	    bankpage.SearchMoneyOutRule();
	}
	
	@Given("Search IncomeTransaction")
	public void search_income_transaction() throws Throwable {
	    bankpage.ClickonSearchbarandSearch();
	}

	@Given("Select the Transaction and CLick on Create Journal")
	public void select_the_transaction_and_c_lick_on_create_journal() throws Throwable {
	    bankpage.SelectId();
	}

	@Then("Click on Reconcile button")
	public void click_on_reconcile_button() throws Throwable {
		bankpage.ClickonReconcilebutton();
	    
	}
	
	@Given("Enter All Mandatory Fieldss")
	public void enter_all_mandatory_fieldss() throws Throwable {
		bankpage.Createjournal();
	    
		
	}
	
	@Then("Veriy Reconcile Tranction")
	public void veriy_reconcile_tranction() throws Throwable {
	   bankpage.SelectReconcilebuttonandVerify();
	}
	
	@Then("Click on Rule Of  Reconcile Transaction")
	public void click_on_rule_of_reconcile_transaction() throws Throwable {
	    bankpage.ClickonRuleofReconcileTransactions();
	}

	@Then("Click on publish button")
	public void click_on_publish_button() throws Throwable {
	    bankpage.ClickonPublishbutton();
	}
	
	@Then("Veriy JournalMainGrid")
	public void veriy_journal_main_grid() throws Throwable {
	    bankpage.VerifyJournalInmainGrid();
	}

	@Then("Click on Task Menu and Journals in Bk")
	public void click_on_task_menu_and_journals_in_bk() throws Throwable {
	    bankpage.ClickonTaskandJournalMenuinBk();
	}

	@Then("Verify Journal in Bk")
	public void verify_journal_in_bk() throws Throwable {
	    bankpage.Verifyjournalinbk();
	}
    
	
	@Given("Click on Add Journal")
	public void click_on_add_journal() throws Throwable {
	   bankpage.ClickonAddJournalfromaingrid();
	}

	@Then("Verify Add Journal Page Should Display")
	public void verify_add_journal_page_should_display() throws Throwable {
	    bankpage.VerifyAddJournalisDisplyingornot();
	}
	
	@Given("Click on Add Rule buton")
	public void click_on_add_rule_buton() throws Throwable {
	    bankpage.ClickonAddRuleFromMainGrid();
	}

	@Then("Verify Create Rule Page Should Display")
	public void verify_create_rule_page_should_display() throws Throwable {
	    bankpage.VerifyCreateRulePageShouldDisplay();
	}
	
	@Then("Validate Duplicate Error Message")
	public void validate_duplicate_error_message() {
	   
	}

	@Given("Mousehover and Clickon Query Transaction")
	public void mousehover_and_clickon_query_transaction() throws Throwable {
	    bankpage.MousehoverandClickonQueryTransaction();
	}

	@Then("Query Tab Should Display in Edit Transaction Page")
	public void query_tab_should_display_in_edit_transaction_page() throws Throwable {
	    bankpage.validatequeryPage();
	}
    
	
	@Given("Searrch ExpenseTransaction For Upload Receipt")
	public void searrch_expense_transaction_for_upload_receipt() throws Throwable {
	    bankpage.CLickonSearchbarandsearchforuploadreceipt();
	}

	@Given("Click on Upload Receipt button Match tab")
	public void click_on_upload_receipt_button_match_tab() throws Throwable {
	    bankpage.UploadreceiptFromMatchTab();
	}

	@Then("Click on Uplad receipt ID")
	public void click_on_uplad_receipt_id() {
		bankpage.ClickonuploadreceiptLink();
	    
	}

	@Then("Add Same amount as transaction amount")
	public void add_same_amount_as_transaction_amount() throws Throwable {
	    bankpage.EnterTotalNetbeforeDiscount();
	}

	@Then("Validate Match Tab in Transaction main Grid")
	public void then_validate_match_tab_in_transaction_main_grid() throws Throwable {
	    bankpage.ValidateMatchTransaction();
	}
	
	@Given("Searrch ExpenseTransaction For Upload Invoice")
	public void searrch_expense_transaction_for_upload_invoice() throws Throwable {
	   bankpage.ClickonSearchbarandSearchforUplaodInvoice();
	}

	@Given("Click on Upload Invoice button Match tab")
	public void click_on_upload_invoice_button_match_tab() throws Throwable {
	    bankpage.UploadInvoiceFromMatchTab();
	}

	@Then("Click on Uplad Invoice ID")
	public void click_on_uplad_invoice_id() {
	   bankpage.ClickonuploadreceiptLink();
	}

	@Then("Add Same amount as transaction amount for Income")
	public void add_same_amount_as_transaction_amount_for_income() throws Throwable {
	    bankpage.EnterTotalNetBeforediacountforInvoice();
	}

	@Then("Validate Match Tab in Transaction main Grid for Income")
	public void validate_match_tab_in_transaction_main_grid_for_income() {
	   bankpage.ValidateMatchTransactionForInvoice();
	}
	
	@Given("Searrch ExpenseTransaction For Create Journal")
	public void searrch_expense_transaction_for_create_journal() throws Throwable {
	    bankpage.ClickonSearchbarandSearchforCreateJournal();
	}

	@Then("Click on Create Journal")
	public void click_on_create_journal() throws Throwable {
		bankpage.CreateJournalForEditTransaction();
	    
	}

	@Then("Enter AllMadnatoryDetails For AddJournal")
	public void enter_all_madnatory_details_for_add_journal() throws Throwable {
	    bankpage.CreatejournalFromEditTrnsactionID();
	}
	
	@Then("Click on Journal Tab")
	public void click_on_journal_tab() throws Throwable {
	    bankpage.ClickonJournaltab();
	}



}
