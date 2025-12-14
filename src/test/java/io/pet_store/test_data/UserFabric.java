package io.pet_store.test_data;

import com.github.javafaker.Faker;
import io.pet_store.api.dto.user.User;

public class UserFabric {

    public static User getRandomUser() {
        Faker faker = new Faker();

        return User.builder()
                .id(faker.number().numberBetween(1000, 10000))
                .username(faker.name().firstName())
                .password(faker.internet().password())
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .userStatus(faker.number().numberBetween(1, 100))
                .email(faker.internet().emailAddress())
                .phone(faker.phoneNumber().phoneNumber())
                .build();
    }
}
