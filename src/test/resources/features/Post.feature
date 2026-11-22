Feature: Crearea postarilor in Feed

  Scenario: Publicarea unui mesaj
    Given utilizatorul este autentificat cu contul de test
    When publica o postare cu urmatoarele date:
      | mesaj | Postare automata pentru tema BDD |
    Then postarea noua este afisata in Feed