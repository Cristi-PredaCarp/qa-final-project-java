package com.cristipredacarp.ui.stepdefinitions;

import com.cristipredacarp.ui.pages.ProfilePage;
import com.cristipredacarp.ui.pages.SearchPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProfileSteps {

    private final SearchPage searchPage = new SearchPage();
    private final ProfilePage profilePage = new ProfilePage();

    @When("cauta utilizatorul {string}")
    public void searchUser(String username) {
        searchPage.searchByUsername(username);
    }

    @When("deschide profilul utilizatorului {string}")
    public void openUserProfile(String username) {
        searchPage.openUserProfile(username);
    }

    @Then("profilul utilizatorului {string} este afisat")
    public void verifyUserProfile(String username) {
        profilePage.shouldShowUser(username);
    }
}
