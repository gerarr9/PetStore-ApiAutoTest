package io.pet_store.test.user;

import io.pet_store.api.dto.user.User;
import io.pet_store.api.support.StatusCodes;
import io.pet_store.extensions.RestExtensions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.pet_store.api.service.UserService.*;
import static io.pet_store.steps.AssertionsUserSteps.*;
import static io.pet_store.test_data.UserFabric.getRandomUser;

@ExtendWith(RestExtensions.class)
public class UserTest {


    @Test
    @DisplayName("Создание и проверка юзера по username")
    public void createUserAndCheckByName() {
        User actualUser = getRandomUser();

        createUser(actualUser);

        User extendUser = getUserByName(actualUser.getUsername());

        assertFullUser(actualUser, extendUser);
    }

    @Test
    @DisplayName("Удаление юзера по username")
    public void deleteUserByName() {
        User actualUser = getRandomUser();

        createUser(actualUser);

        deleteUserByUsername(actualUser.getUsername());

        assertStatusCodeUserByName(actualUser.getUsername(), StatusCodes.CODE_404);
    }

    @Test
    @DisplayName("Полное изменение юзера по username")
    public void updateFullUserByUsername() {
        User actualUser = getRandomUser();

        createUser(actualUser);

        User updateUser = getRandomUser();
        updateUser.setId(actualUser.getId());
        updateUser.setUsername(actualUser.getUsername());
        updateUserByUsername(actualUser.getUsername(), updateUser);

        User extendUser = getUserByName(actualUser.getUsername());

        assertFullUser(updateUser, extendUser);
    }

}
