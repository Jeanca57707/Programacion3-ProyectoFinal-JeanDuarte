package model;

import java.util.ArrayList;
import java.util.List;
import java.util.random.*;

public class Juego {

    private int x;
    private int y;
    private boolean gameOver = false;
    private Tablero tablero = new Tablero(40, 20, 15);
    private Serpiente serpiente = new Serpiente(null);
    private List<Segmento> segmentos = serpiente.getSerpiente();

    public void iniciarJuego() {

    }

    public void generarComida() {

    }

    public void generarSerpiente() {
        segmentos.clear();

        segmentos.add(new Segmento(10, 10));
        segmentos.add(new Segmento(9, 10));
        segmentos.add(new Segmento(8, 10));
    }

    public void comerComida() {

    }

    public void verificarPartida() {

        for (int i = 1; i < segmentos.size(); i++) {
            if (serpiente.cabezaSerpiente().getCoordX() == segmentos.get(i).getCoordX()
                    && serpiente.cabezaSerpiente().getCoordY() == segmentos.get(i).getCoordY()) {
                gameOver = true;
                break;
            }
        }

    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void moverDerecha() {
        x = 1;
        y = 0;
    }

    public void moverIzquierda() {
        x = -1;
        y = 0;
    }

    public void moverArriba() {
        y = -1;
        x = 0;
    }

    public void moverAbajo() {
        y = 1;
        x = 0;
    }
}
