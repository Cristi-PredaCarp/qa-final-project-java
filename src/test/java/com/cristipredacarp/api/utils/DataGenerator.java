package com.cristipredacarp.api.utils;

import com.cristipredacarp.api.models.RegisterRequest;

import java.util.UUID;

public final class DataGenerator {

    private DataGenerator() {
    }

    public static RegisterRequest newUser() {
        String uniqueId = UUID.randomUUID()
                .toString()
                .replace("-", "");

        return new RegisterRequest(
                "qa_" + uniqueId + "@example.com",
                "Qa!" + uniqueId + "Aa9",
                "Test" + uniqueId.substring(0, 8),
                "User" + uniqueId.substring(8, 16)
        );
    }
}