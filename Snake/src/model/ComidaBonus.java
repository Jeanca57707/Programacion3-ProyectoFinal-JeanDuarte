package model;

public class ComidaBonus extends Comida{

    private double tiempo;

    public ComidaBonus(int x, int y, double tiempo, int puntos){
        super(x, y, puntos);
        this.tiempo = tiempo;
    }

    public double getTiempo(){
        return tiempo;
    }  
}
