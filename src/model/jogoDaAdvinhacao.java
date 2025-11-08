package model;

import java.util.Random;
import java.util.Scanner;

public class jogoDaAdvinhacao {

    int numero;
    int respostaDoUser;

    public void jerarNumeroAleatorio() {
        Random random = new Random();
        numero = random.nextInt(100) + 1;
        escolherNumero();
    }

    public void escolherNumero() {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Tente adivinhar o número entre 1 e 100!");

        while (true) {
            System.out.print("Qual você acha que seja o número? ");
            respostaDoUser = leitor.nextInt();

            if (respostaDoUser < numero) {
                System.out.println("O número é maior, tente de novo!!");
            } else if (respostaDoUser > numero) {
                System.out.println("O número é menor, tente de novo!!");
            } else {
                exibirResultado();
                break;
            }
        }

        leitor.close();
    }

    public void exibirResultado() {
        System.out.println("-------------------------");
        System.out.println("Parabéns, você acertou!!!");
        System.out.println("-------------------------");
    }
}



