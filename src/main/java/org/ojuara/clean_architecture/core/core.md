Arquitetura Limpa

1. Core

Os componentes centrais da aplicação são organizados em camadas concêntricas, onde o núcleo (core) representa o coração da aplicação.

Esses elementos do core são independentes de detalhes externos, como frameworks, bancos de dados ou interfaces de usuário.

**No core**, da Arquitetura Limpa, 

Encontramos as regras de negócio e a lógica da aplicação. 

Ele é independente de frameworks, bibliotecas, bancos de dados ou qualquer outra tecnologia externa. 

O core é composto por:
    - entidades;
    - Casos de uso e interfaces que definem como a aplicação deve se comportar.

**Entidades**: Representam os objetos de negócio e suas regras. Elas encapsulam o comportamento e os dados essenciais da aplicação.

**Casos de Uso**: Definem as operações que a aplicação pode realizar. Eles orquestram a interação entre as entidades e garantem que as regras de negócio sejam seguidas.

**Interfaces**: Definem contratos para comunicação com o mundo externo, como repositórios para persistência de dados ou serviços externos.

A principal vantagem de manter o core independente é a facilidade de manutenção e evolução da aplicação.