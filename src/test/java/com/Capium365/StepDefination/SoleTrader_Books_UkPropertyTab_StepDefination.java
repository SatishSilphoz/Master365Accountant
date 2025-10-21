package com.Capium365.StepDefination;

import com.Capium365.Actions.SoleTrader_Books_UkProperty_Actions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SoleTrader_Books_UkPropertyTab_StepDefination {
   
	
	SoleTrader_Books_UkProperty_Actions UkpropertyAction = new SoleTrader_Books_UkProperty_Actions();
	
	@When("Click on Uk Property")
	public void click_on_uk_property() throws Throwable {
	    UkpropertyAction.ClickonUkProperty();
	}
	
	@Then("Validate Uk Property Main Grid Should Display")
	public void validate_uk_property_main_grid_should_display() throws Throwable {
	    UkpropertyAction.verifybooksMainGridisDisplyed();
	}
	
	
}
