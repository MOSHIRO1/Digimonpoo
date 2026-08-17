
public class Entrenador {
    private String nombre;
    private Digimon[] equipo;
    private boolean[] usados;
    private int cantidadDigimon;
    private int rondasGanadas;

    public Entrenador(String nombre) {
        this.nombre = nombre;
        equipo = new Digimon[4];
        usados = new boolean[4];
        cantidadDigimon = 0;
        rondasGanadas = 0;
    }

    public boolean agregarDigimon(Digimon digimon) {
        if (cantidadDigimon < 4 && !contieneDigimon(digimon.getNombre())) {
            equipo[cantidadDigimon] = digimon;
            usados[cantidadDigimon] = false;
            cantidadDigimon = cantidadDigimon + 1;
            return true;
        }
        return false;
    }

    public boolean contieneDigimon(String nombreDigimon) {
        boolean encontrado = false;
        int posicion = 0;

        while (posicion < cantidadDigimon && !encontrado) {
            if (equipo[posicion].getNombre().equalsIgnoreCase(nombreDigimon)) {
                encontrado = true;
            }
            posicion = posicion + 1;
        }
        return encontrado;
    }

    public boolean estaDisponible(int posicion) {
        return posicion >= 0 && posicion < cantidadDigimon && !usados[posicion];
    }

    public Digimon usarDigimon(int posicion) {
        if (estaDisponible(posicion)) {
            usados[posicion] = true;
            return equipo[posicion];
        }
        return null;
    }

    public Digimon getDigimon(int posicion) {
        if (posicion >= 0 && posicion < cantidadDigimon) {
            return equipo[posicion];
        }
        return null;
    }

    public void registrarVictoria() {
        rondasGanadas = rondasGanadas + 1;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadDigimon() {
        return cantidadDigimon;
    }

    public int getRondasGanadas() {
        return rondasGanadas;
    }
}
