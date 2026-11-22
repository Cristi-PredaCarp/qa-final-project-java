package com.cristipredacarp.ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selectors.byText;

public class LoginPage {

    private final SelenideElement emailInput = $("#emailId");
    private final SelenideElement passwordInput = $("#passwordId");
    private final SelenideElement loginButton =
            $("#login_form input[type='submit']");

    public void openPage() {
        open("https://apps.qualiadept.eu/hapifyme/login_register.php");
        emailInput.shouldBe(visible);
    }

    public void login(String email, String password) {
        emailInput.shouldBe(visible).setValue(email);
        passwordInput.setValue(password);
        loginButton.click();
    }
    public void shouldShowLoginError() {
        $(byText("Email or password was incorrect"))
                .shouldBe(visible);
    }
}
