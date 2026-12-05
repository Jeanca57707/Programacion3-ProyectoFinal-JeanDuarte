package controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.*;

public class GameOverController {

    @FXML
    private Button btnReiniciar, btnMenu;

    @FXML
    private Label lblPuntuacionFinal, lblManzanas, lblPinias, lblUvas;

    @FXML
    private ImageView imgManzana, imgPinia, imgUvas;

    private Juego juego = JuegoController.getJuego();

    private Image imagenComida = new Image(getClass().getResource("/apple.png").toExternalForm());
    private Image imagenComidaBonus = new Image(getClass().getResource("/pineapple.png").toExternalForm());
    private Image imagenComidaMegaBonus = new Image(getClass().getResource("/grapes.png").toExternalForm());

    private LocalDate fecha = LocalDate.now();
    private LocalTime hora = LocalTime.now();
    private DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm");
    String horaFormateada = hora.format(formato);

    @FXML
    private void initialize() {
        guardar();
        lblPuntuacionFinal.setText("Puntuación Final: " + juego.getPuntaje());
        lblManzanas.setText(String.valueOf(juego.getManzanasComidas()));
        lblPinias.setText(String.valueOf(juego.getPiniasComidas()));
        lblUvas.setText(String.valueOf(juego.getUvasComidas()));
        imgManzana.setImage(imagenComida);
        imgPinia.setImage(imagenComidaBonus);
        imgUvas.setImage(imagenComidaMegaBonus);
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
        MenuInicioController.setCrearObs(false);
        btnMenu.getScene().getWindow().hide();
        Ventana.abrir("menuInicio", "Menú Principal", btnMenu.getScene().getWindow());
    }

}
