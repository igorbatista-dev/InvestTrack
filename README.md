# InvestTrack

**Your investments, all in one place.**

O **InvestTrack** é uma aplicação full stack para consolidação e acompanhamento de investimentos mantidos em diferentes bancos e corretoras.

A plataforma busca oferecer uma visão unificada do patrimônio, da distribuição por classe de ativos, das movimentações e da evolução histórica da carteira.

> **Status:** Em desenvolvimento inicial  
> **Tipo:** Projeto de portfólio educacional  
> **Escopo:** Agregador informacional. Não executa ordens nem oferece recomendações de investimento.

---

## Objetivo

Demonstrar conhecimentos de engenharia de software aplicados ao domínio financeiro, com foco em:

- Desenvolvimento backend com Java.
- Modelagem e persistência de dados relacionais.
- Desenvolvimento de APIs REST.
- Segurança e autenticação.
- Integração e processamento de dados.
- Processamento assíncrono.
- Testes automatizados.
- Desenvolvimento de interfaces web modernas.

## Stack tecnológica

| Camada | Tecnologia |
|---|---|
| Backend | Java 21 + Spring Boot |
| Segurança | Spring Security |
| Banco de dados | Microsoft SQL Server |
| Persistência | Spring Data JPA / Hibernate |
| Migrações | Flyway |
| API | REST + OpenAPI / Swagger |
| Frontend | React + TypeScript |
| Testes | JUnit 5, Mockito e Testcontainers |
| Ambiente | Docker / Docker Compose |
| CI/CD | GitHub Actions |

**Por que SQL Server?**

A escolha permite aprofundar conhecimentos em bancos relacionais, T-SQL, índices, constraints, transações, planos de execução e modelagem de dados.

PostgreSQL e MySQL também seriam alternativas válidas, mas o SQL Server atende aos objetivos técnicos do projeto.

## Funcionalidades planejadas

### MVP

- [ ] Cadastro e autenticação de usuários.
- [ ] Catálogo de instituições financeiras.
- [ ] Importação de posições e movimentações por CSV.
- [ ] Conector simulado com dados fictícios.
- [ ] Consolidação de ativos de diferentes instituições.
- [ ] Dashboard com patrimônio total e alocação por classe de ativo.
- [ ] Histórico patrimonial utilizando snapshots.
- [ ] Consulta de movimentações.
- [ ] Tratamento de duplicidades e reconciliação básica.
- [ ] Testes automatizados e documentação da API.

### Evoluções futuras

- [ ] Integração com provedor autorizado de Open Finance ou participação institucional elegível.
- [ ] Fonte separada de cotações de mercado.
- [ ] Atualizações assíncronas e histórico de sincronizações.
- [ ] Observabilidade, métricas e tracing.
- [ ] Deploy em nuvem e pipeline CI/CD.

## Arquitetura

O projeto utilizará inicialmente uma arquitetura de **monólito modular**, evitando a complexidade operacional de microsserviços neste primeiro momento.

Os módulos serão organizados por responsabilidade:

| Módulo | Responsabilidade |
|---|---|
| `identity` | Usuários e autenticação |
| `institutions` | Instituições e conexões |
| `ingestion` | Importação CSV e conectores simulados |
| `portfolio` | Carteiras, ativos e posições |
| `transactions` | Aportes, resgates, proventos e movimentações |
| `marketdata` | Preços obtidos de fontes externas |
| `analytics` | Snapshots, alocação e indicadores |

## Estrutura do projeto

```text
investtrack/
├── backend/
│   ├── src/
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   └── package.json
│
├── docs/
│   ├── PROJECT_PLAN.md
│   └── architecture/
│
├── infra/
│
├── .github/
│   └── workflows/
│
├── docker-compose.yml
├── .gitignore
├── LICENSE
└── README.md
```

## Open Finance

Open Finance não é uma API pública irrestrita que qualquer aplicação pode consumir diretamente.

Uma integração real exige observar as regras do ecossistema, consentimento do usuário, requisitos de segurança e os modelos de participação ou contratação aplicáveis.

Para o MVP, serão utilizados dados fictícios e importações CSV. Em etapas futuras, será avaliada a integração com um provedor de conectividade adequado.

O projeto não realizará scraping de internet banking nem solicitará senhas de corretoras.

## Regras de domínio

Alguns cuidados importantes no desenvolvimento:

- Identificar ativos de forma consistente para evitar duplicidades entre instituições.
- Distinguir posição atual, movimentação e preço de referência.
- Registrar a instituição de origem e o horário da última atualização.
- Tratar transferências entre instituições sem contabilizá-las incorretamente como aportes ou retiradas.
- Documentar os cálculos de patrimônio e rentabilidade.
- Separar variação de mercado de fluxos externos de caixa.
- Identificar claramente os dados simulados na interface.

## Roadmap de desenvolvimento

1. Definir o modelo de domínio e as regras principais.
2. Criar o projeto Spring Boot e conectar ao SQL Server.
3. Configurar migrações com Flyway.
4. Implementar importação CSV e conector simulado.
5. Consolidar posições e movimentações.
6. Criar endpoints REST, validações e testes.
7. Desenvolver o dashboard com React.
8. Implementar snapshots e evolução patrimonial.
9. Documentar decisões, limitações e instruções de execução.

## Aviso

O InvestTrack é um projeto educacional e de portfólio.

Não é uma instituição financeira, não oferece aconselhamento de investimentos e não deve ser utilizado como fonte oficial para decisões financeiras.

---

**InvestTrack — Your investments, all in one place.**
