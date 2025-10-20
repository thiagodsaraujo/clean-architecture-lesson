# 🏗️ Clean Architecture - Sistema de Gestão de Pessoas

Este projeto demonstra a implementação prática da **Clean Architecture** (Arquitetura Limpa) proposta por Robert C. Martin (Uncle Bob) usando Spring Boot. O sistema gerencia entidades do tipo "Pessoa" seguindo rigorosamente os princípios da arquitetura limpa.

## 📋 Índice

- [Visão Geral](#visão-geral)
- [Arquitetura](#arquitetura)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Camadas da Aplicação](#camadas-da-aplicação)
- [Fluxo de Dados](#fluxo-de-dados)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Como Executar](#como-executar)
- [Endpoints da API](#endpoints-da-api)
- [Testes](#testes)
e
## 🎯 Visão Geral

A Clean Architecture promove a separação de responsabilidades através de camadas bem definidas, onde as regras de negócio são independentes de frameworks, UI, banco de dados e agentes externos. Este projeto implementa um CRUD básico de pessoas demonstrando todos os conceitos fundamentais.

### Princípios Aplicados:

- **Inversão de Dependência (DIP)**: As camadas internas não conhecem as externas
- **Separação de Responsabilidades**: Cada camada tem uma responsabilidade específica
- **Testabilidade**: Core isolado permite testes unitários puros
- **Independência de Framework**: Regras de negócio não dependem do Spring

## 🏛️ Arquitetura

```
┌─────────────────────────────────────────────────┐
│                    Frameworks                   │
│              (Spring Boot, JPA)                 │
└─────────────────────────────────────────────────┘
                        │
┌─────────────────────────────────────────────────┐
│              Infrastructure Layer               │
│    Controllers │ Gateways │ Persistence │ DTOs  │
└─────────────────────────────────────────────────┘
                        │
┌─────────────────────────────────────────────────┐
│               Application Layer                 │
│              Use Cases (Business Logic)         │
└─────────────────────────────────────────────────┘
                        │
┌─────────────────────────────────────────────────┐
│                  Core Layer                     │
│          Entities │ Enums │ Exceptions          │
└─────────────────────────────────────────────────┘
```

### Fluxo das Dependências:
```
Infrastructure → Application → Core
```

## 📁 Estrutura do Projeto

```
src/main/java/org/ojuara/clean_architecture/
├── 🧠 core/                          # CAMADA CORE (Independente)
│   ├── entities/
│   │   └── Pessoa.java               # Entidade de domínio
│   ├── enums/
│   │   └── EnumTipoPessoa.java       # Enumeração do domínio
│   ├── exception/
│   │   └── BusinessException.java    # Exceções de negócio
│   ├── gateways/
│   │   └── PessoaGateway.java        # Interface de saída (porta)
│   └── usecases/
│       ├── CreatePessoaUseCase.java     # Interface do caso de uso
│       ├── CreatePessoaUseCaseImpl.java # Implementação do caso de uso
│       ├── GetAllPessoasUseCase.java    # Interface do caso de uso
│       └── GetAllPessoaUseCaseImpl.java # Implementação do caso de uso
├── 🔧 infrastructure/                # CAMADA DE INFRAESTRUTURA
│   ├── configuration/
│   │   └── BeansConfig.java          # Configuração do Spring
│   ├── controllers/
│   │   ├── PessoaController.java     # Controlador REST
│   │   └── PessoaDtoMapper.java      # Mapeador DTO ↔ Entity
│   ├── dtos/
│   │   └── PessoaDto.java            # Objeto de transferência
│   ├── gateways/
│   │   ├── PessoaEntityMapper.java   # Mapeador Entity ↔ Persistence
│   │   └── PessoaRepositoryGateway.java # Implementação do gateway
│   └── persistence/
│       ├── PessoaEntity.java         # Entidade JPA
│       └── PessoaRepository.java     # Repository do Spring Data
└── CleanArchitectureApplication.java # Classe principal
```

## 🔄 Camadas da Aplicação

### 1. 🧠 Core Layer (Núcleo)
**Responsabilidade**: Contém as regras de negócio e entidades do domínio.
**Dependências**: Nenhuma (independente de frameworks)

#### Principais Classes:

##### `Pessoa.java` - Entidade de Domínio
```java
public record Pessoa(
    Long id,
    String nome,
    String email,
    String cpfCnpj,
    EnumTipoPessoa tipo
) {}
```
- **Função**: Representa a entidade central do domínio
- **Características**: Imutável (record), sem dependências externas

##### `EnumTipoPessoa.java` - Enumeração do Domínio
```java
public enum EnumTipoPessoa {
    FISICA, JURIDICA
}
```
- **Função**: Define os tipos de pessoa no domínio

##### `PessoaGateway.java` - Interface de Saída
```java
public interface PessoaGateway {
    Pessoa create(Pessoa pessoa);
    Pessoa findByCpfCnpj(String cpfCnpj);
    List<Pessoa> obtainAllPessoas();
}
```
- **Função**: Define contrato para persistência (Inversão de Dependência)
- **Padrão**: Interface Segregation Principle (ISP)

##### `CreatePessoaUseCaseImpl.java` - Lógica de Negócio
```java
@Override
public Pessoa execute(Pessoa pessoa) {
    Pessoa pessoaExistente = pessoaGateway.findByCpfCnpj(pessoa.cpfCnpj());
    
    if (pessoaExistente != null) {
        throw new BusinessException("Pessoa com CPF/CNPJ já existente");
    }
    
    return pessoaGateway.create(pessoa);
}
```
- **Função**: Implementa a regra "não permitir CPF/CNPJ duplicado"
- **Características**: Testável, sem dependências de infraestrutura

### 2. 🔧 Infrastructure Layer (Infraestrutura)
**Responsabilidade**: Implementa interfaces do core e lida com detalhes técnicos.
**Dependências**: Core Layer + Frameworks externos

#### Principais Classes:

##### `PessoaController.java` - Adaptador de Entrada
```java
@RestController
@RequestMapping("api/v1/pessoas")
public class PessoaController {
    @PostMapping
    public PessoaDto createPessoa(@RequestBody PessoaDto pessoaDto) {
        Pessoa novaPessoa = createPessoaUseCase.execute(
            pessoaDtoMapper.toEntity(pessoaDto)
        );
        return pessoaDtoMapper.toDto(novaPessoa);
    }
}
```
- **Função**: Orquestra chamadas HTTP para casos de uso
- **Padrão**: Adapter Pattern

##### `PessoaRepositoryGateway.java` - Adaptador de Saída
```java
@Component
public class PessoaRepositoryGateway implements PessoaGateway {
    @Override
    public Pessoa create(Pessoa pessoa) {
        PessoaEntity entity = pessoaEntityMapper.toEntity(pessoa);
        PessoaEntity savedEntity = pessoaRepository.save(entity);
        return pessoaEntityMapper.toPessoa(savedEntity);
    }
}
```
- **Função**: Implementa a interface PessoaGateway usando JPA
- **Padrão**: Adapter Pattern + Repository Pattern

##### `BeansConfig.java` - Configuração de Dependências
```java
@Configuration
public class BeansConfig {
    @Bean
    public CreatePessoaUseCase createPessoaUseCase(PessoaGateway pessoaGateway) {
        return new CreatePessoaUseCaseImpl(pessoaGateway);
    }
}
```
- **Função**: Configura injeção de dependência sem anotar o core
- **Vantagem**: Mantém o core livre de dependências do Spring

## 🔄 Fluxo de Dados

### Fluxo de Criação de Pessoa (POST /api/v1/pessoas)

```mermaid
graph TD
    A[Cliente HTTP] -->|JSON Request| B[PessoaController]
    B -->|PessoaDto| C[PessoaDtoMapper]
    C -->|Pessoa| D[CreatePessoaUseCase]
    D -->|Validação de Regras| D
    D -->|Pessoa| E[PessoaGateway Interface]
    E -->|Pessoa| F[PessoaRepositoryGateway]
    F -->|PessoaEntity| G[PessoaEntityMapper]
    G -->|PessoaEntity| H[PessoaRepository/JPA]
    H -->|Salva no H2| I[Database]
    H -->|PessoaEntity| F
    F -->|Pessoa| D
    D -->|Pessoa| C
    C -->|PessoaDto| B
    B -->|JSON Response| A
```

### Detalhamento do Fluxo:

1. **Entrada**: Cliente envia POST com JSON
2. **Controller**: Recebe PessoaDto e converte para Pessoa
3. **Use Case**: Aplica regras de negócio (validação CPF/CNPJ único)
4. **Gateway**: Interface abstrai persistência
5. **Repository**: Implementação concreta com JPA
6. **Database**: Dados persistidos no H2
7. **Retorno**: Pessoa salva retorna pelo mesmo caminho

### Fluxo de Consulta (GET /api/v1/pessoas)

```mermaid
graph TD
    A[Cliente HTTP] -->|GET Request| B[PessoaController]
    B --> C[GetAllPessoasUseCase]
    C --> D[PessoaGateway Interface]
    D --> E[PessoaRepositoryGateway]
    E --> F[PessoaRepository/JPA]
    F -->|List<PessoaEntity>| E
    E -->|List<Pessoa>| C
    C -->|List<Pessoa>| B
    B -->|Stream + Map| G[PessoaDtoMapper]
    G -->|List<PessoaDto>| B
    B -->|JSON Response| A
```

## 🛠️ Tecnologias Utilizadas

- **Java 21**: Linguagem principal
- **Spring Boot 3.5.6**: Framework web e IoC
- **Spring Data JPA**: Abstração de persistência
- **H2 Database**: Banco em memória para desenvolvimento
- **Lombok**: Redução de boilerplate
- **Maven**: Gerenciamento de dependências

## 🚀 Como Executar

### Pré-requisitos
- Java 21+
- Maven 3.6+

### Passos:

1. **Clone o repositório**
```bash
git clone <repository-url>
cd clean-architecture
```

2. **Execute a aplicação**
```bash
mvn spring-boot:run
```

3. **Acesse a aplicação**
```
http://localhost:8080
```

4. **Console H2 (opcional)**
```
http://localhost:8080/h2-console
```
- URL: `jdbc:h2:mem:testdb`
- User: `sa`
- Password: (vazio)

## 📡 Endpoints da API

### Health Check
```http
GET /api/v1/pessoas/health
```
**Resposta**: `"PessoaController is up and running!"`

### Criar Pessoa
```http
POST /api/v1/pessoas
Content-Type: application/json

{
    "nome": "João Silva",
    "email": "joao@email.com",
    "cpfCnpj": "12345678901",
    "tipo": "FISICA"
}
```

### Listar Todas as Pessoas
```http
GET /api/v1/pessoas
```

### Exemplo de Resposta
```json
[
    {
        "nome": "João Silva",
        "email": "joao@email.com",
        "cpfCnpj": "12345678901",
        "tipo": "FISICA"
    }
]
```

## 🧪 Testes

### Estratégia de Testes na Clean Architecture:

1. **Testes Unitários do Core**: Isolados, sem dependências externas
2. **Testes de Integração**: Testam a comunicação entre camadas
3. **Testes de Contrato**: Validam implementações dos gateways

### Vantagens da Arquitetura para Testes:

- **Core isolado**: Permite testes de regras de negócio sem mocks complexos
- **Interfaces bem definidas**: Facilita criação de mocks/stubs
- **Separação de responsabilidades**: Cada camada pode ser testada independentemente

## 🎯 Benefícios da Clean Architecture

### 1. **Independência de Framework**
- Regras de negócio não dependem do Spring
- Facilita migração entre tecnologias

### 2. **Testabilidade**
- Core pode ser testado sem banco de dados
- Interfaces permitem mocks simples

### 3. **Independência de UI**
- Pode ser REST API, GraphQL, CLI, etc.
- Lógica permanece inalterada

### 4. **Independência de Banco**
- Pode trocar H2 por PostgreSQL, MongoDB, etc.
- Gateway abstrai detalhes de persistência

### 5. **Manutenibilidade**
- Mudanças em uma camada não afetam outras
- Código organizado e responsabilidades claras

## 📐 Padrões de Design Aplicados

- **Dependency Inversion Principle (DIP)**
- **Interface Segregation Principle (ISP)**
- **Single Responsibility Principle (SRP)**
- **Adapter Pattern**
- **Repository Pattern**
- **Use Case Pattern**

## 🔍 Considerações de Design

### Por que Record para Entidades?
- **Imutabilidade**: Entidades não devem mudar estado
- **Value Objects**: Representam conceitos do domínio
- **Thread Safety**: Naturalmente thread-safe

### Por que Interfaces para Use Cases?
- **Testabilidade**: Permite criação de mocks
- **Flexibilidade**: Diferentes implementações para contextos diferentes
- **Documentação**: Interface serve como contrato

### Por que Gateway Pattern?
- **Abstração**: Core não conhece detalhes de persistência
- **Flexibilidade**: Implementação pode mudar sem afetar core
- **Testabilidade**: Permite mocks para testes isolados

---

**Desenvolvido com ❤️ seguindo os princípios da Clean Architecture**

Este projeto serve como referência para implementação de sistemas seguindo a Clean Architecture, demonstrando na prática como separar responsabilidades, aplicar inversão de dependência e manter o código limpo e testável.
