package controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import model.*;

public class GameOverController {

    @FXML
    private Button btnReiniciar, btnMenu;

    @FXML
    private Label lblPuntuacionFinal;

    private Juego juego = JuegoController.getJuego();

    private LocalDate fecha = LocalDate.now();
    private LocalTime hora = LocalTime.now();
    private DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm");
    String horaFormateada = hora.format(formato);

    @FXML
    private void initialize() {
        lblPuntuacionFinal.setText("Puntuación Final: " + juego.getPuntaje());
        guardar();
    }

    @FXML
    private void reiniciar() {
        btnReiniciar.getScene().getWindow().hide();
        Ventana.abrir("juego", "Snake Game", btnReiniciar.getScene().getWindow());
    }

    private void guardar() {
        String puntaje = String.valueOf(juego.getPuntaje());
        String aGuardar = fecha + "\t" + horaFormateada + "\t" + MenuInicioController.nombreJugador() + "\t" + puntaje
         + "\t" + MenuInicioController.getDificultad();
        Datos.puntajes().add(aGuardar);
        Archivos.guardar();
    }

    @FXML
    private void menuInicio() {
        btnMenu.getScene().getWindow().hide();
        Ventana.abrir("menuInicio", "Menú Principal", btnMenu.getScene().getWindow());
    }

}
