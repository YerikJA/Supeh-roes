/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package superheroe;

public class Antiheroe extends Superheroe {
    public boolean humor;

    
    public Antiheroe(String nombre, String poder, String identidadSecreta, double energia, Ataque[] ataques, double vida, boolean humor)
                   throws EnergiaNegativaException, VidaNegativaException {
        super(nombre, poder, identidadSecreta, energia, ataques, vida);
        this.humor = humor;
    }

    @Override
    public void atacar() {
        int index = random.nextInt(ataques.length); // Usar la instancia de Random compartida de Superheroe
        Ataque ataqueSeleccionado = ataques[index];
        System.out.println(nombre + " ataca de forma poco ortodoxa con: " + ataqueSeleccionado.getNombre());
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("  Humor: " + (humor ? "Buen humor (Se alía con héroes)" : "Mal humor (Se alía con villanos)"));
        
    }
}
