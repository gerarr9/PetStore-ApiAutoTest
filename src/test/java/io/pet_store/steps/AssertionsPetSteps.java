package io.pet_store.steps;

import io.pet_store.api.dto.pet.Pet;

import static io.pet_store.api.service.PetService.deletePetByIdResponse;
import static io.pet_store.api.service.PetService.getPetByIdResponse;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

public class AssertionsPetSteps {


    public static void assertStatusCodeDeletePetById(long id, int statusCode) {
        deletePetByIdResponse(id)
                .then()
                .statusCode(statusCode);
    }

    public static void assertStatusCodePetById(long id, int expectedCode) {
        getPetByIdResponse(id)
                .then()
                .statusCode(expectedCode);
    }

    public static void assertFullPet(Pet actualPet, Pet expectedPet) {
        assertSoftly(softly -> {
            softly.assertThat(actualPet.getName()).isEqualTo(expectedPet.getName());
            softly.assertThat(actualPet.getId()).isEqualTo(expectedPet.getId());
            softly.assertThat(actualPet.getStatus()).isEqualTo(expectedPet.getStatus());
            softly.assertThat(actualPet.getCategory().getId()).isEqualTo(expectedPet.getCategory().getId());
            softly.assertThat(actualPet.getCategory().getName()).isEqualTo(expectedPet.getCategory().getName());
            softly.assertThat(actualPet.getTags()).containsExactlyInAnyOrderElementsOf(expectedPet.getTags());
            softly.assertThat(actualPet.getPhotoUrls()).containsExactlyInAnyOrderElementsOf(expectedPet.getPhotoUrls());
        });
    }

    public static void assertFullPetWithoutId(Pet actualPet, Pet expectedPet) {
        assertSoftly(softly -> {
            softly.assertThat(actualPet.getName()).isEqualTo(expectedPet.getName());
            softly.assertThat(actualPet.getStatus()).isEqualTo(expectedPet.getStatus());
            softly.assertThat(actualPet.getCategory().getId()).isEqualTo(expectedPet.getCategory().getId());
            softly.assertThat(actualPet.getCategory().getName()).isEqualTo(expectedPet.getCategory().getName());
            softly.assertThat(actualPet.getTags()).containsExactlyInAnyOrderElementsOf(expectedPet.getTags());
            softly.assertThat(actualPet.getPhotoUrls()).containsExactlyInAnyOrderElementsOf(expectedPet.getPhotoUrls());
        });
    }
}
