package model;

public class ComidaBonus extends Comida{

    private int tiempo;

    public ComidaBonus(int x, int y, int tiempo){
        super(x, y, 3);
        this.tiempo = tiempo;
    }

    public int getTiempo(){
        return tiempo;
    }  
}
