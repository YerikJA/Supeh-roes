/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package superheroe;
public class Villano extends Superheroe {
    private String malplan;

    public Villano(String nombre, String poder, String identidadSecreta, double energia , Ataque[] ataques, double vida,
                   String malplan) throws VidaNegativaException, EnergiaNegativaException {
        // Llama al constructor de Superheroe. Le pasamos el Ataque[]
        super(nombre, poder, identidadSecreta, energia, ataques, vida);
        this.malplan = malplan;
    }
    @Override
    public void setEnergia(double energia) throws EnergiaNegativaException{
        if (energia<0) {
            System.out.println("El enemigo se rinde");
            
        }
        super.setEnergia(energia);

    }
    @Override
    public void setVida(double vida) throws VidaNegativaException{
        if (vida<0) {
            System.out.println("Villano derrotado");
            
            
        }
        super.setVida(vida);

    }


    @Override
    public void atacar() {
        int index = random.nextInt(ataques.length);
        Ataque ataqueSeleccionado = ataques[index];
        System.out.println(nombre + " ataca con un plan malvado: " + ataqueSeleccionado.getNombre());
    }

    public void mostrarMalplan() {
        System.out.println("  Plan malvado: " + malplan);
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        mostrarMalplan();
    }
    
    
}
