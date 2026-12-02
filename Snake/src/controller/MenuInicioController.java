package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import model.Archivos;
import javafx.scene.image.Image;

public class MenuInicioController {

    @FXML private Label mensaje;

    @FXML private Button btnJugar;

    @FXML private ComboBox<String> dificultades;

    @FXML private ComboBox<String> colorSerpiente;

    @FXML private ImageView serpienteIMGV;

    @FXML private TextField txtNombre;

    private Image serpienteIMG = new Image(getClass().getResource("/Serpiente.png").toExternalForm());

    private static String dificultad = null;

    private static String colorSkin = null;

    private static String nombre = null;

    @FXML private void initialize(){

        dificultades.getItems().addAll("Normal", "Facil", "Dificil");
        colorSerpiente.getItems().addAll("Verde", "Rojo", "Amarillo", "Naranja", "Morado", "Blanco", "Negro"
            ,"Blanco y negro");
        dificultades.setPromptText("Dificultad");
        dificultades.getSelectionModel().selectFirst();
        colorSerpiente.setPromptText("Color");
        mensaje.setText("");
        serpienteIMGV.setImage(serpienteIMG);
        txtNombre.setPromptText("Nombre del jugador");
        Archivos.leerArchivo();
    }

    @FXML private void jugar(){
        dificultad = dificultades.getSelectionModel().getSelectedItem();
        colorSkin = colorSerpiente.getSelectionModel().getSelectedItem();
        nombre = txtNombre.getText().trim();

        if(dificultad == null){
            mensaje.setText("Elija una dificultad");
            return;
        }
        if(nombre == null || nombre.isEmpty()){
            mensaje.setText("Escriba su nombre para jugar");
            return;
        }
        if(colorSkin == null){
            colorSerpiente.getSelectionModel().selectFirst();
            colorSkin = colorSerpiente.getSelectionModel().getSelectedItem();
        }
        btnJugar.getScene().getWindow().hide();
        Ventana.abrir("juego", "Snake Game", btnJugar.getScene().getWindow());
    }

    public static String getDificultad(){
        return dificultad;
    } 

    public static String getColorSkin(){
        return colorSkin;
    }
    public static String nombreJugador(){
        return nombre;
    } 
}
