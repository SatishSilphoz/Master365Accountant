Feature: Validate bank tab

  #Background: Login into Capium Application
    #Given Launch the browser
    #And User need to enter the Application Url
    #And Click on Capium365 Client login
    #When User Enter username
    #Then User Click on next button
    #And User enter OTP
    #And Click on verify account
    #And Redirect to365 client
    
    Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to ClientPortal

  #@BankTab @Rerun
  #Scenario: Validate bank tab
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then Verify bank tab
#
  #@BankTab
  #Scenario: Validate bank accounts tab
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And Click on expand icon
    #Then Validate bank accounts
#
  #@BankTab 
  #Scenario: Validate add new account
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And Click on add new account
    #Then Continue with the following steps
#
  #@BankTab
  #Scenario: Validate search bar
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then Enter text in the search text field and Verify data
#
  #@BankTab
  #Scenario: Validate date dropdown
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And Click on date dropdown
#
  #@BankTab
  #Scenario: Validate Export to excel
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And Click on three dot menu
    #Then click on export to excel
    #And Click on three dot menu
    #Then click on export to pdf
    #And Click on three dot menu
    #Then click on export to csv
#
  #@BankTab
  #Scenario: Validate pagination
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And Click on pagination dropdown and verify the records based on dropdown value
#
  #@BankTab
  #Scenario: Validate page numbers
   #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then Click on each page number
#
  #@BankTab
  #Scenario: Validate previous arrow
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then verify previoud button is disabled whenever the first page number is highlighted
#
  #@BankTab
  #Scenario: Validate next arrow
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then verify next button is disabled whenever the last page number is highlighted
#
  #@BankTab
  #Scenario: Validate goto page
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And click on goto TF and change the page
#
  #@BankTab
  #Scenario: Validate bank accounts from bussiness tab
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given go to settings and click on business
    #Then Compare the bank accounts in bank tab and bussiness tab
#
  #@BankTab
  #Scenario: Verify headers in bank tab
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then verify headers
#
  #@BankTab
  #Scenario: Verify refresh account
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And click on refresh account
#
  #@BankTab
  #Scenario: Validate export excel option in the down
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then Click on check box for id and export to excel
    #Then Click on check box for id and export to pdf
    #Then Click on check box for id and export to csv
#
  #@BankTab
  #Scenario: Verify cross mark on down right side after clicking on ID check box
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #Then Click on check box and clcik on cross mark
#
  #@BankTab
  #Scenario: Verify search bar in expand arrow
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And Click on expand icon
    #Then enter text in search text field and verify
    #Then Click on cross mark in search text field and verify the data is cleared
#
  #@BankTab
  #Scenario: Validate delete bank account
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on bank tab
    #And Click on expand icon
    #And Delete account
    #
    @BankTab
  Scenario: Validate BankRules Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Validate Bank Rules Main Grid Should Display
    
    Scenario: Validate MoneyOutRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    Then Validate Money Out Rules Main Grid Should Display
    
    
    Scenario: Validate Create Money In rules With Mandatory Filelds
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Click on Create Rules
    And Enter All Mandatory Detailsrules Grid
    Then Validate Success Message
    
    
    Scenario: Validate Create Money Out rules With Mandatory Filelds
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Click on Create Rules
    And Enter All Mandatory Details MoneyOutrules Grid
    Then Validate Rules Should Display in the Main Grid
    
    
    Scenario: Validate Money Out rules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Validate Bank Rules Main Grid Should Display
    
    Scenario: Validate DuplicateMoneyInRule In The Create Rule Page
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Click on Create Rules
    And Enter All Mandatory Detailsrules Grid
    Then Validate Duplicate Error Message
    
    Scenario: Validate DuplicateMoneyOutRule In The Create Rule Page
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Click on Create Rules
    And Enter All Mandatory Details MoneyOutrules Grid
    Then Validate Duplicate Error Message
    
    
    Scenario: Validate Search MoneyInRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Search money In Rules
    Then Validate Rules Should Display
    
     Scenario: Validate All Status MoneyInRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Click on All Status dropdown and Validate
    
     Scenario: Validate Date Dropdown MoneyInRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Click on Date Dropdown and Validate
    
    
     Scenario: Validate Edit Rule
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And MouseOver and Edit Rule
    Then Validate Edit Rule Page Should Display
    
    
     Scenario: Validate Delete Rule
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And MouseOver and Delete Rule
    Then Validate Delete Success Message
    
    Scenario: Valdate Archive button MoneyInRulesMainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Mousehover and click on Archive button
    Then Validate Archive Success mesaage
    
    Scenario: Validate Unarchive button in Money In MainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Mousehover and click on UnArchive button
    Then Validate UnArchive Success mesaage
    
    Scenario: Validate Footer Copy button
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Select CheckBox rules menu
    Then Click on Copy button
    Then Validate Copy Success Message
    
    Scenario: Validate Footer Delete button
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Select CheckBox rules menu
    Then Click on Delete buttonfooter
    Then Validate Delete Success Message
    
    Scenario: Validate Footer Excel button
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Select CheckBox rules menu
    Then Click on Excel button footer
    Then Click on CSV button
    Then Click on PDF button
    
    
    Scenario: Validate Footer Archive button
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Select CheckBox rules menu
    And Select CheckBox
    Then Click on Archive button footer
    Then Validate Archive Success mesaage
   
     Scenario: Validate Footer Restore button
     When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    And Select CheckBox rules menu
    Then Click on Restore button footer
    Then Validate UnArchive Success mesaage
    
    
    #MoneyOutRules
    
    Scenario: Validate Search MoneyOutRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Search money Out Rules
    Then Validate Rules Should Display
    
     Scenario: Validate All Status MoneyOutRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Click on All Status dropdown and Validate
    
     Scenario: Validate Date Dropdown MoneyOutRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Click on Date Dropdown and Validate
    
    
     Scenario: Validate Edit Rule Money Out Rules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And MouseOver and Edit Rule
    Then Validate Edit Rule Page Should Display
    
    
     Scenario: Validate Delete Rule MoneyOutRules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And MouseOver and Delete Rule
    Then Validate Delete Success Message
    
    Scenario: Valdate Archive button MoneyOutRulesMainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Mousehover and click on Archive button
    Then Validate Archive Success mesaage
    
    Scenario: Validate Unarchive button in Money Out MainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Mousehover and click on UnArchive button
    Then Validate UnArchive Success mesaage
    
    Scenario: Validate Footer Copy button Money Out Rules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Select CheckBox rules menu
    Then Click on Copy button
    Then Validate Copy Success Message
    
    Scenario: Validate Footer Delete button Money Out Rules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Select CheckBox rules menu
    Then Click on Delete buttonfooter
    Then Validate Delete Success Message
    
    Scenario: Validate Footer Excel button Money Out Rules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Select CheckBox rules menu
    Then Click on Excel button footer
    Then Click on CSV button
    Then Click on PDF button
    
    
    Scenario: Validate Footer Archive button Money Out Rules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Select CheckBox rules menu
    Then Click on Archive button footer
    Then Validate Archive Success mesaage
   
    Scenario: Validate Footer Restore button money Out Rules
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Click on Bank Rules
    Then Click on Money Out Rules
    And Select CheckBox rules menu
    Then Click on Restore button footer
    Then Validate UnArchive Success mesaage

    Scenario: Validate Create journal and Reconcile by checkBox Main Grid for Income
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Search IncomeTransaction
    And Select the Transaction and CLick on Create Journal
    And Enter All Mandatory Fieldss 
    Then Click on Reconcile button
    Then Veriy Reconcile Tranction
    
    Scenario: Publish journal and Verify in bookeeping
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    Then Veriy Reconcile Tranction
    Then Click on Rule Of  Reconcile Transaction
    Then Click on publish button
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    Then Click on Task Menu and Journals in Bk
    Then Verify Journal in Bk
    
    Scenario: Verify Add Journal From Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on Add Journal
    Then Verify Add Journal Page Should Display
    
    Scenario: Verify Add Rule From MainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on Add Rule buton
    Then Verify Create Rule Page Should Display
    
    Scenario: Verify QueryTransactionfrom Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Mousehover and Clickon Query Transaction
    Then Query Tab Should Display in Edit Transaction Page
    
    
    Scenario: Validate Upload Receipt button From Edit Expense Transaction for Match Tab
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Searrch ExpenseTransaction For Upload Receipt
    And Click on Upload Receipt button Match tab
    Then Click on Uplad receipt ID
    And Add Same amount as transaction amount
    Then  Validate Match Tab in Transaction main Grid
    
   
   Scenario: Validate Upload Invoice buton From Edit Income Transaction for Match Tab
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Searrch ExpenseTransaction For Upload Invoice
    And Click on Upload Invoice button Match tab
    Then Click on Uplad Invoice ID
    And Add Same amount as transaction amount for Income
    Then  Validate Match Tab in Transaction main Grid for Income
    
    Scenario: validate Create Journal From Edit Transaction
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on bank tab
    And Click on expand icon
    And Searrch ExpenseTransaction For Create Journal
    Then Click on Journal Tab
    Then Click on Create Journal
    Then Enter AllMadnatoryDetails For AddJournal
    Then Veriy JournalMainGrid
    
    
    
    
    
    
