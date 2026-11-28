package com.cristipredacarp.api.utils;

public final class ApiConfig {

    public static final String BASE_URL = System.getProperty(
            "api.baseUrl",
            "https://apps.qualiadept.eu/hapifyme/api"
    );

    private ApiConfig() {
    }
}