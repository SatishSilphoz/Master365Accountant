package com.Capium365.StepDefination;

import com.Capium365.Actions.SoleTrader_Books_SelfEmployeedbusiness_Actions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class SoleTrader_BooksTab_SelfEmployeedbusiness_StepDefination {

	SoleTrader_Books_SelfEmployeedbusiness_Actions selfemployeedActions = new SoleTrader_Books_SelfEmployeedbusiness_Actions();
	
	@Then("Validate Self Employedbusiness Main Grid Should Display")
	public void validate_self_employedbusiness_main_grid_should_display() throws Throwable {
	    selfemployeedActions.verifySeldEmployeedMainGridisDisplyed();
	}

	@Then("Click on SelfEmployedbusiness")
	public void click_on_self_employedbusiness() throws Throwable {
	   selfemployeedActions.ClickonSelfEmployeedBusiness();
	}
	
	
	@When("Enter Transaction ID and Search in selfEmployed")
	public void enter_transaction_id_and_search_in_self_employed() throws Throwable {
	  selfemployeedActions.ClickonSearchbarandSearchData();
	}
	
	@Then("Validate Search Transaction Should Display in The Main Gridd")
	public void validate_search_transaction_should_display_in_the_main_gridd() throws Throwable {
		selfemployeedActions.ValidateSearchTransactionsisDisplyedorNot();
	}
	
	@When("Click on ID Of Transactionn")
	public void click_on_id_of_transactionn() throws Throwable {
	    selfemployeedActions.ClickonTransactionId();
	}

	@Then("Validate Edit Transaction Page Should Displayyy")
	public void validate_edit_transaction_page_should_displayyy() throws Throwable {
	    selfemployeedActions.ValdateEditTrancationPage();
	}
	
}
