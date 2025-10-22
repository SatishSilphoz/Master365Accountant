Feature: Verify InvoicesCredit Notes tab

Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to "365"

  @CreditNotes_Invoice
  Scenario: verify invoice credit note screen ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN

  @CreditNotes_Invoice
  Scenario: verify nunber of customers ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then get customers count and validate ICN

  @CreditNotes_Invoice
  Scenario: verify number of invoices ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then get invoice count and validate ICN

  @CreditNotes_Invoice 
  Scenario: verify Total raised recieved due ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Verify total raised count ICN

  @CreditNotes_Invoice
  Scenario: verify add invoice credit note sreen ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN

  @CreditNotes_Invoice
  Scenario: verify edit company details without giving man.details ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And Click on edit company details without giving man.details and verify ICN

  @CreditNotes_Invoice 
  Scenario: verify edit company details with giving man.details ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And Click on edit company details with giving man.details and verify ICN

  @CreditNotes_Invoice
  Scenario: verify add customer ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And click on add customer and verify page ICN
    And Fill the mandatory details and save ICN

  @CreditNotes_Invoice
  Scenario: verify add customer with add row ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And click on add customer and verify page ICN
    And Fill the mandatory details and click add row and save ICN
    
    @CreditNotes_Invoice
    Scenario: Verify creation of Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details
    And select existing item
    Then ClickonSaveandExitbuttonofcreditNoteMainGrid
    
    @CreditNotes_Invoice
    Scenario: Verify Approve of Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details
    And select existing item
    Then ClickonSaveandExitbuttonofcreditNoteMainGrid
    Then Click on Approve button
    Then Valiate Success Message 
    
    @CreditNotes_Invoice
    Scenario: Verify Approve of Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details
    And select existing item
    Then ClickonSaveandExitbuttonofcreditNoteMainGrid
    And Click on Approve button
    And Click on Publish button
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on SalesInvoice Tab in bk3dotzero
    Then Search Publish CreditNote and Verify
    
    
    @CreditNotes_Invoice
    Scenario: Verify Approve and Publish button of Invoice CreditNote Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Search Client Name and ClickonGotoTreeSixtyFive 
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details
    And select existing item
    Then ClickonSaveandExitbuttonofcreditNoteMainGrid
     Then Click on ApproveandPublish button
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on SalesInvoice Tab in bk3dotzero
    Then Search Publish CreditNote and Verify
    
    Scenario: Validate Mark as rejected from Footer Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive 
    Given Click on invoice credit note and verify page ICN
    Then Select Checkboxx
    Then Click on Mark as rejected
    Then Validate Reject Message
    
    Scenario: Validate Withdraw rejection From footer Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive 
    Given Click on invoice credit note and verify page ICN
    Then Select Checkboxx
    Then Click on Mark as withdraw rejection
    Then Valiate withdraw rejection Message
    
    Scenario: Validate Mark as Approved from footer Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive 
    Given Click on invoice credit note and verify page ICN
    Then Select Checkboxx
    Then Click on Mark as approved footer option
    Then Valiate Success Message 
    
    Scenario: Vaidate Withdraw Approval from footer Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive 
    Given Click on invoice credit note and verify page ICN
    Then Select Checkboxx
    Then Click on Withdraw footer option
    Then Valiate WithdrawApproval Message
    
    Scenario: Validate Publish button from footer Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Select Checkboxx
    And Click on Approve button
    Then Select Checkboxx
    Then Click on publish button from footer
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on SalesInvoice Tab in bk3dotzero
    Then Search Publish CreditNote and Verify
    
    Scenario: Validate Unpublish button from footer Invoice CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Select Checkboxx
    Then Click on footer unpublish button
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on SalesInvoice Tab in bk3dotzero
    Then Search Publish CreditNote and Verify
    

  @CreditNotes_Invoice
  Scenario: verify search and select customer ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details ICN

  @CreditNotes_Invoice 
  Scenario: verify settings option of customer ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details ICN
    And click on settings and save and verify ICN

  @CreditNotes_Invoice
  Scenario: due date and verify in invoices ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details ICN
    And select due date and verify in invoices ICN

  @CreditNotes_Invoice
  Scenario: add item and verify ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And select the customer and verify details ICN
    And add item and verify ICN

  @CreditNotes_Invoice
  Scenario: add new invoice plus button and verify ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And click on add new invoice plus button and verify ICN

  @CreditNotes_Invoice
  Scenario: checkbox verification ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And check the checkbox and verify options are enabling ICN

  @CreditNotes_Invoice
  Scenario: export to excel ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And check the checkbox and verify options are enabling ICN
    And verify export to excel ICN
    And verify export to csv ICN
    And verify export to pdf ICN

  @CreditNotes_Invoice
  
  Scenario: search invoice and verify in invoice dashboard ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then enter invoice name and verify ICN

  @CreditNotes_Invoice
  
  Scenario: verify all status in invoice dashboard ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click on all status and verify ICN

  @CreditNotes_Invoice
  
  Scenario: verify all time invoice dashboard ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click on all time status and verify ICN

  @CreditNotes_Invoice
  
  Scenario: verify check box for invoice ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click on invoice check box and verify enabling options ICN

  @CreditNotes_Invoice
  
  Scenario: export excel for invoice main dashboard ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click on invoice check box and verify enabling options ICN
    And click on export report as excel ICN
    And click on export report as pdf ICN
    And click on export report as csv ICN

  @CreditNotes_Invoice
  Scenario: verify pagenation ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click and select page number ICN

  @CreditNotes_Invoice
  Scenario: verify previous button ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click and verify previous button ICN

  @CreditNotes_Invoice
  Scenario: verify next button ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click and verify next button ICN

  @CreditNotes_Invoice
  Scenario: Verify export to excel in kebab ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on kebeb menu ICN
    And Click on export to excel ICN
    Then Click on kebeb menu ICN
    And Click on export to pdf ICN
    Then Click on kebeb menu ICN
    And Click on export to csv ICN

  @CreditNotes_Invoice
  Scenario: Verify enbling options in edit credit note page ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on add invoice credit note and verify page ICN
    And check the checkbox and verify options are enabling ICN

  @CreditNotes_Invoice
  Scenario: Verify the preview in kebab menu ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on preview in kebab ICN

  @CreditNotes_Invoice
  Scenario: Verify the sent in kebab menu ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on sent in kebab ICN

  @CreditNotes_Invoice
  Scenario: Verify the duplicate in kebab menu ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on duplicate in kebab ICN

  @CreditNotes_Invoice
  Scenario: Verify the History in kebab menu ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then Click on history in kebab ICN

  @CreditNotes_Invoice
  Scenario: Verify UploadCreditNotes button MainGrid ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    When Upload the credit note ICN
    Then Validate uploadCreditnotecustomername should Display in the grid ICN

  @CreditNotes_Invoice
  Scenario: Verify go to text field ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    Then click on goto textfiled and verify ICN

  @CreditNotes_Invoice
  Scenario: Validate pagination dropdown in ICN ICN
  When Search Client Name and ClickonGotoTreeSixtyFive
    Given Click on invoice credit note and verify page ICN
    #Then verify the records according to dropdown ICN
