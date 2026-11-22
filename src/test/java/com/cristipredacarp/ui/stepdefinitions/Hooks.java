package com.cristipredacarp.ui.stepdefinitions;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;


import static com.codeborne.selenide.Selenide.closeWebDriver;

public class Hooks {

    @Before
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1366x768";
        Configuration.timeout = 10000;
        Configuration.headless =
                Boolean.parseBoolean(
                        System.getProperty("selenide.headless", "false")
                );
        Configuration.reportsFolder = "target/selenide";
    }

    @After
    public void tearDown() {
        closeWebDriver();
    }
}
