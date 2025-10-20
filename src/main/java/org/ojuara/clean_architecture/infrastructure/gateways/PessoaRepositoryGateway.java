package org.ojuara.clean_architecture.infrastructure.gateways;

import lombok.RequiredArgsConstructor;
import org.ojuara.clean_architecture.core.entities.Pessoa;
import org.ojuara.clean_architecture.core.gateways.PessoaGateway;
import org.ojuara.clean_architecture.infrastructure.persistence.PessoaEntity;
import org.ojuara.clean_architecture.infrastructure.persistence.PessoaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component // Marca essa classe como um componente gerenciado pelo Spring
@RequiredArgsConstructor // Injecao de dependencia via construtor
public class PessoaRepositoryGateway implements PessoaGateway {

    private final PessoaRepository pessoaRepository;

    private final PessoaEntityMapper pessoaEntityMapper;

    @Override
    public Pessoa create(Pessoa pessoa) {

        PessoaEntity entity = pessoaEntityMapper.toEntity(pessoa);

        PessoaEntity savedEntity = pessoaRepository.save(entity);

        return pessoaEntityMapper.toPessoa(savedEntity);


    }

    @Override
    public Pessoa findByCpfCnpj(String cpfCnpj) {
        Optional<PessoaEntity> pessoaExistente = pessoaRepository.findByCpfCnpj(cpfCnpj);

        if  (pessoaExistente.isEmpty()) {
            return null;
        }

        return pessoaEntityMapper.toPessoa(pessoaExistente.get());
    }

    @Override
    public List<Pessoa> obtainAllPessoas() {
        return pessoaRepository.findAll()
                .stream().map(pessoaEntityMapper::toPessoa).toList();
    }


}
