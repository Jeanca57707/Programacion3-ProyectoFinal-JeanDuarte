package model;

public class ComidaBonus extends Comida{

    private int tiempo;

    public ComidaBonus(int x, int y, int tiempo, int puntos){
        super(x, y, puntos);
        this.tiempo = tiempo;
    }

    public int getTiempo(){
        return tiempo;
    }  
}
