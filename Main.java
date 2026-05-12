import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Cofrinho cofre = new Cofrinho();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nBem-vindo ao Cofrinho de Moedas!\n" +
                    "Selecione uma opção:\n" +
                    "1 - Adicionar moedas\n" +
                    "2 - Remover moedas\n" +
                    "3 - Listar as moedas do cofrinho\n" +
                    "4 - Calcular a quantidade total de dinheiro convertida em reais\n" +
                    "5 - Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("Selecione o tipo de moeda:\n" +
                		"1 - Real, 2 - Dolar, 3 - Euro");
                int tipoMoeda = scanner.nextInt();		
                System.out.println("Quantas unidades você desejar adicionar?");
                double quantidade = scanner.nextDouble();

                Moeda moedaSelecionada = null;
                switch (tipoMoeda) {
                    case 1:
                        moedaSelecionada = new Real();
                        break;
                    case 2:
                        moedaSelecionada = new Dolar();
                        break;
                    case 3:
                        moedaSelecionada = new Euro();
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        continue;
                }

                cofre.adicionarMoedas(moedaSelecionada, quantidade);
                System.out.println("Moeda adicionada com sucesso!");

            } else if (opcao == 2) {
                System.out.println("Selecione o tipo de moeda (1 - Real, 2 - Dolar, 3 - Euro):");
                int tipoMoeda = scanner.nextInt();
                System.out.println("Quantas unidades você deseja remover?");
                double quantidade = scanner.nextDouble();

                Moeda moedaSelecionada = null;
                switch (tipoMoeda) {
                    case 1:
                        moedaSelecionada = new Real();
                        break;
                    case 2:
                        moedaSelecionada = new Dolar();
                        break;
                    case 3:
                        moedaSelecionada = new Euro();
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        continue;
                }

                cofre.removerMoeda(moedaSelecionada, quantidade);
                System.out.println("Moeda removida com sucesso!");

            } else if (opcao == 3) {
                cofre.listarMoedas();
            } else if (opcao == 4) {
                double total = cofre.totalEmReais();
                System.out.println("Total no cofrinho em Reais: " + total);
            } else if (opcao == 5) {
                System.out.println("Saindo...");
                break;
            } else {
                System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}