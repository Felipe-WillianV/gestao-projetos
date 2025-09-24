# Sistema de Gestão de Projetos

Este projeto foi desenvolvido em **Java** com banco de dados **PostgreSQL** para fins acadêmicos na disciplina de Análise e Desenvolvimento de Sistemas.  
Ele permite gerenciar **usuários**, **projetos** e **equipes**, com operações de **criação, leitura, atualização e exclusão (CRUD)**.

## Funcionalidades

- Cadastro, listagem, atualização e exclusão de **usuários**:
  - Nome, CPF, e-mail, cargo, login, senha e perfil (administrador, gerente, colaborador)
- Cadastro, listagem, atualização e exclusão de **projetos**:
  - Nome, descrição, data de início, status e gerente responsável
- Cadastro, listagem, atualização e exclusão de **equipes**:
  - Nome, descrição e membros vinculados
- Conexão com banco **PostgreSQL** via **JDBC**
- Estrutura orientada a objetos (POO)

## Pré-requisitos

- **Java 17+** instalado
- **Maven** instalado
- **PostgreSQL** instalado e rodando
- Banco de dados criado:
  - Nome: `gestaoprojetos`  
  - Usuário e senha configurados no `ConnectionFactory.java`

## Como rodar

1. Clone o repositório:

```bash
git clone https://github.com/Felipe-WillianV/gestao-projetos.git
Entre na pasta do projeto:

bash
Copiar código
cd gestao-projetos
Compile o projeto com Maven:

bash
Copiar código
mvn compile
Execute a aplicação:

bash
Copiar código
mvn exec:java -Dexec.mainClass="com.gestaoprojetos.App"
Siga o menu no terminal para cadastrar, listar, atualizar ou deletar usuários, projetos e equipes.