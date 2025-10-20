package org.ojuara.clean_architecture.core.usecases;

import org.ojuara.clean_architecture.core.entities.Pessoa;
import org.ojuara.clean_architecture.core.gateways.PessoaGateway;

import java.util.List;

public class GetAllPessoaUseCaseImpl implements GetAllPessoasUseCase {

    private final PessoaGateway pessoaGateway;

    public GetAllPessoaUseCaseImpl(PessoaGateway pessoaGateway) {
        this.pessoaGateway = pessoaGateway;
    }

    @Override
    public List<Pessoa> execute() {
        return pessoaGateway.obtainAllPessoas();
    }


}
