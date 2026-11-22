package com.cristipredacarp.ui.stepdefinitions;

import com.cristipredacarp.ui.pages.FeedPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;
import java.util.UUID;

public class PostSteps {

    private final FeedPage feedPage = new FeedPage();
    private String publishedMessage;

    @When("publica o postare cu urmatoarele date:")
    public void publishPost(DataTable dataTable) {
        Map<String, String> data =
                dataTable.asMap(String.class, String.class);

        publishedMessage = data.get("mesaj")
                + " " + UUID.randomUUID();

        feedPage.publishPost(publishedMessage);
    }

    @Then("postarea noua este afisata in Feed")
    public void verifyPublishedPost() {
        feedPage.shouldContainPost(publishedMessage);
    }
}
