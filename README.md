# Sistema Bancario em Java

Sistema bancario simples desenvolvido em Java para praticar fundamentos da linguagem, orientacao a objetos e organizacao de codigo.

O projeto roda no terminal e permite simular operacoes basicas em diferentes tipos de conta. A ideia e evoluir o sistema aos poucos, transformando um exercicio inicial em um projeto mais organizado para portfolio.

## Status do projeto

Em desenvolvimento.

Atualmente o sistema ja usa heranca e polimorfismo para aplicar regras diferentes de saque em cada tipo de conta.
Tambem possui validacoes iniciais para impedir depositos e saques com valor menor ou igual a zero.
As operacoes agora retornam mensagens mais especificas usando um enum de resultado.
O menu tambem trata entradas invalidas, evitando erros quando o usuario digita textos no lugar de numeros.

## Funcionalidades atuais

- Criacao manual de contas no codigo
- Menu interativo no terminal
- Validacao de opcoes invalidas no menu
- Validacao de entrada numerica para deposito e saque
- Deposito de valores
- Saque de valores
- Validacao basica para deposito invalido
- Validacao basica para saque invalido
- Mensagens de retorno mais claras para sucesso e falha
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
- Enum para representar resultados de operacoes
- Separacao de responsabilidades
- Entrada de dados com `Scanner`
- Validacao de entrada com `hasNextInt()` e `hasNextDouble()`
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
    ResultadoOperacao.java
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

### 1. Criar historico de transacoes

- Criar uma classe `Transacao`.
- Registrar deposito e saque.
- Guardar valor, tipo da operacao, data/hora e saldo apos a operacao.
- Exibir um extrato da conta.

### 2. Usar Collections

- Usar `ArrayList` para armazenar transacoes.
- Depois, usar uma lista de contas.
- Permitir selecionar uma conta pelo numero.

### 3. Adicionar testes automatizados

- Adicionar JUnit ao projeto.
- Testar deposito.
- Testar deposito com valor invalido.
- Testar saque com saldo suficiente.
- Testar saque com saldo insuficiente.
- Testar saque com valor invalido.
- Testar taxa da conta corrente.
- Testar limite da conta salario.
- Testar limite adicional da conta premium.

### 4. Organizar o projeto com Maven

- Criar um arquivo `pom.xml`.
- Usar a estrutura padrao `src/main/java` e `src/test/java`.
- Facilitar a execucao de testes e o uso de dependencias.

### 5. Usar BigDecimal para dinheiro

- Substituir `double` por `BigDecimal`.
- Evitar problemas de precisao em calculos financeiros.
- Praticar uma abordagem mais adequada para valores monetarios.

### 6. Expandir o uso de enums

- Criar enums como `TipoConta` e `TipoTransacao`.
- Evitar textos soltos e repetidos no codigo.

### 7. Persistir dados em arquivo

- Salvar contas e transacoes em arquivo.
- Carregar dados ao iniciar o programa.
- Praticar leitura e escrita de arquivos.

### 8. Evoluir para uma API REST

- Criar uma versao futura com Spring Boot.
- Criar endpoints para conta, deposito, saque, transferencia e extrato.
- Separar o projeto em uma versao de terminal e uma versao web/API.

## Observacoes de aprendizado

Este projeto esta sendo construido de forma incremental. Cada melhoria tem como objetivo praticar um conceito especifico de Java antes de avancar para ferramentas mais robustas, como Maven, JUnit e Spring Boot.
