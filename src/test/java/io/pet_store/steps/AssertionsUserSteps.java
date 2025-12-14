package io.pet_store.steps;

import io.pet_store.api.dto.user.User;

import static io.pet_store.api.service.UserService.deleteUserByNameResponse;
import static io.pet_store.api.service.UserService.getResponseByUsername;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

public class AssertionsUserSteps {

    public static void assertStatusCodeDeletedUserByName(String username, int statusCode) {
        deleteUserByNameResponse(username).then().statusCode(statusCode);
    }

    public static void assertStatusCodeUserByName(String username, int expectedCode) {
        getResponseByUsername(username)
                .then()
                .statusCode(expectedCode);
    }

    public static void assertFullUser(User actualUser, User expectedUser) {
        assertSoftly(softly -> {
            softly.assertThat(actualUser.getId()).isEqualTo(expectedUser.getId());
            softly.assertThat(actualUser.getUserStatus()).isEqualTo(expectedUser.getUserStatus());
            softly.assertThat(actualUser.getEmail()).isEqualTo(expectedUser.getEmail());
            softly.assertThat(actualUser.getUsername()).isEqualTo(expectedUser.getUsername());
            softly.assertThat(actualUser.getPassword()).isEqualTo(expectedUser.getPassword());
            softly.assertThat(actualUser.getPhone()).isEqualTo(expectedUser.getPhone());
            softly.assertThat(actualUser.getFirstName()).isEqualTo(expectedUser.getFirstName());
            softly.assertThat(actualUser.getLastName()).isEqualTo(expectedUser.getLastName());
        });
    }
}
