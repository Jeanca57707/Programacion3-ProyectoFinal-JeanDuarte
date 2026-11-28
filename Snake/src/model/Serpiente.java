package model;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.effect.Light.Point;

public class Serpiente {

    private List<Segmento> serpiente = new ArrayList<>();
    
    public Serpiente(List<Segmento> serpiente) {
        this.serpiente = serpiente;
    }

    public List<Segmento> getSerpiente() {
        return serpiente;
    }

    public void setSerpiente(List<Segmento> serpiente) {
        this.serpiente = serpiente;
    }

    public Segmento cabezaSerpiente() {
        return serpiente.getFirst();
    }

    public int cabezaGetX(){
        return cabezaSerpiente().getCoordX();
    }

    public int cabezaGetY(){
        return cabezaSerpiente().getCoordY();
    }
}