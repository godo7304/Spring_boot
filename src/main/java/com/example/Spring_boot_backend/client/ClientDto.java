package com.example.Spring_boot_backend.client;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Représentation d'un client")
public record ClientDto(
        @Schema(accessMode = Schema.AccessMode.READ_ONLY, example = "1")
        Long id,
        @Schema(example = "Dupont")
        String nom,
        @Schema(example = "Marie")
        String prenom,
        @Schema(example = "marie.dupont@example.com")
        String email
) {
}
