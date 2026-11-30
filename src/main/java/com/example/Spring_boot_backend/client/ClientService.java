package com.example.Spring_boot_backend.client;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<ClientDto> findAll() {
        return clientRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public ClientDto findById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client introuvable"));
        return toDto(client);
    }

    public ClientDto create(CreateClientDto dto) {
        Client client = new Client(null, dto.nom(), dto.prenom(), dto.email());
        return toDto(clientRepository.save(client));
    }

    public ClientDto update(Long id, CreateClientDto dto) {
        Client existing = clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client introuvable"));
        existing.setNom(dto.nom());
        existing.setPrenom(dto.prenom());
        existing.setEmail(dto.email());
        return toDto(clientRepository.save(existing));
    }

    public void delete(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable");
        }
        clientRepository.deleteById(id);
    }

    private ClientDto toDto(Client client) {
        return new ClientDto(client.getId(), client.getNom(), client.getPrenom(), client.getEmail());
    }
}
