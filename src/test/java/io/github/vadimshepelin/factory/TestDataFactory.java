package io.github.vadimshepelin.factory;

import io.github.vadimshepelin.api.models.Brand;

import java.util.UUID;

public final class TestDataFactory {

    private static final int STRING_LENGTH = 12;

    private TestDataFactory() {
    }

    public static String randomString() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, STRING_LENGTH);
    }

    public static Brand randomBrand() {
        return new Brand(randomString(), randomString());
    }
}
