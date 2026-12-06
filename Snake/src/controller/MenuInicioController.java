package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.ImageView;
import model.Archivos;
import javafx.scene.image.Image;

public class MenuInicioController {

    @FXML
    private Button btnJugar;

    @FXML
    private ComboBox<String> dificultades;

    @FXML
    private ComboBox<String> colorSerpiente;

    @FXML
    private ImageView serpienteIMGV;

    @FXML
    private TextField txtNombre;

    @FXML
    private CheckBox cbObstaculos, cbSinParedes, cbComidaEnvenenada;

    private Image serpienteIMG = new Image(getClass().getResource("/Serpiente.png").toExternalForm());

    private static String dificultad = null;

    private static String colorSkin = null;

    private static String nombre = null;

    private static boolean crearObs;

    private static boolean sinParedes;

    private static  boolean envenenadas;

    private Alert nombreAlert = new Alert(AlertType.ERROR);

    @FXML
    private void initialize() {

        dificultades.getItems().addAll("Normal", "Facil", "Dificil");
        colorSerpiente.getItems().addAll("Verde", "Rojo", "Amarillo", "Naranja", "Morado", "Blanco", "Negro",
                "Blanco y negro");
        dificultades.setPromptText("Dificultad");
        dificultades.getSelectionModel().selectFirst();
        colorSerpiente.setPromptText("Color");
        serpienteIMGV.setImage(serpienteIMG);
        txtNombre.setPromptText("Nombre del jugador");
        Archivos.leerArchivo();
        sinParedes = false;
        crearObs = false;
        envenenadas = false;
    }

    @FXML
    private void jugar() {
        dificultad = dificultades.getSelectionModel().getSelectedItem();
        colorSkin = colorSerpiente.getSelectionModel().getSelectedItem();
        nombre = txtNombre.getText().trim();

        if (nombre == null || nombre.isEmpty()) {
            nombreAlert.setTitle("Snake Game");
            nombreAlert.setHeaderText("Nombre vacío");
            nombreAlert.setContentText("Debe de ingresar un nombre para poder jugar");
            nombreAlert.showAndWait();
            return;
        }
        if (colorSkin == null) {
            colorSerpiente.getSelectionModel().selectFirst();
            colorSkin = colorSerpiente.getSelectionModel().getSelectedItem();
        }
        if (cbObstaculos.isSelected()) {
            crearObs = true;
        }
        if (cbSinParedes.isSelected()) {
            sinParedes = true;
        }
        if(cbComidaEnvenenada.isSelected()){
            envenenadas = true;
        }
        btnJugar.getScene().getWindow().hide();
        Ventana.abrir("juego", "Snake Game", btnJugar.getScene().getWindow());
    }

    public static String getDificultad() {
        return dificultad;
    }

    public static String getColorSkin() {
        return colorSkin;
    }

    public static String nombreJugador() {
        return nombre;
    }

    public static boolean isCrearObs() {
        return crearObs;
    }

    public static boolean isSinParedes() {
        return sinParedes;
    }

    public static boolean isEnvenenada() {
        return envenenadas;
    }
}
