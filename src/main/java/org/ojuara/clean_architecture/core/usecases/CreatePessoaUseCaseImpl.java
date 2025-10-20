package org.ojuara.clean_architecture.core.usecases;

import org.ojuara.clean_architecture.core.entities.Pessoa;
import org.ojuara.clean_architecture.core.exception.BusinessException;
import org.ojuara.clean_architecture.core.gateways.PessoaGateway;

public class CreatePessoaUseCaseImpl implements CreatePessoaUseCase{

    /**
     * Implementa o caso de uso "Criar Pessoa".
     * Valida a entidade e aplica regras de negócio, delegando a persistência a
     * uma porta/inteface de saída (inversão de dependência - DIP).
     * Deve ser unit-testável e sem acoplamento a detalhes de infraestrutura.
     * @param
     * @return Pessoa criada
     */

//    Vamos fazer a injeção de dependência do gateway abaixo
//    Com isso, seguimos o princípio de inversão de dependência (DIP) do SOLID

    private final PessoaGateway pessoaGateway;

    public CreatePessoaUseCaseImpl(PessoaGateway pessoaGateway) {

        this.pessoaGateway = pessoaGateway;
    }

    @Override
    public Pessoa execute(Pessoa pessoa) {
        // Quando fazemos dessa forma, a vantagem é que ele não depende de uma implementação específica
        // Podemos trocar a implementação do gateway sem alterar essa classe
//        Como trocamos a implementação do gateway, podemos mudar o banco de dados, por exemplo
//        Sem alterar essa classe de caso de uso, estando protegido.
//        Só vai criar, não sabe como está sendo salvo
        Pessoa pessoaExistente = pessoaGateway.findByCpfCnpj(pessoa.cpfCnpj());

        if (pessoaExistente != null) {
            throw new BusinessException("Pessoa com CPF/CNPJ já existente: " + pessoa.cpfCnpj());
        } else {
            return pessoaGateway.create(pessoa);
        }


    }





}
