# API de Orçamento com Spring AI

API que registra e consulta gastos por comandos de voz. Projeto base da [trilha Spring Boot da DIO](https://github.com/digitalinnovationone/dio-spring-boot-learning-track), com melhorias minhas.

## Fluxo principal
1. O cliente envia um áudio.
2. O áudio é transcrito em texto.
3. A IA escolhe a ferramenta (`@Tool`) adequada.
4. O caso de uso salva ou consulta a transação no banco.
5. A resposta é convertida em áudio.

## Melhorias implementadas
- Correção da conversão de centavos para reais (`5000` agora retorna `50.0`).
- Validação de descrição, valor e categoria antes de salvar.
- Resposta HTTP 400 para dados inválidos no endpoint REST.
- Testes do caso de uso, sem chamar a OpenAI.

## Tecnologias
Java 25, Spring Boot, Spring AI, OpenAI, Spring Data JPA, MySQL, Docker Compose, Gradle, JUnit e Mockito.

## Como executar
É preciso ter JDK 25, Docker em execução e uma chave da API da OpenAI (uso cobrado).

```bash
export OPENAI_API_KEY="sua_chave"
./gradlew bootRun
```

## Como testar

Testes da melhoria:
```bash
./gradlew test --tests "dio.budgeting.PersistTransactionUseCaseTest"
```

Registrar um gasto (o valor é enviado em centavos):
```bash
curl -i -X POST http://localhost:8080/transactions \
  -H "Content-Type: application/json" \
  -d '{"description":"Mercado","category":"GROCERIES","amount":5000}'
```

Consultar por categoria (`GROCERIES`, `PHARMA` ou `AUTO`):
```bash
curl http://localhost:8080/transactions/GROCERIES
```

Fluxo por voz, com um dos áudios de exemplo:
```bash
curl -X POST http://localhost:8080/transactions/ai \
  -F "file=@src/test/resources/audio/recording-1.m4a" \
  --output resposta.mp3
```
