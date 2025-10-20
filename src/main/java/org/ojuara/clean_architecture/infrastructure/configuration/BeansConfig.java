package org.ojuara.clean_architecture.infrastructure.configuration;

import org.ojuara.clean_architecture.core.gateways.PessoaGateway;
import org.ojuara.clean_architecture.core.usecases.CreatePessoaUseCase;
import org.ojuara.clean_architecture.core.usecases.CreatePessoaUseCaseImpl;
import org.ojuara.clean_architecture.core.usecases.GetAllPessoaUseCaseImpl;
import org.ojuara.clean_architecture.core.usecases.GetAllPessoasUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfig {

    // Essa classe serve para configurar os beans do Spring
    // Dentro do proposito da Arquitetura Limpa, podemos usar essa classe para configurar os casos de uso (use cases)
    @Bean
    public CreatePessoaUseCase createPessoaUseCase(PessoaGateway pessoaGateway) {
        return  new CreatePessoaUseCaseImpl(pessoaGateway);
    }

    @Bean
    public GetAllPessoasUseCase getAllPessoasUseCase(PessoaGateway pessoaGateway) {
        return new GetAllPessoaUseCaseImpl(pessoaGateway);
    }

}
