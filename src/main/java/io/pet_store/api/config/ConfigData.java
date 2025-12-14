package io.pet_store.api.config;

public enum ConfigData {
    BASE_URL {
        public String getValue() {
            return ConfigReader.getConfigProperty("petStore.url");
        }
    },
    KEY {
        public String getValue() {
            return ConfigReader.getConfigProperty("key");
        }
    };



    public abstract String getValue();

    @Override
    public String toString() {
        return this.getValue();
    }
}
