# QA Final Project Java

Autor: Cristi Preda

Proiect de curs pentru automatizarea testelor UI si API
ale aplicatiei hapifyMe.

## Tehnologii

- Java 17
- Maven
- Selenium / Selenide
- Cucumber si JUnit 4 pentru testele UI
- REST Assured si TestNG pentru testele API
- Jackson pentru maparea obiectelor Java si JSON
- Awaitility pentru asteptari asincrone
- Docker
- GitHub Actions

## Structura proiectului

- src/main/java/com/cristipredacarp/homework — exercitii Java:
  validare username, configurare browser, OOP si exceptii.
- src/test/java/com/cristipredacarp/ui/pages — Page Objects.
- src/test/java/com/cristipredacarp/ui/stepdefinitions — pasi Cucumber.
- src/test/java/com/cristipredacarp/ui/runners — runner Cucumber.
- src/test/resources/features — scenarii BDD.
- src/test/java/com/cristipredacarp/api/models — POJO pentru API.
- src/test/java/com/cristipredacarp/api/utils — configurare,
  generare date, polling si operatii API.
- src/test/java/com/cristipredacarp/api/tests — testul API E2E.
- .github/workflows — configurarea GitHub Actions.
- Dockerfile — construirea imaginii Docker.

## Cerinte pentru rulare

- JDK 17
- Maven instalat si disponibil in PATH
- Google Chrome instalat pentru testele UI
- Conexiune la internet

Comenzile se executa din directorul care contine pom.xml.

## Verificarea compilarii

```bash
mvn -B -ntp test-compile
```

## Testare UI — Cucumber + Selenide

Sunt implementate cinci scenarii:

1. Autentificare cu un cont valid.
2. Autentificare cu primul set de date incorecte.
3. Autentificare cu al doilea set de date incorecte.
4. Publicarea unui mesaj in Feed.
5. Cautarea unui utilizator si deschiderea profilului.

Testele folosesc Page Object Model si scenarii Gherkin.

### Configurarea contului UI

Sunt necesare variabilele de mediu:

- HAPIFYME_EMAIL
- HAPIFYME_PASSWORD

Acestea trebuie completate cu datele unui cont hapifyMe valid
si confirmat.

In terminalul Windows CMD:

```bat
set "HAPIFYME_EMAIL=INLOCUIESTE_CU_EMAILUL_CONTULUI_UI"
set "HAPIFYME_PASSWORD=INLOCUIESTE_CU_PAROLA_CONTULUI_UI"
```

Textele de dupa semnul egal trebuie inlocuite cu datele contului.
Variabilele sunt disponibile in sesiunea curenta de terminal.

Credentialele nu se salveaza in cod sau in repository.

### Rulare doar UI

Dupa configurarea variabilelor, in acelasi terminal:

```bash
mvn -B -ntp -Dtest=RunCucumberTest test -Dselenide.headless=true
```

### Raport Cucumber

Dupa rulare, raportul HTML este disponibil la:

```text
target/cucumber-report.html
```

Raportul poate fi deschis direct intr-un browser.

## Testare API E2E — REST Assured + Awaitility

Clasa UserLifecycleTest implementeaza ciclul de viata
al unui utilizator.

### Fluxul verificat

1. Register:
   - Genereaza email, parola si nume.
   - Trimite POST /user/register.php.
   - Verifica HTTP 201 si status success.
   - Extrage api_key, user_id si username.

2. Asteptarea token-ului:
   - Apeleaza GET /user/retrieve_token.php.
   - Foloseste API key in headerul Authorization.
   - Trimite emailul in parametrul username_or_email.
   - Foloseste Awaitility pentru a astepta confirmation_token.
   - Verifica disponibilitatea la intervale de o secunda,
     timp de maximum 30 de secunde.

3. Confirmarea contului:
   - Trimite GET /user/confirm_email.php cu parametrul token.
   - Verifica HTTP 200 si status success.

4. Login:
   - Trimite POST /user/login.php.
   - Foloseste username-ul returnat la Register.
   - Extrage JWT.
   - Verifica ID-ul, username-ul si emailul.

5. Citirea profilului:
   - Trimite GET /user/get_profile.php.
   - Foloseste API key in headerul Authorization.
   - Trimite parametrul obligatoriu user_id.
   - Verifica ID-ul, username-ul, emailul, prenumele si numele.

6. Modificarea profilului:
   - Trimite PUT /user/update_profile.php.
   - Foloseste un obiect UpdateProfileRequest.
   - Verifica HTTP 200 si status success.
   - Citeste din nou profilul si verifica modificarile salvate.

7. Stergerea contului:
   - Trimite DELETE /user/delete_profile.php.
   - Foloseste JWT prin Bearer Token.
   - Verifica HTTP 200 si status success.
   - Stergerea este plasata in finally, dupa obtinerea JWT-ului,
     pentru a fi incercata si daca verificarile profilului esueaza.

8. Verificarea negativa:
   - Citeste profilul dupa stergere.
   - Verifica HTTP 200, status error si mesajul:
     User not found.

### Configurarea adresei API

Adresa implicita este:

```text
https://apps.qualiadept.eu/hapifyme/api
```

Este definita in ApiConfig si poate fi schimbata folosind
proprietatea Java api.baseUrl.

### Rulare doar API

```bash
mvn -B -ntp -Dtest=UserLifecycleTest test
```

Testul API genereaza propriile date si nu necesita
credentiale configurate manual.

### Maparea JSON

Cererile si raspunsurile sunt reprezentate prin clase POJO.
Jackson transforma obiectele Java in JSON si raspunsurile
JSON in obiecte Java.

## Rularea tuturor testelor

Dupa configurarea credentialelor UI:

```bash
mvn -B -ntp test -Dselenide.headless=true
```

Maven Surefire este configurat cu provideri pentru JUnit
si TestNG.

### Rezultat verificat local

- 5 scenarii UI trecute.
- 1 test API E2E trecut.
- 0 failures.
- 0 errors.
- BUILD SUCCESS.

## Rapoarte si fisiere generate

- target/cucumber-report.html — raport UI.
- target/cucumber-report.json — raport Cucumber JSON.
- target/surefire-reports — rezultate Maven Surefire.
- target/selenide — capturi si surse HTML la erori UI.

Directorul target contine fisiere generate si nu se
include in repository.

## GitHub Actions

Workflow-ul CI ruleaza testele Maven la push pe main.

Pentru testele UI sunt necesare repository secrets:

- HAPIFYME_EMAIL
- HAPIFYME_PASSWORD

Pentru publicarea imaginii Docker sunt necesare:

- DOCKERHUB_USERNAME
- DOCKERHUB_TOKEN

Jobul de construire si publicare a imaginii depinde
de finalizarea cu succes a jobului de teste.

## Docker

Construirea imaginii local:

```bash
docker build -t qa-final-project-java:local .
```

Comportamentul containerului este definit in Dockerfile.