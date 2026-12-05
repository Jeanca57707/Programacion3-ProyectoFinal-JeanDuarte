package controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class Ventana {

    private Ventana(){
    }

    public static void abrir(String ruta, String titulo, Window window){
        try {
            FXMLLoader loader = new FXMLLoader(Ventana.class.getResource("/view/" + ruta.trim() + ".fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(Ventana.class.getResource("/css/estilos.css").toExternalForm());
            Stage stage = new Stage();
            stage.setTitle(titulo.trim());
            stage.initOwner(window);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();  
        }
    }
    
}
