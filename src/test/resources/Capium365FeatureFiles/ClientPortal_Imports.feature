Feature: Validate Imports Tab
 
  Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to ClientPortal
    
    #Scenario: Validate Clients  Imports
    #When Click on Imports Menu
    #Then Select Client CheckBox
    #Then Import Excel File From Folder
    #Then Validate Success List
    #
    #Scenario: Validate Import Client Should Display in Client Main Grid
    #When Click on Imports Menu
    #Then Select Client CheckBox
    #Then Import Excel File From Folder
    #And Click on Save and Next button
    #Then Validate Client Imported
     #
     #
    #Scenario: Validate Duplicate ImportClient
    #When Click on Imports Menu
    #Then Select Client CheckBox  
    #Then Import Excel File From Folder
    #And Click on ClientNext button
    #Then Validate Duplicate Client Imported
    #
    #
    #Scenario: Validate Users  Imports
    #When Click on Imports Menu
    #Then Select Users CheckBox
    #Then Import Excel File From Folder for user
    #Then Validate userSuccess List
    #
    #Scenario: Validate Import User Should Display in Client Main Grid
    #When Click on Imports Menu
    #Then Select Users CheckBox
    #Then Import Excel File From Folder for user
    #And Click on Save and Next button for user
    #Then Validate User Imported
     #
     #
    #Scenario: Validate Duplicate ImportUser
    #When Click on Imports Menu
    #Then Select Users CheckBox
    #Then Import Excel File From Folder for user
    #Then Validate Duplicate User Imported
    
    
    Scenario: Import Limited Client From Bookkeeping Module
    When Click on Imports Menu
    Then Select Client CheckBox
    And Select Client type Limited
    And Click on ClientNext button
    And Select Client and Click on Click on Accept and Continue
    Then Validate Client Imported
    
    Scenario: Validate Imported Client from Bookkeeping In Client Main Grid
    When Search Client Name in client Main Grid
    Then Valiate Import Client Should Display in the Main Grid
    