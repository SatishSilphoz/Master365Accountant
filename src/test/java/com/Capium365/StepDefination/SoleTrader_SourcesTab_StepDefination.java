package com.Capium365.StepDefination;

import org.openqa.selenium.WebDriver;

import com.Capium365.Actions.SoleTrader_SourcesTab_Actions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SoleTrader_SourcesTab_StepDefination {
	
	SoleTrader_SourcesTab_Actions SoletraderAction= new SoleTrader_SourcesTab_Actions();
	
	@When("Search SoleTraderClient Name and ClickonGotoTreeSixtyFive")
	public void search_sole_trader_client_name_and_clickon_goto_tree_sixty_five() throws Throwable {
	    SoletraderAction.validateSoletraderSearchandNaviagteto365();
	}

	@Then("validate Sources Tab Should Display")
	public void validate_sources_tab_should_display() throws Throwable {
	    SoletraderAction.ClickonSourcesTabandValidate();
	}
	
	@Then("Click on Add Sources button")
	public void click_on_add_sources_button() throws Throwable {
	    SoletraderAction.ClickonAddSourcebutton();
	}
	
	@Then("Enter All Mandatory Details of Self Employement Business")
	public void enter_all_mandatory_details_of_self_employement_business() throws Throwable {
	    SoletraderAction.EnterAllMandatoryDetaisofSelfEmployeeementBusines();
	}


	@Then("Validate selfEmployeementBusiness Sources Should Display in the Main Grid")
	public void validate_self_employeement_business_sources_should_display_in_the_main_grid() throws Throwable {
	    SoletraderAction.ValidateSelfEmployeementSourcesShouldDisplayMainGrid();
	}

	@Then("Select Uk Property")
	public void select_uk_property() throws Throwable {
	  SoletraderAction.SelectUKProperty();
	}

	@Then("Enter All Mandatory Details of Uk Property")
	public void enter_all_mandatory_details_of_uk_property() throws Throwable {
	    SoletraderAction.EnterAllMandatoryFieldOfUkProperty();
	}

	@Then("Validate UK Property Sources Should Display in the Main Grid")
	public void validate_uk_property_sources_should_display_in_the_main_grid() throws Throwable {
	   SoletraderAction.ValidateUkPropertyShouldDisplayIntheMainGrid();
	}

	@Then("Select Foreign Property")
	public void select_foreign_property() throws Throwable {
	    SoletraderAction.ClickonForeignProrpertyCheckBox();
	}

	@Then("Enter All Mandatory Details of Foreign Property")
	public void enter_all_mandatory_details_of_foreign_property() throws Throwable {
	    SoletraderAction.EnterMandatoryFieldsOfForeignProperty();
	}

	@Then("Validate Foreign Property Sources Should Display in the Main Grid")
	public void validate_foreign_property_sources_should_display_in_the_main_grid() throws Throwable {
	    SoletraderAction.ValidateForeignProrpertyIsDisplyingorNot();
	}

	@Then("Click on Date Dropdown and Valdiate")
	public void click_on_date_dropdown_and_valdiate() throws Throwable {
	   SoletraderAction.ClickonDateDropdownSourcesGrid();
	}

	@Then("Click on Export to Excel")
	public void click_on_export_to_excel() throws Throwable {
	    SoletraderAction.CLickonExcelButton();
	}

	@Then("Click on Export to CSV")
	public void click_on_export_to_csv() throws Throwable {
	    SoletraderAction.ClickonCSVButton();
	}

	@Then("Click on Export to PDF")
	public void click_on_export_to_pdf() throws Throwable {
	    SoletraderAction.ClickonPDFButton();
	}

	@Then("Click om Souces ID")
	public void click_om_souces_id() throws Throwable {
	   SoletraderAction.ClickonSourceId();
	}
	@Then("Validate Edit Sources Page Should Display")
	public void validate_edit_sources_page_should_display() throws Throwable {
	    SoletraderAction.ValidateEditSourcePageShouldDisplay();
	}

	@Then("Mousehover and Click on Edit Source")
	public void mousehover_and_click_on_edit_source() throws Throwable {
	   SoletraderAction.MousehoverandClickonEditSource();
	}


	@Then("Mousehover and Click on Delete Source")
	public void mousehover_and_click_on_delete_source() throws Throwable {
	    SoletraderAction.MousehoverandDeleteSource();
	}

	@Then("Valdiate Delete Message")
	public void valdiate_delete_message() {
	    SoletraderAction.ValidateDeleteSuccessMessage();
	}

	@Then("Click on Search bar and Search Source")
	public void click_on_search_bar_and_search_source() throws Throwable {
	    SoletraderAction.ClickonSearchbarandSearchData();
	}

	@Then("Validate Sources Should Display")
	public void validate_sources_should_display() throws Throwable {
	    SoletraderAction.ValidateSearchSourceisDisplyedorNot();
	}

	@Then("Click on is Primary Checkbox")
	public void click_on_is_primary_checkbox() throws Throwable {
	    SoletraderAction.clickOnIsPrimaryCheckbox();
	}

	@Then("Validate Primary Success Message")
	public void validate_primary_success_message() {
	   SoletraderAction.ValidateisprimarySuccessMesage();
	}
	

}
