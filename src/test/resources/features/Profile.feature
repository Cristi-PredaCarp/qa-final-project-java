Feature: Cautarea utilizatorilor si accesarea profilurilor

  Scenario: Cautarea unui utilizator existent
    Given utilizatorul este autentificat cu contul de test
    When cauta utilizatorul "ivan_cristian"
    And deschide profilul utilizatorului "ivan_cristian"
    Then profilul utilizatorului "ivan_cristian" este afisat