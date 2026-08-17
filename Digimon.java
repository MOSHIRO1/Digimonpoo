
public class Digimon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private Digievolucion digievolucion;

    public Digimon(String nombre, String tipo, int ataque, int defensa,
                   Digievolucion digievolucion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.digievolucion = digievolucion;
    }

    public int calcularModificadorTipo(Digimon rival) {
        boolean efectivo =
                (tipo.equalsIgnoreCase("Fuego") && rival.tipo.equalsIgnoreCase("Planta"))
                || (tipo.equalsIgnoreCase("Planta") && rival.tipo.equalsIgnoreCase("Agua"))
                || (tipo.equalsIgnoreCase("Agua") && rival.tipo.equalsIgnoreCase("Fuego"))
                || (tipo.equalsIgnoreCase("Electrico") && rival.tipo.equalsIgnoreCase("Agua"));

        boolean debil =
                (rival.tipo.equalsIgnoreCase("Fuego") && tipo.equalsIgnoreCase("Planta"))
                || (rival.tipo.equalsIgnoreCase("Planta") && tipo.equalsIgnoreCase("Agua"))
                || (rival.tipo.equalsIgnoreCase("Agua") && tipo.equalsIgnoreCase("Fuego"))
                || (rival.tipo.equalsIgnoreCase("Electrico") && tipo.equalsIgnoreCase("Agua"));

        if (efectivo) {
            return 20;
        } else if (debil) {
            return -10;
        } else {
            return 0;
        }
    }

    public int calcularAtaqueBaseContra(Digimon rival) {
        return ataque + calcularModificadorTipo(rival) - rival.getDefensa();
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public Digievolucion getDigievolucion() {
        return digievolucion;
    }
}
