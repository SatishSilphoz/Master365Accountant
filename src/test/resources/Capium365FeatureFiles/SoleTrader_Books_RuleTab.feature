Feature: Books Rule  Tab

 Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to ClientPortal
    
    
    Scenario: Validate Books Rule Tab
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
   And Click on Bank Rules
   Then Validate Bank Rules Main Grid Should Display
   
   Scenario: Validate Books Tab MoneyOutRules
    When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
    And Click on Books Tab
   And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    Then Validate Money Out Rules Main Grid Should Display
    
    Scenario: Validate Create Money In rules With Mandatory Filelds Books Tab
     When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
    And Click on Books Tab
   And Click on expand icon
    And Click on Bank Rules
    And Click on Create Rules
    And Enter All Mandatory Detailsrules Gridd
    Then Validate Success Message
    
    Scenario: Validate Create Money Out rules With Mandatory Filelds Books Tab
     When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
    And Click on Books Tab
   And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Click on Create Rules
    And Enter All Mandatory Details MoneyOutrules Gridd
    Then Validate Rules Should Display in the Main Grid
    
    Scenario: Validate Search MoneyInRules Books Tab
    When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
    And Click on Books Tab
   And Click on expand icon
    And Click on Bank Rules
    And Search money In Rules
    Then Validate Rules Should Display
    
     Scenario: Validate All Status MoneyInRules Books Tab
    When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
    And Click on Books Tab
   And Click on expand icon
    And Click on Bank Rules
    And Click on All Status dropdown and Validate
    
     Scenario: Validate Date Dropdown MoneyInRules Books Tab
    When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
    And Click on Books Tab
   And Click on expand icon
    And Click on Bank Rules
    And Click on Date Dropdown and Validate
    
   