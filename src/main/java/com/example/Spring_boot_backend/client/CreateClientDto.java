package com.example.Spring_boot_backend.client;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Données nécessaires à la création d'un client")
public record CreateClientDto(
        @Schema(example = "NOUMEDOR")
        String nom,
        @Schema(example = "Godwin")
        String prenom,
        @Schema(example = "godwin.noumedor@example.com")
        String email
) {
}
        