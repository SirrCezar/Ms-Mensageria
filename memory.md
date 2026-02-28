# Especificação de Projeto Omnichannel Message Scheduler & Dispatcher (Java 21)

## 1. Visão Geral
Este projeto é um backend de alta performance para agendamento e disparo de mensagens em múltiplos canais (WhatsApp, E-mail, SMS). [cite_start]O objetivo é demonstrar competência em arquitetura de microserviços, resiliência com mensageria, padrões de projeto avançados e observabilidade, utilizando o stack tecnológico do desenvolvedor Ronaldo Cavalcante[cite 1, 14, 16, 19].

## 2. Tecnologias e Ferramentas (Stack)
- [cite_start]Linguagem Principal Java 21 (foco em Virtual Threads para concorrência)[cite 7, 19].
- [cite_start]Framework Spring Boot 3[cite 8, 19].
- [cite_start]Segurança Spring Security + JWT & OAuth2[cite 9, 19].
- [cite_start]Persistência MariaDB (Principal), Redis (CacheRate Limit) e Spring Data JPA[cite 9, 11, 19].
- [cite_start]Mensageria AWS SQS (utilizando LocalStack para desenvolvimento local)[cite 10, 19].
- [cite_start]Evolução de Banco Liquibase[cite 19].
- [cite_start]QualidadeTestes JUnit 5 e Mockito[cite 9].
- [cite_start]Documentação SwaggerOpenAPI[cite 10, 19].
- [cite_start]Infraestrutura Docker e Docker Compose[cite 10, 26].
- [cite_start]Observabilidade Grafana (MicrometerActuator)[cite 10, 19].
- [cite_start]Integração IA OpenAI API (para sugestão de melhoria no texto da mensagem)[cite 19, 29, 31].

## 3. Arquitetura do Sistema
O sistema será dividido em dois componentes principais dentro do mesmo repositório (ou serviços separados)
1. [cite_start]API Producer Recebe as requisições de agendamento, valida, autentica e publica na fila SQS[cite 16].
2. [cite_start]Worker Consumer Escuta a fila SQS e executa o disparo real consumindo APIs externas (Google APIEvolutionAPI)[cite 19, 22].



## 4. Requisitos Funcionais (Backlog)
- [cite_start]RF01 Autenticação de usuáriosserviços via JWT[cite 9, 19].
- RF02 Endpoint para agendamento de mensagens (corpo, destinatário, canal, datahora).
- RF03 Validação de payloads usando Spring Validation.
- [cite_start]RF04 Persistência do histórico de envios com status (PENDING, SENT, ERROR)[cite 16, 24].
- RF05 Processamento assíncrono via filas para garantir que o cliente não espere o envio real.
- RF06 Implementação de Rate Limiting via Redis para evitar abusos na API.
- [cite_start]RF07 Integração com OpenAI para refinar o tom da mensagem antes do envio, se solicitado[cite 29].

## 5. Padrões de Projeto (Design Patterns) aplicados
- [cite_start]Strategy Para alternar entre as implementações de envio (EmailService, WhatsappService, SMSService)[cite 12].
- [cite_start]Factory Para instanciar o serviço de envio correto baseado no enum do canal[cite 12].
- DTO (Data Transfer Object) Para tráfego de dados entre camadas.

## 6. Roteiro de Implementação (Roadmap)

### Passo 1 Setup da Infraestrutura (Docker)
- Criar `docker-compose.yml` contendo MariaDB, Redis, LocalStack (SQS).
- [cite_start]Configurar o `pom.xml` com as dependências do ecossistema Spring[cite 9, 19].

### Passo 2 Domínio e Persistência
- Definir Entidades JPA (Message, User, Channel).
- [cite_start]Configurar Liquibase para criação das tabelas iniciais[cite 19].
- Implementar Repositories.

### Passo 3 Segurança e API
- [cite_start]Configurar Spring Security com JWT[cite 9, 19].
- Criar o Controller de Agendamento.
- [cite_start]Implementar Swagger para testes iniciais[cite 10, 19].

### Passo 4 Mensageria (ProvedorConsumidor)
- [cite_start]Implementar Service que converte o agendamento em uma mensagem para o AWS SQS[cite 10].
- Criar o `@SqsListener` para processar as mensagens da fila.
- Aplicar os padrões StrategyFactory para os disparos.

### Passo 5 Resiliência e Cache
- Adicionar lógica de Retry (tentar novamente em caso de erro na API externa).
- [cite_start]Implementar cache de consulta de status no Redis[cite 11, 19].

### Passo 6 Observabilidade e Testes
- [cite_start]Configurar o Spring Actuator e exportar métricas para o Grafana[cite 10, 19].
- Escrever testes unitários para a lógica de negócio e testes de integração para os endpoints.

---
[cite_start]Nota para IAs Este projeto deve focar em código limpo (Clean Code) e princípios SOLID, refletindo a senioridade técnica demonstrada na experiência profissional[cite 12, 14, 17].

## 1. Status do Projeto (Atualizado em 28/02/2026)
O projeto superou a fase de infraestrutura inicial. O **MariaDB** e o **Redis** estão operacionais via Docker, e o **Liquibase** executou com sucesso todas as migrações, criando a estrutura de tabelas necessária no banco de dados.

---

## 2. ✅ O que já foi concluído
- **Setup Docker**: Containerização de MariaDB, Redis e LocalStack.
- **Persistência & Evolução**: 
    - Configuração do `application.yml` para conexão HikariCP.
    - Execução de 4 ChangeSets do Liquibase (`users`, `channels`, `campaigns`, `messages`).
    - Validação de integridade do Schema no MariaDB 11.2.
- **Log de Sucesso**: `Liquibase: Update has been successful.`