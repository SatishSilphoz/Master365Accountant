Feature: Books Tab SelfEmloyedbusiness Menu

 Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to ClientPortal
    
   Scenario: Validate Books Tab
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
   And Click on SelfEmployedbusiness
   Then Validate Self Employedbusiness Main Grid Should Display
   
   Scenario: Validate Add ExpenseTransactions
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
   And Click on SelfEmployedbusiness
   And Click on Add Transactions
   And Enter All Mandatory Detailsss
   Then Validate Transactions Success Message
   
   Scenario: Validate Search Transaction Main Grid
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
   And Click on SelfEmployedbusiness
   And Enter Transaction ID and Search in selfEmployed
   Then Validate Search Transaction Should Display in The Main Gridd
   
    Scenario: Validate All Status Transaction Main Grid
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
    And Click on SelfEmployedbusiness
   Then Click on All Status Dropdown and Validate
   
   Scenario: Valiate Date Dropdown
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
    And Click on SelfEmployedbusiness
   Then Click on Date  Dropdown and Validate
   
   Scenario: Validate Exort Functionality
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
    And Click on SelfEmployedbusiness
   Then CLick on Export to Excell
   And Click on Export to CSVV
   And Click on Export to PDFF
   
   Scenario: Validate Upload Receipt from Main Grid
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
    And Click on SelfEmployedbusiness
   And Click on Upload Receipt
   Then Validate Match Tab Should Displayy
   
   Scenario: Validate Add Journal from Main Grid
   And Click on Books Tab
   And Click on expand icon
    And Click on SelfEmployedbusiness
   And Click on Add Journall
   Then Validate Add Journal Page Should Displayy
   
   Scenario: Validate Add Rule From Main Grid
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   And Click on Books Tab
   And Click on expand icon
    And Click on SelfEmployedbusiness
   And Click on Add Rule
   Then Validate Add Rule Page Should Displayy
   
   	Scenario: Validate Edit Journal From ID
   	When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
    And Click on Books Tab
   And Click on expand icon
    And Click on SelfEmployedbusiness
    And Click on ID Of Transactionn
    Then Validate Edit Transaction Page Should Displayyy
   