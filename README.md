# Sistema Bancário em Java — Estudo de Fila (FIFO) e Generics

Simulador bancário no terminal desenvolvido em Java para praticar os fundamentos da linguagem, Programação Orientada a Objetos (POO), **Estruturas de Dados** e **Generics**.

Esta branch (`estudo/fila`) aplica o conceito de **Fila (FIFO — primeiro a entrar, primeiro a sair)** ao projeto base para simular uma **fila de atendimento bancário** em sequência.

## Status do projeto
Concluído — Etapa de Estruturas de Dados: **Fila (FIFO) com Generics**.

## Funcionalidades
- Menu interativo no terminal
- **Fila de atendimento sequencial de contas (FIFO)**
- Depósito com validação de valor maior que zero
- Saque com regras específicas por tipo de conta
- Consulta de informações e saldo da conta
- Mensagens padronizadas de retorno via Enum

## Tipos de conta
- **Conta Salário (`ContaSalario`)**: possui limite máximo de 3 saques.
- **Conta Corrente (`ContaCorrente`)**: aplica uma taxa percentual sobre o valor do saque.
- **Conta Premium (`ContaPremium`)**: oferece um limite adicional além do saldo disponível para saque.

## Conceitos praticados
- **Estrutura de Dados — Fila (FIFO)**: implementação própria das classes `No<T>` e `Fila<T>` (`enqueue`, `dequeue`, `first`, `isEmpty`)
- **Generics (`<T>`)**: desacoplamento do pacote `util` em relação às classes de negócio (`model`)
- Classes, objetos e encapsulamento
- Classe abstrata e método abstrato (`Conta`)
- Herança e Polimorfismo (`@Override` no método `sacar` e múltiplas subclasses na mesma `Fila<Conta>`)
- Enum para representar resultados das operações (`ResultadoOperacao`)
- Separação de responsabilidades entre camadas (`main`, `model`, `service` e `util`)
- Entrada de dados no terminal com `Scanner`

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
  util/
    Fila.java
    No.java
```

## Como executar
1. Clone o repositório e acesse a branch `estudo/fila`:
   ```bash
   git clone https://github.com/DiegoHenriqueSouza/projetosjava.git
   git checkout estudo/fila
   ```
2. Abra o projeto na sua IDE Java (IntelliJ IDEA, Eclipse ou VS Code).
3. Execute a classe `Main`.