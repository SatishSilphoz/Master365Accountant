Feature: Verify Invoices in InvoiceTab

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

  #@InvoicePage
  #Scenario: verify invoice sreen
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
#
  #@InvoicePage
  #Scenario: verify nunber of customers
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then get customers count and validate
#
  #@InvoicePage
  #Scenario: verify nunber of invoices
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then get invoice count and validate
#
  #@InvoicePage
  #Scenario: verify Total raised recieved due
    #Given Click on invoice and verify page
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Then Click on KeyBoardErrorRight
    #Then Verify total raised count
    #And Verify total recieved count
    #And Verify total due count
#
  #@InvoicePage
  #Scenario: verify add invoice sreen
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
#
  #@InvoicePage
  #Scenario: verify edit company details without giving man.details
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And Click on edit company details without giving man.details and verify
#
  #@InvoicePage
  #Scenario: verify edit company details with giving man.details
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And Click on edit company details with giving man.details and verify
#
  #@InvoicePage
  #Scenario: verify add customer
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And click on add customer and verify page
    #And Fill the mandatory fields details and save
#
  #@InvoicePage
  #Scenario: verify add customer with add row
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And click on add customer and verify page
    #And Fill the mandatory details and click add row and save
#
  #@InvoicePage
  #Scenario: verify search and select customer
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
#
  #@InvoicePage @Rerun @Test
  #Scenario: verify settings option of customer
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And click on settings then save and verify
#
  #@InvoicePage
  #Scenario: due date and verify in invoices
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select due date and verify in invoices
#
  #@InvoicePage
  #Scenario: repeat invoice check box and verify invoice
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And check repeat invoice check box and verify invoice
#
  #@InvoicePage
  #Scenario: add item and verify
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And add item and verify
#
  #@InvoicePage
  #Scenario: verify add bank functionality
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And click on add bank and enter man.details
#
  #@InvoicePage
  #Scenario: verify save and new invoice
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and new and verify invoice
#
  #@InvoicePage
  #Scenario: verify save and continue invoice
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and continue and verify invoice
#
  #@InvoicePage 
  #Scenario: verify save and exit invoice
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and exit and verify invoice
    #
    #@InvoicePage 
    #Scenario: verify Approve button
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and exitt
    #Then Click on Approve button
    #Then Valiate Success Message 
    #
    #@InvoicePage 
    #Scenario: verify Approve button in Edit Invoice Screen
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and exitt
    #Then Click on Edit Invoice 
    #Then Approve Invoice From Edit Page and Verify
    
    @InvoicePage 
    Scenario: verify publish button invoice Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice and verify page
    Then Click on KeyBoardErrorRight
    Then Click on add invoice and verify page
    And select the customer and verify details
    And select existing item
    And select existing bank account
    And Click on save and exitt
    Then Click on Approve button
    And Click on Publish button
     Then Veriy Publish Success Message
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on SalesInvoice Tab in bk3dotzero
    Then Search Publish Invoice and Verify
    
    #Scenario: Verify Approve and Publish button from Main Grid
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and exitt
    #Then Click on ApproveandPublish button
    #Then Verify PublishsuccessMessage
    #Then Click on C Icon and click on Bookkeeping Module
    #Then Search Client Name in Bookkeeping Module and Click
    #And Click on SalesInvoice Tab in bk3dotzero
    #Then Search Publish Invoice and Verify
    #
    #Scenario: Verify Unpublishbutton in the Main Grid
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and exitt
    #Then Click on ApproveandPublish button
    #And Click on Unpublishbutton
    #Then Verify Unpublish Success Message
    #
    #Scenario: Validate Reject Invoice Invoice Main Grid
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
   #And Click on save and exitt
    #Then Click On Reject button In Invoice 
    #Then Validate Reject Message 
    #
    #
    #Scenario: Validate Footer mark as Paid 
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and exit 
    #Then Select Checkboxx
    #Then Click on Mark as Paid footer option
    #Then Validate mark as paid Success Message
    #
    #Scenario: Validate Footer Mark as rejected
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on save and exit 
    #Then Select Checkboxx
    #Then Click on Mark as rejected
    #Then Validate Reject Message
    #
    #Scenario: Validate Footer Withdraw rejection
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Select Checkboxx
    #Then Click on Mark as withdraw rejection
    #Then Valiate withdraw rejection Message
    #
    #
    #Scenario: Validate Footer mark as Approved
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Select Checkboxx
    #Then Click on Mark as approved footer option
    #Then Valiate Success Message 
    #
    #Scenario: Validate Footer Withdraw Approval
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Select Checkboxx
    #Then Click on Withdraw footer option
    #Then Valiate WithdrawApproval Message
    #
    #
    #
    #Scenario: validate Footer Publish button
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Select Checkboxx
    #Then Click on Mark as approved footer option
    #Then Select Checkboxx
    #Then Click on publish button from footer
    #Then Click on C Icon and click on Bookkeeping Module
    #Then Search Client Name in Bookkeeping Module and Click
    #And Click on SalesInvoice Tab in bk3dotzero
    #Then Search Publish Invoice and Verify
    #
    #Scenario: validate Footer Unpublish button
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Select Checkboxx
    #Then Click on footer unpublish button
    #Then Click on C Icon and click on Bookkeeping Module
    #Then Search Client Name in Bookkeeping Module and Click
    #And Click on SalesInvoice Tab in bk3dotzero
    #Then Search Publish Invoice and Verify
    
   
    
    
  #@InvoicePage 
  #Scenario: verify cancel changes in invoice
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And select the customer and verify details
    #And select existing item
    #And select existing bank account
    #And Click on cancel changes and verify the details
#
  #@InvoicePage 
  #Scenario: add new invoice plus button and verify
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And click on add new invoice plus button and verify
#
  #@InvoicePage 
  #Scenario: checkbox verification
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And check the checkbox and verify options are enabling
#
  #@InvoicePage 
  #Scenario: export to excel
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then Click on add invoice and verify page
    #And check the checkbox and verify options are enabling
    #And verify wxport to excel
    #And verify export to csv
    #And verify export to pdf
  #
 #@InvoicePage   
  #Scenario: search invoice and verify in invoice dashboard
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then enter invoice name and verify
#@InvoicePage 
  #Scenario: verify all status in invoice dashboard
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then click click on all status and verify
#@InvoicePage 
  #Scenario: verify all time invoice dashboard
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then click on all time status and verify
#@InvoicePage 
  #Scenario: verify check box for invoice
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then click on invoice check box and verify enabling options
#@InvoicePage 
  #Scenario: export excel for invoice main dashboard
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then click on invoice check box and verify enabling options
    #And click on export report as excel
     #And click on export report as pdf
     #And click on export report as csv
   #
#@InvoicePage 
  #Scenario: verify pagenation
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then click and select page number
#@InvoicePage 
  #Scenario: verify previous button
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then click and verify previous button
#@InvoicePage
  #Scenario: verify next button
    #When Search Client Name and ClickonGotoTreeSixtyFive
    #Given Click on invoice and verify page
    #Then Click on KeyBoardErrorRight
    #Then click and verify next button
