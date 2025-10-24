package com.clients_cadaster.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

import java.util.Date;

public record ClientDto( String uuid,
                         @NotBlank String name,
                         @CPF String cpf,
                         @NotNull Boolean active,
                         @NotNull Date dateOfBirth,
                         @NotBlank String address,
                         @NotNull Integer number,
                         @NotBlank String neighborhood) {
}
