package model;

import java.util.ArrayList;
import java.util.List;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class Juego {

    private int x;
    private int y;
    private int foodX;
    private int foodY;
    private int poisonFoodX;
    private int poisonFoodY;
    private int ObsX;
    private int ObsY;
    private int frutasComidas;
    private int manzanasComidas;
    private int piniasComidas;
    private int uvasComidas;
    private int manzanasEnvenenadas;
    private boolean gameOver;
    private boolean crecer;
    private boolean pausar;
    private boolean crearObstaculos;
    private boolean sinParedes;
    private boolean envenenada;
    private Tablero tablero = new Tablero();
    private Serpiente serpiente = new Serpiente(new ArrayList<>());
    private Puntaje puntaje = new Puntaje();
    private List<Segmento> segmentos = serpiente.getSerpiente();
    private List<Segmento> obstaculos = new ArrayList<>();
    private List<ComidaEnvenenada> comidasEnvenenadas = new ArrayList<>();
    private ComidaNormal comida;
    private ComidaBonus comidaBonus;
    private ComidaMegaBonus comidaMegaBonus;
    private PauseTransition temporizadorComida;

    public void iniciarJuego() {
        x = 1;
        y = 0;

        frutasComidas = 0;
        manzanasComidas = 0;
        piniasComidas = 0;
        uvasComidas = 0;
        manzanasEnvenenadas = 0;

        puntaje.reiniciarPuntaje();
        obstaculos.clear();
        comidasEnvenenadas.clear();

        gameOver = false;
        crecer = false;
        pausar = false;
        crearObstaculos = false;
        sinParedes = false;
        envenenada = false;

        generarSerpiente();

        if (temporizadorComida != null) {
            temporizadorComida.stop();
        }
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
            for (Segmento sg : obstaculos) {
                if (sg.getCoordX() == foodX && sg.getCoordY() == foodY) {
                    continue start;
                }
            }
            for (ComidaEnvenenada ce : comidasEnvenenadas) {
                if (ce.getFoodX() == foodX && ce.getFoodY() == foodY) {
                    continue start;
                }
            }
            if (num == 10) {
                comidaBonus = new ComidaBonus(foodX, foodY, 5, 3);
                iniciarTempComida();
                break;

            } else if (num == num2) {
                comidaMegaBonus = new ComidaMegaBonus(foodX, foodY, 3, 5);
                iniciarTempComida();
                break;

            } else {
                comida = new ComidaNormal(foodX, foodY);
                break;
            }
        }
    }

    public void generarComidaEnvenenada() {
        start: while (true) {

            poisonFoodX = (int) (Math.random() * tablero.getAncho());
            poisonFoodY = (int) (Math.random() * tablero.getAlto());

            for (Segmento sg : segmentos) {
                if (sg.getCoordX() == poisonFoodX && sg.getCoordY() == poisonFoodY) {
                    continue start;
                }
            }
            for (Segmento sg : obstaculos) {
                if (sg.getCoordX() == poisonFoodX && sg.getCoordY() == poisonFoodY) {
                    continue start;
                }
            }
            for (ComidaEnvenenada ce : comidasEnvenenadas) {
                if (ce.getFoodX() == poisonFoodX && ce.getFoodY() == poisonFoodY) {
                    continue start;
                }
            }
            if (comida != null && comida.getFoodX() == poisonFoodX && comida.getFoodY() == poisonFoodY) {
                continue start;
            }
            if (comidaBonus != null && comidaBonus.getFoodX() == poisonFoodX && comidaBonus.getFoodY() == poisonFoodY) {
                continue start;
            }
            if (comidaMegaBonus != null && comidaMegaBonus.getFoodX() == poisonFoodX
                    && comidaMegaBonus.getFoodY() == poisonFoodY) {
                continue start;
            }
            comidasEnvenenadas.add(new ComidaEnvenenada(poisonFoodX, poisonFoodY, -2));
            break;
        }
    }

    public void generarSerpiente() {
        segmentos.clear();

        segmentos.add(new Segmento(10, 10));
        segmentos.add(new Segmento(9, 10));
        segmentos.add(new Segmento(8, 10));
    }

    public void generarObstaculos() {
        start: while (true) {
            ObsX = (int) (Math.random() * tablero.getAncho());
            ObsY = (int) (Math.random() * tablero.getAlto());

            for (Segmento sg : segmentos) {
                if (sg.getCoordX() == ObsX && sg.getCoordY() == ObsY) {
                    continue start;
                }
            }
            for (Segmento sg : obstaculos) {
                if (sg.getCoordX() == ObsX && sg.getCoordY() == ObsY) {
                    continue start;
                }
            }
            if (ObsX == foodX && ObsY == foodY) {
                continue start;
            }
            obstaculos.add(new Segmento(ObsX, ObsY));
            break;
        }
    }

    public void comerComida() {

        for (int i = 0; i < comidasEnvenenadas.size(); i++) {
            if (serpiente.cabezaGetX() == comidasEnvenenadas.get(i).getFoodX()
                    && serpiente.cabezaGetY() == comidasEnvenenadas.get(i).getFoodY()) {

                manzanasEnvenenadas++;
                puntaje.setPuntos(comidasEnvenenadas.get(i).getPuntos() + puntaje.getPuntos());
                comidasEnvenenadas.remove(i);

                break;
            }
        }
        if (serpiente.cabezaGetX() == foodX && serpiente.cabezaGetY() == foodY) {
            crecer = true;

            if (comida != null) {
                puntaje.setPuntos(comida.getPuntos() + puntaje.getPuntos());
                manzanasComidas++;
                frutasComidas++;
                if (isCrearObstaculos() && frutasComidas % 2 == 0) {
                    generarObstaculos();
                }
                if (envenenada && manzanasComidas % 2 == 0) {
                    generarComidaEnvenenada();
                }

            } else if (comidaBonus != null) {
                puntaje.setPuntos(comidaBonus.getPuntos() + puntaje.getPuntos());
                piniasComidas++;
                frutasComidas++;
                if (isCrearObstaculos() && frutasComidas % 2 == 0) {
                    generarObstaculos();
                }

            } else if (comidaMegaBonus != null) {
                puntaje.setPuntos(comidaMegaBonus.getPuntos() + puntaje.getPuntos());
                uvasComidas++;
                frutasComidas++;
                if (isCrearObstaculos() && frutasComidas % 2 == 0) {
                    generarObstaculos();
                }
            }
            if (temporizadorComida != null) {
                temporizadorComida.stop();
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
        for (Segmento obs : obstaculos) {
            if (serpiente.cabezaGetX() == obs.getCoordX() && serpiente.cabezaGetY() == obs.getCoordY()) {
                gameOver = true;
                break;
            }
        }
        if (manzanasEnvenenadas >= 5) {
            gameOver = true;
        }
        if (!sinParedes) {
            if (serpiente.cabezaGetX() >= tablero.getAncho() || serpiente.cabezaGetX() < 0
                    || serpiente.cabezaGetY() >= tablero.getAlto() || serpiente.cabezaGetY() < 0) {
                gameOver = true;
            }
        }
    }

    private void iniciarTempComida() {
        if (temporizadorComida != null) {
            temporizadorComida.stop();
        }

        if (comidaBonus != null) {
            temporizadorComida = new PauseTransition(Duration.seconds(comidaBonus.getTiempo()));

        } else if (comidaMegaBonus != null) {
            temporizadorComida = new PauseTransition(Duration.seconds(comidaMegaBonus.getTiempo()));
        } else {
            return;
        }
        temporizadorComida.setOnFinished(e -> {
            generarComida();
        });

        if (!pausar) {
            temporizadorComida.playFromStart();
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

    public void reaparecerAlOtroLado() {
        Segmento cabeza = serpiente.cabezaSerpiente();

        if (serpiente.cabezaGetX() >= tablero.getAncho()) {
            cabeza.setCoordX(0);
        }
        if (serpiente.cabezaGetX() < 0) {
            cabeza.setCoordX(tablero.getAncho() - 1);
        }
        if (serpiente.cabezaGetY() >= tablero.getAlto()) {
            cabeza.setCoordY(0);
        }
        if (serpiente.cabezaGetY() < 0) {
            cabeza.setCoordY(tablero.getAlto() - 1);
        }
    }

    public void setPausar(boolean pausar) {
        this.pausar = pausar;

        if (temporizadorComida != null) {
            if (pausar) {
                temporizadorComida.pause();
            } else {
                temporizadorComida.play();
            }
        }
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

    public int getFrutasComidas() {
        return frutasComidas;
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

    public boolean isCrearObstaculos() {
        return crearObstaculos;
    }

    public void setCrearObstaculos(boolean crearObstaculos) {
        this.crearObstaculos = crearObstaculos;
    }

    public List<Segmento> getObstaculos() {
        return obstaculos;
    }

    public int getManzanasComidas() {
        return manzanasComidas;
    }

    public int getPiniasComidas() {
        return piniasComidas;
    }

    public int getUvasComidas() {
        return uvasComidas;
    }

    public boolean isSinParedes() {
        return sinParedes;
    }

    public void setSinParedes(boolean sinParedes) {
        this.sinParedes = sinParedes;
    }

    public int getManzanasEnvenenadas() {
        return manzanasEnvenenadas;
    }

    public void setManzanasEnvenenadas(int manzanasEnvenenadas) {
        this.manzanasEnvenenadas = manzanasEnvenenadas;
    }

    public boolean isEnvenenada() {
        return envenenada;
    }

    public void setEnvenenada(boolean envenenada) {
        this.envenenada = envenenada;
    }

    public List<ComidaEnvenenada> getComidasEnvenenadas() {
        return comidasEnvenenadas;
    }

    public void setComidasEnvenenadas(List<ComidaEnvenenada> comidasEnvenenadas) {
        this.comidasEnvenenadas = comidasEnvenenadas;
    }
}