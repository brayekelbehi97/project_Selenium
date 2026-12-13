@compte
Feature: gerer mes compte

  @authentification_user
  Scenario: connexion login
    Given ouvrir url page home "https://automationexercise.com/"
    And cliquer sur le bt signup/login
    When saisir l address mail "behibrayek4971@gmail.com"
    And saisir le password "azerty123"
    And cliquer sur le bt login
    Then verifier le nom de profile "Brayek behi"