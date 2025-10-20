package org.ojuara.clean_architecture.core.gateways;

import org.ojuara.clean_architecture.core.entities.Pessoa;

import java.util.List;

public interface PessoaGateway {

    /**
     * A nossa aplicação não deve depender de detalhes de implementação, como banco de dados.
     * Essa interface define as operações de persistência para a entidade Pessoa.
     * Implementações concretas dessa interface serão responsáveis por interagir com o banco de dados.
     * Isso segue o princípio de inversão de dependência (DIP) do SOLID.
     * Será responsável por conectar com o banco de dados e salvar a entidade Pessoa.
     * Na arq. hexagonal, seria como uma porta de saída (outbound port).
     * @param pessoa
     * @return Pessoa salva
     */

    Pessoa create(Pessoa pessoa);

    Pessoa findByCpfCnpj(String cpfCnpj);

    List<Pessoa> obtainAllPessoas();




}
