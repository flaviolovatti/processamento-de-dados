# Caderno de Processamento de Dados

Este é um dos cadernos de estudo da [Trilha dos cadernos](https://flaviolovatti.github.io/), que diz por onde começar e onde um continua o outro.

O que acontece com os dados depois que a aplicação grava, em Java puro e sem dependências: o lote que reprocessa tudo, o formato que deixa a análise barata e o fluxo que leva cada mudança adiante. Cada exemplo tem:

- uma **demo executável** (`XxxDemo.java`) que roda as alternativas lado a lado e **falha** se qualquer afirmação dela deixar de valer;
- uma **página em `docs/`** com simulador interativo, diagramas, limites da técnica, técnicas vizinhas e perguntas de entrevista.

As páginas trazem cópias dos trechos marcados com `// <region>` nos arquivos Java, e o `scripts/check_docs.py` confere que as cópias continuam iguais ao código. Não há JUnit: a própria demo é o teste.

## Os três níveis

Estude na ordem: cada nível usa o que o anterior construiu. O [índice](https://flaviolovatti.github.io/processamento-de-dados/) mostra o que você domina ao fim de cada nível e guarda, no seu navegador, quais exemplos você já estudou.

1. **Processamento em lote**: os dados inteiros, de uma vez, em muitas máquinas, e o mesmo modelo em superpassos quando o dado é um grafo.
2. **Dados para análise**: o arquivo por coluna e a tabela feita de arquivos imutáveis que várias pessoas escrevem ao mesmo tempo.
3. **Dados em movimento**: tirar as mudanças do banco sem perder nenhuma e agregá-las no tempo em que aconteceram.

Antes deste caderno, ajudam a [B+tree](https://flaviolovatti.github.io/system-design-learning/storage/30-btree.html), a [LSM tree](https://flaviolovatti.github.io/system-design-learning/storage/18-lsm-tree.html), o [Log particionado e consumer groups](https://flaviolovatti.github.io/system-design-learning/messaging/22-partitioned-log.html) e o [Pipes and Filters](https://flaviolovatti.github.io/design-pattern-learning/architecture/32-pipes-and-filters.html). Depois dele, vêm as garantias do fluxo ([Exactly-once em mensageria](https://flaviolovatti.github.io/system-design-learning/messaging/14-exactly-once.html), [Schema registry e evolução de eventos](https://flaviolovatti.github.io/system-design-learning/messaging/81-schema-registry.html)), a alternativa ao CDC ([Transactional Outbox](https://flaviolovatti.github.io/design-pattern-learning/architecture/42-outbox.html)) e um estudo de caso que junta tudo ([Agregação de cliques de anúncios](https://flaviolovatti.github.io/system-design-learning/casestudies/75-ad-click-aggregation.html)).

## Como rodar

Requer JDK 25 ou mais recente. Não é preciso instalar o Maven: o wrapper (`./mvnw`) baixa a versão certa na primeira execução.

```bash
./mvnw -q compile exec:java                         # lista os exemplos
./mvnw -q compile exec:java -Dexec.args=3           # roda pelo número
./mvnw -q compile exec:java -Dexec.args=mapreduce   # ou pelo id
```

Ou gere o jar uma vez e rode direto:

```bash
./mvnw -q package
java -jar target/processamento-de-dados-1.0-SNAPSHOT.jar streaming
```

Na IDE, abra a pasta como projeto Maven (pelo `pom.xml`) e rode o `main` de qualquer `XxxDemo`. A saída das demos é em UTF-8; se os acentos saírem quebrados no terminal, rode com `-Dstdout.encoding=UTF-8`.

## Conferindo as páginas

As páginas são HTML estático, e os trechos de código e as saídas que elas mostram são cópias. Um script confere que elas continuam em dia com o código e entre si (Launcher, navegação, índice, README, links, regiões de código e saídas das demos):

```bash
python3 scripts/check_docs.py              # conferências estáticas
python3 scripts/check_docs.py --run        # também compila e compara as saídas mostradas com as das demos
python3 scripts/check_docs.py --siblings   # também os links para os outros cadernos, clonados ao lado
scripts/run_all.sh                         # roda todas as demos e falha se alguma der erro
```

O GitHub Actions (`.github/workflows/check.yml`) roda, a cada push, o `run_all.sh` e o `check_docs.py --run`. O `--siblings` precisa dos outros cadernos clonados ao lado e fica para rodar localmente.

## Exemplos

| # | Exemplo | Nível | Cenário | Código | Página |
|---|---|---|---|---|---|
| 01 | MapReduce e processamento em lote | 1 · Lote | Um job MapReduce de verdade sobre 1 milhão de linhas | `mapreduce` | [página](docs/nivel-1/01-mapreduce.html) |
| 02 | Processamento de grafos: Pregel e PageRank | 1 · Lote | PageRank e componentes conexos num motor BSP | `pregel` | [página](docs/nivel-1/02-graph-processing.html) |
| 03 | Armazenamento colunar e compressão | 2 · Análise | Uma tabela de 102 MB comprimida coluna a coluna | `columnar` | [página](docs/nivel-2/03-columnar-storage.html) |
| 04 | Lakehouse e formato de tabela | 2 · Análise | Tabelas sobre arquivos imutáveis num lago de dados | `lakehouse` | [página](docs/nivel-2/04-lakehouse-table-format.html) |
| 05 | Change data capture (CDC) | 3 · Movimento | Mudanças do banco publicadas sem dupla escrita | `cdc` | [página](docs/nivel-3/05-change-data-capture.html) |
| 06 | Stream processing: janelas e watermarks | 3 · Movimento | Eventos atrasados agregados em janelas pelo tempo do evento | `streaming` | [página](docs/nivel-3/06-stream-windows-watermarks.html) |

O código de cada exemplo fica em `src/main/java/dados/<pacote>`.

## Origem

Os seis exemplos vieram do [system-design-learning](https://github.com/flaviolovatti/system-design-learning), na reorganização por tema (antes 43, 91, 44, 65, 38 e 37).
