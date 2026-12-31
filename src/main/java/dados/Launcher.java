package dados;

import dados.cdc.CdcDemo;
import dados.columnar.ColumnarDemo;
import dados.lakehouse.LakehouseDemo;
import dados.mapreduce.MapReduceDemo;
import dados.pregel.PregelDemo;
import dados.streaming.StreamingDemo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Ponto de entrada único para todos os exemplos, na ordem de estudo.
 *
 * <pre>
 *   Launcher            lista os exemplos
 *   Launcher 3          roda o exemplo pelo número
 *   Launcher mapreduce  roda o exemplo pelo id
 * </pre>
 *
 * Os exemplos estão em três níveis, e cada nível usa o que o anterior construiu:
 * 1 processamento em lote, 2 dados para análise, 3 dados em movimento.
 * Cada exemplo traz as alternativas lado a lado num pacote só, e cada demo tem o seu próprio {@code main}
 * e pode ser rodada direto pela IDE.
 * Para adicionar um exemplo novo: crie o pacote com a classe {@code XxxDemo} e registre uma linha em {@link #EXAMPLES}.
 */
public final class Launcher {

    @FunctionalInterface
    interface Demo {
        void run(String[] args) throws Exception;
    }

    record Example(String number, String id, String title, String doc, Demo demo) {
    }

    static final List<Example> EXAMPLES = List.of(
            // Nível 1 · Processamento em lote
            new Example("01", "mapreduce", "MapReduce e processamento em lote", "nivel-1/01-mapreduce.html", MapReduceDemo::main),
            new Example("02", "pregel", "Processamento de grafos: Pregel e PageRank", "nivel-1/02-graph-processing.html", PregelDemo::main),
            // Nível 2 · Dados para análise
            new Example("03", "columnar", "Armazenamento colunar e compressão", "nivel-2/03-columnar-storage.html", ColumnarDemo::main),
            new Example("04", "lakehouse", "Lakehouse e formato de tabela", "nivel-2/04-lakehouse-table-format.html", LakehouseDemo::main),
            // Nível 3 · Dados em movimento
            new Example("05", "cdc", "Change data capture (CDC)", "nivel-3/05-change-data-capture.html", CdcDemo::main),
            new Example("06", "streaming", "Stream processing: janelas e watermarks", "nivel-3/06-stream-windows-watermarks.html", StreamingDemo::main)
    );

    private Launcher() {
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            printList();
            return;
        }
        Optional<Example> found = find(args[0]);
        if (found.isEmpty()) {
            System.out.println("Exemplo não encontrado: " + args[0]);
            printList();
            System.exit(1);
        }
        Example e = found.get();
        System.out.printf("▶ %s %s  (página: docs/%s)%n", e.number(), e.title(), e.doc());
        e.demo().run(Arrays.copyOfRange(args, 1, args.length));
    }

    static Optional<Example> find(String key) {
        String k = key.toLowerCase();
        return EXAMPLES.stream()
                .filter(e -> e.number().equals(k) || e.id().equals(k) || String.valueOf(Integer.parseInt(e.number())).equals(k))
                .findFirst();
    }

    private static void printList() {
        System.out.println("Uso: Launcher <número|id>\n");
        for (Example e : EXAMPLES) {
            System.out.printf("  %s  %-20s %s%n", e.number(), e.id(), e.title());
        }
    }
}
