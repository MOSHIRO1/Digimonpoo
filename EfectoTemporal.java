//clase 
public class EfectoTemporal {
    private int bonusAtaque;
    private int bonusDefensa;
    private int reduccionAtaqueRival;

    public EfectoTemporal() {
        vaciar();
    }

    public void aplicar(Digievolucion digievolucion) {
        if (digievolucion.getTipoEfecto().equalsIgnoreCase("ATAQUE")) {
            bonusAtaque = bonusAtaque + digievolucion.getValor();
        } else if (digievolucion.getTipoEfecto().equalsIgnoreCase("DEFENSA")) {
            bonusDefensa = bonusDefensa + digievolucion.getValor();
            //no tengo n espanola en la mayoria asi que perdon por ello :(
        } else if (digievolucion.getTipoEfecto().equalsIgnoreCase("DANORIVAL")) {
            reduccionAtaqueRival = reduccionAtaqueRival + digievolucion.getValor();
        }
    }

    public void copiarDe(EfectoTemporal otro) {
        bonusAtaque = otro.bonusAtaque;
        bonusDefensa = otro.bonusDefensa;
        reduccionAtaqueRival = otro.reduccionAtaqueRival;
    }

    public void vaciar() {
        bonusAtaque = 0;
        bonusDefensa = 0;
        reduccionAtaqueRival = 0;
    }

    public int getBonusAtaque() {
        return bonusAtaque;
    }

    public int getBonusDefensa() {
        return bonusDefensa;
    }

    public int getReduccionAtaqueRival() {
        return reduccionAtaqueRival;
    }
}
