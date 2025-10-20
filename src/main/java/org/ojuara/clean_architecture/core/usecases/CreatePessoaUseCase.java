package org.ojuara.clean_architecture.core.usecases;

import org.ojuara.clean_architecture.core.entities.Pessoa;


public interface CreatePessoaUseCase {

    /**
     * Cria uma nova pessoa
     * Aqui nessa classe de uso, podemos adicionar regras de negócio
     * Outra classe irá implementar essa interface para fazer a persistência
     * Essa estrutura segue o princípio de inversão de dependência (DIP) do SOLID
     * Dentro da Clean Architecture, use cases são responsáveis por orquestrar as operações do sistema
     * @param pessoa
     * @return
     */

    // O método execute abaixo define a operação de criação de uma nova pessoa
    // Vai procurar uma implementação concreta dessa interface para fazer a persistência
    public Pessoa execute(Pessoa pessoa);

}
