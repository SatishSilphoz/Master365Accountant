package com.Capium365.StepDefination;

import java.awt.print.Book;

import com.Capium365.Actions.SoleTrader_Books_RuleTab_Actions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SoleTrader_Books_RuleTab_Stepdefination {
	
	SoleTrader_Books_RuleTab_Actions BooksRuleActions = new SoleTrader_Books_RuleTab_Actions();
  
	@When("Enter All Mandatory Detailsrules Gridd")
	public void enter_all_mandatory_detailsrules_gridd() throws Throwable {
	    BooksRuleActions.EnterAllMandatoryDetails();
	}

	@Then("Enter All Mandatory Details MoneyOutrules Gridd")
	public void enter_all_mandatory_details_money_outrules_gridd() throws Throwable {
	   BooksRuleActions.EnterAllMandatoryDrtailsForMoneyOutRules();
	}
	
	
}
