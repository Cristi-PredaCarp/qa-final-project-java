package com.cristipredacarp.ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class FeedPage {

    private final SelenideElement postInput = $("#post_text");
    private final SelenideElement postButton = $("#post_button");
    private final SelenideElement postsArea = $(".posts_area");

    public void shouldBeDisplayed() {
        postInput.shouldBe(visible);
        postButton.shouldBe(visible);
    }

    public void publishPost(String message) {
        postInput.shouldBe(visible).setValue(message);
        postButton.click();
    }

    public void shouldContainPost(String message) {
        postsArea.shouldBe(visible).shouldHave(text(message));
    }
}
