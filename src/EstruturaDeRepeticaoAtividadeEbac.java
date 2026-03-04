import java.util.Scanner;

public class EstruturaDeRepeticaoAtividadeEbac {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String OpcaoUser;

        System.out.println("Olá, seja Bem-vindo ao programa de tabuada, Vamos calcular a tabuada do numero que voce inserir\ninsira um numero positivo:");
        int NumUser = scanner.nextInt();

        while (NumUser < 0) {
            System.out.println("Opção invalida, digite um numero positivo:");
            NumUser = scanner.nextInt();
        }

        int i = 1; //contador inicial
        System.out.println("Tabuada do " + NumUser + ":");

        while (i <= 10) {
            System.out.println(NumUser + " x " + i + " = " + (NumUser * i ));
            i++;
        }

        System.out.println();
        scanner.nextLine();

        do {

            System.out.println("Voce deseja continuar? Digite as Opções\nOpção 1: Continuar\nOpção 2: Sair");
            OpcaoUser = scanner.nextLine();

            if (OpcaoUser.equals("Continuar")) {

                System.out.println("Escreva uma palavra ou uma frase!");
                String PalavraUser = scanner.nextLine();
                System.out.println("Sua Palavra ou Frase é: " + PalavraUser);
            } else if (OpcaoUser.equals("Sair")) {

                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
                break;
            } else {
                System.out.println("Opção Invalida, Digite Novamente");


            }
        } while (!OpcaoUser.equals("Sair") && !OpcaoUser.equals("Continuar") );

            scanner.close();

    }
}
