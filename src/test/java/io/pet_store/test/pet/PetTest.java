package io.pet_store.test.pet;

import io.pet_store.api.dto.pet.Pet;
import io.pet_store.api.service.PetService;
import io.pet_store.extensions.RestExtensions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


import static io.pet_store.api.service.PetService.*;
import static io.pet_store.steps.AssertionsPetSteps.*;
import static io.pet_store.test_data.PetFabric.getRandomPet;

@ExtendWith(RestExtensions.class)
public class PetTest {

    @Test
    @DisplayName("Создание питомца и проверка его по id")
    public void addPetAndCheckById() {
        Pet pet = getRandomPet();

        createPet(pet);

        Pet pet1 = getPetById(pet.getId());

        assertFullPet(pet, pet1);

    }

    @Test
    @DisplayName("Удаление питомца по id")
    public void deletePetById() {
        Pet pet = getRandomPet();

        createPet(pet);

        PetService.deletePetById(pet.getId());

        assertStatusCodePetById(pet.getId(), 404);
    }

    @Test
    @DisplayName("Полное изменение  питомца")
    public void updateFullPet() {
        Pet actualPet = getRandomPet();
        createPet(actualPet);

        Pet updatePet = getRandomPet();
        updatePet.setId(actualPet.getId());


        PetService.updateFullPet(updatePet);
        Pet extendPet = getPetById(actualPet.getId());

        assertFullPetWithoutId(updatePet, extendPet);
    }

}
