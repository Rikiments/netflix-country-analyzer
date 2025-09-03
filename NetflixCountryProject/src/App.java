/**
 *
 * @author Rafael Riki Nacimento de Oliveira
 */

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Vetor vetor = new Vetor(100);
        menu(vetor);    
    }

    public static void menu(Vetor vetor) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        String opcaoSigla;
        int opcaoEstati;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Carregar dados do arquivo");
            System.out.println("2. Exibir todos os registros em ordem alfabética de país");
            System.out.println("3. Exibir todos os registros em ordem decrescente de qtde. títulos");
            System.out.println("4. Consultar país por sigla");
            System.out.println("5. Estatísticas");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            System.out.println();

            switch (opcao) {
                case 1:
                    vetor.lerArq("Netflix.txt");
                    break;
                case 2:
                    System.out.println("\n===== Registros em Ordem Alfabética de País =====");
                    vetor.OrdenarPais();
                    vetor.show();
                    break;
                case 3:
                    System.out.println("Exibir todos os registros em ordem decrescente de qtde. títulos");
                    System.out.println(" ");
                    vetor.OrdenarTitulos();
                    vetor.show();
                    break;
                case 4:
                    System.out.print("Digite a sigla do país: ");
                    opcaoSigla = scanner.next();
                    System.out.println();
                    vetor.ConsultarPais(opcaoSigla);
                    break;
                case 5:
                    System.out.println("Qual Estatistica você deseja ver?");
                    System.out.print("1-Descobrir qual país tem mais títulos \n2-Descobrir qual pais tem a tarifa mais alta :");
                    opcaoEstati = scanner.nextInt();
                    vetor.Estatisticas(opcaoEstati);
                    break;
                case 6:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (opcao != 6);

        scanner.close();
    }
}
