# 🚗 Sistema de Gestão de Concessionária

Este projeto é uma aplicação **Java** robusta desenvolvida para gerenciar o fluxo de estoque de veículos e o cadastro de clientes de uma concessionária. O sistema demonstra a aplicação prática de **Programação Orientada a Objetos (POO)** e a transição de lógica de negócio para estruturas escaláveis.

## 🚀 Funcionalidades Atuais

* **Cadastro Inteligente de Clientes:** Fluxo de validação de CPF que evita duplicidade de dados e vincula Endereço e Nome ao proprietário.
* **Gestão de Inventário:** Cadastro detalhado de veículos (Marca, Modelo, Placa, Ano, KM, Preço) com associação direta a objetos `Cliente`.
* **Motor de Busca por CPF:** Filtra dinamicamente no estoque todos os veículos pertencentes a um determinado proprietário.
* **Listagem Detalhada:** Exibição organizada de dados utilizando sobrescrita de métodos (`toString`) para clareza de informações.

## 🛠️ Conceitos de Engenharia de Software Aplicados

O projeto foi construído seguindo princípios que garantem a manutenção e evolução do código:

* **Encapsulamento e Modularidade:** Uso rigoroso de modificadores de acesso `private` e métodos de acesso.
* **Associação e Agregação:** Implementação de relacionamentos entre objetos, demonstrando como o `Veiculo` depende da entidade `Cliente`.
* **Separação de Responsabilidades:** Divisão clara entre classes de Entidade (Dados) e classes de Serviço (Lógica de Negócio).

## 📈 Roadmap de Evolução (Foco Full Stack)

Como desenvolvedor com experiência na **Stack MERN (MongoDB, Express, React, Node.js)**, planejei as seguintes melhorias para transformar este sistema em uma solução de mercado:

### 1. Persistência e Banco de Dados
* **Migração para NoSQL:** Integrar o **MongoDB Atlas** via Spring Data para substituir o armazenamento em memória (`ArrayList`), aproveitando o conhecimento em bancos não-relacionais.
* **Escalabilidade:** Implementar padrões de Repositório para garantir a integridade dos dados.

### 2. Arquitetura de Microserviços & API
* **Backend Spring Boot:** Transformar o core Java em uma **API RESTful**, criando endpoints para consumo externo.
* **Integração com Node.js:** Desenvolver um microserviço em Node.js para tarefas assíncronas, como envio de notificações de venda via e-mail.

### 3. Frontend e Interface (React.js)
* **Web Dashboard:** Criar uma interface moderna em **React.js** utilizando **Hooks (useState, useEffect)** e **Context API** para consumir a API Java.
* **UX/UI:** Implementar um design responsivo para que vendedores possam consultar o estoque via dispositivos móveis.

## 📋 Como Executar

1. Tenha o **JDK 17** ou superior instalado.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/LuisNoronha1/concessionaria-do-luis.git](https://github.com/LuisNoronha1/concessionaria-do-luis.git)