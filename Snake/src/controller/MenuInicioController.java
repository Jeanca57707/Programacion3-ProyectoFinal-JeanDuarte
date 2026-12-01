package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class MenuInicioController {

    @FXML private Label mensaje;

    @FXML private Button btnJugar;

    @FXML private ComboBox<String> dificultades;

    private static String dificultad = null;

    @FXML private void initialize(){

        dificultades.getItems().addAll("Facil", "Normal", "Dificil");
        dificultades.setPromptText("Elija una dificultad");
        mensaje.setText("");
    }

    @FXML private void jugar(){
        dificultad = dificultades.getSelectionModel().getSelectedItem();

        if(dificultad == null){
            mensaje.setText("Elija una dificultad");
            return;
        }
        btnJugar.getScene().getWindow().hide();
        Ventana.abrir("juego", "Snake Game", btnJugar.getScene().getWindow());
    }

    public static String getDificultad(){
        return dificultad;
    } 
}
