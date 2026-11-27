# InvestTrack

**Your investments, all in one place.**

O **InvestTrack** é uma aplicação full stack para consolidar
investimentos mantidos em diferentes bancos e corretoras, oferecendo uma
visão unificada do patrimônio, da alocação por classe de ativos, das
movimentações e da evolução histórica da carteira.

> **Status:** Em desenvolvimento inicial\
> **Tipo:** Projeto de portfólio educacional\
> **Escopo:** Agregador informacional. Não executa ordens e não oferece
> recomendações de investimento.

## Objetivo

Demonstrar engenharia de software aplicada ao domínio financeiro, com
foco em backend Java, modelagem relacional, APIs, segurança, integração
de dados, processamento assíncrono, testes e uma interface web
profissional.

## Stack tecnológica

  Camada           Tecnologia
  ---------------- -----------------------------------
  Backend          Java 21 + Spring Boot
  Segurança        Spring Security
  Banco de dados   Microsoft SQL Server
  Persistência     Spring Data JPA / Hibernate
  Migrações        Flyway
  API              REST + OpenAPI / Swagger
  Frontend         React + TypeScript
  Testes           JUnit 5, Mockito e Testcontainers
  Ambiente         Docker / Docker Compose
  CI               GitHub Actions

**Por que SQL Server?** A escolha mantém coerência com o objetivo de
aprofundar conhecimentos em um banco relacional robusto, além de
permitir trabalhar com T-SQL, índices, constraints, transações, planos
de execução e modelagem de dados. PostgreSQL e MySQL também seriam
opções válidas; não há necessidade de trocar de banco para que o projeto
seja relevante.

## Funcionalidades planejadas

### MVP

-   [ ] Cadastro e autenticação de usuários.
-   [ ] Catálogo de instituições financeiras.
-   [ ] Importação de posições e movimentações por CSV.
-   [ ] Conector simulado com dados fictícios.
-   [ ] Consolidação de ativos de diferentes instituições.
-   [ ] Dashboard com patrimônio total e alocação por classe de ativo.
-   [ ] Histórico de patrimônio usando snapshots.
-   [ ] Consulta de movimentações.
-   [ ] Tratamento de duplicidades e reconciliação básica.
-   [ ] Testes automatizados e documentação da API.

### Evoluções futuras

-   [ ] Integração com provedor autorizado de Open Finance ou
    participação institucional elegível, após avaliação dos requisitos
    técnicos, contratuais e regulatórios.
-   [ ] Fonte separada de cotações de mercado, respeitando os direitos
    de uso dos dados.
-   [ ] Atualizações assíncronas e histórico de sincronizações.
-   [ ] Observabilidade, métricas e tracing.
-   [ ] Deploy em nuvem e pipeline CI/CD.

## Arquitetura inicial

Começaremos com um **monólito modular**, não com microsserviços. Isso
reduz a complexidade operacional e permite separar responsabilidades
desde o início.

Módulos sugeridos: - `identity`: usuários e autenticação. -
`institutions`: instituições e conexões. - `ingestion`: importação CSV e
conectores simulados. - `portfolio`: carteiras, ativos e posições. -
`transactions`: aportes, resgates, proventos e movimentações. -
`marketdata`: preços obtidos de fonte separada. - `analytics`:
snapshots, alocação e indicadores.

## Estrutura sugerida

``` text
investtrack/
├── backend/
│   ├── src/
│   └── pom.xml
├── frontend/
│   ├── src/
│   └── package.json
├── docs/
│   ├── PROJECT_PLAN.md
│   └── architecture/
├── infra/
├── .github/
│   └── workflows/
├── docker-compose.yml
├── .gitignore
└── README.md
```

## Open Finance: importante

Open Finance não é uma API pública irrestrita que qualquer aplicação
pode chamar diretamente. Uma integração real exige observar as regras do
ecossistema, consentimento do usuário, requisitos de segurança e os
modelos de participação ou contratação aplicáveis.

Os dados de investimento também não devem ser tratados como cotações em
tempo real. A disponibilidade e a atualização variam por tipo de dado.
Para o MVP, usaremos dados fictícios e CSV; numa fase posterior,
avaliaremos um provedor de conectividade adequado. Não faremos scraping
de internet banking nem solicitaremos senhas de corretoras.

## Regras de domínio que vamos tratar com cuidado

-   Identificar ativos de forma consistente para evitar duplicidade
    entre instituições.
-   Distinguir posição atual, movimentação e preço de referência.
-   Registrar instituição de origem e horário da última atualização.
-   Tratar transferências entre instituições sem contabilizá-las
    incorretamente como aporte ou retirada.
-   Documentar o cálculo de patrimônio e rentabilidade.
-   Separar variação de mercado de fluxos externos de caixa.
-   Identificar claramente dados simulados na interface.

## Roadmap

1.  Fechar o modelo de domínio e as regras principais.
2.  Criar o projeto Spring Boot e conectar ao SQL Server.
3.  Configurar migrações de banco com Flyway.
4.  Implementar importação CSV e conector simulado.
5.  Consolidar posições e movimentações.
6.  Criar endpoints REST, validações e testes.
7.  Desenvolver o dashboard React.
8.  Implementar snapshots e evolução patrimonial.
9.  Documentar decisões, limitações e instruções de execução.

## Aviso

O InvestTrack é um projeto educacional e de portfólio. Não é uma
instituição financeira, não oferece aconselhamento de investimentos e
não deve ser usado como fonte oficial para decisões financeiras.
