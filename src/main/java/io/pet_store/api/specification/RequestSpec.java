package io.pet_store.api.specification;

import io.pet_store.api.config.ConfigData;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {
    public static RequestSpecification requestSpecification() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigData.BASE_URL.getValue())
                .addHeader("api_key", "special-key")
                // .addHeader("Authorization", "Bearer " + ConfigData.KEY)
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .build();
    }
}
