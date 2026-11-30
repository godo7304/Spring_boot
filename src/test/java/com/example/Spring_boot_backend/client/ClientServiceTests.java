package com.example.Spring_boot_backend.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ClientServiceTests {
    @Mock
    private ClientRepository clientRepository;

    @Test
    void createFindUpdateAndDeleteClient() {
        ClientService service = new ClientService(clientRepository);
        Client client = new Client(1L, "NOUMEDOR", "Godwin", "godwin.noumedor@example.com");
        when(clientRepository.save(any(Client.class))).thenAnswer(invocation -> {
            Client saved = invocation.getArgument(0);
            if (saved.getId() == null) {
                saved.setId(1L);
            }
            return saved;
        });
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(clientRepository.existsById(1L)).thenReturn(true);
        when(clientRepository.findAll()).thenReturn(List.of(client));

        ClientDto created = service.create(
                new CreateClientDto("NOUMEDOR", "Godwin", "godwin.noumedor@example.com"));

        assertEquals(1L, created.id());
        assertEquals("Godwin", service.findById(1L).prenom());

        ClientDto updated = service.update(
                1L, new CreateClientDto("Martin", "Julie", "julie.martin@example.com"));

        assertEquals("Martin", updated.nom());
        assertEquals(1, service.findAll().size());

        service.delete(1L);
        verify(clientRepository).deleteById(1L);
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.findById(1L));
    }
}
