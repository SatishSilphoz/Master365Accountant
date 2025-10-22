Feature: Validate users tab

 Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to "365"

  @UserTab 
  Scenario: Validate users tab
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab and verify

  @UserTab
  Scenario: Validate add user button with mandatory fields
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    And click on add user button
    Then go with the following steps to add the user

  @UserTab
  Scenario: Validate add user button with unmandatory fields
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    And click on add user button
    Then go with the following steps with unmandatory fields to add the user

  @UserTab
  Scenario: Validate search bar
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    Then Click on search bar and enter data and verify

  @UserTab
  Scenario: Validate status dropdown
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    And Click on all options in status dropdown and verify

  @UserTab 
  Scenario: Validate Export to excel
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    And Click on kebab menu
    Then click on export to excel user
    And Click on kebab menu
    Then click on export to csv user
    And Click on kebab menu
    Then click on export to pdf user
    
  @UserTab
  Scenario: Validate Ckeck box
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    And click on checkbox in top row

  @UserTab
  Scenario: Validate edit icon in the row
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    Then click on edit icon and verify

  @UserTab 
  Scenario: Validate the edit user page
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    And click on user id
    Then Edit the details and save

  @UserTab
  Scenario: Validate the excel export by clicking the check box
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on users tab
    And click on checkbox in top row
    Then click on excel option on the down
    Then click on csv option on the down
    Then click on pdf option on the down

 
    
