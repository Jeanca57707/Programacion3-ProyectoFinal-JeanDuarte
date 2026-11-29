package model;

public class Tablero {

    private final int ALTO = 20;
    private final int ANCHO = 40;

    private final int[][] tablero = new int[ALTO][ANCHO];

    public Tablero() {
    }

    public int[][] getTablero() {
        return tablero;
    }

    public int getAlto() {
        return ALTO;
    }

    public int getAncho() {
        return ANCHO;
    }     
}