package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Datos {

    private static final ObservableList<String> PUNTAJES = FXCollections.observableArrayList();

    public static ObservableList<String> puntajes(){
        return PUNTAJES;
    }
    
}
