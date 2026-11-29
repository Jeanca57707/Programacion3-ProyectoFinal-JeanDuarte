package model;

public class Segmento {

    int coordX;
    int coordY;

    public Segmento(int coordX, int coordY) {
        this.coordX = coordX;
        this.coordY = coordY;    
    }

    public int getCoordX() {
        return coordX;
    }

    public void setCoordX(int coordX) {
        this.coordX = coordX;
    }

    public int getCoordY() {
        return coordY;
    }

    public void setCoordY(int coordY) {
        this.coordY = coordY;
    }    
}
