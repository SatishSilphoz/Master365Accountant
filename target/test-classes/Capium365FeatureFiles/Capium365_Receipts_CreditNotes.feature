Feature: Capium365 Receipts under Credit Notes

Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to "365"
    
    @CreditNotes_Receipts 
    Scenario: Validate CreditNotes Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
     When Click on Receipts Menu
     Then Click on KeyBoardErrorRightt
     And Click on CreditNotes Menu
     Then verify CreditNotes Main Grid Should Display
     
     @CreditNotes_Receipts 
     Scenario: Verify PurchaseCreditNote Approve and Publish and Verify in Bookeeping MainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then verify CreditNotes Main Grid Should Display
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    Then Mouse Hover and Edit the CreditNote
    And Edit ID and Select Account Name Dropdown EditCreditNote Page
    Then Click on Save and Exit button
    Then Click on ApproveandPublish button
    Then Verify PublishsuccessMessage 
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on PurchasePurchases Tab in bk3dotzero
    Then Search Publish  PurchaseCreditNote and Verify
    
    @CreditNotes_Receipts 
    Scenario: validate Unpublish button Form Purchase CreditNote Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then verify CreditNotes Main Grid Should Display
    And Click on Unpublish Icon
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on PurchasePurchases Tab in bk3dotzero
    Then Search Publish  PurchaseCreditNote and Verify
    @CreditNotes_Receipts
     Scenario: Verify Withdraw Approval Purchase CreditNote Main Grid
   When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then verify CreditNotes Main Grid Should Display
    Then Click on  withdrawApprove button
    Then Validate WithdrawApproval Succeess Message
    
    @CreditNotes_Receipts
    Scenario: Validate Reject button Purchase CreditNote Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then verify CreditNotes Main Grid Should Display
    Then Click on reject button
    Then Validate reject Message
    
    @CreditNotes_Receipts
    Scenario: Validate WithdrawRejection button CreditNote Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then verify CreditNotes Main Grid Should Display
    Then Click on withdrawreject button
    Then validate Withdraw Rejection button
    
    @CreditNotes_Receipts
    Scenario: Validate Publish button from Edit Purchase Purchase CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mouse Hover and Edit the CreditNote
    Then Click on Approve with Aprrove and Publish button
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on PurchasePurchases Tab in bk3dotzero
    Then Search Publish  PurchaseCreditNote and Verify
    
    @CreditNotes_Receipts
    Scenario: validate Footer Unpublish button Purchase CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    And Click on CreditNotes Menu
    Then Select Checkboxx
    Then Click on Mark as approved footer option
    Then Select Checkboxx
    Then Click on footer unpublish button
    Then Click on C Icon and click on Bookkeeping Module
    Then Search Client Name in Bookkeeping Module and Click
    And Click on SalesInvoice Tab in bk3dotzero
    Then Search Publish Invoice and Verify
    
    @CreditNotes_Receipts
    Scenario: Validate Footer Mark as rejected Receipts CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Select Checkboxx
    Then Click on Mark as rejected
    Then Validate Reject Message
    
    @CreditNotes_Receipts
    Scenario: Validate Footer Withdraw rejection Receipt CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Select Checkboxx
    Then Click on Mark as withdraw rejection
    Then Valiate withdraw rejection Message
    
    @CreditNotes_Receipts
    Scenario: Validate Footer mark as Approved Receipt CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Select Checkboxx
    Then Click on Mark as approved footer option
    Then Valiate Success Message 
    
    @CreditNotes_Receipts
    Scenario: Validate Footer Withdraw Approval Receipt CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Select Checkboxx
    Then Click on Withdraw footer option
    Then Valiate WithdrawApproval Message
    
    
     @CreditNotes_Receipts
    Scenario: validate Footer Publish button Receipt CreditNote
     When Search Client Name and ClickonGotoTreeSixtyFive
     When Click on Receipts Menu
     Then Click on KeyBoardErrorRightt
     And Click on CreditNotes Menu
     Then Select Checkboxx
     Then Click on Mark as approved footer option
     Then Select Checkboxx
     Then Click on publish button from footer
     Then Click on C Icon and click on Bookkeeping Module
     Then Search Client Name in Bookkeeping Module and Click
     And Click on PurchasePurchases Tab in bk3dotzero
     Then Search Publish  PurchaseCreditNote and Verify
     
     @CreditNotes_Receipts
     Scenario: Validate Footer Unpubish button Receipt CreditNote
     When Search Client Name and ClickonGotoTreeSixtyFive
     When Click on Receipts Menu
     Then Click on KeyBoardErrorRightt
     And Click on CreditNotes Menu
     Then Select Checkboxx
     Then Click on footer unpublish button
     Then Click on C Icon and click on Bookkeeping Module
     Then Search Client Name in Bookkeeping Module and Click
     And Click on PurchasePurchases Tab in bk3dotzero
     Then Search Publish  PurchaseCreditNote and Verify
   
   
    @CreditNotes_Receipts  
    Scenario: Validate No of Suppliers in CreditNotes
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then validate No of suppliers
    Then validate No of CrediNotes
    Then validate No of TotalAmounts
     @CreditNotes_Receipts  
    Scenario: Validate search bar
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Search and Verify CreditNote
    @CreditNotes_Receipts  
    Scenario: Verify All Status Dropdown
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Click on Status Dropdown and Verify Each Status
     @CreditNotes_Receipts  
    Scenario: Verify Date Dropdown
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Click on Status Dropdown and Verify Each Status
     @CreditNotes_Receipts  
    Scenario: Validate Export to Excel
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Click on Threedot
    Then Click on Export To excel in Creditnote
     Then Click on Threedot
    Then Click on Export To CSV in CreditNote
     Then Click on Threedot
    Then Click on Export To PDF in CreditNote
 @CreditNotes_Receipts 
    Scenario: Validate Mousehover EditIcon
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and ClickonEditIconn
    Then Click on CrossButton in EditPurchaseCreditNoteScreen
    Then Validate Purchase CreditNote Main Grid Should Display
    Then verify CreditNotes Main Grid Should Display  
    @CreditNotes_Receipts  
    Scenario: Validate Confirm Delete button in CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and ClickonDeleteIconn
    Then Select CheckBoxx
    Then Click on yes buttonn
     @CreditNotes_Receipts
    Scenario: Validate Confirm Delete button in CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and ClickonDeleteIconn
    Then Select CheckBoxx
    Then Click on No buttonn
    Then verify CreditNotes Main Grid Should Display  
     @CreditNotes_Receipts 
    Scenario: Validate Confirm Archive button in CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
   When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and Clickon Archive Iconn
    Then Click on yes buttonn
    Then verify Status should Display as Archived
    @CreditNotes_Receipts  
    Scenario: Validate Confirm Restore button in CreditNote
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and Clickon Restore Iconn
    Then Click on yes buttonn
    Then verify Status should Display as ToReview    
    @CreditNotes_Receipts 
    Scenario: Validate Three dot in CreditNote MainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and Click on ThreeDot
    Then Click on Preview buttonn
    Then Validare Preview Purchase CteditNotes Page Should Display
    @CreditNotes_Receipts
    Scenario: Validate Three dot in CreditNote MainGrid History Button
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and Click on ThreeDot
    Then Click on History buttonn
    Then Validare History popup Should Display
      @CreditNotes_Receipts  
    Scenario: Validate History popup Closed button
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and Click on ThreeDot
    Then Click on History buttonn
    Then Click on HistoryClose button
    Then verify CreditNotes Main Grid Should Display
    @CreditNotes_Receipts
    Scenario: Validate File Icon In CreditNote Main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Click on File Icon CreditNote MainGrid
    Then Validate File Icon Should Display
     @CreditNotes_Receipts  
    Scenario: Valiate Edit CreditNote Page
    When Search Client Name and ClickonGotoTreeSixtyFive
   When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    And Click on Recript ID
    Then Valdate Edit Purchase CrditNOte Page Should Display
     @CreditNotes_Receipts 
    Scenario: Validate Suplier Dropdown in Edit Purchase CreditNote Page
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    And Click on Recript ID
    Then Validate Supplier Dropdown and Select Supplier
    Then Click on Save and Exit button in Edit Purchase CreditNote
    Then Calidate Supplier Name In the MainGrid
    @CreditNotes_Receipts 
    Scenario: Validate SettingsIcon in Edit Purchase CreditNote Page
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    And Click on Recript ID
    Then Click on Settings Icon
    Then Settings popup Should Display
     @CreditNotes_Receipts 
    Scenario: Validate VATRate Dropdown in Settings popup
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    And Click on Recript ID
    Then Click on Settings Icon
    Then Click on VATRateDropDown
    Then Verify VAT Rate in products details
    @CreditNotes_Receipts 
    Scenario: Validate plus Icon Edit Purchase CreditNote Page
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    And Click on Recript ID
    Then Click on Supplier button
    Then Add New Supplier Page Should Display
     @CreditNotes_Receipts  
    Scenario: Validate plus Icon Edit Purchase CreditNote Page
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and ClickonEditIconn
    Then Click on Supplier button
    Then Enter Supplier Namee
    Then Click on Save buttonn
    Then Edit Supplier Page Should Displayy
    @CreditNotes_Receipts  
    Scenario: Validate EditSupplier button
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Mousehover and ClickonEditIconn
    Then Click on EditSupplierIcon
    Then Edit Supplier Page Should Displayed
    @CreditNotes_Receipts  
    Scenario: Verify UploadCreditNotes button MainGrid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    Then Validate uploadCrdditOteSuppliername should Display in the grid
     @CreditNotes_Receipts
    Scenario: Validate Duplicate buttom in the main Grid
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    Then Valdiate DuplicateLogo in the CreditNote Main Grid
    Then Valdiate ID should Deasable
    @CreditNotes_Receipts  
    Scenario: Valdidate Duplicate popup
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    Then Click on Duplicate Logoo
    Then Validate Process Duplicate Upload Should Displayy
     @CreditNotes_Receipts  
    Scenario: Validate Process Duplicate Upload popup with Yes button
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    Then Click on Duplicate Logoo
    Then Click on yes button process Duplicate uploadd
     @CreditNotes_Receipts  
    Scenario: Validate Process Duplicate Upload popup with No button
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on uploadCreditNotes2Buttton
    Then Click on Duplicate Logoo
    Then Click on No button process Duplicate upload
    Then Validate ProcessDuplicate upload popup Should Not Display
    
    @CreditNotes_Receipts  
    Scenario: Validate cancel button in Upload CreditNotes Page
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    When Click on Upload CreditNotes button
    Then Click on Choose File button for CreditNotes
    Then Click on Cancel Button
    Then Verify ChooseFile Page Should Display
    
     @CreditNotes_Receipts 
    Scenario: Validate NextButton Purchase CreditNote Menu
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Validate Next button
     @CreditNotes_Receipts 
    Scenario: Validate PreviousButton Purchase CreditNote Menu
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
    Then Click on KeyBoardErrorRightt
    And Click on CreditNotes Menu
    Then Validate Next button
    Then Validate Previous button
    
    @CreditNotes_Receipts
    Scenario: Validate GotoPage Purchase CreditNote Screen
    When Search Client Name and ClickonGotoTreeSixtyFive
     When Click on Receipts Menu
     Then Click on KeyBoardErrorRightt
     And Click on CreditNotes Menu
     Then Validate Goto Page
    @CreditNotes_Receipts 
    Scenario: Validating Export from Footer
    When Search Client Name and ClickonGotoTreeSixtyFive
    When Click on Receipts Menu
     Then Click on KeyBoardErrorRightt
     And Click on CreditNotes Menu
    Then Click on IDCheckBox For Particular CreditNote
    #Then Click on Footer Excel button
    #Then Click on Footer Csv button
    #Then Click on Footer Pdf button
    #Then Click on Footer Cross button