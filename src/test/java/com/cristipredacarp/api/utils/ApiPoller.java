package com.cristipredacarp.api.utils;

import com.cristipredacarp.api.models.ConfirmationTokenResponse;

import java.time.Duration;
import java.util.function.Supplier;

import static org.awaitility.Awaitility.await;

public final class ApiPoller {

    private ApiPoller() {
    }

    public static String waitForConfirmationToken(
            Supplier<ConfirmationTokenResponse> fetchToken) {

        ConfirmationTokenResponse result =
                await("Generarea token-ului de confirmare")
                        .pollDelay(Duration.ZERO)
                        .pollInterval(Duration.ofSeconds(1))
                        .atMost(Duration.ofSeconds(30))
                        .until(
                                fetchToken::get,
                                response ->
                                        response != null
                                                && "success".equals(response.getStatus())
                                                && response.getConfirmationToken() != null
                                                && !response.getConfirmationToken().isBlank()
                        );

        return result.getConfirmationToken();
    }
}