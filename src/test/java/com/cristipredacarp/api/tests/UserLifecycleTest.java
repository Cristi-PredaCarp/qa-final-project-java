package com.cristipredacarp.api.tests;

import com.cristipredacarp.api.models.ApiResponse;
import com.cristipredacarp.api.models.ConfirmationTokenResponse;
import com.cristipredacarp.api.models.LoginRequest;
import com.cristipredacarp.api.models.LoginResponse;
import com.cristipredacarp.api.models.ProfileResponse;
import com.cristipredacarp.api.models.RegisterRequest;
import com.cristipredacarp.api.models.RegisterResponse;
import com.cristipredacarp.api.models.UpdateProfileRequest;
import com.cristipredacarp.api.utils.ApiConfig;
import com.cristipredacarp.api.utils.ApiPoller;
import com.cristipredacarp.api.utils.DataGenerator;
import com.cristipredacarp.api.utils.UserApi;
import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserLifecycleTest {

    @Test
    public void userLifecycle() {
        RegisterRequest newUser = DataGenerator.newUser();

        // 1. Inregistrare
        RegisterResponse registeredUser =
                given()
                        .baseUri(ApiConfig.BASE_URL)
                        .contentType(ContentType.JSON)
                        .body(newUser)
                        .when()
                        .post("/user/register.php")
                        .then()
                        .statusCode(201)
                        .extract()
                        .as(RegisterResponse.class);

        Assert.assertEquals(registeredUser.getStatus(), "success");
        assertNotBlank(registeredUser.getApiKey(), "API key");
        assertNotBlank(registeredUser.getUserId(), "User ID");
        assertNotBlank(registeredUser.getUsername(), "Username");

        System.out.println(
                "Register reusit. User ID: "
                        + registeredUser.getUserId()
        );

        // 2. Asteptarea token-ului prin Awaitility
        String confirmationToken =
                ApiPoller.waitForConfirmationToken(() ->
                        given()
                                .baseUri(ApiConfig.BASE_URL)
                                .header("Authorization",
                                        registeredUser.getApiKey())
                                .queryParam("username_or_email",
                                        newUser.getEmail())
                                .when()
                                .get("/user/retrieve_token.php")
                                .then()
                                .statusCode(200)
                                .extract()
                                .as(ConfirmationTokenResponse.class)
                );

        assertNotBlank(confirmationToken, "Confirmation token");
        System.out.println("Token obtinut prin Awaitility.");

        // 3. Confirmarea contului
        given()
                .baseUri(ApiConfig.BASE_URL)
                .queryParam("token", confirmationToken)
                .when()
                .get("/user/confirm_email.php")
                .then()
                .statusCode(200)
                .body("status", equalTo("success"));

        System.out.println("Cont confirmat.");

        // 4. Autentificare
        LoginRequest loginRequest = new LoginRequest(
                registeredUser.getUsername(),
                newUser.getPassword()
        );

        LoginResponse loginResponse =
                given()
                        .baseUri(ApiConfig.BASE_URL)
                        .contentType(ContentType.JSON)
                        .body(loginRequest)
                        .when()
                        .post("/user/login.php")
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(LoginResponse.class);

        Assert.assertEquals(loginResponse.getStatus(), "success");
        assertNotBlank(loginResponse.getToken(), "JWT");

        String token = loginResponse.getToken();

        try {
            Assert.assertNotNull(loginResponse.getUser(),
                    "Datele utilizatorului lipsesc");

            Assert.assertEquals(
                    loginResponse.getUser().getId(),
                    registeredUser.getUserId()
            );

            Assert.assertEquals(
                    loginResponse.getUser().getUsername(),
                    registeredUser.getUsername()
            );

            Assert.assertEquals(
                    loginResponse.getUser().getEmail(),
                    newUser.getEmail()
            );

            System.out.println("Login reusit.");

            // 5. Citirea si verificarea profilului
            ProfileResponse profile = UserApi.getProfile(
                    registeredUser.getApiKey(),
                    registeredUser.getUserId()
            );

            assertProfile(
                    profile,
                    registeredUser,
                    newUser.getEmail(),
                    newUser.getFirstName(),
                    newUser.getLastName()
            );

            System.out.println("Profilul initial este corect.");

            // 6. Modificarea profilului
            UpdateProfileRequest updateRequest =
                    new UpdateProfileRequest(
                            registeredUser.getUserId(),
                            newUser.getEmail(),
                            "Updated" + newUser.getFirstName(),
                            "Updated" + newUser.getLastName()
                    );

            ApiResponse updateResponse = UserApi.updateProfile(
                    registeredUser.getApiKey(),
                    updateRequest
            );

            Assert.assertEquals(
                    updateResponse.getStatus(),
                    "success",
                    "Modificarea profilului a esuat: "
                            + updateResponse.getMessage()
            );

            // Verificam ca modificarile au fost salvate
            ProfileResponse updatedProfile = UserApi.getProfile(
                    registeredUser.getApiKey(),
                    registeredUser.getUserId()
            );

            assertProfile(
                    updatedProfile,
                    registeredUser,
                    newUser.getEmail(),
                    updateRequest.getFirstName(),
                    updateRequest.getLastName()
            );

            System.out.println("Profil modificat si verificat.");

        } finally {
            // 7. Curatenie dupa obtinerea JWT-ului
            ApiResponse deleteResponse =
                    UserApi.deleteProfile(token);

            Assert.assertEquals(
                    deleteResponse.getStatus(),
                    "success",
                    "Stergerea contului a esuat: "
                            + deleteResponse.getMessage()
            );

            System.out.println("Cont sters.");
        }

        // 8. Verificare negativa dupa stergere
        ProfileResponse deletedProfile = UserApi.getProfile(
                registeredUser.getApiKey(),
                registeredUser.getUserId()
        );

        Assert.assertEquals(
                deletedProfile.getStatus(),
                "error"
        );

        Assert.assertEquals(
                deletedProfile.getMessage(),
                "User not found."
        );

        System.out.println(
                "Verificare negativa reusita: User not found."
        );
    }

    private static void assertNotBlank(
            String value, String fieldName) {

        Assert.assertNotNull(value, fieldName + " lipseste");
        Assert.assertFalse(value.isBlank(), fieldName + " este gol");
    }

    private static void assertProfile(
            ProfileResponse response,
            RegisterResponse registeredUser,
            String expectedEmail,
            String expectedFirstName,
            String expectedLastName) {

        Assert.assertEquals(
                response.getStatus(),
                "success",
                "Citirea profilului a esuat: " + response.getMessage()
        );

        Assert.assertNotNull(
                response.getUser(),
                "Profilul utilizatorului lipseste"
        );

        Assert.assertEquals(
                response.getUser().getId(),
                registeredUser.getUserId()
        );

        Assert.assertEquals(
                response.getUser().getUsername(),
                registeredUser.getUsername()
        );

        Assert.assertEquals(
                response.getUser().getEmail(),
                expectedEmail
        );

        Assert.assertEquals(
                response.getUser().getFirstName(),
                expectedFirstName
        );

        Assert.assertEquals(
                response.getUser().getLastName(),
                expectedLastName
        );
    }
}