package org.ojuara.clean_architecture.infrastructure.gateways;

import org.ojuara.clean_architecture.core.entities.Pessoa;
import org.ojuara.clean_architecture.infrastructure.dtos.PessoaDto;
import org.ojuara.clean_architecture.infrastructure.persistence.PessoaEntity;
import org.springframework.stereotype.Component;

@Component
public class PessoaEntityMapper {

    public PessoaEntity toEntity(Pessoa pessoa) {
        return new PessoaEntity(
                pessoa.id(),
                pessoa.nome(),
                pessoa.email(),
                pessoa.cpfCnpj(),
                pessoa.tipo()
        );
    }

    public Pessoa toPessoa(PessoaEntity pessoaEntity) {
        return new Pessoa(
                pessoaEntity.getId(),
                pessoaEntity.getNome(),
                pessoaEntity.getEmail(),
                pessoaEntity.getCpfCnpj(),
                pessoaEntity.getTipo()
        );
    }


}
