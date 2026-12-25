package io.github.vadimshepelin.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record Brand(String id, String name, String slug) {

    public Brand(String name, String slug) {
        this(null, name, slug);
    }
}
