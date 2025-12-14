package io.pet_store.test.user;

import io.pet_store.api.support.StatusCodes;
import io.pet_store.extensions.RestExtensions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.pet_store.steps.AssertionsUserSteps.assertStatusCodeDeletedUserByName;
import static io.pet_store.steps.AssertionsUserSteps.assertStatusCodeUserByName;

@ExtendWith(RestExtensions.class)
public class UserNegativeTest {


    @Test
    @DisplayName("Удаление несуществующего юзера по username")
    public void deleteNonExistentUser(){
        assertStatusCodeDeletedUserByName("dsad12e1fewfesxzcx", StatusCodes.CODE_404);
    }


    @Test
    @DisplayName("Получение несуществующего юзера по username")
    public void getExistentUserByName(){
        assertStatusCodeUserByName("dsad12e1fewfesxzcx", StatusCodes.CODE_404);
    }
}
