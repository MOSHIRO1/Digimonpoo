import java.util.Random;

public class Digievolucion {
    private String nombre;
    private String tipoEfecto;
    private int valor;
    private int probabilidad;

    public Digievolucion(String nombre, String tipoEfecto, int valor, int probabilidad) {
        this.nombre = nombre;
        this.tipoEfecto = tipoEfecto;
        this.valor = valor;

        if (probabilidad < 0) {
            this.probabilidad = 0;
        } else if (probabilidad > 100) {
            this.probabilidad = 100;
        } else {
            this.probabilidad = probabilidad;
        }
    }

    public int generarTirada(Random random) {
        return random.nextInt(101);
    }

    public boolean seActiva(int tirada) {
        return tirada >= 0 && tirada <= probabilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoEfecto() {
        return tipoEfecto;
    }

    public int getValor() {
        return valor;
    }

    public int getProbabilidad() {
        return probabilidad;
    }
}
