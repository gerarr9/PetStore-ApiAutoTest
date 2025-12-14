package io.pet_store.extensions;

import io.pet_store.api.config.ConfigReader;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class RestExtensions implements BeforeAllCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        ConfigReader.readProperties();
    }
}
