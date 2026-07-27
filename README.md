# 🛡️ VisitorControl API

> API moderna e de alta performance para gerenciamento e controle de visitantes, desenvolvida como uma evolução aprimorada do projeto original construído durante minha residência profissional.

## 🚀 Sobre o Projeto

O **VisitorControl API** foi concebido para reescrever e expandir as capacidades do sistema original de controle de acessos. Esta versão reestruturada eleva o nível técnico ao adotar um ecossistema robusto em **Java 25** e **Spring Boot**, aplicando rigorosos princípios de design de software, arquitetura orientada a domínio e integração nativa com inteligência artificial através do **Model Context Protocol (MCP)**.

---

## 🛠️ Tecnologias e Ecossistema

* **Linguagem:** Java 25
* **Framework:** Spring Boot
* **Arquitetura:** Clean Architecture & Domain-Driven Design (DDD)
* **Integração de IA:** Model Context Protocol (MCP) para automação e interação via LLMs
* **CI/CD:** GitHub Actions para pipelines de integração e entrega contínua
* **Cloud & Deploy:** AWS (Amazon Web Services)

---

## 🏛️ Padrões de Projeto & Boas Práticas

O projeto foi estruturado com foco estrito em manutenibilidade, testabilidade e desacoplamento, utilizando os seguintes padrões de arquitetura e design:

* **Domínio Rico (Rich Domain Model):** Lógica de negócios centralizada nas entidades e objetos de valor, garantindo o encapsulamento e a integridade do domínio.
* **Notification Pattern:** Centralização e propagação eficiente de erros de validação e regras de negócio sem interromper o fluxo abruptamente com exceções excessivas.
* **Result Pattern:** Padronização robusta de retornos de operações para evitar o uso excessivo de exceções para fluxo de controle, garantindo respostas claras de sucesso ou falha.
* **Abstract Factory:** Criação flexível e desacoplada de famílias de objetos relacionados.
* **Repository Pattern:** Abstração completa da camada de persistência de dados.

---

## 🤖 Integração com Model Context Protocol (MCP)

Uma das principais inovações desta versão é a implementação do **Model Context Protocol (MCP)**. O sistema expõe capacidades estruturadas permitindo que agentes de IA e modelos de linguagem interajam diretamente com os serviços de visitantes — desde listagens e consultas até autorizações automatizadas de acesso de forma natural e contextual.

---

## 🔄 Pipeline de CI/CD e Deploy

O ciclo de vida do software conta com automações avançadas:
1. **GitHub Actions:** Execução automatizada de testes e verificações de qualidade a cada fluxo de branch (`develop`, `feature/*`).
2. **AWS Deployment:** Infraestrutura preparada para provisionamento e deploy em nuvem com alta disponibilidade.

---

## 👨‍💻 Autor

Desenvolvido por **Deivid Gonçalves**.
