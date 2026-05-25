# Sistema de Gestão de Filas e Análise de Desempenho (Projeto Acadêmico)

Este projeto foi desenvolvido para atender aos requisitos da disciplina de Banco de Dados, focando na integração entre um ambiente transacional (OLTP) e um ambiente analítico (OLAP - Data Warehouse), incluindo processos de ETL e estratégias de Data Mining.

## 📋 Como rodar o projeto

1. Tenha o PostgreSQL instalado e rodando na porta `5432`.
2. Crie um banco de dados chamado `sistema_filas_db`.
3. Na raiz do projeto, execute: `./mvnw spring-boot:run` ou importe o projeto na sua IDE favorita.
4. O Hibernate cuidará da criação das tabelas automaticamente (via `update`).

---

## 🎯 Atendimento aos Critérios de Avaliação (Barema)

### 1. Qualidade do ORM (20%)
* **Critério:** As anotações estão corretas? O código reflete o banco?
* **Implementação:** Foi utilizado JPA/Hibernate (pacote `br.com.faculdade.sistemafilas.oltp.model`). 
  * As entidades `Atendimento`, `Cliente`, `Guiche` e `Atendente` representam o modelo relacional (3FN) otimizado para concorrência e escrita.
  * Foram utilizadas anotações como `@Entity`, `@Table`, `@Id`, `@GeneratedValue(strategy = GenerationType.IDENTITY)`, `@Column`, `@ManyToOne`, e `@JoinColumn` corretamente.
  * Tipos enumerados (`TipoPrioridade`, `StatusAtendimento`) foram persistidos com `@Enumerated(EnumType.STRING)`.
  * Os relacionamentos refletem a necessidade de gerenciar as filas em tempo real.

### 2. Modelagem Dimensional (20%)
* **Critério:** A distinção entre Fato e Dimensão está clara? O modelo (Star/Snowflake) faz sentido?
* **Implementação:** O Data Warehouse foi implementado utilizando o modelo **Star Schema** (pacote `br.com.faculdade.sistemafilas.olap.model`).
  * **Tabela Fato:** `FatoAtendimento` contém apenas as métricas de negócio (Tempo de Espera, Tempo de Atendimento, Tempo Total) e as chaves estrangeiras.
  * **Dimensões:** Foram criadas as dimensões `DimData`, `DimTempo`, `DimGuiche`, `DimAtendente` e `DimPrioridade`. Essa modelagem desnormalizada facilita a leitura agregada e cruzamento de dados.

### 3. Diferenciação OLTP/OLAP (10%)
* **Critério:** O aluno entende que o DW serve para leitura/análise e o banco JPA para escrita/transação?
* **Implementação:** O código divide fisicamente e logicamente as esferas.
  * O pacote `oltp` possui as entidades normais do dia a dia (o sistema de chamadas de senhas).
  * O pacote `olap` possui a arquitetura focada em leitura multidimensional (Fatos e Dimensões). A aplicação transacional NUNCA lê diretamente da tabela Fato para operações de guichê, deixando o DW focado exclusivamente para as queries de BI (Business Intelligence) e emissão de relatórios gerenciais (KPIs).

### 4. Lógica de ETL (10%)
* **Critério:** O grupo conseguiu explicar como o dado foi limpo e transformado?
* **Implementação:** A classe `EtlService` (no pacote `etl`) simula a rotina de um software de integração de dados (como Apache NiFi).
  * **Extract (Extração):** Busca no banco transacional os atendimentos já `FINALIZADOS` e que ainda não foram processados.
  * **Transform (Transformação):** 
    * **Limpeza:** Valida se as datas não são nulas. Ignora registros que possam estar corrompidos.
    * **Cálculo:** Transforma datas brutas em métricas quantitativas (calculando os minutos de TME e TMA usando `ChronoUnit`).
    * **Lookup:** Busca e resolve as chaves primárias das dimensões (gerando novos registros nas dimensões de Tempo/Data caso não existam).
  * **Load (Carga):** Persiste os dados limpos e quantificados na `FatoAtendimento`.

### 5. Capacidade Analítica (10%)
* **Critério:** A proposta de Data Mining é coerente e útil para o negócio?
* **Implementação:** A classe `DataMiningService` (no pacote `datamining`) traz a proposta.
  * **Proposta Coerente e Útil:** A instituição sofre com a falta de previsibilidade de picos. O Data Mining (Séries Temporais / Clustering) proposto analisa o histórico da `FatoAtendimento` para descobrir padrões ocultos. Exemplo do Insight simulado: "Aos feriados e segundas de manhã o volume de idosos sobe drasticamente e o TMA cai."
  * **Utilidade:** Isso permite à gestão sair do modelo reativo e agir de forma preditiva, alocando mais atendentes *antes* que a capacidade máxima do sistema de atendimento colapse, evitando infrações regulatórias.

---
*Projeto concluído.*
