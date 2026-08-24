

# Projeto Final relacionado ao Bootcamp Santander 2026 - AI Java Back-end
### Atenção - Este projeto tem fins educacionais
## DIO Spring Boot - Final Project 05: Spring AI (budgeting)
### Para verificar o projeto original acesse:
- https://github.com/thpoiani/dio-spring-boot-learning-track/tree/main/05-spring-ai
- https://github.com/digitalinnovationone/dio-spring-boot-learning-track/tree/main/05-spring-ai

## Melhorias implantadas:

- Utilizado o Maven como gerenciador de dependências como alternativa ao Gradle.
- Criada uma Exceção personalizada em `src/main/java/dio/budgetingspringai/exceptions` de nome ValorNegativoException,
utilizada para não permitir o uso de valores negativos no atributo amount na classe Transaction encontrada em
`src/main/java/dio/budgetingspringai/domain`

```bash
  if (amount <= 0){
      throw new ValorNegativoException("Não são permitidos números negativos!");
  }
```
## Tecnologias:
- Java com Spring Boot, Spring AI, Maven, Docker, MySQL e OpenAI.

## Notas Importantes:
### Este projeto tem fins educacionais
- Para execução deste projeto são necessária configurações de credenciais válidas na OpenAI e Docker instalado na máquina.
- Durante o aprendizado verifiquei a importância que um projeto bem organizado tem, facilitando
a implantação de novas funcionalidades e eventuais manutenções.




