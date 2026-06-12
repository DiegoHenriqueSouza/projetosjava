# Sistema Bancario em Java

Sistema bancario simples desenvolvido em Java para praticar fundamentos da linguagem, orientacao a objetos e organizacao de codigo.

O projeto roda no terminal e permite simular operacoes basicas em diferentes tipos de conta. A ideia e evoluir o sistema aos poucos, transformando um exercicio inicial em um projeto mais organizado para portfolio.

## Status do projeto

Em desenvolvimento.

Atualmente o sistema ja usa heranca e polimorfismo para aplicar regras diferentes de saque em cada tipo de conta.
Tambem possui validacoes iniciais para impedir depositos e saques com valor menor ou igual a zero.

## Funcionalidades atuais

- Criacao manual de contas no codigo
- Menu interativo no terminal
- Deposito de valores
- Saque de valores
- Validacao basica para deposito invalido
- Validacao basica para saque invalido
- Consulta de informacoes da conta
- Regras de saque diferentes por tipo de conta
- Separacao inicial entre modelos e camada de servico

## Tipos de conta

### Conta Salario

- Possui limite de saques.
- Bloqueia novos saques quando o limite e atingido.

### Conta Corrente

- Aplica uma taxa percentual sobre o valor sacado.
- O valor final descontado considera saque mais taxa.
- O saque so e aprovado quando o saldo cobre o valor solicitado e a taxa.

### Conta Premium

- Possui um limite adicional.
- Permite saque considerando saldo mais limite disponivel.

## Conceitos praticados

- Classes e objetos
- Encapsulamento
- Heranca
- Polimorfismo
- Metodos abstratos
- Sobrescrita de metodos com `@Override`
- Separacao de responsabilidades
- Entrada de dados com `Scanner`
- Regras de negocio simples

## Estrutura atual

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
  service/
    ContaService.java
```

## Como executar

1. Clone o repositorio:

```bash
git clone https://github.com/DiegoHenriqueSouza/projetosjava.git
```

2. Abra o projeto em uma IDE Java, como IntelliJ IDEA, Eclipse ou VS Code.

3. Execute a classe `Main`.

## Melhorias futuras

### 1. Melhorar as mensagens de retorno

- Trocar mensagens genericas, como `Falha no saque`, por mensagens mais claras.
- Informar quando o erro for saldo insuficiente.
- Informar quando o erro for limite de saque atingido.
- Informar quando o valor digitado for invalido.
- Padronizar as mensagens de erro de deposito e saque.

### 2. Tratar entradas invalidas no menu

- Evitar que o programa quebre quando o usuario digitar letras no lugar de numeros.
- Criar uma validacao para opcoes inexistentes.
- Melhorar a experiencia de uso no terminal.

### 3. Criar historico de transacoes

- Criar uma classe `Transacao`.
- Registrar deposito e saque.
- Guardar valor, tipo da operacao, data/hora e saldo apos a operacao.
- Exibir um extrato da conta.

### 4. Usar Collections

- Usar `ArrayList` para armazenar transacoes.
- Depois, usar uma lista de contas.
- Permitir selecionar uma conta pelo numero.

### 5. Adicionar testes automatizados

- Adicionar JUnit ao projeto.
- Testar deposito.
- Testar deposito com valor invalido.
- Testar saque com saldo suficiente.
- Testar saque com saldo insuficiente.
- Testar saque com valor invalido.
- Testar taxa da conta corrente.
- Testar limite da conta salario.
- Testar limite adicional da conta premium.

### 6. Organizar o projeto com Maven

- Criar um arquivo `pom.xml`.
- Usar a estrutura padrao `src/main/java` e `src/test/java`.
- Facilitar a execucao de testes e o uso de dependencias.

### 7. Usar BigDecimal para dinheiro

- Substituir `double` por `BigDecimal`.
- Evitar problemas de precisao em calculos financeiros.
- Praticar uma abordagem mais adequada para valores monetarios.

### 8. Criar enums

- Criar `TipoConta`.
- Criar `TipoTransacao`.
- Evitar textos soltos e repetidos no codigo.

### 9. Persistir dados em arquivo

- Salvar contas e transacoes em arquivo.
- Carregar dados ao iniciar o programa.
- Praticar leitura e escrita de arquivos.

### 10. Evoluir para uma API REST

- Criar uma versao futura com Spring Boot.
- Criar endpoints para conta, deposito, saque, transferencia e extrato.
- Separar o projeto em uma versao de terminal e uma versao web/API.

## Observacoes de aprendizado

Este projeto esta sendo construido de forma incremental. Cada melhoria tem como objetivo praticar um conceito especifico de Java antes de avancar para ferramentas mais robustas, como Maven, JUnit e Spring Boot.
