/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package superheroe;

import java.util.Random;


public class Superheroe extends Personaje {

    protected static final Random random= new Random();
    public Superheroe(String nombre, String poder, String identidadSecreta, double energia, Ataque[] ataques, double vida)
            throws EnergiaNegativaException, VidaNegativaException {
        super(nombre, poder, identidadSecreta, energia, ataques, vida); // Llama al constructor de Personaje
    }
   


   
    @Override
    public void atacar() {
        int index = random.nextInt(ataques.length); // Usar la instancia de Random compartida
        Ataque ataqueSeleccionado = ataques[index];
        System.out.println(nombre + " está atacando con: " + ataqueSeleccionado.getNombre() + " (Daño: " + ataqueSeleccionado.getDanio() + ")");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\n*************");
        System.out.println("Informacion de " + this.getClass().getSimpleName() + ":");
        System.out.println("  Nombre: " + nombre);
        System.out.println("  Poder principal: " + poder);
        System.out.println("  Identidad secreta: " + identidadSecreta);
        mostrarBarraEnergia();
        mostrarBarraVida();
        System.out.println("  Ataques:");
        for (Ataque ataque : ataques) {
            System.out.println("    - " + ataque.getNombre() + " (Daño: " + String.format("%.0f", ataque.getDanio()) + ")");
        }
    }
}