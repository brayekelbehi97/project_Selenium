@compte
Feature: gerer mes comptes

    @creation_compte
    Scenario: creereun compte user 
    
    Given open url home page "https://automationexercise.com/"
    When click on signup_login
    When saisir name "brayek elebhi"
    And input email address "brayekelbehi1233@gmail.com"
    And click on bt "signup"
    And select bt radio "Mr"
    And input pwd "azerty123@"
    And choose date of birth "18" , "12" et "1997"
    And input firstname "brayek" and lastname "elbehi"
    And input company "test"
    And input address1 "street one 122" and address2 "street second 133"
    And choose country "Canada"
    And input state "otawa" and city "ontorio"
    And input zipcode "1425" and mobile number "12345678"
    Then  click on bt create account
    
    
    @Connection_user 
    Scenario: login connection
      Given open url home page "https://automationexercise.com/"
      When click on signup_login
      And input email address "brayekelbehi1233@gmail.com"
      And input pwd "azerty123@"
      And Click on login button 
      Then verify profile name "brayek elebhi"
       
      
