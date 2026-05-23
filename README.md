# Sistema Bancário em Java

Este projeto é um sistema bancário simples desenvolvido em Java.  
Atualmente, ele simula uma conta com saldo inicial e permite realizar operações básicas através de um menu interativo.

## Funcionalidades atuais
- Simulação de saldo inicial (R$2000,00)
- Depositar valores
- Sacar valores
- Consultar saldo
- Menu interativo com validações básicas
- **Refatorado para OO** → reorganizar o código em classes e objetos

## Próximas melhorias
- **Service Layer** → separar regras de negócio em camadas
- **Herança** → criar hierarquia de classes para contas e serviços
- **Polimorfismo** → permitir diferentes comportamentos para operações
- **Enum** → definir tipos fixos (ex.: tipo de conta)
- **Exceções** → tratamento robusto de erros
- **Data e Hora** → registrar operações
- **Collections** → armazenar e manipular listas de contas e transações
- **Documentação** → comentários e guias para facilitar manutenção

## Estrutura do projeto
- `src/Sistema/java` → código-fonte principal
- `.gitignore` configurado para ignorar arquivos da IDE e builds

## Como executar
1. Clone o repositório:
   ```bash
   git clone https://github.com/DiegoHenriqueSouza/projetosjava.git
