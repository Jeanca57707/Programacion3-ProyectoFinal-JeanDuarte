package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import model.*;

public class GameOverController {

    @FXML
    private Button btnReiniciar, btnGuardar, btnMenu;

    @FXML
    private Label lblPuntuacionFinal;

    private Juego juego = JuegoController.getJuego();

    @FXML
    private void initialize() {
        lblPuntuacionFinal.setText("Puntuación Final: " + juego.getPuntaje());
    }

    @FXML
    private void reiniciar() {
        btnReiniciar.getScene().getWindow().hide();
        Ventana.abrir("juego", "Snake Game", btnReiniciar.getScene().getWindow());
    }

    @FXML
    private void guardar() {

    }

    @FXML
    private void menuInicio() {
        btnMenu.getScene().getWindow().hide();
        Ventana.abrir("menuInicio", "Menú Principal", btnMenu.getScene().getWindow());
    }

}
