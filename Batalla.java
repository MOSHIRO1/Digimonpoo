import java.util.Random;

public class Batalla {
    private Entrenador entrenador1;
    private Entrenador entrenador2;
    private Random random;
    private int rondaActual;
    private EfectoTemporal efectoSiguiente1;
    private EfectoTemporal efectoSiguiente2;
    private int ultimoAtaqueTotal1;
    private int ultimoAtaqueTotal2;
    private int ultimaTirada1;
    private int ultimaTirada2;
    private boolean ultimaActivacion1;
    private boolean ultimaActivacion2;
    private int ultimoGanador;

    public Batalla(Entrenador entrenador1, Entrenador entrenador2) {
        this.entrenador1 = entrenador1;
        this.entrenador2 = entrenador2;
        random = new Random();
        rondaActual = 0;
        efectoSiguiente1 = new EfectoTemporal();
        efectoSiguiente2 = new EfectoTemporal();
    }

    public int jugarRonda(Digimon digimon1, boolean usarHabilidad1,
                          Digimon digimon2, boolean usarHabilidad2) {
        rondaActual = rondaActual + 1;

        EfectoTemporal efectoActual1 = new EfectoTemporal();
        EfectoTemporal efectoActual2 = new EfectoTemporal();
        efectoActual1.copiarDe(efectoSiguiente1);
        efectoActual2.copiarDe(efectoSiguiente2);
        efectoSiguiente1.vaciar();
        efectoSiguiente2.vaciar();

        ultimaTirada1 = -1;
        ultimaTirada2 = -1;
        ultimaActivacion1 = false;
        ultimaActivacion2 = false;

        if (usarHabilidad1) {
            Digievolucion habilidad1 = digimon1.getDigievolucion();
            ultimaTirada1 = habilidad1.generarTirada(random);
            ultimaActivacion1 = habilidad1.seActiva(ultimaTirada1);

            if (ultimaActivacion1) {
                efectoActual1.aplicar(habilidad1);
                efectoSiguiente1.aplicar(habilidad1);
            }
        }

        if (usarHabilidad2) {
            Digievolucion habilidad2 = digimon2.getDigievolucion();
            ultimaTirada2 = habilidad2.generarTirada(random);
            ultimaActivacion2 = habilidad2.seActiva(ultimaTirada2);

            if (ultimaActivacion2) {
                efectoActual2.aplicar(habilidad2);
                efectoSiguiente2.aplicar(habilidad2);
            }
        }

        ultimoAtaqueTotal1 = digimon1.calcularAtaqueBaseContra(digimon2)
                + efectoActual1.getBonusAtaque()
                - efectoActual2.getBonusDefensa()
                - efectoActual2.getReduccionAtaqueRival();

        ultimoAtaqueTotal2 = digimon2.calcularAtaqueBaseContra(digimon1)
                + efectoActual2.getBonusAtaque()
                - efectoActual1.getBonusDefensa()
                - efectoActual1.getReduccionAtaqueRival();

        if (ultimoAtaqueTotal1 > ultimoAtaqueTotal2) {
            entrenador1.registrarVictoria();
            ultimoGanador = 1;
        } else if (ultimoAtaqueTotal2 > ultimoAtaqueTotal1) {
            entrenador2.registrarVictoria();
            ultimoGanador = 2;
        } else {
            ultimoGanador = 0;
        }

        return ultimoGanador;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    public int getUltimoAtaqueTotal1() {
        return ultimoAtaqueTotal1;
    }

    public int getUltimoAtaqueTotal2() {
        return ultimoAtaqueTotal2;
    }

    public int getUltimaTirada1() {
        return ultimaTirada1;
    }

    public int getUltimaTirada2() {
        return ultimaTirada2;
    }

    public boolean getUltimaActivacion1() {
        return ultimaActivacion1;
    }

    public boolean getUltimaActivacion2() {
        return ultimaActivacion2;
    }

    public int getUltimoGanador() {
        return ultimoGanador;
    }
}
