package Classe;

import Interface.Tabuada;

public class TabuadaMutiplicacao implements Tabuada {
    private int result;

    public int getResult() {
        return result;
    }

    @Override
    public void mostrarTabuada(int numero) {
        for (int i = 1; i <= 10; i++) {
            result = i * numero;
            System.out.println(i + " x " + numero + " = " + result);
        }
    }
}
