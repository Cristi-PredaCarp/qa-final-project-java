package com.cristipredacarp.homework;

public class TestConfigRunner {

    public static void main(String[] args) {

        // Constructorul cu 3 parametri
        BrowserConfig config1 =
                new BrowserConfig(BrowserType.FIREFOX, "130", true);

        // Constructorul cu 2 parametri
        BrowserConfig config2 =
                new BrowserConfig(BrowserType.EDGE, "129");

        // Constructorul cu 1 parametru
        BrowserConfig config3 =
                new BrowserConfig(BrowserType.CHROME);

        // Metoda statica factory
        BrowserConfig config4 =
                BrowserConfig.createDefaultChromeConfig();

        config1.afiseazaConfig();
        config2.afiseazaConfig();
        config3.afiseazaConfig();
        config4.afiseazaConfig();
    }
}
