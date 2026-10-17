package com.cristipredacarp.homework;

public class BrowserConfig {

    private BrowserType browser;
    private String version;
    private boolean isHeadless;

    // Constructorul principal
    public BrowserConfig(BrowserType browser, String version, boolean isHeadless) {
        this.browser = browser;
        this.version = version;
        this.isHeadless = isHeadless;
    }

    // Apeleaza constructorul principal
    public BrowserConfig(BrowserType browser, String version) {
        this(browser, version, false);
    }

    // Apeleaza constructorul cu doi parametri
    public BrowserConfig(BrowserType browser) {
        this(browser, "latest");
    }

    // Metoda statica factory
    public static BrowserConfig createDefaultChromeConfig() {
        return new BrowserConfig(BrowserType.CHROME, "latest", true);
    }

    public void afiseazaConfig() {
        System.out.println(
                "Browser: " + browser
                        + ", versiune: " + version
                        + ", headless: " + isHeadless
        );
    }
}
