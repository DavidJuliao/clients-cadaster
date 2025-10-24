package com.clients_cadaster.controller;

import com.clients_cadaster.model.dto.ClientDto;
import com.clients_cadaster.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientsController {
    private final ClientService clientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDto save(@RequestBody @Valid ClientDto client){
        return clientService.save(client);
    }

    @PutMapping("/{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public ClientDto update(@PathVariable String uuid, @RequestBody @Valid ClientDto client){
        return clientService.update(uuid, client);
    }

    @GetMapping("/{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public ClientDto findByUuid(@PathVariable String uuid){
        return clientService.findByUuid(uuid);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ClientDto> findAll(Pageable page){
        return clientService.findAll(page);
    }

}
