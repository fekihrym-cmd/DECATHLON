# Rym Fekih

Feature: verifier le menu 

Scenario: Acceder a chaque menu de la page d accueil

Given user is on home page

When user click on "Enfants" and the submenu "Chaussettes"

Then user is on the page "Chaussettes"
