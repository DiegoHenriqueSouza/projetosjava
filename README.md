# Sistema Bancário em Java

Simulador bancário no terminal desenvolvido em Java para praticar os fundamentos da linguagem e Programação Orientada a Objetos (POO).

Este projeto marca a conclusão da etapa inicial da **Formação Java Developer** (até o módulo de POO), com foco em código simples, organizado e fácil de manter.

## Status do projeto

Concluído — Etapa 1 (Java Básico e POO).

## Funcionalidades

- Menu interativo no terminal
- Depósito com validação de valor maior que zero
- Saque com regras específicas por tipo de conta
- Consulta de informações e saldo da conta
- Mensagens padronizadas de retorno via `Enum`

## Tipos de conta

- **Conta Salário (`ContaSalario`):** possui limite máximo de 3 saques.
- **Conta Corrente (`ContaCorrente`):** aplica uma taxa percentual sobre o valor do saque.
- **Conta Premium (`ContaPremium`):** oferece um limite adicional além do saldo disponível para saque.

## Conceitos praticados

- Classes, objetos e encapsulamento
- Classe abstrata e método abstrato (`Conta`)
- Herança e Polimorfismo (`@Override` no método `sacar`)
- `Enum` para representar resultados das operações (`ResultadoOperacao`)
- Separação de responsabilidades entre camadas (`main`, `model` e `service`)
- Entrada de dados no terminal com `Scanner`

## Demonstração

![img.png](img.png)

## Estrutura do projeto

```text
src/
  main/
    Main.java
  model/
    Conta.java
    ContaCorrente.java
    ContaPremium.java
    ContaSalario.java
    Menu.java
    ResultadoOperacao.java
  service/
    ContaService.java
```

## Como executar

1. Clone o repositório:

```bash
git clone https://github.com/DiegoHenriqueSouza/trilha-java-basico.git
```

2. Abra o projeto na sua IDE Java (IntelliJ IDEA, Eclipse ou VS Code).
3. Execute a classe `Main`.

## Próximos passos

Os próximos módulos da trilha (**Collections, Streams API, Banco de Dados e Spring Boot**) serão desenvolvidos em **novos repositórios** dedicados.