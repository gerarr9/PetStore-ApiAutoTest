package io.pet_store.api.dto.pet;

import java.util.Random;

public enum StatusPet {

    AVAILABLE {
        public String getValue() {
            return "available";
        }
    },
    PENDING {
        public String getValue() {
            return "pending";
        }
    },
    SOLD {
        public String getValue() {
            return "sold";
        }
    };


    public abstract String getValue();


    public static StatusPet getRandomStatus() {
        StatusPet[] values = StatusPet.values();
        int randomIndex = new Random().nextInt(values.length);
        return values[randomIndex];
    }
}
