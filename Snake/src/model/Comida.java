package model;

public abstract class Comida {
    
    private int foodX;
    private int foodY;
    private int puntos;

    public Comida(int foodX, int foodY, int puntos) {
        this.foodX = foodX;
        this.foodY = foodY;
        this.puntos = puntos;
    }

    public int getFoodX() {
        return foodX;
    }

    public void setFoodX(int foodX) {
        this.foodX = foodX;
    }

    public int getFoodY() {
        return foodY;
    }

    public void setFoodY(int foodY) {
        this.foodY = foodY;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}