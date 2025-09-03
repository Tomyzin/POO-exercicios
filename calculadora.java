import java.util.Scanner;

public class calculadora {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int escolha = 0;

        while (escolha != 5) {
            System.out.println("1. Soma");
            System.out.println("2. Subtração");
            System.out.println("3. Multiplicação");
            System.out.println("4. Divisão");
            System.out.println("5. Sair");

            System.out.println("Digite o número da opção que deseja: ");
            escolha = scn.nextInt();

            switch (escolha) {
                case 1:
                    funcaoSoma(scn);
                    break;
                case 2:
                    funcaoSubtracao(scn);
                    break;
                case 3:
                    funcaoMultiplicacao(scn);
                    break;
                case 4:
                    funcaoDivisao(scn);
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    errorMessage();
            }
        }

        scn.close();
    }

    public static void funcaoSoma(Scanner scn) {
        System.out.println("Digite o primeiro valor: ");
        double number1 = scn.nextDouble();

        System.out.println("Digite o segundo valor: ");
        double number2 = scn.nextDouble();

        double resultado = number1 + number2;
        System.out.println("O resultado é: " + resultado);
    }

    public static void funcaoSubtracao(Scanner scn) {
        System.out.println("Digite o primeiro valor: ");
        double number1 = scn.nextDouble();

        System.out.println("Digite o segundo valor: ");
        double number2 = scn.nextDouble();

        double resultado = number1 - number2;
        System.out.println("O resultado é: " + resultado);
    }

    public static void funcaoMultiplicacao(Scanner scn) {
        System.out.println("Digite o primeiro valor: ");
        double number1 = scn.nextDouble();

        System.out.println("Digite o segundo valor: ");
        double number2 = scn.nextDouble();

        double resultado = number1 * number2;
        System.out.println("O resultado é: " + resultado);
    }

    public static void funcaoDivisao(Scanner scn) {
        System.out.println("Digite o primeiro valor: ");
        double number1 = scn.nextDouble();

        System.out.println("Digite o segundo valor: ");
        double number2 = scn.nextDouble();

        if (number2 != 0) {
            double resultado = number1 / number2;
            System.out.println("O resultado é: " + resultado);
        } else {
            System.out.println("Erro: divisão por zero não é permitida.");
        }
    }

    public static void errorMessage() {
        System.out.println("Opção inválida");
    }
}
