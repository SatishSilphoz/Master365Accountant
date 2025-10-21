package com.Capium365.StepDefination;

import com.Capium365.Actions.SoleTrader_BooksTab_Actions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SoleTrader_BooksTab_Stepdefination {
	
	SoleTrader_BooksTab_Actions booksaction = new SoleTrader_BooksTab_Actions();
	
	
	@When("Click on Books Tab")
	public void click_on_books_tab() throws Throwable {
	    booksaction.ClickonBooksTab();
	}

	
	@Then("validate Books Tab Should Display")
	public void validate_books_tab_should_display() throws Throwable {
	   booksaction.verifybooksMainGridisDisplyed();
	}
	
	@When("Click on Add Transactions")
	public void click_on_add_transactions() throws Throwable {
	   booksaction.ClickonAddTransactions();
	}
	
	@When("Enter All Mandatory Detailsss")
	public void enter_all_mandatory_detailsss() throws Throwable {
	    booksaction.EnterTransactionsAllDetails();
	}

	@Then("Validate Transactions Success Message")
	public void validate_transactions_success_message() {
	    booksaction.ValidateTransactioSuccesMessage();
	}
    
	
	@When("Enter Transaction ID and Search")
	public void enter_transaction_id_and_search() throws Throwable {
	    booksaction.ClickonSearchbarandSearchData();
	}

	@Then("Validate Search Transaction Should Display in The Main Grid")
	public void validate_search_transaction_should_display_in_the_main_grid() throws Throwable {
	    booksaction.ValidateSearchTransactionsisDisplyedorNot();
	}
	
	@Then("Click on All Status Dropdown and Validate")
	public void click_on_all_status_dropdown_and_validate() throws Throwable {
	    booksaction.SelectStatusDropdownandVerify();
	}

	@Then("Click on Date  Dropdown and Validate")
	public void click_on_date_dropdown_and_validate() throws Throwable {
	   booksaction.ClickonDateDropdownBooksGrid();
	}
	
	@Then("CLick on Export to Excell")
	public void c_lick_on_export_to_excell() throws Throwable {
	   booksaction.CLickonExcelButton();
	}

	@Then("Click on Export to CSVV")
	public void click_on_export_to_csvv() throws Throwable {
	    booksaction.ClickonCSVButton();
	}

	@Then("Click on Export to PDFF")
	public void click_on_export_to_pdff() throws Throwable {
	    booksaction.ClickonPDFButton();
	}

	@When("Click on Upload Receipt")
	public void click_on_upload_receipt() throws Throwable {
	    booksaction.ClickonuploadReceiptInvoice();
	}

	@Then("Validate Match Tab Should Displayy")
	public void validate_match_tab_should_displayy() throws Throwable {
	    booksaction.ValidatematchTabShuldDisplay();
	}

	@When("Click on Add Journall")
	public void click_on_add_journall() throws Throwable {
	    booksaction.ClickOnAddJournal();
	}

	@Then("Validate Add Journal Page Should Displayy")
	public void validate_add_journal_page_should_displayy() throws Throwable {
	   booksaction.ValidateAddJournalPopup();
	}

	@When("Click on Add Rule")
	public void click_on_add_rule() throws Throwable {
	    booksaction.ClickonAdRule();
	}

	@Then("Validate Add Rule Page Should Displayy")
	public void validate_add_rule_page_should_displayy() throws Throwable {
	    booksaction.ValidateCreateRulePage();
	}

	@When("Click on ID Of Transaction")
	public void click_on_id_of_transaction() throws Throwable {
	    booksaction.ClickonTransactionId();
	}

	@Then("Validate Edit Transaction Page Should Displayy")
	public void validate_edit_transaction_page_should_displayy() throws Throwable {
	    booksaction.ValdateEditTrancationPage();
	}
}
