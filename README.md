# 🚗 Estacionamento SEGURO

Um sistema simples de gerenciamento de estacionamento via terminal (console) desenvolvido em **Java**. O projeto permite controlar a entrada e saída de veículos, utilizando conexão via JDBC com um banco de dados relacional para persistir as informações.

## 📋 Funcionalidades

O sistema apresenta um menu interativo com as seguintes opções:

1. **Estacionar**: Associa a placa de um carro a uma vaga específica (0 a 9). O sistema verifica automaticamente se a vaga já está ocupada antes de registrar.
2. **Retirar**: Remove um veículo do estacionamento buscando pela sua placa.
3. **Olhar vagas**: Lista todas as vagas atualmente ocupadas e as placas dos respectivos veículos.
4. **Sair**: Encerra a aplicação.

## 🛠️ Tecnologias e Pré-requisitos

Para executar este projeto, você precisará ter instalado em sua máquina:

* **Java Development Kit (JDK)**: Versão 8 ou superior.
* **Banco de Dados Relacional**: MySQL, PostgreSQL, ou outro de sua preferência.
* **Driver JDBC**: Referente ao banco de dados escolhido.

> **Aviso:** O código principal depende de uma classe chamada `Conexao.java` com um método estático `conectar()`, que deve retornar um objeto `java.sql.Connection` válido para o seu banco de dados.

## 🗄️ Configuração do Banco de Dados

Antes de rodar a aplicação, é necessário criar a tabela onde os dados serão salvos. Execute o script SQL abaixo no seu banco de dados:

```sql
CREATE TABLE veiculos (
    vaga INT NOT NULL UNIQUE,
    placa VARCHAR(10) NOT NULL,
    PRIMARY KEY (vaga)
);

🚀 Como Executar

    Clone este repositório:
    Bash

    git clone [https://github.com/seu-usuario/nome-do-repositorio.git](https://github.com/seu-usuario/nome-do-repositorio.git)

    Configure a sua classe Conexao.java com as credenciais do seu banco de dados (URL, usuário e senha).

    Adicione o driver JDBC ao Classpath do seu projeto.

    Compile e execute o arquivo Main.java:
    Bash

    javac Main.java Conexao.java
    java Main

💻 Estrutura do Código

    Main.java: Contém o loop principal da aplicação, a interface via console e as queries SQL (Insert, Delete, Select).

    Conexao.java (Necessário criar): Classe responsável por estabelecer a comunicação com o banco de dados.

🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para abrir uma issue ou enviar um pull request com melhorias, como validações extras de placa, interface gráfica, ou refatoração para o padrão MVC.

Desenvolvido para fins de estudo em Java e integração com Banco de Dados.
