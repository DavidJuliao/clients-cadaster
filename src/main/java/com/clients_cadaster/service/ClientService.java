package com.clients_cadaster.service;

import com.clients_cadaster.exceptions.ResourceNotFoundException;
import com.clients_cadaster.exceptions.ResourceWithoutContentException;
import com.clients_cadaster.model.Client;
import com.clients_cadaster.model.dto.ClientDto;
import com.clients_cadaster.repository.ClientRepository;
import com.clients_cadaster.utils.MessageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import static com.clients_cadaster.utils.MessageUtils.CLIENT_NOT_FOUND;
import static org.springframework.beans.BeanUtils.copyProperties;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientDto save(ClientDto clientToPersist){
        var client = new Client();
        copyProperties(clientToPersist, client);
        formatCpf(client);
        client =  clientRepository.save(client);
        copyProperties(client, clientToPersist);
        return clientToPersist;
    }

    private void formatCpf(Client client){
        client.setCpf(client.getCpf().replace(".","").replace("-",""));
    }

    public ClientDto update(String uuid, ClientDto client) {
        var existentClient = clientRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(CLIENT_NOT_FOUND, uuid)));
        copyProperties(client, existentClient,"uuid","id");
        existentClient = clientRepository.save(existentClient);
        copyProperties(existentClient, client);
        return client;
    }

    public ClientDto findByUuid(String uuid) {
        var client = clientRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceWithoutContentException(String.format(CLIENT_NOT_FOUND, uuid)));
        return new ClientDto(client.getUuid(),
                client.getName(),
                client.getCpf(),
                client.isActive(),
                client.getDateOfBirth(),
                client.getAddress(),
                client.getNumber(),
                client.getNeighborhood());
    }

    public Page<ClientDto> findAll(Pageable page) {
        var clients =  clientRepository.findAll(page);
        if(clients.isEmpty())
            throw new ResourceWithoutContentException();
        return clients.map(c -> {
            return new ClientDto(c.getUuid(),
                    c.getName(),
                    c.getCpf(),
                    c.isActive(),
                    c.getDateOfBirth(),
                    c.getAddress(),
                    c.getNumber(),
                    c.getNeighborhood());
        });
    }
}
