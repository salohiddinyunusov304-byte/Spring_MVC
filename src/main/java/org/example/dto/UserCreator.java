package org.example.dto;

import java.util.UUID;

public record UserCreator(
        Integer id,
        String firstName,
        String lastName,
        Integer age
) {
}
