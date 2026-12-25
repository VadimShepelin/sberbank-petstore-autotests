package io.github.vadimshepelin.factory;

import io.github.vadimshepelin.api.models.Pet;
import io.github.vadimshepelin.api.models.PetStatus;

import java.util.List;
import java.util.UUID;

/**
 * Создаёт тестовые данные. Каждый раз новые, чтобы тесты не зависели друг от друга.
 */
public final class TestDataFactory {

    private static final int STRING_LENGTH = 12;

    private TestDataFactory() {
    }

    public static String randomString() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, STRING_LENGTH);
    }

    public static Pet randomPet() {
        return new Pet(System.currentTimeMillis(), randomString(), List.of(randomString()), PetStatus.AVAILABLE);
    }
}
