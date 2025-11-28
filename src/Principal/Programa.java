package Principal;

import Classe.TabuadaMutiplicacao;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TabuadaMutiplicacao tabuada = new TabuadaMutiplicacao();

        System.out.println("\nDigite um numero e te mostro a tabuada dele:");
        int numero = sc.nextInt();

        tabuada.mostrarTabuada(numero);
    }
}
