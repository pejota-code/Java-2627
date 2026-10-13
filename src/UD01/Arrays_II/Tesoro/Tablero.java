package UD01.Arrays_II.Tesoro;

import java.util.Random;

public class Tablero {
    private char[][] casillas = new char[5][5];
    private int filaTesoro;
    private int columnaTesoro;
    private int filaMina;
    private int columnaMina;
    private int jugadasRestantes = 10;

    public Tablero() {
        System.out.println("Generando tablero...");
        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[i].length; j++) {
                casillas[i][j] = ' ';
            }
        }
        Random rand = new Random();
        System.out.println("Colocando tesoro...Listo!");
        filaTesoro = rand.nextInt(5);
        columnaTesoro = rand.nextInt(5);

        System.out.println("Colocando mina...Listo!");
        do {
            filaMina = rand.nextInt(5);
            columnaMina = rand.nextInt(5);
        } while (filaMina == filaTesoro && columnaMina == columnaTesoro);
    }
}
