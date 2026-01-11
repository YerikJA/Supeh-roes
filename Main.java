package superheroe;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String HEROES_FILE = "resources/heroes.txt"; 
private static final String VILLANOS_FILE = "resources/villanos.txt";
private static final String ANTIHEROES_FILE = "resources/antiheroes.txt";
private static final String LOG_COMBATE_FILE = "resources/log_combate.txt";
    public static void main(String[] args) { 
        // Imprime el directorio de trabajo actual
    String currentDirectory = new java.io.File(".").getAbsolutePath();
    System.out.println("Directorio de trabajo actual (CWD): " + currentDirectory);

    // Imprime la ruta absoluta que el programa intenta usar para heroes.txt
    String heroesFilePath = new java.io.File(HEROES_FILE).getAbsolutePath();
    System.out.println("Ruta absoluta intentada para heroes.txt: " + heroesFilePath);

    // Agrega una verificación de existencia
    java.io.File heroesFile = new java.io.File(HEROES_FILE);
    if (!heroesFile.exists()) {
        System.err.println("¡ERROR! El archivo heroes.txt NO existe en la ruta esperada: " + heroesFile.getAbsolutePath());
    } else {
        System.out.println("DEBUG: heroes.txt SÍ existe en: " + heroesFile.getAbsolutePath());
    }

    Scanner scanner = new Scanner(System.in);
        

        try {
            // Cargar personajes desde archivos
            List<Superheroe> heroes = cargarSuperheroes(HEROES_FILE);
            List<Villano> villanos = cargarVillanos(VILLANOS_FILE);
            List<Antiheroe> antiheroes = cargarAntiheroes(ANTIHEROES_FILE);

            if (heroes.isEmpty() || villanos.isEmpty() || antiheroes.isEmpty()) {
                System.out.println("No se pudieron cargar todos los personajes. Asegúrate de que los archivos existan y contengan datos válidos.");
                return;
            }

            int seleccionHeroe1 = 0;

            System.out.println("******");
            System.out.println("Lista de heroes disponibles para la lucha:");
            System.out.println("******");
            for (int i = 0; i < heroes.size(); i++) {
                System.out.println((i + 1) + ". " + heroes.get(i).nombre);
            }

            while (seleccionHeroe1 < 1 || seleccionHeroe1 > heroes.size()) {
                System.out.print("\nSeleccione el primer heroe para el enfrentamiento (1-" + heroes.size() + "): ");
                try {
                    seleccionHeroe1 = scanner.nextInt();
                    if (seleccionHeroe1 >= 1 && seleccionHeroe1 <= heroes.size()) {
                        heroes.get(seleccionHeroe1 - 1).mostrarInfo();
                    } else {
                        System.out.println("Seleccion invalida, por favor elija un numero entre 1 y " + heroes.size() + ".");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada invalida. Por favor, ingrese un numero.");
                    scanner.next(); // Limpiar el buffer del scanner
                }
            }

            Superheroe heroeSeleccionado1 = heroes.get(seleccionHeroe1 - 1);

            System.out.println("\n******");
            System.out.println("Lista de villanos disponibles para enfrentar:");
            System.out.println("******");
            for (int i = 0; i < villanos.size(); i++) {
                System.out.println((i + 1) + ". " + villanos.get(i).nombre);
            }

            int seleccionVillano = 0;
            while (seleccionVillano < 1 || seleccionVillano > villanos.size()) {
                System.out.print("\nSeleccione al villano a enfrentar (1-" + villanos.size() + "): ");
                try {
                    seleccionVillano = scanner.nextInt();
                    if (seleccionVillano >= 1 && seleccionVillano <= villanos.size()) {
                        villanos.get(seleccionVillano - 1).mostrarInfo();
                    } else {
                        System.out.println("Seleccion invalida, por favor elija un numero entre 1 y " + villanos.size() + ".");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada invalida. Por favor, ingrese un numero.");
                    scanner.next(); // Limpiar el buffer del scanner
                }
            }

            Villano villanoSeleccionado = villanos.get(seleccionVillano - 1);

            System.out.println("\n******");
            System.out.println("Lista de antiheroes disponibles para enfrentar:");
            System.out.println("******");
            for (int i = 0; i < antiheroes.size(); i++) {
                System.out.println((i + 1) + ". " + antiheroes.get(i).nombre);
            }

            int seleccionAntiheroe = 0;
            while (seleccionAntiheroe < 1 || seleccionAntiheroe > antiheroes.size()) {
                System.out.print("\nSeleccione un Antiheroe a enfrentar (1-" + antiheroes.size() + "): ");
                try {
                    seleccionAntiheroe = scanner.nextInt();
                    scanner.nextLine(); // Consumir el salto de línea pendiente

                    if (seleccionAntiheroe >= 1 && seleccionAntiheroe <= antiheroes.size()) {
                        antiheroes.get(seleccionAntiheroe - 1).mostrarInfo();
                    } else {
                        System.out.println("Seleccion invalida, por favor elija un numero entre 1 y " + antiheroes.size() + ".");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada invalida. Por favor, ingrese un numero.");
                    scanner.next(); // Limpiar el buffer del scanner
                }
            }

            Antiheroe antiheroeSeleccionado = antiheroes.get(seleccionAntiheroe - 1);

            if (antiheroeSeleccionado.humor) {
                System.out.println(antiheroeSeleccionado.nombre + " esta de buen humor y se alia con el heroe: " + heroeSeleccionado1.nombre);
                System.out.println();
                System.out.println("\n******");
                System.out.println("¡El enfrentamiento comienza!");
                System.out.println(heroeSeleccionado1.nombre + " y " + antiheroeSeleccionado.nombre + " vs " + villanoSeleccionado.nombre);
                System.out.println("******");

                logCombate("Combate entre: " + heroeSeleccionado1.nombre + " (Aliado: " + antiheroeSeleccionado.nombre + ") vs " + villanoSeleccionado.nombre);

                System.out.println("\n--- Estado Inicial ---");
                System.out.println(heroeSeleccionado1.nombre + ":");
                heroeSeleccionado1.mostrarBarraVida();
                System.out.println(villanoSeleccionado.nombre + ":");
                villanoSeleccionado.mostrarBarraVida();
                System.out.println("----------------------");

                System.out.print("¿Desea agregar un nuevo ataque para " + heroeSeleccionado1.nombre + "? (s/n): ");
                String respuesta = scanner.nextLine();

                while (respuesta.equalsIgnoreCase("s")) {
                    System.out.print("Ingrese el nombre del nuevo ataque: ");
                    String nuevoAtaque = scanner.nextLine();
                    heroeSeleccionado1.agregarAtaque(nuevoAtaque);
                    System.out.println("\nNuevo ataque agregado a " + heroeSeleccionado1.nombre + ":");
                    heroeSeleccionado1.mostrarInfo();
                    System.out.print("¿Desea agregar otro ataque? (s/n): ");
                    respuesta = scanner.nextLine();
                }

                System.out.println("\n¡Es hora del ataque!");
                int turno = 1;
                do {
                    logCombate("\nTurno " + turno + ":");
                    System.out.println("\n--- Turno " + turno + " ---");
                    System.out.println("\nTurno del héroe");
                    System.out.println(heroeSeleccionado1.getNombre() + ":"); // Usar getter
                    heroeSeleccionado1.mostrarBarraVida();
                    System.out.println("Elija su ataque: ");

                    Ataque[] ataquesDisponibles = heroeSeleccionado1.listaAtaques();
                    for (int i = 0; i < ataquesDisponibles.length; i++) {
                        System.out.println((i + 1) + ". " + ataquesDisponibles[i].getNombre() + " (Daño: " + String.format("%.0f", ataquesDisponibles[i].getDanio()) + ")");
                    }

                    System.out.print("Seleccione el número de ataque: ");
                    int seleccionAtaque = scanner.nextInt();
                    scanner.nextLine(); // Consumir el salto de línea

                    if (seleccionAtaque >= 1 && seleccionAtaque <= ataquesDisponibles.length) {
                        Ataque ataqueElegido = ataquesDisponibles[seleccionAtaque - 1];
                        System.out.println(heroeSeleccionado1.getNombre() + " ataca con " + ataqueElegido.getNombre() + " causando " + String.format("%.0f", ataqueElegido.getDanio()) + " de daño.");
                        logCombate(heroeSeleccionado1.getNombre() + " ataca con " + ataqueElegido.getNombre() + " causando " + ataqueElegido.getDanio() + " de daño a " + villanoSeleccionado.getNombre() + ".");

                        try {
                             villanoSeleccionado.recibirDanio(ataqueElegido.getDanio());
                        } catch (VidaNegativaException e) {
                            System.out.println(e.getMessage());
                            logCombate(e.getMessage());
                            villanoSeleccionado.setVida(0); // Asegurar que la vida no sea negativa
                        }

                        System.out.println(villanoSeleccionado.getNombre() + ":");
                        villanoSeleccionado.mostrarBarraVida();
                        logCombate(villanoSeleccionado.getNombre() + " vida restante: " + villanoSeleccionado.getVida());
                    } else {
                        System.out.println("Selección de ataque inválida. Intente de nuevo.");
                    }

                    if (villanoSeleccionado.getVida() <= 0) {
                        break; // El villano ha sido derrotado, termina el combate
                    }

                    System.out.println("\nTurno del villano");
                    villanoSeleccionado.atacar();
                    Ataque ataqueVillanoElegido = villanoSeleccionado.listaAtaques()[Superheroe.random.nextInt(villanoSeleccionado.listaAtaques().length)];
                    System.out.println(villanoSeleccionado.getNombre() + " causa " + String.format("%.0f", ataqueVillanoElegido.getDanio()) + " de daño.");

                    try {
                        heroeSeleccionado1.recibirDanio(ataqueVillanoElegido.getDanio());
                    } catch (VidaNegativaException e) {
                        System.out.println(e.getMessage());
                        logCombate(e.getMessage());
                        heroeSeleccionado1.setVida(0); // Asegurar que la vida no sea negativa
                    }

                    System.out.println(heroeSeleccionado1.getNombre() + ":");
                    heroeSeleccionado1.mostrarBarraVida();
                    logCombate(villanoSeleccionado.getNombre() + " ataca con " + ataqueVillanoElegido.getDanio() + " de daño a " + heroeSeleccionado1.getNombre() + ".");
                    logCombate(heroeSeleccionado1.getNombre() + " vida restante: " + heroeSeleccionado1.getVida());

                    if (heroeSeleccionado1.getVida() <= 0) {
                        break; // El héroe ha sido derrotado, termina el combate
                    }

                    turno++;
                } while (true); // El bucle se romperá con 'break' cuando alguien sea derrotado

                System.out.println("\n**************");
                System.out.println("Fin del enfrentamiento.");
                System.out.println("**************");

                if (heroeSeleccionado1.getVida() <= 0) {
                    System.out.println(heroeSeleccionado1.getNombre() + " ha sido derrotado. ¡" + villanoSeleccionado.getNombre() + " ha ganado!");
                    logCombate("Resultado: " + heroeSeleccionado1.getNombre() + " ha sido derrotado. " + villanoSeleccionado.getNombre() + " ha ganado!");
                } else {
                    System.out.println(villanoSeleccionado.getNombre() + " ha sido derrotado. ¡" + heroeSeleccionado1.getNombre() + " ha ganado!");
                    logCombate("Resultado: " + villanoSeleccionado.getNombre() + " ha sido derrotado. " + heroeSeleccionado1.getNombre() + " ha ganado!");
                }

            } else { // Antiheroe de mal humor: se alía con el villano
                System.out.println(antiheroeSeleccionado.getNombre() + " esta de mal humor y se alia con el villano: " + villanoSeleccionado.getNombre());
                System.out.println();
                System.out.println("\n******");
                System.out.println("¡El enfrentamiento comienza!");
                System.out.println(heroeSeleccionado1.getNombre() + " vs " + villanoSeleccionado.getNombre() + " y " + antiheroeSeleccionado.getNombre());
                System.out.println("******");

                logCombate("Combate entre: " + heroeSeleccionado1.getNombre() + " vs " + villanoSeleccionado.getNombre() + " (Aliado: " + antiheroeSeleccionado.getNombre() + ")");

                System.out.println("\n--- Estado Inicial ---");
                System.out.println(heroeSeleccionado1.getNombre() + ":");
                heroeSeleccionado1.mostrarBarraVida();
                System.out.println(villanoSeleccionado.getNombre() + ":");
                villanoSeleccionado.mostrarBarraVida();
                System.out.println(antiheroeSeleccionado.getNombre() + ":");
                antiheroeSeleccionado.mostrarBarraVida();
                System.out.println("----------------------");

                System.out.print("¿Desea agregar un nuevo ataque para " + heroeSeleccionado1.nombre + "? (s/n): ");
                String respuesta = scanner.nextLine();

                while (respuesta.equalsIgnoreCase("s")) {
                    System.out.print("Ingrese el nombre del nuevo ataque: ");
                    String nuevoAtaque = scanner.nextLine();
                    heroeSeleccionado1.agregarAtaque(nuevoAtaque);
                    System.out.println("\nNuevo ataque agregado a " + heroeSeleccionado1.nombre + ":");
                    heroeSeleccionado1.mostrarInfo();
                    System.out.print("¿Desea agregar otro ataque? (s/n): ");
                    respuesta = scanner.nextLine();
                }

                System.out.println("\n¡Es hora del ataque!");
                int turnoEnemigo = 1;
                do {
                    logCombate("\nTurno " + turnoEnemigo + ":");
                    System.out.println("\n--- Turno " + turnoEnemigo + " ---");
                    System.out.println("\nTurno del héroe");
                    System.out.println(heroeSeleccionado1.getNombre() + ":");
                    heroeSeleccionado1.mostrarBarraVida();
                    System.out.println("Elija su ataque: ");
                    Ataque[] ataquesDisponibles = heroeSeleccionado1.listaAtaques();
                    for (int i = 0; i < ataquesDisponibles.length; i++) {
                        System.out.println((i + 1) + ". " + ataquesDisponibles[i].getNombre() + " (Daño: " + String.format("%.0f", ataquesDisponibles[i].getDanio()) + ")");
                    }

                    System.out.print("Seleccione el número de ataque: ");
                    int seleccionAtaque = scanner.nextInt();
                    scanner.nextLine(); // Consumir el salto de línea

                    if (seleccionAtaque >= 1 && seleccionAtaque <= ataquesDisponibles.length) {
                        Ataque ataqueElegido = ataquesDisponibles[seleccionAtaque - 1];
                        System.out.println(heroeSeleccionado1.getNombre() + " ataca con " + ataqueElegido.getNombre() + " causando " + String.format("%.0f", ataqueElegido.getDanio()) + " de daño.");
                        logCombate(heroeSeleccionado1.getNombre() + " ataca con " + ataqueElegido.getNombre() + " causando " + ataqueElegido.getDanio() + " de daño a " + villanoSeleccionado.getNombre() + ".");

                        // Decide a quién ataca: villano o antiheroe (aleatoriamente o según alguna lógica)
                        Personaje objetivoDelHeroe = (Superheroe.random.nextBoolean() && villanoSeleccionado.getVida() > 0) ? villanoSeleccionado : antiheroeSeleccionado;
                        if (objetivoDelHeroe.getVida() <= 0) { // Si el objetivo elegido ya está muerto, ataca al otro
                            objetivoDelHeroe = (objetivoDelHeroe == villanoSeleccionado && antiheroeSeleccionado.getVida() > 0) ? antiheroeSeleccionado : villanoSeleccionado;
                        }

                        if (objetivoDelHeroe.getVida() > 0) { // Solo ataca si hay un objetivo válido
                            try {
                                objetivoDelHeroe.recibirDanio(ataqueElegido.getDanio());
                            } catch (VidaNegativaException e) {
                                System.out.println(e.getMessage());
                                logCombate(e.getMessage());
                                objetivoDelHeroe.setVida(0);
                            }
                            System.out.println(objetivoDelHeroe.getNombre() + ":");
                            objetivoDelHeroe.mostrarBarraVida();
                            logCombate(objetivoDelHeroe.getNombre() + " vida restante: " + objetivoDelHeroe.getVida());
                        } else {
                            System.out.println("No hay objetivos válidos para atacar.");
                            logCombate("Héroe intentó atacar sin objetivo válido.");
                        }

                    } else {
                        System.out.println("Selección de ataque inválida. Intente de nuevo.");
                    }

                    // Verificar si ambos enemigos han sido derrotados
                    if (villanoSeleccionado.getVida() <= 0 && antiheroeSeleccionado.getVida() <= 0) {
                        break;
                    }

                    System.out.println("\nTurno del villano y antiheroe");
                    double danioTotalEnemigoTurno = 0;

                    if (villanoSeleccionado.getVida() > 0) { // Solo ataca si tiene vida
                        villanoSeleccionado.atacar();
                        Ataque ataqueVillanoElegido = villanoSeleccionado.listaAtaques()[Superheroe.random.nextInt(villanoSeleccionado.listaAtaques().length)];
                        System.out.println(villanoSeleccionado.getNombre() + " causa " + String.format("%.0f", ataqueVillanoElegido.getDanio()) + " de daño.");
                        danioTotalEnemigoTurno += ataqueVillanoElegido.getDanio();
                        logCombate(villanoSeleccionado.getNombre() + " ataca a " + heroeSeleccionado1.getNombre() + " con " + ataqueVillanoElegido.getDanio() + " de daño.");
                    }

                    if (antiheroeSeleccionado.getVida() > 0) { // Solo ataca si tiene vida
                        antiheroeSeleccionado.atacar();
                        Ataque ataqueAntiheroeElegido = antiheroeSeleccionado.listaAtaques()[Superheroe.random.nextInt(antiheroeSeleccionado.listaAtaques().length)];
                        System.out.println(antiheroeSeleccionado.getNombre() + " causa " + String.format("%.0f", ataqueAntiheroeElegido.getDanio()) + " de daño.");
                        danioTotalEnemigoTurno += ataqueAntiheroeElegido.getDanio();
                        logCombate(antiheroeSeleccionado.getNombre() + " ataca a " + heroeSeleccionado1.getNombre() + " con " + ataqueAntiheroeElegido.getDanio() + " de daño.");
                    }

                    // Si ambos enemigos ya están muertos o no hay daño a aplicar
                    if (danioTotalEnemigoTurno > 0) {
                        try {
                            heroeSeleccionado1.recibirDanio(danioTotalEnemigoTurno);
                        } catch (VidaNegativaException e) {
                            System.out.println(e.getMessage());
                            logCombate(e.getMessage());
                            heroeSeleccionado1.setVida(0);
                        }
                    } else {
                        System.out.println("Los enemigos no pudieron atacar.");
                        logCombate("Enemigos no atacaron (vida <= 0).");
                    }

                    System.out.println(heroeSeleccionado1.getNombre() + ":");
                    heroeSeleccionado1.mostrarBarraVida();
                    logCombate(heroeSeleccionado1.getNombre() + " vida restante: " + heroeSeleccionado1.getVida());

                    if (heroeSeleccionado1.getVida() <= 0) {
                        break;
                    }
                    turnoEnemigo++;
                } while (villanoSeleccionado.getVida() > 0 || antiheroeSeleccionado.getVida() > 0); // El bucle continúa mientras haya al menos un enemigo en pie

                System.out.println("\n**************");
                System.out.println("Fin del enfrentamiento.");
                System.out.println("**************");

                if (heroeSeleccionado1.getVida() <= 0) {
                    System.out.println(heroeSeleccionado1.getNombre() + " ha sido derrotado. ¡El equipo enemigo ha ganado!");
                    logCombate("Resultado: " + heroeSeleccionado1.getNombre() + " ha sido derrotado. El equipo enemigo ha ganado!");
                } else {
                    // Si el héroe no ha sido derrotado, significa que el equipo enemigo sí
                    System.out.println("¡El equipo enemigo ha sido derrotado! " + heroeSeleccionado1.getNombre() + " ha ganado!");
                    logCombate("Resultado: El equipo enemigo ha sido derrotado. " + heroeSeleccionado1.getNombre() + " ha ganado!");
                }
            }

        } catch (VidaNegativaException | EnergiaNegativaException e) {
            System.out.println("Error en el juego: " + e.getMessage());
            logCombate("Error en el juego: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, usa solo números.");
            logCombate("Error de entrada: Entrada inválida. Usa solo números.");
        } catch (IOException e) {
            System.out.println("Error de I/O al leer o escribir archivos: " + e.getMessage());
            logCombate("Error de I/O: " + e.getMessage());
        } catch (Exception e) { // Captura cualquier otra excepción inesperada
            System.out.println("Error inesperado: " + e.getMessage());
            logCombate("Error inesperado: " + e.getMessage());
            e.printStackTrace(); // Imprime la traza de la pila para depuración
        } finally {
            if (scanner != null) {
                scanner.close(); // Asegura que el scanner se cierre
            }
        }
    } // <--- FIN DEL MÉTODO MAIN. ¡Esta llave debe estar aquí!

    // Los siguientes métodos deben estar FUERA del método main, pero DENTRO de la clase Main.
    // Asegúrate de que no haya una llave extra aquí que los cierre.
    private static List<Superheroe> cargarSuperheroes(String filename) throws IOException, EnergiaNegativaException, VidaNegativaException {
        List<Superheroe> heroes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) { // nombre, poder, identidad, energia, vida, ataques
                    String nombre = parts[0].trim();
                    String poder = parts[1].trim();
                    String identidadSecreta = parts[2].trim();
                    double energia = Double.parseDouble(parts[3].trim());
                    double vida = Double.parseDouble(parts[4].trim());

                    String[] ataquesStr = parts[5].split(";");
                    List<Ataque> ataquesList = new ArrayList<>();
                    for (String s : ataquesStr) {
                        String[] ataqueParts = s.split(":");
                        if (ataqueParts.length == 2) {
                            String nombreAtaque = ataqueParts[0].trim();
                            double danioAtaque = Double.parseDouble(ataqueParts[1].trim());
                            ataquesList.add(new Ataque(nombreAtaque, danioAtaque));
                        } else {
                            System.err.println("Advertencia: Formato de ataque incorrecto en la línea: " + line + ". Ataque: " + s);
                        }
                    }
                    heroes.add(new Superheroe(nombre, poder, identidadSecreta, energia, ataquesList.toArray(new Ataque[0]), vida));
                } else {
                    System.err.println("Error de formato en línea de heroes.txt: " + line + ". Se esperaba al menos 6 campos.");
                }
            }
        }
        return heroes;
    }

    private static List<Villano> cargarVillanos(String filename) throws IOException, EnergiaNegativaException, VidaNegativaException {
        List<Villano> villanos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                
                if (parts.length >= 7) {
                    String nombre = parts[0].trim();
                    String poder = parts[1].trim();
                    String identidadSecreta = parts[2].trim();
                    double energia = Double.parseDouble(parts[3].trim());
                    double vida = Double.parseDouble(parts[4].trim());
                    String malplan = parts[6].trim(); // malplan es el último campo

                    String[] ataquesStr = parts[5].split(";");
                    List<Ataque> ataquesList = new ArrayList<>();
                    for (String s : ataquesStr) {
                        String[] ataqueParts = s.split(":");
                        if (ataqueParts.length == 2) {
                            String nombreAtaque = ataqueParts[0].trim();
                            double danioAtaque = Double.parseDouble(ataqueParts[1].trim());
                            ataquesList.add(new Ataque(nombreAtaque, danioAtaque));
                        } else {
                            System.err.println("Advertencia: Formato de ataque incorrecto en la línea: " + line + ". Ataque: " + s);
                        }
                    }
                    // Constructor de Villano: nombre, poder, identidadSecreta, energia , Ataque[] ataques, double vida, String malplan
                    villanos.add(new Villano(nombre, poder, identidadSecreta, energia, ataquesList.toArray(new Ataque[0]), vida, malplan));
                } else {
                    System.err.println("Error de formato en línea de villanos.txt: " + line + ". Se esperaba al menos 7 campos.");
                }
            }
        }
        return villanos;
    }

    private static List<Antiheroe> cargarAntiheroes(String filename) throws IOException, EnergiaNegativaException, VidaNegativaException {
        List<Antiheroe> antiheroes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                // El archivo antiheroes.txt tiene 7 campos: nombre, poder, identidad, energia, vida, ataques, humor
                if (parts.length >= 7) {
                    String nombre = parts[0].trim();
                    String poder = parts[1].trim();
                    String identidadSecreta = parts[2].trim();
                    double energia = Double.parseDouble(parts[3].trim());
                    double vida = Double.parseDouble(parts[4].trim());
                    boolean humor = Boolean.parseBoolean(parts[6].trim()); // humor es el último campo

                    String[] ataquesStr = parts[5].split(";");
                    List<Ataque> ataquesList = new ArrayList<>();
                    for (String s : ataquesStr) {
                        String[] ataqueParts = s.split(":");
                        if (ataqueParts.length == 2) {
                            String nombreAtaque = ataqueParts[0].trim();
                            double danioAtaque = Double.parseDouble(ataqueParts[1].trim());
                            ataquesList.add(new Ataque(nombreAtaque, danioAtaque));
                        } else {
                            System.err.println("Advertencia: Formato de ataque incorrecto en la línea: " + line + ". Ataque: " + s);
                        }
                    }
                    // Constructor de Antiheroe: nombre, poder, identidadSecreta, double energia, Ataque[] ataques, double vida, boolean humor
                    antiheroes.add(new Antiheroe(nombre, poder, identidadSecreta, energia, ataquesList.toArray(new Ataque[0]), vida, humor));
                } else {
                    System.err.println("Error de formato en línea de antiheroes.txt: " + line + ". Se esperaba al menos 7 campos.");
                }
            }
        }
        return antiheroes;
    }

    private static void logCombate(String mensaje) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_COMBATE_FILE, true))) {
            bw.write(new java.util.Date() + ": " + mensaje);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error al escribir en el log de combate: " + e.getMessage());
        }
    }
} 