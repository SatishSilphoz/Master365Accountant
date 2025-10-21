package com.Capium365.StepDefination;

import com.Capium365.Actions.SoleTrader_Books_ForeignProperty_Actions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SoleTrader_Books_ForeignProperty_StepDefination {
	
	SoleTrader_Books_ForeignProperty_Actions foreignpropertyAction = new SoleTrader_Books_ForeignProperty_Actions();

	@Then("Validate ForeignProperty Main Grid Should Display")
	public void validate_foreign_property_main_grid_should_display() throws Throwable {
	   foreignpropertyAction.ValidateSearchTransactionsisDisplyedorNot();
	}

	@When("Enter Transaction ID and Search in ForeignProperty")
	public void enter_transaction_id_and_search_in_foreign_property() throws Throwable {
	    foreignpropertyAction.ClickonSearchbarandSearchData();
	}

	@Then("Click on ForeignProperty")
	public void click_on_foreign_property() throws Throwable {
		foreignpropertyAction.ClickonForeignProperty();
	}

	
	@Then("Validate Edit Transaction Page Should Displayyyy")
	public void validate_edit_transaction_page_should_displayyyy() throws Throwable {
	    foreignpropertyAction.ValdateEditTrancationPage();
	}
	
	@When("Click on ID Of Transactionnn")
	public void click_on_id_of_transactionnn() throws Throwable {
	    foreignpropertyAction.ClickonTransactionId();
	}
	
	
}
