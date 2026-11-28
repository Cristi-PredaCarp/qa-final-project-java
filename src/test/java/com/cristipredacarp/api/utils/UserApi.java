package com.cristipredacarp.api.utils;

import com.cristipredacarp.api.models.ApiResponse;
import com.cristipredacarp.api.models.ProfileResponse;
import com.cristipredacarp.api.models.UpdateProfileRequest;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public final class UserApi {

    private UserApi() {
    }

    public static ProfileResponse getProfile(
            String apiKey, String userId) {

        return given()
                .baseUri(ApiConfig.BASE_URL)
                .header("Authorization", apiKey)
                .queryParam("user_id", userId)
                .when()
                .get("/user/get_profile.php")
                .then()
                .statusCode(200)
                .extract()
                .as(ProfileResponse.class);
    }

    public static ApiResponse updateProfile(
            String apiKey, UpdateProfileRequest request) {

        return given()
                .baseUri(ApiConfig.BASE_URL)
                .header("Authorization", apiKey)
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .put("/user/update_profile.php")
                .then()
                .statusCode(200)
                .extract()
                .as(ApiResponse.class);
    }

    public static ApiResponse deleteProfile(String token) {

        return given()
                .baseUri(ApiConfig.BASE_URL)
                .header("Authorization", "Bearer " + token)
                .when()
                .delete("/user/delete_profile.php")
                .then()
                .statusCode(200)
                .extract()
                .as(ApiResponse.class);
    }
}