# Sistema de Cadastro de Usuários

Um sistema de cadastro de usuários em **Java**, executado via terminal, que permite cadastrar e listar usuários com validação de dados.

## Funcionalidades

- **Cadastrar usuário**: coleta nome, idade e e-mail, validando cada campo.
- **Listar usuários**: exibe todos os usuários cadastrados.
- **Menu interativo**: permite navegar entre as opções até escolher sair.

## Validações

| Campo  | Regra                                        |
|--------|----------------------------------------------|
| Nome   | Não pode ser vazio                           |
| Idade  | Deve ser um número entre 1 e 120             |
| E-mail | Deve seguir o formato `nome@dominio.com`     |

## Estrutura do projeto

```
hello/
├── src/
│   ├── Hello.java              # Programa exemplo "Hello World"
│   ├── SistemaCadastro.java    # Sistema principal (menu e lógica)
│   └── Usuario.java            # Record que representa um usuário
└── README.md
```

## Como executar

Requisitos: **JDK 17 ou superior** (por usar `record` e `switch` com arrow).

```bash
cd src
javac SistemaCadastro.java Usuario.java
java SistemaCadastro
```

## Exemplo de uso

```
===== SISTEMA DE CADASTRO =======
1 - Cadastrar usuário
2 - Listar usuários
0 - Sair
Escolha uma opção: 1
Digite o nome: Maria
Digite a idade: 25
Digite o email: maria@email.com
Usuário cadastrado com sucesso!
```

## Tecnologias

- Java
- Java Collection Framework (`ArrayList`)
- `record` (Java 16+)
- Expressões regulares para validação de e-mail

## Autor

Maycon
