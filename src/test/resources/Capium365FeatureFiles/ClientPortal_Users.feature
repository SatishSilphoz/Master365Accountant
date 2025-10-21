Feature: Validate USers Menu
 
  Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to ClientPortal
    
    Scenario: Validate Users Main Grid
    When Click on Users Menu
    Then Validate Users Main Grid Should Display
    
    Scenario: Validate Add New User with Mandatory Fileds
    When Click on Users Menu
    When Click on Add User button
    Then Enter All Mandatory Fields
    And Click on Save and Exit button in user screen
    Then Verify Success Message
    
     Scenario: Validate Footer Delete button
    When Click on Users Menu
    Then Select Checkbox
    Then Click on UserfooterDelete button
    And Click on Delete CheckBox
    And Click on DeleteYes button
    Then Validate Delete Message Should Display
    
    Scenario: Validate Save and Send Invite to ThreeSixtyFive
    When Click on Users Menu
    When Click on Add User button
    Then Enter All Mandatory Fields for user
    Then Verify Success Message
    
     Scenario: Validate Footer Delete button
    When Click on Users Menu
    Then Select Checkbox
    Then Click on UserfooterDelete button
    And Click on Delete CheckBox
    And Click on DeleteYes button
    Then Validate Delete Message Should Display
    
    
    Scenario: Validate Add New User With Non Mandatory Fields
    When Click on Users Menu
    When Click on Add User button
    Then Enter Non Mandatory Fields
    And Click on Save and Exit button
    Then Verify Error Message
    
    Scenario: Valiadate Search bar in Users Main Grid
    When Click on Users Menu
    Then Enter user Name and Search
    Then Validate User Should Display
    
    Scenario: validate Status Dropdown
    When Click on Users Menu
    Then Click on dropdown and Validate
    
    Scenario: Validate Footer cancel button
    When Click on Users Menu
    Then Select Checkbox
    Then Click on userCancel button
    Then Validate EditPage shouldnot Visible
    
   
    
    Scenario: Validate Archive button
    When Click on Users Menu
    Then Select Checkbox
    And Click on Archive button
    Then Validate Archive Message
   
   Scenario: Validate Restore button
   When Click on Users Menu
   Then Select Checkbox
   Then Click on Restore button
   Then Validate Restore Message