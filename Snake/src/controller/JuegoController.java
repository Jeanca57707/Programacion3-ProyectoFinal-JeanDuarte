package controller;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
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
    private Canvas canva;

    private GraphicsContext gc;

    private AnimationTimer animator;

    private Image imagenComida;

    private Image imagenComidaBonus;

    private Juego juego = new Juego();

    private boolean pausar = false;

    @FXML
    private void initialize() {
        gc = canva.getGraphicsContext2D();

        juego.iniciarJuego();

        movimientos();

        dibujarJuego();

        iniciar();
    }

    private void dibujarCasillas() {
        for (int i = 0; i < juego.getTablero().getAncho(); i++) {
            for (int j = 0; j < juego.getTablero().getAlto(); j++) {

                if ((i + j) % 2 == 0) {
                    gc.setFill(Color.web("AAD751"));
                } else {
                    gc.setFill(Color.web("A2D149"));
                }

                gc.fillRect(i * juego.getTablero().getTamanioCasilla(), j * juego.getTablero().getTamanioCasilla(),
                        juego.getTablero().getTamanioCasilla(), juego.getTablero().getTamanioCasilla());
            }
        }
    }

    private void dibujarSerpiente() {

        int tamanio = juego.getTablero().getTamanioCasilla();

        gc.setFill(Color.web("4674E9"));

        gc.fillRoundRect(juego.getSerpiente().cabezaGetX() * tamanio, juego.getSerpiente().cabezaGetY() * tamanio,
                tamanio, tamanio, 35, 35);

        for (int i = 1; i < juego.getSegmentos().size(); i++) {
            gc.fillRect(juego.getSegmentos().get(i).getCoordX() * tamanio,
                    juego.getSegmentos().get(i).getCoordY() * tamanio, tamanio - 1, tamanio - 1);

        }
    }

    private void dibujarComida() {

        int tamanio = juego.getTablero().getTamanioCasilla();

        if (juego.getComida() != null) {
            imagenComida = new Image(getClass().getResource("/apple.png").toExternalForm());
            gc.drawImage(imagenComida, juego.getComida().getFoodX() * tamanio,
                    juego.getComida().getFoodY() * tamanio, tamanio, tamanio);

        } else if (juego.getComidaBonus() != null) {
            imagenComidaBonus = new Image(getClass().getResource("/pineapple.png").toExternalForm());
            gc.drawImage(imagenComidaBonus, juego.getComidaBonus().getFoodX() * tamanio,
                    juego.getComidaBonus().getFoodY() * tamanio, tamanio, tamanio);
        }
    }

    private void iniciar() {
        animator = new AnimationTimer() {
            private long movimiento = 0;

            @Override
            public void handle(long ahora) {
                if (pausar) {
                    movimiento = ahora;
                    return;
                }
                if (ahora - movimiento >= 150_000_000) {

                    juego.moverSerpiente();

                    juego.verificarPartida();

                    dibujarJuego();

                    puntuacion.setText("Puntuación: " + juego.getPuntaje());

                    movimiento = ahora;

                    if (juego.isGameOver()) {
                        animator.stop();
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
                pausar = !pausar;
            }
        });
        Platform.runLater(() -> canva.requestFocus());
    }

    private void dibujarJuego() {
        dibujarCasillas();
        dibujarSerpiente();
        dibujarComida();
    }

}
