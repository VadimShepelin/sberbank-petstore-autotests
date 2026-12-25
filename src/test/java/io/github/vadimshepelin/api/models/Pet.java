package io.github.vadimshepelin.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Питомец. Лишние поля из ответа сервиса пропускаем.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Pet(long id, String name, List<String> photoUrls, PetStatus status) {
}
