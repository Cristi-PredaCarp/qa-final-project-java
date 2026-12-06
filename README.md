# QA Final Project Java

Autor: Cristi Preda

Framework de testare automata pentru aplicatia hapifyMe,
cu teste UI, teste API si integrare CI/CD.

Aplicatia testata: https://apps.qualiadept.eu/hapifyme

## Tehnologii

- Java 17 si Maven
- Selenide / Selenium pentru automatizare UI
- Cucumber si JUnit 4 pentru scenarii BDD
- REST Assured si TestNG pentru testare API
- Jackson pentru maparea obiectelor Java si JSON
- Awaitility pentru asteptari asincrone
- GitHub Actions pentru CI/CD
- Docker pentru construirea imaginii proiectului

## Structura proiectului

- `src/main/java/com/cristipredacarp/homework` — exercitii Java.
- `src/test/java/com/cristipredacarp/ui/pages` — Page Objects.
- `src/test/java/com/cristipredacarp/ui/stepdefinitions` — pasi Cucumber.
- `src/test/java/com/cristipredacarp/ui/runners` — runner Cucumber.
- `src/test/resources/features` — scenarii Gherkin.
- `src/test/java/com/cristipredacarp/api/models` — POJO pentru cereri si raspunsuri.
- `src/test/java/com/cristipredacarp/api/utils` — configurare, date dinamice, polling si operatii API.
- `src/test/java/com/cristipredacarp/api/tests` — testul API E2E.
- `.github/workflows/maven-test.yml` — pipeline CI/CD.
- `docs/pipeline-green.png` — captura pipeline-ului trecut.
- `Dockerfile` — configurarea imaginii Docker.

## Cerinte pentru rulare

- JDK 17
- Maven disponibil in PATH
- Google Chrome pentru testele UI
- Conexiune la internet
- Cont hapifyMe valid si confirmat pentru testele UI

Comenzile se executa din directorul proiectului, unde se afla `pom.xml`.

## Rulare locala

In terminalul Windows CMD, configureaza variabilele de mediu.
Inlocuieste valorile demonstrative cu datele contului UI:

```bat
set "HAPIFY_USER=EMAILUL_REAL_AL_CONTULUI_UI"
set "HAPIFY_PASS=PAROLA_REALA_A_CONTULUI_UI"
set "HAPIFYME_EMAIL=%HAPIFY_USER%"
set "HAPIFYME_PASSWORD=%HAPIFY_PASS%"
```

Testele UI existente citesc `HAPIFYME_EMAIL` si `HAPIFYME_PASSWORD`.
Ultimele doua comenzi fac legatura cu variabilele cerute de tema.

In acelasi terminal, ruleaza:

```bat
mvn clean test -Dselenide.headless=true
```

Optiunea headless ruleaza browserul fara fereastra vizibila.

Credentialele nu se salveaza in cod sau in repository.

### Rulare doar UI

Dupa configurarea variabilelor de mediu:

```bat
mvn -B -ntp -Dtest=RunCucumberTest test -Dselenide.headless=true
```

### Rulare doar API

```bat
mvn -B -ntp -Dtest=UserLifecycleTest test
```

Testul API genereaza propriile date si nu necesita
credentiale configurate manual.

### Verificarea compilarii

```bat
mvn -B -ntp test-compile
```

## Teste UI

Sunt implementate cinci scenarii:

1. Autentificare cu un cont valid.
2. Autentificare cu primul set de date incorecte.
3. Autentificare cu al doilea set de date incorecte.
4. Publicarea unui mesaj in Feed.
5. Cautarea unui utilizator si deschiderea profilului.

Testele folosesc Page Object Model si scenarii BDD scrise in Gherkin.

## Test API E2E

`UserLifecycleTest` verifica ciclul de viata al unui utilizator:

1. Register — genereaza date unice, verifica HTTP 201 si extrage API key, ID si username.
2. Retrieve token — foloseste Awaitility pentru obtinerea token-ului de confirmare.
3. Confirm — activeaza contul folosind token-ul primit.
4. Login — foloseste username-ul de la Register si extrage JWT.
5. Read — verifica ID-ul, username-ul, emailul, prenumele si numele.
6. Update — modifica numele si verifica valorile printr-o noua citire.
7. Delete — sterge contul folosind Bearer Token.
8. Negative check — verifica mesajul `User not found.` dupa stergere.

Cererile si raspunsurile sunt mapate prin clase POJO cu Jackson.

Awaitility verifica disponibilitatea token-ului la intervale
de o secunda, timp de maximum 30 de secunde.

Dupa obtinerea JWT-ului, stergerea este plasata in `finally`,
pentru a fi incercata si daca verificarile profilului esueaza.

### Adresa API

Adresa implicita, definita in `ApiConfig`:

```text
https://apps.qualiadept.eu/hapifyme/api
```

Poate fi schimbata prin proprietatea Java `api.baseUrl`.

## Test interesant implementat

Testul E2E verifica inclusiv disparitia utilizatorului dupa stergere.

O particularitate a API-ului este ca citirea unui profil sters
raspunde cu HTTP 200, dar corpul JSON contine:

```json
{
  "status": "error",
  "message": "User not found."
}
```

Prin urmare, verificarea codului HTTP nu este suficienta.
Testul verifica si statusul functional si mesajul din raspuns.

## GitHub Actions

Workflow-ul este definit in:

```text
.github/workflows/maven-test.yml
```

Pipeline-ul poate fi pornit la push pe `main` sau manual
din tab-ul Actions.

Jobul `test`:
- Configureaza Java 17.
- Ruleaza `mvn clean test` cu browser headless.
- Incarca rapoartele ca artefact, inclusiv daca testele esueaza.

Jobul `build-and-push`:
- Porneste dupa trecerea jobului `test`.
- Construieste imaginea Docker.
- Publica imaginea in Docker Hub.

### GitHub Secrets

Pentru testele UI:

- `HAPIFY_USER` — emailul contului UI.
- `HAPIFY_PASS` — parola contului UI.

Workflow-ul mapeaza aceste secrete catre variabilele
`HAPIFYME_EMAIL` si `HAPIFYME_PASSWORD` citite de teste.

Pentru Docker Hub:

- `DOCKERHUB_USERNAME`
- `DOCKERHUB_TOKEN`

### Pipeline trecut

![Pipeline GitHub Actions trecut](docs/pipeline-green.png)

## Rapoarte

Dupa rularea locala:

- `target/cucumber-report.html` — raport Cucumber HTML.
- `target/cucumber-report.json` — raport Cucumber JSON.
- `target/surefire-reports` — rezultate Maven Surefire.
- `target/selenide` — capturi si surse HTML la erori UI.

In GitHub Actions, deschide rularea si descarca
artefactul `test-results` din sectiunea Artifacts.
Rapoartele sunt pastrate timp de 30 de zile.

Directorul `target` contine fisiere generate si nu se include
in repository.

## Rezultate verificate

Rularea locala reunita a trecut cu:

- 5 scenarii UI.
- 1 test API E2E.
- 0 failures.
- 0 errors.
- BUILD SUCCESS.

Pipeline-ul GitHub Actions a trecut pentru ambele joburi:
`test` si `build-and-push`.

## Docker

Construirea imaginii local:

```bat
docker build -t qa-final-project-java:local .
```

Comportamentul containerului este definit in `Dockerfile`.