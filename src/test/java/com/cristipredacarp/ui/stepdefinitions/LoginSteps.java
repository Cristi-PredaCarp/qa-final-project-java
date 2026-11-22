package com.cristipredacarp.ui.stepdefinitions;

import com.cristipredacarp.ui.pages.FeedPage;
import com.cristipredacarp.ui.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final FeedPage feedPage = new FeedPage();

    @Given("utilizatorul deschide pagina de autentificare")
    public void openLoginPage() {
        loginPage.openPage();
    }

    @When("se autentifica folosind contul de test")
    public void loginWithTestAccount() {
        String email = System.getenv("HAPIFYME_EMAIL");
        String password = System.getenv("HAPIFYME_PASSWORD");

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Configureaza HAPIFYME_EMAIL si HAPIFYME_PASSWORD."
            );
        }

        loginPage.login(email, password);
    }

    @When("introduce utilizatorul {string} si parola {string}")
    public void loginWithInvalidCredentials(
            String email, String password) {
        loginPage.login(email, password);
    }

    @Then("pagina Feed este afisata")
    public void verifyFeedPage() {
        feedPage.shouldBeDisplayed();
    }

    @Then("este afisata o eroare de autentificare")
    public void verifyLoginError() {
        loginPage.shouldShowLoginError();
    }

    @Given("utilizatorul este autentificat cu contul de test")
    public void authenticatedUser() {
        loginPage.openPage();
        loginWithTestAccount();
        feedPage.shouldBeDisplayed();
    }
}
