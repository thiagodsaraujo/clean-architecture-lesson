package org.ojuara.clean_architecture.core.entities;

import org.ojuara.clean_architecture.core.enums.EnumTipoPessoa;

public record Pessoa(
        Long id,
        String nome,
        String email,
        String cpfCnpj,
        EnumTipoPessoa tipo) {
}
