import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BATALLA DIGIMON ===");
        System.out.print("Nombre del entrenador 1: ");
        String nombre1 = scanner.nextLine();
        System.out.print("Nombre del entrenador 2: ");
        String nombre2 = scanner.nextLine();

        Entrenador entrenador1 = new Entrenador(nombre1);
        Entrenador entrenador2 = new Entrenador(nombre2);

        System.out.println("\nSeleccion de equipo de " + entrenador1.getNombre());
        registrarEquipo(scanner, entrenador1, crearCatalogo());

        System.out.println("\nSeleccion de equipo de " + entrenador2.getNombre());
        registrarEquipo(scanner, entrenador2, crearCatalogo());

        Batalla batalla = new Batalla(entrenador1, entrenador2);

        for (int ronda = 1; ronda <= 4; ronda = ronda + 1) {
           
            System.out.println("RONDA " + ronda);
        
            Digimon digimon1 = elegirDigimon(scanner, entrenador1);
            boolean usarHabilidad1 = preguntarAccion(scanner, entrenador1, digimon1);

            Digimon digimon2 = elegirDigimon(scanner, entrenador2);
            boolean usarHabilidad2 = preguntarAccion(scanner, entrenador2, digimon2);

            batalla.jugarRonda(digimon1, usarHabilidad1, digimon2, usarHabilidad2);
            mostrarResultadoRonda(batalla, entrenador1, entrenador2,
                    digimon1, usarHabilidad1, digimon2, usarHabilidad2);
        }

        mostrarResultadoFinal(entrenador1, entrenador2);
        scanner.close();
    }

    private static Digimon[] crearCatalogo() {
        Digimon[] catalogo = new Digimon[8];

        catalogo[0] = new Digimon("Agumon", "Fuego", 70, 35,
                new Digievolucion("Adult", "ATAQUE", 15, 30));
        catalogo[1] = new Digimon("Gabumon", "Agua", 65, 40,
                new Digievolucion("Mega", "DEFENSA", 20, 35));
        catalogo[2] = new Digimon("Palmon", "Planta", 60, 45,
                new Digievolucion("Ultimate", "DANIO_RIVAL", 10, 40));
        catalogo[3] = new Digimon("Tentomon", "Electrico", 68, 38,
                new Digievolucion("Adult", "ATAQUE", 15, 25));
        catalogo[4] = new Digimon("Guilmon", "Fuego", 72, 32,
                new Digievolucion("Ultimate", "DANIO_RIVAL", 10, 30));
        catalogo[5] = new Digimon("Gomamon", "Agua", 62, 47,
                new Digievolucion("Adult", "ATAQUE", 15, 35));
        catalogo[6] = new Digimon("Floramon", "Planta", 58, 50,
                new Digievolucion("Mega", "DEFENSA", 20, 30));
        catalogo[7] = new Digimon("Veemon", "Electrico", 69, 36,
                new Digievolucion("Ultimate", "DANIO_RIVAL", 10, 25));

        return catalogo;
    }

    private static void registrarEquipo(Scanner scanner, Entrenador entrenador,
                                         Digimon[] catalogo) {
        for (int seleccion = 1; seleccion <= 4; seleccion = seleccion + 1) {
            boolean agregado = false;

            while (!agregado) {
                System.out.println("\nElige el Digimon " + seleccion + " de 4:");
                mostrarCatalogo(catalogo);
                int opcion = leerEnteroEnRango(scanner, 1, catalogo.length) - 1;
                agregado = entrenador.agregarDigimon(catalogo[opcion]);

                if (!agregado) {
                    System.out.println("Ese Digimon ya pertenece al equipo. Elige otro.");
                }
            }
        }
    }

    private static void mostrarCatalogo(Digimon[] catalogo) {
        for (int i = 0; i < catalogo.length; i = i + 1) {
            Digimon digimon = catalogo[i];
            Digievolucion habilidad = digimon.getDigievolucion();
            System.out.println((i + 1) + ". " + digimon.getNombre()
                    + " | Tipo: " + digimon.getTipo()
                    + " | Ataque: " + digimon.getAtaque()
                    + " | Defensa: " + digimon.getDefensa()
                    + " | Habilidad: " + habilidad.getNombre()
                    + " (" + habilidad.getTipoEfecto() + " +" + habilidad.getValor()
                    + ", " + habilidad.getProbabilidad() + "%)");
        }
    }

    private static Digimon elegirDigimon(Scanner scanner, Entrenador entrenador) {
        boolean eleccionValida = false;
        Digimon elegido = null;

        while (!eleccionValida) {
            System.out.println("\n" + entrenador.getNombre() + ", elige un Digimon disponible:");
            mostrarEquipo(entrenador);
            int posicion = leerEnteroEnRango(scanner, 1,
                    entrenador.getCantidadDigimon()) - 1;

            if (entrenador.estaDisponible(posicion)) {
                elegido = entrenador.usarDigimon(posicion);
                eleccionValida = true;
            } else {
                System.out.println("Ese Digimon ya fue utilizado. Elige otro.");
            }
        }

        return elegido;
    }

    private static void mostrarEquipo(Entrenador entrenador) {
        for (int i = 0; i < entrenador.getCantidadDigimon(); i = i + 1) {
            Digimon digimon = entrenador.getDigimon(i);
            String estado;

            if (entrenador.estaDisponible(i)) {
                estado = "DISPONIBLE";
            } else {
                estado = "USADO";
            }

            System.out.println((i + 1) + ". " + digimon.getNombre()
                    + " - " + digimon.getTipo() + " - " + estado);
        }
    }

    private static boolean preguntarAccion(Scanner scanner, Entrenador entrenador,
                                            Digimon digimon) {
        System.out.println("\n" + entrenador.getNombre() + " usara a " + digimon.getNombre());
        System.out.println("1. Atacar");
        System.out.println("2. Usar digievolucion " + digimon.getDigievolucion().getNombre());
        int opcion = leerEnteroEnRango(scanner, 1, 2);
        return opcion == 2;
    }

    private static int leerEnteroEnRango(Scanner scanner, int minimo, int maximo) {
        boolean valido = false;
        int numero = minimo;

        while (!valido) {
            System.out.print("Opcion: ");
            String entrada = scanner.nextLine();

            try {
                numero = Integer.parseInt(entrada);
                if (numero >= minimo && numero <= maximo) {
                    valido = true;
                } else {
                    System.out.println("Ingresa un numero entre " + minimo + " y " + maximo + ".");
                }
            } catch (NumberFormatException error) {
                System.out.println("La entrada debe ser un numero entero.");
            }
        }

        return numero;
    }

    private static void mostrarResultadoRonda(Batalla batalla,
                                               Entrenador entrenador1,
                                               Entrenador entrenador2,
                                               Digimon digimon1,
                                               boolean usoHabilidad1,
                                               Digimon digimon2,
                                               boolean usoHabilidad2) {
        System.out.println("\n--- Resultado de la ronda " + batalla.getRondaActual() + " ---");
        mostrarResultadoHabilidad(entrenador1, digimon1, usoHabilidad1,
                batalla.getUltimaTirada1(), batalla.getUltimaActivacion1());
        mostrarResultadoHabilidad(entrenador2, digimon2, usoHabilidad2,
                batalla.getUltimaTirada2(), batalla.getUltimaActivacion2());

        System.out.println(entrenador1.getNombre() + " - ataqueTotal: "
                + batalla.getUltimoAtaqueTotal1());
        System.out.println(entrenador2.getNombre() + " - ataqueTotal: "
                + batalla.getUltimoAtaqueTotal2());

        if (batalla.getUltimoGanador() == 1) {
            System.out.println("Gana la ronda: " + entrenador1.getNombre());
        } else if (batalla.getUltimoGanador() == 2) {
            System.out.println("Gana la ronda: " + entrenador2.getNombre());
        } else {
            System.out.println("La ronda termina en empate.");
        }

        System.out.println("Marcador: " + entrenador1.getNombre() + " "
                + entrenador1.getRondasGanadas() + " - "
                + entrenador2.getRondasGanadas() + " " + entrenador2.getNombre());
    }

    private static void mostrarResultadoHabilidad(Entrenador entrenador,
                                                   Digimon digimon,
                                                   boolean usoHabilidad,
                                                   int tirada,
                                                   boolean activada) {
        if (usoHabilidad) {
            System.out.println(entrenador.getNombre() + " intento "
                    + digimon.getDigievolucion().getNombre()
                    + ". Tirada: " + tirada + ".");

            if (activada) {
                System.out.println("La habilidad se activo en esta ronda y continuara en la siguiente.");
            } else {
                System.out.println("La habilidad no se activo.");
            }
        }
    }

    private static void mostrarResultadoFinal(Entrenador entrenador1,
                                               Entrenador entrenador2) {
        System.out.println("RESULTADO FINAL");
        System.out.println(entrenador1.getNombre() + ": "
                + entrenador1.getRondasGanadas() + " rondas ganadas");
        System.out.println(entrenador2.getNombre() + ": "
                + entrenador2.getRondasGanadas() + " rondas ganadas");

        if (entrenador1.getRondasGanadas() > entrenador2.getRondasGanadas()) {
            System.out.println("Ganador de la batalla: " + entrenador1.getNombre());
        } else if (entrenador2.getRondasGanadas() > entrenador1.getRondasGanadas()) {
            System.out.println("Ganador de la batalla: " + entrenador2.getNombre());
        } else {
            System.out.println("La batalla termina en empate.");
        }
    }
}
