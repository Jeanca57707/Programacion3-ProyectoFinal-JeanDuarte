package model;

import java.util.ArrayList;
import java.util.List;

public class Juego {

    private int x;
    private int y;
    private double velocidad;
    private int foodX;
    private int foodY;
    private boolean gameOver = false;
    private boolean crecer = false;
    private boolean pausar = false;
    private Tablero tablero = new Tablero();
    private Serpiente serpiente = new Serpiente(new ArrayList<>());
    private Puntaje puntaje = new Puntaje();
    private List<Segmento> segmentos = serpiente.getSerpiente();
    private ComidaNormal comida;
    private ComidaBonus comidaBonus;

    public void iniciarJuego() {
        x = 1;
        y = 0;
        velocidad = 5;

        gameOver = false;
        crecer = false;

        generarSerpiente();
        generarComida();
    }

    public void generarComida() {

        comida = null;
        comidaBonus = null;

        int num = (int) (Math.random() * 10) + 1;

        start: while (true) {
            foodX = (int) (Math.random() * tablero.getAncho());
            foodY = (int) (Math.random() * tablero.getAlto());

            for (Segmento sg : segmentos) {
                if (sg.getCoordX() == foodX && sg.getCoordY() == foodY) {
                    continue start;
                }
            }
            if (num == 10) {
                comidaBonus = new ComidaBonus(foodX, foodY, 5);
                break;
            } else {
                comida = new ComidaNormal(foodX, foodY);
                break;
            }
        }
    }

    public void generarSerpiente() {
        segmentos.clear();

        segmentos.add(new Segmento(10, 10));
        segmentos.add(new Segmento(9, 10));
        segmentos.add(new Segmento(8, 10));
    }

    public void comerComida() {

        if (serpiente.cabezaGetX() == foodX && serpiente.cabezaGetY() == foodY) {
            crecer = true;

            if (comida != null) {
                puntaje.setPuntos(comida.getPuntos() + puntaje.getPuntos());
                velocidad++;
            } else if (comidaBonus != null) {
                puntaje.setPuntos(comidaBonus.getPuntos() + puntaje.getPuntos());
                velocidad += 0.5;
            }
            generarComida();
        }
    }

    public void verificarPartida() {

        for (int i = 1; i < segmentos.size(); i++) {
            if (serpiente.cabezaGetX() == segmentos.get(i).getCoordX()
                    && serpiente.cabezaGetY() == segmentos.get(i).getCoordY()) {
                gameOver = true;
                break;
            }
        }

        if (serpiente.cabezaGetX() >= tablero.getAncho() || serpiente.cabezaGetX() < 0
                || serpiente.cabezaGetY() >= tablero.getAlto() || serpiente.cabezaGetY() < 0) {

            gameOver = true;
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void moverDerecha() {
        if (x != -1) {
            x = 1;
            y = 0;
        }
    }

    public void moverIzquierda() {
        if (x != 1) {
            x = -1;
            y = 0;
        }
    }

    public void moverArriba() {
        if (y != 1) {
            x = 0;
            y = -1;
        }
    }

    public void moverAbajo() {
        if (y != -1) {
            x = 0;
            y = 1;
        }
    }

    public void moverSerpiente() {

        int nuevaX = serpiente.cabezaGetX() + x;
        int nuevaY = serpiente.cabezaGetY() + y;

        segmentos.addFirst(new Segmento(nuevaX, nuevaY));

        comerComida();

        if (!crecer) {
            segmentos.removeLast();
        }
        crecer = false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public int getFoodX() {
        return foodX;
    }

    public int getFoodY() {
        return foodY;
    }

    public boolean isCrecer() {
        return crecer;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Serpiente getSerpiente() {
        return serpiente;
    }

    public int getPuntaje() {
        return puntaje.getPuntos();
    }

    public List<Segmento> getSegmentos() {
        return segmentos;
    }

    public ComidaNormal getComida() {
        return comida;
    }

    public ComidaBonus getComidaBonus() {
        return comidaBonus;
    }
}
