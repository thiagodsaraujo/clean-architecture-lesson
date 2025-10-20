package org.ojuara.clean_architecture.infrastructure.controllers;

import org.ojuara.clean_architecture.core.entities.Pessoa;
import org.ojuara.clean_architecture.infrastructure.dtos.PessoaDto;
import org.springframework.stereotype.Component;

@Component
public class PessoaDtoMapper {

    public PessoaDto toDto(Pessoa pessoa) {
        return new PessoaDto(
                pessoa.nome(),
                pessoa.email(),
                pessoa.cpfCnpj(),
                pessoa.tipo()
        );
    }

    public Pessoa toEntity(PessoaDto pessoaDto) {
        return new Pessoa(
                null, // ID será gerado pela camada de persistência
                pessoaDto.nome(),
                pessoaDto.email(),
                pessoaDto.cpfCnpj(),
                pessoaDto.tipo()
        );
    }




}
