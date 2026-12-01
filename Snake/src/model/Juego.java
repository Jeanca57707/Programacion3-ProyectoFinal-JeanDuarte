package model;

import java.util.ArrayList;
import java.util.List;

public class Juego {

    private int x;
    private int y;
    private int foodX;
    private int foodY;
    private boolean gameOver;
    private boolean crecer;
    private boolean pausar;
    private Tablero tablero = new Tablero();
    private Serpiente serpiente = new Serpiente(new ArrayList<>());
    private Puntaje puntaje = new Puntaje();
    private List<Segmento> segmentos = serpiente.getSerpiente();
    private ComidaNormal comida;
    private ComidaBonus comidaBonus;
    private ComidaMegaBonus comidaMegaBonus;

    public void iniciarJuego() {
        x = 1;
        y = 0;
        puntaje.reiniciarPuntaje();

        gameOver = false;
        crecer = false;
        pausar = false;

        generarSerpiente();
        generarComida();
    }

    public void generarComida() {

        comida = null;
        comidaBonus = null;
        comidaMegaBonus = null;

        int num = (int) (Math.random() * 10) + 1;
        int num2 = (int) (Math.random() * 10) + 1;

        start: while (true) {
            foodX = (int) (Math.random() * tablero.getAncho());
            foodY = (int) (Math.random() * tablero.getAlto());

            for (Segmento sg : segmentos) {
                if (sg.getCoordX() == foodX && sg.getCoordY() == foodY) {
                    continue start;
                }
            }
            if (num == 10) {
                comidaBonus = new ComidaBonus(foodX, foodY, 5, 3);
                break;

            } else if (num == num2) {
                comidaMegaBonus = new ComidaMegaBonus(foodX, foodY, 3, 5);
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
               
            } else if (comidaBonus != null) {
                puntaje.setPuntos(comidaBonus.getPuntos() + puntaje.getPuntos());
                
            } else if(comidaMegaBonus != null){
                puntaje.setPuntos(comidaMegaBonus.getPuntos() + puntaje.getPuntos());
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

    public int getFoodX() {
        return foodX;
    }

    public int getFoodY() {
        return foodY;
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

    public ComidaMegaBonus getComidaMegaBonus() {
        return comidaMegaBonus;
    }

    public boolean isPausar() {
        return pausar;
    }

    public void setPausar(boolean pausar) {
        this.pausar = pausar;
    }  
}