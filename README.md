# AdaLib — Projeto Final: Testes Automatizados

Projeto inicial (*starter*) da aplicação **AdaLib — Sistema de Gestão de Biblioteca & Empréstimos** em **Java 17 + Spring Boot 3.4**.

> **Atenção Equipe:** Este projeto base compila e executa, porém ainda **não possui testes automatizados**, contém **bugs ocultos nas regras de negócio** para vocês descobrirem através dos testes e traz a classe `CalculadoraMultaAtrasoService` pronta para ser construída com **TDD (`Red → Green → Refactor`)** conforme a especificação do projeto!

---

## 1. Integrantes e Divisão de Frentes

| Integrante | Frentes de Responsabilidade |
| :--- | :--- |
| *(Nome 1)* | Ex.: Testes Unitários de Service + TDD (`CalculadoraMultaAtrasoService`) |
| *(Nome 2)* | Ex.: Testes de Controller (`@WebMvcTest`) + Integração (`@SpringBootTest` + H2) |
| *(Nome 3)* | Ex.: Testes Web com Selenium + Page Object Model + JaCoCo / README |

---

## 2. Como Rodar a Aplicação e os Testes

- **Subir a aplicação localmente (porta 8080):**
  ```bash
  mvn spring-boot:run
  ```
  Acesse o portal web em: `http://localhost:8080/biblioteca.html`

- **Executar toda a Pirâmide de Testes e validar o Quality Gate do JaCoCo:**
  ```bash
  mvn clean test jacoco:check
  ```
  Abra o relatório visual de cobertura em: `target/site/jacoco/index.html`

---

## 3. Mapa da Pirâmide de Testes e Decisões de Qualidade

*(Preencha com as classes criadas pela equipe e a justificativa de cada camada)*

| Camada da Pirâmide | Classes de Teste | O que valida? | Por que testar nesta camada? |
| :--- | :--- | :--- | :--- |
| **Unitário (JUnit 5 + Mockito)** | | | |
| **Fatia Web (`@WebMvcTest`)** | | | |
| **Integração (`@SpringBootTest` + H2)** | | | |
| **Interface Web (Selenium + POM)** | | | |
| **Cobertura (JaCoCo)** | | | |

---

## 4. Relatório de Bugs Encontrados e Corrigidos

*(Documente aqui os bugs que a suíte de testes da equipe descobriu no código starter e como foram corrigidos)*

| # | Classe / Método | Sintoma / Bug Encontrado | Teste que Detectou o Bug | Correção Aplicada |
| :-: | :--- | :--- | :--- | :--- |
| 1 | | | | |
| 2 | | | | |
| 3 | | | | |

---

## 5. Extras Implementados (Escopo Aberto)

*(Descreva os extras escolhidos da Seção 15 da especificação e como executá-los/verificá-los)*
