import java.util.*;

public class ListPerformanceLab {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> listaEscolhida = null;
        String nomeDaLista = "";
        System.out.println("===== LABORATÓRIO DE DESEMPENHO DAS LISTAS =====");
        System.out.println("Escolha a implementação de List para testar:");
        System.out.println("1 - ArrayList");
        System.out.println("2 - LinkedList");
        System.out.println("3 - Vector");
        System.out.println("4 - Stack");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        switch (opcao) {
            case 1 -> {
                listaEscolhida = new ArrayList<>();
                nomeDaLista = "ArrayList";
            }
            case 2 -> {
                listaEscolhida = new LinkedList<>();
                nomeDaLista = "LinkedList";
            }
            case 3 -> {
                listaEscolhida = new Vector<>();
                nomeDaLista = "Vector";
            }
            case 4 -> {
                listaEscolhida = new Stack<>();
                nomeDaLista = "Stack";
            }
            default -> {
                System.out.println("Opção inválida.");
                System.exit(0);
            }
        }
        System.out.println("\n--- Iniciando testes com " + nomeDaLista + " ---");
        ListTester.runAllTests(listaEscolhida);
        System.out.println("--- Testes finalizados ---");
        scanner.close();
    }
}
