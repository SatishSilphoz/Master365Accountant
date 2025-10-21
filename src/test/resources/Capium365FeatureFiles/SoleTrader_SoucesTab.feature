Feature: Sources Tab

 Background: User login
    Given Launch the browser
    And User need to enter the Application Url
    When User Enter username
    Then Enter password
    Then Click on Loginbutton
    Then Naviagte to ClientPortal

   
   Scenario: Validate Sources Tab
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   
   
   Scenario: Validate Add New Self Employeement Business Mandatory Fields Source
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   And Click on Add Sources button
   And Enter All Mandatory Details of Self Employement Business
   Then Validate selfEmployeementBusiness Sources Should Display in the Main Grid
   
   Scenario: Validate Add New UK Property Sources Mandatory Fields Source
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   And Click on Add Sources button
   And Select Uk Property
   And Enter All Mandatory Details of Uk Property
   Then Validate UK Property Sources Should Display in the Main Grid
   
   Scenario: Validate Add New Foreign Property Mandatory Fields Source
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   And Click on Add Sources button
   And Select Foreign Property
   And Enter All Mandatory Details of Foreign Property
   Then Validate Foreign Property Sources Should Display in the Main Grid
   
   
   Scenario: Validate Date Dropdown
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   Then Click on Date Dropdown and Valdiate
   
   Scenario: Validate Export Functionality
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   Then Click on Export to Excel
    And Click on Export to CSV
    And Click on Export to PDF
    
   Scenario: Validate Edit Sources Functionality by ID
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   Then Click om Souces ID 
   Then Validate Edit Sources Page Should Display
    
   Scenario: Validate Edit the Sources From Main Grid
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display 
   And Mousehover and Click on Edit Source
   Then Validate Edit Sources Page Should Display
   
   Scenario: Validate Delete Sources From Main Grid
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   And Mousehover and Click on Delete Source
   Then Valdiate Delete Message
   
   Scenario: Validate Search Sources Main Grid
   When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   Then validate Sources Tab Should Display
   And Click on Search bar and Search Source
   Then Validate Sources Should Display
   
   #Scenario: Validate Is Primary button Source Main Grid
   #When Search SoleTraderClient Name and ClickonGotoTreeSixtyFive
   #Then validate Sources Tab Should Display
   #Then Click on is Primary Checkbox 
   #Then Validate Primary Success Message
   
   