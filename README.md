# Sistema Bancário em Java — Estudo de Pilha (LIFO)

Simulador bancário no terminal desenvolvido em Java para praticar os fundamentos da linguagem, Programação Orientada a Objetos (POO) e **Estruturas de Dados**.

Esta branch (`estudo/pilha`) aplica o conceito de **Pilha (LIFO — último a entrar, primeiro a sair)** ao projeto base para permitir o **estorno da última operação realizada**.

## Status do projeto
Concluído — Etapa de Estruturas de Dados: **Pilha (LIFO)**.

## Funcionalidades
- Menu interativo no terminal
- Depósito com validação de valor maior que zero
- Saque com regras específicas por tipo de conta
- Consulta de informações e saldo da conta
- **Reverter última operação (estorno de saque ou depósito usando Pilha)**
- Mensagens padronizadas de retorno via Enum

## Tipos de conta
- **Conta Salário (`ContaSalario`)**: possui limite máximo de 3 saques.
- **Conta Corrente (`ContaCorrente`)**: aplica uma taxa percentual sobre o valor do saque.
- **Conta Premium (`ContaPremium`)**: oferece um limite adicional além do saldo disponível para saque.

## Conceitos praticados
- **Estrutura de Dados — Pilha (LIFO)**: implementação própria das classes `No` e `Pilha` (`push`, `pop`, `top`, `isEmpty`)
- **Imutabilidade**: classe `Transacao` sem setters para registrar conta, tipo e valor da operação
- Classes, objetos e encapsulamento
- Classe abstrata e método abstrato (`Conta`)
- Herança e Polimorfismo (`@Override` no método `sacar`)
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
    Transacao.java
  service/
    ContaService.java
  util/
    No.java
    Pilha.java
```

## Como executar
1. Clone o repositório e acesse a branch `estudo/pilha`:
   ```bash
   git clone https://github.com/DiegoHenriqueSouza/projetosjava.git
   git checkout estudo/pilha
   ```
2. Abra o projeto na sua IDE Java (IntelliJ IDEA, Eclipse ou VS Code).
3. Execute a classe `Main`.