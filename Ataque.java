package superheroe;

public class Ataque {
    private String nombre;
    private double danio;

    public Ataque(String nombre, double danio) {
        this.nombre = nombre;
        this.danio = danio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getDanio() {
        return danio;
    }

    @Override
    public String toString() {
        return nombre + " (Daño: " + danio + ")";
    }
    
}
