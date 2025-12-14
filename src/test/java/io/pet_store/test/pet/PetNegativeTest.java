package io.pet_store.test.pet;

import io.pet_store.api.support.StatusCodes;
import io.pet_store.extensions.RestExtensions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.pet_store.steps.AssertionsPetSteps.assertStatusCodeDeletePetById;
import static io.pet_store.steps.AssertionsPetSteps.assertStatusCodePetById;

@ExtendWith(RestExtensions.class)
public class PetNegativeTest {


    @Test
    @DisplayName("Получение несуществующего юзера по id")
    public void getExistentPetById() {
        assertStatusCodePetById(9999999, StatusCodes.CODE_404);
    }

    @Test
    @DisplayName("Удаление несуществующего юзера по id")
    public void deleteExistentPetById() {
        assertStatusCodeDeletePetById(9991, StatusCodes.CODE_404);
    }
}
