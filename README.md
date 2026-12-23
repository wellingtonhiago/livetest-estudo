# Livetest: reescreva passo a passo

Mesmo domínio, mesmas rotas e mesmas tecnologias do teste da SoftDesign, em código novo e já com as correções que valem ponto na entrevista.

```
base/      <- você trabalha aqui (esqueleto com TODOs)
solucao/   <- gabarito; abra só depois de tentar
```

## Antes de começar

Precisa de JDK 21 e Docker. Na pasta `base`:

```bash
docker compose up -d          # sobe Kafka, MongoDB e Redis
./gradlew bootRun             # sobe a aplicação em http://localhost:8080
```

No Windows, use `gradlew.bat`. Se a porta 8080, 9092, 27017 ou 6379 estiver ocupada, derrube antes o compose do projeto original (`docker compose down`).

Swagger: http://localhost:8080/swagger-ui/index.html

## Como trabalhar

1. Procure `TODO Etapa 1` na IDE.
2. Leia o teste da etapa (`Etapa1DominioTest`): ele diz o que o código precisa fazer.
3. Escreva o código até o teste passar.
4. Explique em voz alta o que fez, em até 1 minuto.
5. Compare com `solucao/` e vá para a próxima.

```bash
./gradlew etapa1      # roda só os testes da etapa 1 (vale para 1 a 7)
./gradlew test        # roda tudo
```

As etapas 1 a 7 não precisam de Docker para os testes. Docker é para ver a aplicação funcionando de verdade.

## As etapas

| Etapa | O que você escreve | Onde | O que treina |
|---|---|---|---|
| 1 | Regra de adicionar item e somar total | `domain/venda` | records, imutabilidade, streams, BigDecimal |
| 2 | Services e casos de uso | `domain/*Service`, `applicationservice` | injeção por construtor, Optional, Mockito |
| 3 | DTOs e controllers | `api` | Spring MVC, status HTTP, MockMvc |
| 4 | Validação e erros | `api/**/*Request`, `api/exception` | `@Valid`, `@RestControllerAdvice`, ProblemDetail |
| 5 | Producer, consumer, retry e DLT | `messaging`, `config/KafkaConfig` | tópico, chave, partição, entrega repetida |
| 6 | Cache de produto | `domain/produto`, `config/CacheConfig` | `@Cacheable`, `@CachePut`, TTL, proxy |
| 7 | Lock otimista | `domain/venda/Venda` | `@Version`, lost update |

Depois da etapa 5, use o `requests.http` para ver o fluxo completo: criar venda, adicionar item, consultar.

## Conferir com os próprios olhos

```bash
# MongoDB: documentos gravados
docker compose exec mongodb mongosh -u root -p root --authenticationDatabase admin livetest_estudo --eval "db.venda.find()"

# Kafka: mensagens do tópico e da DLT
docker compose exec broker kafka-console-consumer --bootstrap-server broker:19092 --topic adicionar-item-venda --from-beginning
docker compose exec broker kafka-console-consumer --bootstrap-server broker:19092 --topic adicionar-item-venda-dlt --from-beginning

# Redis: o produto em cache (faça antes um GET /produtos/{id})
docker compose exec redis redis-cli keys "*"
```

Para ver a DLT funcionando, mande um item para uma venda que não existe.

## Atenção na etapa 7

Vendas criadas antes do `@Version` não têm o campo `version` no banco. Para o Spring Data, versão nula significa "documento novo", então o save vira insert e dá erro de chave duplicada. Aqui, basta criar uma venda nova. Em produção, você faria uma migração para preencher o campo. É uma ótima história para contar na entrevista.

## Depois das 7 etapas: treinos de live coding

Sem gabarito, 20 a 30 minutos cada:

1. `POST /vendas` aceitando também a lista de itens.
2. `DELETE /vendas/{id}/item/{produtoId}` recalculando o total.
3. Paginação em `GET /produtos` com `Pageable`.
4. `GET /vendas?clienteId=...` com query method no repositório.
5. Consumer idempotente: um `messageId` na mensagem e um registro do que já foi processado.
6. Teste de integração com Testcontainers (Mongo e Kafka de verdade).
