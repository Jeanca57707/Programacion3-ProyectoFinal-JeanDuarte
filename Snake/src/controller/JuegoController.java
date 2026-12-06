package controller;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.application.Platform;
import model.*;

public class JuegoController {

    @FXML
    private Label puntuacion;

    @FXML
    private Label enPausalbl;

    @FXML
    private Canvas canva;

    @FXML
    private ImageView imagen;

    private Image frutas = new Image(getClass().getResource("/Frutas.png").toExternalForm());

    private GraphicsContext gc;

    private AnimationTimer animator;

    private Image imagenComida = new Image(getClass().getResource("/apple.png").toExternalForm());

    private Image imagenComidaBonus = new Image(getClass().getResource("/pineapple.png").toExternalForm());

    private Image imagenComidaMegaBonus = new Image(getClass().getResource("/grapes.png").toExternalForm());

    private Image imagenComidaEnvenenada = new Image(getClass().getResource("/poisonApple.png").toExternalForm());

    private static Juego juego = new Juego();

    @FXML
    private void initialize() {
        gc = canva.getGraphicsContext2D();

        imagen.setImage(frutas);

        juego.iniciarJuego();

        movimientos();

        dibujarJuego();

        iniciar();
    }

    private void dibujarCasillas() {
        for (int i = 0; i < juego.getTablero().getAncho(); i++) {
            for (int j = 0; j < juego.getTablero().getAlto(); j++) {

                if ((i + j) % 2 == 0) {
                    gc.setFill(Color.web("75AAD7"));
                } else {
                    gc.setFill(Color.web("49A2D1"));
                }

                gc.fillRect(i * juego.getTablero().getTamanioCasilla(), j * juego.getTablero().getTamanioCasilla(),
                        juego.getTablero().getTamanioCasilla(), juego.getTablero().getTamanioCasilla());
            }
        }
    }

    private void dibujarSerpiente() {
        int tamanio = juego.getTablero().getTamanioCasilla();

        if (MenuInicioController.getColorSkin().equals("Blanco y negro")) {

            gc.setFill(Color.web("F5F5F5"));
            gc.fillRoundRect(juego.getSerpiente().cabezaGetX() * tamanio,
                    juego.getSerpiente().cabezaGetY() * tamanio - 1,
                    tamanio - 1, tamanio, 35, 35);

            for (int i = 1; i < juego.getSegmentos().size(); i++) {
                if (i % 2 == 0) {
                    gc.setFill(Color.web("F5F5F5"));
                    gc.fillRect(juego.getSegmentos().get(i).getCoordX() * tamanio,
                            juego.getSegmentos().get(i).getCoordY() * tamanio, tamanio - 1, tamanio - 1);
                } else {
                    gc.setFill(Color.web("242424"));
                    gc.fillRect(juego.getSegmentos().get(i).getCoordX() * tamanio,
                            juego.getSegmentos().get(i).getCoordY() * tamanio, tamanio - 1, tamanio - 1);
                }
            }
        } else {
            gc.setFill(Color.web(colorSerpiente()));

            gc.fillRoundRect(juego.getSerpiente().cabezaGetX() * tamanio,
                    juego.getSerpiente().cabezaGetY() * tamanio - 1,
                    tamanio - 1, tamanio, 35, 35);

            for (int i = 1; i < juego.getSegmentos().size(); i++) {
                gc.fillRect(juego.getSegmentos().get(i).getCoordX() * tamanio,
                        juego.getSegmentos().get(i).getCoordY() * tamanio, tamanio - 1, tamanio - 1);
            }
        }
    }

    private void dibujarObstaculos() {
        int tamanio = juego.getTablero().getTamanioCasilla();

        gc.setFill(Color.web("B8793E"));

        for (Segmento sg : juego.getObstaculos()) {
            gc.fillRect(sg.getCoordX() * tamanio,
                    sg.getCoordY() * tamanio, tamanio - 1, tamanio - 1);
        }
    }

    private void dibujarComida() {

        int tamanio = juego.getTablero().getTamanioCasilla();

        if (juego.getComida() != null) {
            gc.drawImage(imagenComida, juego.getComida().getFoodX() * tamanio,
                    juego.getComida().getFoodY() * tamanio, tamanio, tamanio);

        } else if (juego.getComidaBonus() != null) {
            gc.drawImage(imagenComidaBonus, juego.getComidaBonus().getFoodX() * tamanio,
                    juego.getComidaBonus().getFoodY() * tamanio, tamanio, tamanio);

        } else if (juego.getComidaMegaBonus() != null) {
            gc.drawImage(imagenComidaMegaBonus, juego.getComidaMegaBonus().getFoodX() * tamanio,
                    juego.getComidaMegaBonus().getFoodY() * tamanio, tamanio, tamanio);

        }
        if (!juego.getComidasEnvenenadas().isEmpty()) {
            for (ComidaEnvenenada ce : juego.getComidasEnvenenadas()) {
                gc.drawImage(imagenComidaEnvenenada, ce.getFoodX() * tamanio,
                        ce.getFoodY() * tamanio, tamanio, tamanio);
            }
        }
    }

    private void iniciar() {
        animator = new AnimationTimer() {
            private long movimiento = 0;

            @Override
            public void handle(long ahora) {
                if (juego.isPausar()) {
                    movimiento = ahora;
                    enPausalbl.setText("En pausa");
                    return;
                }
                
                if (MenuInicioController.isCrearObs()) {
                    juego.setCrearObstaculos(true);
                }
                if (MenuInicioController.isSinParedes()) {
                    juego.setSinParedes(true);
                }
                if(MenuInicioController.isEnvenenada()){
                    juego.setEnvenenada(true);
                }

                if (ahora - movimiento >= velocidad()) {

                    juego.moverSerpiente();

                    if (juego.isSinParedes()) {
                        juego.reaparecerAlOtroLado();
                    }
                    juego.verificarPartida();

                    dibujarJuego();

                    puntuacion.setText(String.valueOf(juego.getPuntaje()));
                    enPausalbl.setText("");

                    movimiento = ahora;

                    if (juego.isGameOver()) {
                        animator.stop();
                        canva.getScene().getWindow().hide();
                        Ventana.abrir("gameOver", "Game Over", canva.getScene().getWindow());
                    }
                }
            }
        };
        animator.start();
    }

    private void movimientos() {

        canva.setFocusTraversable(true);

        canva.setOnKeyPressed(event -> {

            if (event.getCode() == KeyCode.W || event.getCode() == KeyCode.UP) {
                juego.moverArriba();
            } else if (event.getCode() == KeyCode.S || event.getCode() == KeyCode.DOWN) {
                juego.moverAbajo();
            } else if (event.getCode() == KeyCode.D || event.getCode() == KeyCode.RIGHT) {
                juego.moverDerecha();
            } else if (event.getCode() == KeyCode.A || event.getCode() == KeyCode.LEFT) {
                juego.moverIzquierda();
            } else if (event.getCode() == KeyCode.SPACE) {
                juego.setPausar(!juego.isPausar());
            }
        });
        Platform.runLater(() -> canva.requestFocus());
    }

    private void dibujarJuego() {
        dibujarCasillas();
        dibujarSerpiente();
        dibujarComida();
        if (juego.isCrearObstaculos()) {
            dibujarObstaculos();
        }
    }

    private long velocidad() {

        long velocidad;

        if (MenuInicioController.getDificultad().equals("Facil")) {
            velocidad = 250_000_000;
        } else if (MenuInicioController.getDificultad().equals("Normal")) {
            velocidad = 150_000_000;
        } else {
            velocidad = 100_000_000;
        }
        return velocidad;
    }

    private String colorSerpiente() {

        String color = null;

        if (MenuInicioController.getColorSkin().equals("Verde")) {
            color = "74E946";
        }
        if (MenuInicioController.getColorSkin().equals("Rojo")) {
            color = "F04444";
        }
        if (MenuInicioController.getColorSkin().equals("Amarillo")) {
            color = "F5E642";
        }
        if (MenuInicioController.getColorSkin().equals("Naranja")) {
            color = "FF982E";
        }
        if (MenuInicioController.getColorSkin().equals("Morado")) {
            color = "A855F7";
        }
        if (MenuInicioController.getColorSkin().equals("Blanco")) {
            color = "F5F5F5";
        }
        if (MenuInicioController.getColorSkin().equals("Negro")) {
            color = "242424";
        }
        return color;
    }

    public static Juego getJuego() {
        return juego;
    }
}
