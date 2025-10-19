Infrastrucutre (Clean Architecture)

A camada de infraestrutura na Arquitetura Limpa é responsável por fornecer implementações concretas para as interfaces definidas no core da aplicação. Ela lida com detalhes técnicos e externos, como bancos de dados, serviços de rede, sistemas de arquivos e frameworks.

**No infrastructure**, da Arquitetura Limpa,

Encontramos as implementações específicas que suportam o core da aplicação.

Ela é dependente de frameworks, bibliotecas, bancos de dados ou qualquer outra tecnologia externa.
A infraestrutura é composta por:
    - Implementações de repositórios;
    - Serviços externos;
    - Configurações de frameworks.
**Implementações de Repositórios**: Fornecem a lógica para persistência e recuperação de dados, interagindo com bancos de dados ou outros sistemas de armazenamento.

**Serviços Externos**: Integram a aplicação com serviços de terceiros, como APIs externas, serviços de autenticação ou sistemas de pagamento.

**Configurações de Frameworks**: Contêm a configuração e inicialização de frameworks e bibliotecas utilizados na aplicação.

A principal vantagem de separar a infraestrutura do core é a capacidade de trocar tecnologias ou frameworks sem impactar a lógica de negócio da aplicação. Isso facilita a manutenção, testes e evolução do sistema ao longo do tempo.

