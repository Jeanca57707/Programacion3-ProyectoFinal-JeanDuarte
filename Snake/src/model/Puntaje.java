package model;

public class Puntaje {

    private int puntos;

    public Puntaje() {
        this.puntos = 0;
    }

    public int getPuntos() {
        return puntos;
    }

    public void sumarPuntos(int cantidadNueva){
        puntos += cantidadNueva;     
    }

    public void reiniciarPuntaje(){
        puntos = 0;
    }   
}
