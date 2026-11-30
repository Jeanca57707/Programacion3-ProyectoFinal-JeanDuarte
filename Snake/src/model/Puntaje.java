package model;

public class Puntaje {

    private int puntos;

    public Puntaje() {
        this.puntos = 0;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }   
    public void reiniciarPuntaje(){
        puntos = 0;
    }
}
