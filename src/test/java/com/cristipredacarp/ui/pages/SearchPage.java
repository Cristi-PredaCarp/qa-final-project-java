package com.cristipredacarp.ui.pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SearchPage {

    public void searchByUsername(String username) {
        $("#search_text_input")
                .shouldBe(visible)
                .setValue(username)
                .pressEnter();

        $("a.search_tab_pill[href*='type=username']")
                .shouldBe(visible)
                .click();
    }

    public void openUserProfile(String username) {
        $("a.person_card_name[href='" + username + "']")
                .shouldBe(visible)
                .click();
    }
}
