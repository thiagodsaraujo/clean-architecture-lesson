package org.ojuara.clean_architecture.infrastructure.controllers;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.ojuara.clean_architecture.core.entities.Pessoa;
import org.ojuara.clean_architecture.core.usecases.CreatePessoaUseCase;
import org.ojuara.clean_architecture.core.usecases.GetAllPessoasUseCase;
import org.ojuara.clean_architecture.infrastructure.dtos.PessoaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/pessoas")
public class PessoaController {

    private final CreatePessoaUseCase createPessoaUseCase;

    private final GetAllPessoasUseCase getAllPessoasUseCase;

    private final PessoaDtoMapper pessoaDtoMapper;

    public PessoaController(CreatePessoaUseCase createPessoaUseCase, GetAllPessoasUseCase getAllPessoasUseCase, PessoaDtoMapper pessoaDtoMapper) {
        this.createPessoaUseCase = createPessoaUseCase;
        this.getAllPessoasUseCase = getAllPessoasUseCase;
        this.pessoaDtoMapper = pessoaDtoMapper;
    }


    // localhost:8080/api/v1/pessoas
    //Seguindo a lógica da Arquitetura Limpa, esse controller deve apenas orquestrar as chamadas para os casos de uso (use cases)

    @PostMapping
    public PessoaDto createPessoa(@RequestBody PessoaDto pessoaDto) {
        // Aqui, o controller receberia a requisição HTTP, converteria o DTO para a entidade Pessoa,
        // chamaria o caso de uso CreatePessoaUseCase e retornaria a resposta adequada.
        // Implementação omitida para foco na estrutura

        // Essa estratégia mantém o controller simples e focado na orquestração,
        // enquanto a lógica de negócio reside nos casos de uso.

        assert createPessoaUseCase != null;
        Pessoa novaPessoa = createPessoaUseCase.execute(
                pessoaDtoMapper.toEntity(pessoaDto));

        return pessoaDtoMapper.toDto(novaPessoa);

    }

    @GetMapping("/health")
    public String healthCheck() {
        return "PessoaController is up and running!";
    }

    @GetMapping
    public List<PessoaDto> getAllPessoas() {
        return getAllPessoasUseCase.execute()
                .stream()
                .map(pessoaDtoMapper::toDto)
                .collect(Collectors.toList());
    }

}
