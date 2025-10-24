package com.clients_cadaster.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

import static java.util.Objects.isNull;

@Entity
@Table
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String uuid;
    private String name;
    private String cpf;
    private Date dateOfBirth;
    private String address;
    private Integer number;
    private String neighborhood;
    private boolean active;

    @PrePersist
    private void createUuid(){
        if(isNull(uuid))
            uuid = UUID.randomUUID().toString();
    }
}
