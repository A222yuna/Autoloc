package tn.esprit.autoloc.service;

import tn.esprit.autoloc.Entity.Client;
import java.util.List;
import java.util.Optional;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;



public interface IClientService {
    Client create(Client client);
    List<Client> findAll();
    Optional<Client> findById(Long id);
    Client update(Client client);
    void delete(Long id);
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto consulterClient(Long id);
}