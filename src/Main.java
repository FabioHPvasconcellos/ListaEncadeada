import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ListaEncadeada lista = new ListaEncadeada();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nEscolha uma operação:");
            System.out.println("1 - Adicionar no final");
            System.out.println("2 - Adicionar em posição");
            System.out.println("3 - Buscar valor");
            System.out.println("4 - Remover primeiro");
            System.out.println("5 - Remover último");
            System.out.println("6 - Remover em posição");
            System.out.println("7 - Exibir lista");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Digite um número.");
                scanner.nextLine();
                continue;
            }

            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para adicionar no final: ");
                    String valorFim = scanner.nextLine();
                    lista.adicionar(valorFim);
                    System.out.println("Valor adicionado no final.");
                    lista.exibir();
                    break;

                case 2:
                    System.out.print("Digite a posição para adicionar: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Posição inválida.");
                        scanner.nextLine();
                        break;
                    }
                    int posAdd = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite o valor para adicionar: ");
                    String valorPos = scanner.nextLine();
                    boolean adicionado = lista.adicionarEmPosicao(posAdd, valorPos);
                    if (adicionado) {
                        System.out.println("Valor adicionado na posição " + posAdd + ".");
                    } else {
                        System.out.println("Posição inválida.");
                    }
                    lista.exibir();
                    break;

                case 3:
                    System.out.print("Digite o valor para buscar: ");
                    String valorBuscar = scanner.nextLine();
                    int posEncontrada = lista.buscar(valorBuscar);
                    if (posEncontrada >= 0) {
                        System.out.println("Valor encontrado na posição " + posEncontrada + ".");
                    } else {
                        System.out.println("Valor não encontrado.");
                    }
                    break;

                case 4:
                    boolean removidoPrimeiro = lista.removerPrimeiro();
                    if (removidoPrimeiro) {
                        System.out.println("Primeiro elemento removido.");
                    } else {
                        System.out.println("Lista vazia.");
                    }
                    lista.exibir();
                    break;

                case 5:
                    boolean removidoUltimo = lista.removerUltimo();
                    if (removidoUltimo) {
                        System.out.println("Último elemento removido.");
                    } else {
                        System.out.println("Lista vazia.");
                    }
                    lista.exibir();
                    break;

                case 6:
                    System.out.print("Digite a posição para remover: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Posição inválida.");
                        scanner.nextLine();
                        break;
                    }
                    int posRemover = scanner.nextInt();
                    scanner.nextLine();
                    boolean removidoPos = lista.removerEmPosicao(posRemover);
                    if (removidoPos) {
                        System.out.println("Elemento na posição " + posRemover + " removido.");
                    } else {
                        System.out.println("Posição inválida ou lista vazia.");
                    }
                    lista.exibir();
                    break;

                case 7:
                    lista.exibir();
                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
