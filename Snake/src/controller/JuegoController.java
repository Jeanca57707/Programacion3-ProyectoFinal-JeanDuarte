package controller;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.application.Platform;
import model.*;

public class JuegoController {

    // @FXML
    // private Label puntuacion;

    @FXML
    private Canvas canva;

    private GraphicsContext gc;

    private AnimationTimer animator;

    private Juego juego = new Juego();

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
                    gc.setFill(Color.GREEN);
                } else {
                    gc.setFill(Color.GREENYELLOW);
                }

                gc.fillRect(i * juego.getTablero().getTamanioCasilla(), j * juego.getTablero().getTamanioCasilla(),
                        juego.getTablero().getTamanioCasilla(), juego.getTablero().getTamanioCasilla());
            }
        }
    }

    private void dibujarSerpiente() {

        gc.setFill(Color.DARKBLUE);

        for (Segmento sg : juego.getSerpiente().getSerpiente()) {
            gc.fillRect(sg.getCoordX() * juego.getTablero().getTamanioCasilla(),
                    sg.getCoordY() * juego.getTablero().getTamanioCasilla(),
                    juego.getTablero().getTamanioCasilla(),
                    juego.getTablero().getTamanioCasilla());
        }
    }

    private void dibujarComida() {

        int tamanio = juego.getTablero().getTamanioCasilla();

        if (juego.getComida() != null) {
            gc.setFill(Color.RED);

            gc.fillOval(
                    juego.getComida().getFoodX() * tamanio,
                    juego.getComida().getFoodY() * tamanio,
                    tamanio,
                    tamanio);

        } else if (juego.getComidaBonus() != null) {
            gc.setFill(Color.GOLD);

            gc.fillOval(
                    juego.getComidaBonus().getFoodX() * tamanio,
                    juego.getComidaBonus().getFoodY() * tamanio,
                    tamanio,
                    tamanio);
        }
    }

    private void iniciar(){
        animator = new AnimationTimer() {
            private long movimiento = 0;

            @Override
            public void handle(long ahora){
                if(ahora - movimiento >= 150_000_000){

                    juego.moverSerpiente();

                    juego.verificarPartida();

                    dibujarJuego();

                    movimiento = ahora;

                    if(juego.isGameOver()){
                        animator.stop();
                    }

                }
            }
        };
        animator.start();
    }

    private void movimientos(){

        canva.setFocusTraversable(true);

        canva.setOnKeyPressed(event ->{

            if(event.getCode() == KeyCode.W || event.getCode() == KeyCode.UP){
                juego.moverArriba();
            }
            else if(event.getCode() == KeyCode.S || event.getCode() == KeyCode.DOWN){
                juego.moverAbajo();
            }
            else if(event.getCode() == KeyCode.D || event.getCode() == KeyCode.RIGHT){
                juego.moverDerecha();
            }
            else if(event.getCode() == KeyCode.A || event.getCode() == KeyCode.LEFT){
                juego.moverIzquierda();
            }
        });
        Platform.runLater(() -> canva.requestFocus());
    }

    private void dibujarJuego(){
        dibujarCasillas();
        dibujarSerpiente();
        dibujarComida();
    }

}
