package io.pet_store.test_data;

import com.github.javafaker.Faker;
import io.pet_store.api.dto.pet.Category;
import io.pet_store.api.dto.pet.Pet;
import io.pet_store.api.dto.pet.StatusPet;

import java.util.ArrayList;
import java.util.List;

public class PetFabric {


    public static Pet getRandomPet() {
        Faker faker = new Faker();

        Category category = Category.builder()
                .id(faker.number().numberBetween(1000, 10000))
                .name(faker.animal().name())
                .build();

        return Pet.builder()
                .id(faker.number().numberBetween(1000, 10000))
                .name(faker.animal().name())
                .category(category)
                .tags(new ArrayList<>())
                .photoUrls(new ArrayList<>(List.of("Фото нет")))
                .status(StatusPet.getRandomStatus().getValue())
                .build();

    }
}
