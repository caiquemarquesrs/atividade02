import java.util.List;
import java.util.Random;

public class ListTester {

    private static final int NUM_OPERACOES = 100000;

    public static void runAllTests(List<Integer> list) {
        System.out.println("Testando " + list.getClass().getSimpleName() + " com " + NUM_OPERACOES + " operações.\n");
        testarAdicaoNoFinal(list);
        testarAdicaoNoInicio(list);
        testarAcessoAleatorio(list);
        testarRemocaoDoInicio(list);
        testarRemocaoDoFinal(list);
    }

    private static void testarAdicaoNoFinal(List<Integer> list) {
        list.clear();
        long startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERACOES; i++) {
            list.add(i);
        }
        long endTime = System.nanoTime();
        System.out.printf("Adicionar no FINAL: \t%d ms\n", (endTime - startTime) / 1_000_000);
    }

    private static void testarAdicaoNoInicio(List<Integer> list) {
        list.clear();
        long startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERACOES; i++) {
            list.add(0, i);
        }
        long endTime = System.nanoTime();
        System.out.printf("Adicionar no INÍCIO: \t%d ms\n", (endTime - startTime) / 1_000_000);
    }

    private static void testarAcessoAleatorio(List<Integer> list) {
        list.clear();
        for (int i = 0; i < NUM_OPERACOES; i++) {
            list.add(i);
        }

        Random random = new Random();
        long startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERACOES; i++) {
            int index = random.nextInt(NUM_OPERACOES);
            list.get(index);
        }
        long endTime = System.nanoTime();
        System.out.printf("Acesso ALEATÓRIO: \t%d ms\n", (endTime - startTime) / 1_000_000);
    }

    private static void testarRemocaoDoInicio(List<Integer> list) {
        list.clear();
        for (int i = 0; i < NUM_OPERACOES; i++) {
            list.add(i);
        }
        long startTime = System.nanoTime();
        while (!list.isEmpty()) {
            list.remove(0);
        }
        long endTime = System.nanoTime();
        System.out.printf("Remover do INÍCIO: \t%d ms\n", (endTime - startTime) / 1_000_000);
    }

    private static void testarRemocaoDoFinal(List<Integer> list) {
        list.clear();
        for (int i = 0; i < NUM_OPERACOES; i++) {
            list.add(i);
        }
        long startTime = System.nanoTime();
        while (!list.isEmpty()) {
            list.remove(list.size() - 1);
        }
        long endTime = System.nanoTime();
        System.out.printf("Remover do FINAL: \t%d ms\n", (endTime - startTime) / 1_000_000);
    }
}
