import java.util.Scanner;

public class MenuPar {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("=== MENU ===");
            System.out.println("1 - Verificar se é par");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scn.nextInt();

            if (opcao == 1) {
                System.out.print("Digite um número: ");
                int valor = scn.nextInt();
                if (valor % 2 == 0) {
                    System.out.println("O número é par.");
                } else {
                    System.out.println("O número não é par.");
                }
            } else if (opcao != 2) {
                System.out.println("Opção inválida!");
            }

            System.out.println();
            
        } while (opcao != 2);

        System.out.println("Programa encerrado.");
        scn.close();
    }
}
