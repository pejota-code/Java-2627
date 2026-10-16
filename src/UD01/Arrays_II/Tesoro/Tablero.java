package UD01.Arrays_II.Tesoro;

import java.util.Arrays;
import java.util.Random;

public class Tablero {
    private char[][] casillas = new char[4][4];
    private int filaTesoro;
    private int columnaTesoro;
    private int filaMina;
    private int columnaMina;
    private int jugadasRestantes = 12;

    public Tablero() {
        System.out.println("Generando tablero...");
        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[i].length; j++) {
                casillas[i][j] = ' ';
            }
        }
        Random rand = new Random();
        System.out.println("Colocando tesoro...Listo!");
        filaTesoro = rand.nextInt(4);
        columnaTesoro = rand.nextInt(4);

        System.out.println("Colocando mina...Listo!");
        do {
            filaMina = rand.nextInt(4);
            columnaMina = rand.nextInt(4);
        } while (filaMina == filaTesoro && columnaMina == columnaTesoro);
    }

    public char[][] getCasillas() {
        return casillas;
    }

    public void setCasillas(char[][] casillas) {
        this.casillas = casillas;
    }

    public int getFilaTesoro() {
        return filaTesoro;
    }

    public void setFilaTesoro(int filaTesoro) {
        this.filaTesoro = filaTesoro;
    }

    public int getColumnaTesoro() {
        return columnaTesoro;
    }

    public void setColumnaTesoro(int columnaTesoro) {
        this.columnaTesoro = columnaTesoro;
    }

    public int getFilaMina() {
        return filaMina;
    }

    public void setFilaMina(int filaMina) {
        this.filaMina = filaMina;
    }

    public int getColumnaMina() {
        return columnaMina;
    }

    public void setColumnaMina(int columnaMina) {
        this.columnaMina = columnaMina;
    }

    public int getJugadasRestantes() {
        return jugadasRestantes;
    }

    public void setJugadasRestantes(int jugadasRestantes) {
        this.jugadasRestantes = jugadasRestantes;
    }

    public boolean leerJugada(int fila, int columna) {
        if (fila == filaTesoro && columna == columnaTesoro) {
            System.out.println("Has encontrado el tesoro!");
            System.out.println();
            return true;
        } else if (fila == filaMina && columna == columnaMina) {
            System.out.println("BOOOM! Has explotado!");
            System.out.println("Las coordenadas del tesoro eran: " + filaTesoro + "," + columnaTesoro);
            System.out.println();
            return true;
        } else {
            jugadasRestantes--;
            System.out.println("Incorrecto, sigue intentando.");
            System.out.println();
            if (jugadasRestantes == 0) {
                System.out.println("Te has quedado sin jugadas, has perdido!");
                System.out.println("Las coordenadas del tesoro eran: " + filaTesoro + "," + columnaTesoro);
                return true;
            }
        }
        return false;
    }

    public void rellenarTablero(int fila, int columna) {
        char tesoro = '♛';
        char mina = '☢';
        char descarte = '♯';
        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[i].length; j++) {
                if (fila == filaTesoro && columna == columnaTesoro) {
                    casillas[fila][columna] = tesoro;
                } else if (fila == filaMina && columna == columnaMina) {
                    casillas[fila][columna] = mina;
                } else {
                    casillas[fila][columna] = descarte;
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[i].length; j++) {
                sb.append("[").append(casillas[i][j]).append("]");
            }
            sb.append("\n");
        }
        sb.append("Jugadas restantes: ").append(jugadasRestantes).append("\n");
        return sb.toString();
    }
}
