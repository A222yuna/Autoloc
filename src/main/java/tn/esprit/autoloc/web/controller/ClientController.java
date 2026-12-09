package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entity.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.web.dto.ClientRequest;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    // POST /api/clients -> création via DTO (activité DTO, scénario 1)
    @PostMapping
    public ResponseEntity<ClientResponseDto> ajouter(@Valid @RequestBody ClientRequestDto dto) {
        return new ResponseEntity<>(clientService.ajouterClient(dto), HttpStatus.CREATED);
    }

    // GET /api/clients/{id} -> consultation via DTO (activité DTO, scénario 1)
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> consulter(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.consulterClient(id));
    }

    @GetMapping
    public ResponseEntity<List<Client>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Client> update(@PathVariable Long id, @Valid @RequestBody ClientRequest request) {
        Client client = request.toEntity();
        client.setIdClient(id);
        return ResponseEntity.ok(clientService.update(client));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}