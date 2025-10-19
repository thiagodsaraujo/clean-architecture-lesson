package org.ojuara.clean_architecture.infrastructure.controllers;


import org.ojuara.clean_architecture.core.entities.Pessoa;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/pessoas")
public class PessoaController {

    // localhost:8080/api/v1/pessoas
    //Seguindo a lógica da Arquitetura Limpa, esse controller deve apenas orquestrar as chamadas para os casos de uso (use cases)

    @PostMapping
    public PessoaDto createPessoa(@RequestBody PessoaDto pessoaDto) {
        // Aqui, o controller receberia a requisição HTTP, converteria o DTO para a entidade Pessoa,
        // chamaria o caso de uso CreatePessoaUseCase e retornaria a resposta adequada.
        return null; // Implementação omitida para foco na estrutura
    }

}
