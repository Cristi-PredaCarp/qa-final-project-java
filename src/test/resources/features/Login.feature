Feature: Autentificare in hapifyMe

  Scenario: Autentificare cu un cont valid
    Given utilizatorul deschide pagina de autentificare
    When se autentifica folosind contul de test
    Then pagina Feed este afisata

  Scenario Outline: Autentificare cu date incorecte
    Given utilizatorul deschide pagina de autentificare
    When introduce utilizatorul "<username>" si parola "<password>"
    Then este afisata o eroare de autentificare

        Examples:
          | username                   | password          |
          | inexistent-bdd@example.com | ParolaGresita123! |
          | alt-cont-bdd@example.com   | AltaParola123!    |