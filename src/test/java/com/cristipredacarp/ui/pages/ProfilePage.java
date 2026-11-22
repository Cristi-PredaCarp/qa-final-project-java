package com.cristipredacarp.ui.pages;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ProfilePage {

    public void shouldShowUser(String username) {
        $(".profile_hero_handle")
                .shouldBe(visible)
                .shouldHave(exactText("@" + username));
    }
}
