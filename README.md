# API Jogo Jokenpô 👊✋✌️

Bem-vindo ao repositório da **API Jogo Jokenpô**! Este projeto é uma aplicação backend desenvolvida para gerenciar partidas do clássico jogo "Pedra, Papel e Tesoura" (Jokenpô).

## 📋 Sobre o Projeto

O objetivo desta API é permitir que um usuário jogue contra o computador (ou contra outro jogador, dependendo da implementação), processando as jogadas e determinando o vencedor com base nas regras clássicas:
* Pedra ganha de Tesoura.
* Tesoura ganha de Papel.
* Papel ganha de Pedra.

## 🚀 Tecnologias Utilizadas

O projeto foi construído utilizando as seguintes tecnologias principais:

* **[Java](https://www.java.com/)**: Linguagem de programação base.
* **[Spring Boot](https://spring.io/projects/spring-boot)**: Framework para facilitar a configuração e criação da API REST.
* **[Maven](https://maven.apache.org/)**: Gerenciador de dependências e build.

## 📂 Estrutura de Arquivos

A estrutura do projeto segue o padrão Maven:

* `src/main/java`: Contém o código fonte da aplicação (Controllers, Services, Models).
* `src/test/java`: Contém os testes unitários.
* `pom.xml`: Arquivo de configuração das dependências do projeto.
* `mvnw` e `mvnw.cmd`: Wrappers do Maven para facilitar a execução sem necessidade de instalação prévia do Maven na máquina.

## 📦 Como Rodar o Projeto

### Pré-requisitos

* **Java JDK** (Recomenda-se Java 17 ou superior, verifique a versão no `pom.xml`).
* **Git** instalado.

### Passo a Passo

1. **Clone o repositório:**

   ```bash
   git clone [https://github.com/gulherms/api-jogo-jokenpo.git](https://github.com/gulherms/api-jogo-jokenpo.git)
   cd api-jogo-jokenpo
