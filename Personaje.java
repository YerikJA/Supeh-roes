/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package superheroe;

/**
 *
 * @author yerik
 */
public abstract class Personaje {
    protected String nombre;
    protected String poder;
    protected String identidadSecreta;
    protected double energia;
    protected double vida;
    protected Ataque[] ataques;
    protected double maxEnergia; // Atributo para la energía máxima
    protected double maxVida;    // Atributo para la vida máxima

    // Constructor de la clase abstracta
    public Personaje(String nombre, String poder, String identidadSecreta, double energia, Ataque[] ataques, double vida)
            throws EnergiaNegativaException, VidaNegativaException {
        this.nombre = nombre;
        this.poder = poder;
        this.identidadSecreta = identidadSecreta;
        // Validaciones iniciales
        if (energia < 0) throw new EnergiaNegativaException("La energía inicial no puede ser negativa.");
        if (vida <= 0) throw new VidaNegativaException(nombre + " no puede iniciar con vida cero o negativa.");

        this.energia = energia;
        this.vida = vida;
        this.maxEnergia = energia; // Se inicializa con la energía inicial
        this.maxVida = vida;       // Se inicializa con la vida inicial
        this.ataques = new Ataque[ataques.length];
        System.arraycopy(ataques, 0, this.ataques, 0, ataques.length);
    }

    // Métodos abstractos que deben ser implementados por las subclases
    public abstract void atacar();
    public abstract void mostrarInfo();

    // Métodos implementados que son comunes a todos los personajes
    public void agregarAtaque(String nuevoAtaqueNombre) {
        double danioPorDefecto = 20; // Daño predeterminado para nuevos ataques
        Ataque nuevoAtaque = new Ataque(nuevoAtaqueNombre, danioPorDefecto);

        Ataque[] nuevoArray = new Ataque[ataques.length + 1];
        System.arraycopy(ataques, 0, nuevoArray, 0, ataques.length);
        nuevoArray[ataques.length] = nuevoAtaque;
        ataques = nuevoArray;
    }

    public void mostrarBarraEnergia() {
        int longitudBarra = 20;
        int segmentosLlenos = (int) Math.round((double) energia / maxEnergia * longitudBarra);
        String barra = "[";
        for (int i = 0; i < longitudBarra; i++) {
            if (i < segmentosLlenos) {
                barra += "=";
            } else {
                barra += "-";
            }
        }
        barra += "]";
        System.out.printf("  Energía: %.0f/%.0f %s\n", energia, maxEnergia, barra);
    }

    public void mostrarBarraVida() {
        int longitudBarra = 20;
        int segmentosLlenos = (int) Math.round((double) vida / maxVida * longitudBarra);
        String barra = "[";
        for (int i = 0; i < longitudBarra; i++) {
            if (i < segmentosLlenos) {
                barra += "#";
            } else {
                barra += " ";
            }
        }
        barra += "]";
        System.out.printf("  Vida: %.0f/%.0f %s\n", vida, maxVida, barra);
    }

    public void setEnergia(double energia) throws EnergiaNegativaException {
        if (energia < 0) {
            throw new EnergiaNegativaException(nombre + " se ha quedado sin energía!");
        }
        this.energia = energia;
    }

    public void setVida(double vida) throws VidaNegativaException {
        if (vida < 0) {
            throw new VidaNegativaException(nombre + " ha sido derrotado, su vida no puede ser negativa.");
        }
        this.vida = vida;
    }

    public void recibirDanio(double danio) throws VidaNegativaException {
        this.vida -= danio;
        if (this.vida < 0) {
            this.vida = 0; // Aseguramos que la vida no baje de 0
            throw new VidaNegativaException(this.nombre + " ha sido derrotado!");
        }
    }

    public double getVida() {
        return this.vida;
    }
    
    public Ataque[] listaAtaques() {
        return this.ataques;
    }

    // Getters para los atributos comunes (si son necesarios)
    public String getNombre() { return nombre; }
    public String getPoder() { return poder; }
    public String getIdentidadSecreta() { return identidadSecreta; }
    public double getEnergia() { return energia; }
}