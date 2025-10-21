package com.Capium365.StepDefination;

import java.io.IOException;

import org.openqa.selenium.TimeoutException;

import com.Capium.Utilites.Log;
import com.Capium.Utilites.StepTracker;
import com.Capium365.Actions.Capium365_InvoicesTab_Invoices_Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Capium365_InvoicesTab_Invoices_Stepdefination {

	Capium365_InvoicesTab_Invoices_Actions InvoiceActions=new Capium365_InvoicesTab_Invoices_Actions();
	@Given("Click on invoice and verify page")
	public void click_on_invoice_and_verify_page() throws InterruptedException {
 
		InvoiceActions.Clickoninvoiceandverifypage();
		
		StepTracker.setCurrentStep("Click on invoice and verify page");
		Log.info("Click on invoice and verify page");		
	}
 
	@Then("get customers count and validate")
	public void get_customers_count_and_validate() throws InterruptedException {
 
      InvoiceActions.getcustomerscountandvalidate();
		
		StepTracker.setCurrentStep("get customers count and validate");
		Log.info("get customers count and validate");		
	}
 
	@Then("get invoice count and validate")
	public void get_invoice_count_and_validate() throws InterruptedException {
 
      InvoiceActions.getinvoicecountandvalidate();
		
		StepTracker.setCurrentStep("get invoice count and validate");
		Log.info("get invoice count and validate");	
	}
 
	@Then("Verify total raised count")
	public void verify_total_raised_count() throws InterruptedException {
 
      InvoiceActions.Verifytotalraisedcount();
		
		StepTracker.setCurrentStep("Verify total raised count");
		Log.info("Verify total raised count");			
	}
 
	@Then("Verify total recieved count")
	public void verify_total_recieved_count() throws InterruptedException {
 
      InvoiceActions.Verifytotalrecievedcount();
		
		StepTracker.setCurrentStep("Verify total recieved count");
		Log.info("Verify total recieved count");	
	}
 
	@Then("Verify total due count")
	public void verify_total_due_count() throws InterruptedException {
 
     InvoiceActions.Verifytotalduecount();
		
		StepTracker.setCurrentStep("Verify total due count");
		Log.info("Verify total due count");	
	}
 
	@Then("Click on add invoice and verify page")
	public void click_on_add_invoice_and_verify_page() throws InterruptedException {
 
     InvoiceActions.Clickonaddinvoiceandverifypage();
		
		StepTracker.setCurrentStep("Click on add invoice and verify page");
		Log.info("Click on add invoice and verify page");	
	}
 
	@Then("Click on edit company details without giving man.details and verify")
	public void click_on_edit_company_details_without_giving_man_details_and_verify() throws IOException, InterruptedException {
 
     InvoiceActions.Clickoneditcompanydetailswithoutgivingmandetailsandverify();
		
		StepTracker.setCurrentStep("Click on edit company details without giving man.details and verify");
		Log.info("Click on edit company details without giving man.details and verify");	
	}
 
	@Then("Click on edit company details with giving man.details and verify")
	public void click_on_edit_company_details_with_giving_man_details_and_verify() throws InterruptedException {
 
        InvoiceActions.Clickoneditcompanydetailswithgivingmandetailsandverify();
		
		StepTracker.setCurrentStep("Click on edit company details with giving man.details and verify");
		Log.info("Click on edit company details with giving man.details and verify");		
	}
 
	@Then("click on add customer and verify page")
	public void click_on_add_customer_and_verify_page() throws InterruptedException {
 
      InvoiceActions.clickonaddcustomerandverifypage();
		
		StepTracker.setCurrentStep("click on add customer and verify page");
		Log.info("click on add customer and verify page");			
	}
 
	@Then("Fill the mandatory fields details and save")
	public void fill_the_mandatory_details_and_save() throws InterruptedException {
 
      InvoiceActions.Fillthemandatorydetailsandsave();
		
		StepTracker.setCurrentStep("Fill the mandatory details and save");
		Log.info("Fill the mandatory details and save");	
	}
 
	@Then("Fill the mandatory details and click add row and save")
	public void fill_the_mandatory_details_and_click_add_row_and_save() throws InterruptedException {
 
       InvoiceActions.Fillthemandatorydetailsandclickaddrowandsave();
		
		StepTracker.setCurrentStep("Fill the mandatory details and click add row and save");
		Log.info("Fill the mandatory details and click add row and save");	
		
	}
 
	@Then("select the customer and verify details")
	public void select_the_customer_and_verify_details() throws InterruptedException {
 
        InvoiceActions.selectthecustomerandverifydetails();
		
		StepTracker.setCurrentStep("select the customer and verify details");
		Log.info("select the customer and verify details");	
		
	}
 
	@Then("click on settings then save and verify")
	public void click_on_settings_then_save_and_verify() throws InterruptedException {
 
       InvoiceActions.clickonsettingsandsaveandverify();
		
		StepTracker.setCurrentStep("click on settings and save and verify");
		Log.info("click on settings and save and verify");	
	}
 
	@Then("select due date and verify in invoices")
	public void select_due_date_and_verify_in_invoices() throws TimeoutException, IOException, InterruptedException {
 
       InvoiceActions.selectduedateandverifyininvoices();
		
		StepTracker.setCurrentStep("select due date and verify in invoices");
		Log.info("select due date and verify in invoices");	
		
	}
 
	@Then("check repeat invoice check box and verify invoice")
	public void check_repeat_invoice_check_box_and_verify_invoice() throws InterruptedException, TimeoutException {
 
		InvoiceActions.checkrepeatinvoicecheckboxandverifyinvoice();
 
		StepTracker.setCurrentStep("check repeat invoice check box and verify invoice");
		Log.info("check repeat invoice check box and verify invoice");	
		
	}
 
	@Then("click on discount option and verify the value")
	public void click_on_discount_option_and_verify_the_value() throws TimeoutException, InterruptedException {
 
		InvoiceActions.clickondiscountoptionandverifyvalue();
 
		StepTracker.setCurrentStep("click on discount option and verify value");
		Log.info("click on discount option and verify value");		
		
	}
 
	@Then("add item and verify")
	public void add_item_and_verify() throws TimeoutException, InterruptedException {
 
 
		InvoiceActions.additemandverify();
		
		StepTracker.setCurrentStep("add item and verify");
		Log.info("add item and verify");		
		
	}
 
	@Then("select existing item")
	public void select_existing_item() throws TimeoutException {
 
 
		InvoiceActions.selectexistingitem();
		
		StepTracker.setCurrentStep("select existing item");
		Log.info("select existing item");		
	}
 
	@Then("click on add bank and enter man.details")
	public void click_on_add_bank_and_enter_man_details() throws InterruptedException, TimeoutException {
 
         InvoiceActions.clickonaddbankandentermandetails();
		
		
		StepTracker.setCurrentStep("click on add bank and enter man.details");
		Log.info("click on add bank and enter man.details");			
	}
 
	@Then("select existing bank account")
	public void select_existing_bank_account() throws InterruptedException, TimeoutException {
 
       InvoiceActions.selectexistingbankaccount();
		
		
		StepTracker.setCurrentStep("click on add bank and enter man.details");
		Log.info("click on add bank and enter man.details");	
		
	}
 
	@Then("Click on save and new and verify invoice")
	public void click_on_save_and_new_and_verify_invoice() throws InterruptedException {
 
          InvoiceActions.Clickonsaveandnewandverifyinvoice();
		
		StepTracker.setCurrentStep("Click on save and new and verify invoice");
		Log.info("Click on save and new and verify invoice");		
		
	}
 
	@Then("Click on save and continue and verify invoice")
	public void click_on_save_and_continue_and_verify_invoice() throws InterruptedException {
 
       InvoiceActions.Clickonsaveandcontinueandverifyinvoice();
		
		StepTracker.setCurrentStep("Click on save and continue and verify invoice");
		Log.info("Click on save and continue and verify invoice");		
	}
 
	@Then("Click on save and exit and verify invoice")
	public void click_on_save_and_exit_and_verify_invoice() throws InterruptedException {
 
       InvoiceActions.Clickonsaveandexitandverifyinvoice();
		
		StepTracker.setCurrentStep("Click on save and exit and verify invoice");
		Log.info("Click on save and exit and verify invoice");		
	}
 
	@Then("Click on cancel changes and verify the details")
	public void click_on_cancel_changes_and_verify_the_details() throws InterruptedException, IOException {
 
       InvoiceActions.Clickoncancelchangesandverifydetails();
		
		StepTracker.setCurrentStep("Click on cancel changes and verify details");
		Log.info("Click on cancel changes and verify details");	
	}
 
 
	@Then("click on add new invoice plus button and verify")
	public void click_on_add_new_invoice_plus_button_and_verify() throws InterruptedException {
 
      InvoiceActions.clickonaddnewinvoiceplusbuttonandverify();
		
		StepTracker.setCurrentStep("click on add new invoice plus button and verify");
		Log.info("click on add new invoice plus button and verify");	
		
	}
 
	@Then("check the checkbox and verify options are enabling")
	public void check_the_checkbox_and_verify_options_are_enabling() throws InterruptedException {
 
 
		InvoiceActions.checkthecheckboxandverifyoptionsareenabling();
		
		StepTracker.setCurrentStep("check the checkbox and verify options are enabling");
		Log.info("check the checkbox and verify options are enabling");	
		
	}
 
	@Then("verify wxport to excel")
	public void verify_wxport_to_excel() throws InterruptedException {
 
 
		InvoiceActions.verifywxporttoexcel();
		
		StepTracker.setCurrentStep("verify wxport to excel");
		Log.info("verify wxport to excel");	
	}
 
	@Then("verify export to csv")
	public void verify_export_to_csv() throws InterruptedException {
 
		InvoiceActions.verifyexporttocsv();
 
		StepTracker.setCurrentStep("verify export to csv");
		Log.info("verify export to csv");	
	}
 
	@Then("verify export to pdf")
	public void verify_export_to_pdf() throws InterruptedException {
 
       InvoiceActions.exporttopdf();
		
		StepTracker.setCurrentStep("verify export to pdf");
		Log.info("verify export to pdf");
		
	}
 
	@Then("enter invoice name and verify")
	public void enter_invoice_name_and_verify() throws InterruptedException {
 
     InvoiceActions.enterinvoicenameandverify();
		
		StepTracker.setCurrentStep("enter invoice name and verify");
		Log.info("enter invoice name and verify");
	}
 
	@Then("click click on all status and verify")
	public void click_click_on_all_status_and_verify() throws TimeoutException, InterruptedException {
 
      InvoiceActions.clickclickonallstatusandverify();
		
		StepTracker.setCurrentStep("click click on all status and verify");
		Log.info("click click on all status and verify");	
	}
 
	@Then("click on all time status and verify")
	public void click_on_all_time_status_and_verify() throws TimeoutException, InterruptedException, IOException {
 
     InvoiceActions.clickonalltimestatusandverify();
		
		
		StepTracker.setCurrentStep("click on all time status and verify");
		Log.info("click on all time status and verify");	
		
	}
 
	@Then("click on invoice check box and verify enabling options")
	public void click_on_invoice_check_box_and_verify_enabling_options() throws InterruptedException {
 
     InvoiceActions.clickoninvoicecheckboxandverifyenablingoptions();
		
		StepTracker.setCurrentStep("click on invoice check box and verify enabling options");
		Log.info("click on invoice check box and verify enabling options");	
	}
 
	@Then("click on export report as excel")
	public void click_on_export_report_as_excel() throws InterruptedException {
 
     InvoiceActions.clickonexportreportasexcel();
		
		StepTracker.setCurrentStep("click on export report as excel");
		Log.info("click on export report as excel");	
	}
 
	@Then("click on export report as csv")
	public void click_on_export_report_as_csv() throws InterruptedException {
 
     InvoiceActions.clickonexportreportascsv();
		
		StepTracker.setCurrentStep("click on export report as csv");
		Log.info("click on export report as csv");	
	}
 
	@Then("click on export report as pdf")
	public void click_on_export_report_as_pdf() throws InterruptedException {
 
 
		InvoiceActions.clickonexportreportaspdf();
		
		StepTracker.setCurrentStep("click on export report as pdf");
		Log.info("click on export report as pdf");	
	}
 
	@Then("click and select page number")
	public void click_and_select_page_number() throws TimeoutException, InterruptedException {
 
 
		InvoiceActions.clickandselectpagenumber();
		
		StepTracker.setCurrentStep("click and select page number");
		Log.info("click and select page number");	
	}
 
	@Then("click and verify previous button")
	public void click_and_verify_previous_button() throws InterruptedException {
 
    InvoiceActions.clickandverifypreviousbutton();
		
		StepTracker.setCurrentStep("click and verify previous button");
		Log.info("click and verify previous button");	
	}
 
	@Then("click and verify next button")
	public void click_and_verify_next_button() throws InterruptedException {
 
 
		InvoiceActions.clickandverifynextbutton();
		
		
		StepTracker.setCurrentStep("click and verify next button");
		Log.info("click and verify next button");	
		
	}
	
	@Then("Click on Approve button")
	public void click_on_approve_button() throws Throwable {
		
		
		InvoiceActions.ClickonApproveButton();
	    
		StepTracker.setCurrentStep("Click on Approve button");
		Log.info("Click on Approve button");	
		
	}

	@Then("Valiate Success Message")
	public void valiate_success_message() throws Throwable {
	    
		InvoiceActions.VerifyApproveButton();
		
		StepTracker.setCurrentStep("Valiate Success Message");
		Log.info("Valiate Success Message");	
		
	}
	
	@Then("Click on Edit Invoice")
	public void click_on_edit_invoice() throws Throwable {
		
	    InvoiceActions.ClickonEditIcon();
		
	    StepTracker.setCurrentStep("Click on Edit Invoice");
		Log.info("Click on Edit Invoice");
	}

	@Then("Approve Invoice From Edit Page and Verify")
	public void approve_invoice_from_edit_page_and_verify() throws Throwable {
	    
		InvoiceActions.ApproveInvoiceFromEditInvoicePage();
		
		InvoiceActions.VerifyApproveButton();		
		
		StepTracker.setCurrentStep("Approve Invoice From Edit Page and Verify");
		Log.info("Approve Invoice From Edit Page and Verify");
	}
	
	@Then("Click on Publish button")
	public void click_on_publish_button() throws Throwable {
		
	    InvoiceActions.ClickonPublishIcon();
	    
	    StepTracker.setCurrentStep("Click on Publish button");
		Log.info("Click on Publish button");
	}

	@Then("Veriy Publish Success Message")
	public void veriy_publish_success_message() {
		
	    InvoiceActions.ValidateInvoiceSuccessMessage();
	    
	    StepTracker.setCurrentStep("Veriy Publish Success Message");
		Log.info("Veriy Publish Success Message");
    }
	
	@Then("Click on C Icon and click on Bookkeeping Module")
	public void click_on_c_icon_and_click_on_bookkeeping_module() throws Throwable {
		
	    InvoiceActions.CickonCIconandBookkeepingModule();
	    
	    StepTracker.setCurrentStep("Click on C Icon and click on Bookkeeping Module");
		Log.info("Click on C Icon and click on Bookkeeping Module");
	}

	@Then("Search Client Name in Bookkeeping Module and Click")
	public void search_client_name_in_bookkeeping_module_and_click() throws Throwable {
		
	    InvoiceActions.ClickonSearchbarandSearchCientName();
	    
	    StepTracker.setCurrentStep("Search Client Name in Bookkeeping Module and Click");
		Log.info("Search Client Name in Bookkeeping Module and Click");
	}

	@Then("Click on SalesInvoice Tab in bk3dotzero")
	public void click_on_sales_tab_in_bk3dotzero() throws Throwable {
	    
		InvoiceActions.ClickonSalesMenu();
		
		 StepTracker.setCurrentStep("Click on SalesInvoice Tab in bk3dotzero");
			Log.info("Click on SalesInvoice Tab in bk3dotzero");
	}

	

	@Then("Search Publish Invoice and Verify")
	public void search_publish_invoice_and_verify() throws Throwable {
	    
		InvoiceActions.SearchInvoiceandVerify();
		
		StepTracker.setCurrentStep("Search Publish Invoice and Verify");
		Log.info("Search Publish Invoice and Verify");
	}
	
	@Then("Click on ApproveandPublish button")
	public void click_on_approveand_publish_button() throws Throwable {
	    
		InvoiceActions.ClickonApproveandPublishbutton();
		
		StepTracker.setCurrentStep("Click on ApproveandPublish button");
		Log.info("Click on ApproveandPublish button");
	}

	@Then("Verify PublishsuccessMessage")
	public void verify_publishsuccess_message() {
	    
		InvoiceActions.ValidateInvoiceSuccessMessage();
		
		StepTracker.setCurrentStep("Verify PublishsuccessMessage");
		Log.info("Verify PublishsuccessMessage");
		
	}
	
	@Then("Click on Unpublishbutton")
	public void click_on_unpublishbutton() throws Throwable {
	    
		InvoiceActions.ClickonUnpuclishButton();
		
		StepTracker.setCurrentStep("Click on Unpublishbutton");
		Log.info("Click on Unpublishbutton");
	}

	@Then("Verify Unpublish Success Message")
	public void verify_unpublish_success_message() throws Throwable {
	    
		InvoiceActions.VerifyUnpublishSuccessMessage();
		
		StepTracker.setCurrentStep("Verify Unpublish Success Message");
		Log.info("Verify Unpublish Success Message");
	}
	
	@Then("Click On Reject button In Invoice")
	public void click_on_reject_button_in_invoice() throws Throwable {
	    InvoiceActions.ClickonRejectbuttonInvoiceMainGrid();
	}

	@Then("Validate Reject Message")
	public void validate_reject_message() {
		InvoiceActions.ValidateRejectSuccessMessage();
	}
	
	@Then("Select Checkbox for search Invoice")
	public void select_checkbox_for_search_invoice() throws Throwable {
	    InvoiceActions.Clickoninvoicecheckbox();
	}

	@Then("Click on Mark as Paid footer option")
	public void click_on_mark_as_paid_footer_option() throws Throwable {
	    InvoiceActions.clickonmarkaspaid();
	}

	@Then("Validate mark as paid Success Message")
	public void validate_mark_as_paid_success_message() throws Throwable {
	    InvoiceActions.validateMarkasPaid();
	}

	@Then("Click on Mark as approved footer option")
	public void click_on_mark_as_approved_footer_option() throws Throwable {
	    InvoiceActions.ClickonMarkasApproved();
	}

	@Then("Click on Withdraw footer option")
	public void click_on_withdraw_footer_option() throws Throwable {
	   InvoiceActions.ClickonWithdrawApprovalfooter();
	}
	
	@Then("Click on Mark as rejected")
	public void click_on_mark_as_rejected() throws Throwable {
	    InvoiceActions.Markasrejectedfooter();
	}

	@Then("Click on Mark as withdraw rejection")
	public void click_on_mark_as_withdraw_rejection() throws Throwable {
	    InvoiceActions.WithdrawRejection();
	}

	@Then("Valiate withdraw rejection Message")
	public void valiate_withdraw_rejection_message() throws Throwable {
	   InvoiceActions.WithdrwarSuccessMessage();
	}

	@Then("Click on publish button from footer")
	public void click_on_publish_button_from_footer() throws Throwable {
	    InvoiceActions.ClickonPublishButtonfromfooter();
	}
	
	@Then("Select Checkboxx")
	public void select_checkboxx() throws Throwable {
	    InvoiceActions.Clickoninvoicecheckbox();
	}
	
	@Then("Click on save and exit")
	public void click_on_save_and_exit() throws Throwable {
	    InvoiceActions.ClickonSaveadnExitInvoiceforooterpublish();
	}
	
	@Then("Valiate WithdrawApproval Message")
	public void valiate_withdraw_approval_message() throws Throwable {
	    InvoiceActions.VerifyWithdrawApprovalsuccessMessage();
	}
	
	@Then("Click on footer unpublish button")
	public void click_on_footer_unpublish_button() throws Throwable {
	    InvoiceActions.ClickonFooterUnpublishbutton();
	}
	
	@Then("Click on save and exitt")
	public void click_on_save_and_exitt() throws Throwable {
	   InvoiceActions.ClickonSaveandExitbutton();
	}
}
