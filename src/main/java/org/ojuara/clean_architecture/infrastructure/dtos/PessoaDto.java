package org.ojuara.clean_architecture.infrastructure.dtos;

import org.ojuara.clean_architecture.core.enums.EnumTipoPessoa;

public record PessoaDto(
        String nome,
        String email,
        String cpfCnpj,
        EnumTipoPessoa tipo
) {
}
