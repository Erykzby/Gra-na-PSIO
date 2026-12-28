package istoty.statystyki;

import java.util.EnumMap;

public class Statystyki {
    private final EnumMap<TypStatystyk, PoleStatystyk<Integer>> pola = new EnumMap<>(TypStatystyk.class);

    public Statystyki(int predkosc, int HP) {
        this.pola.put(TypStatystyk.PREDKOSC, new PoleStatystyk<Integer>(predkosc));
        this.pola.put(TypStatystyk.HP, new PoleStatystyk<Integer>(HP));
    }

    public int getWartoscStatystyki(TypStatystyk statystyka) {
        return this.pola.get(statystyka).getWartosc();
    }

    public void zwiekszWartoscStatystyki(TypStatystyk statystyka, int zmiana) {
        PoleStatystyk<Integer> pole = this.pola.get(statystyka);
        int obecnaWartosc = pole.getWartosc();
        this.pola.get(statystyka).setWartosc(obecnaWartosc + zmiana);
    }

    public int getHP() {
        return getWartoscStatystyki(TypStatystyk.HP);
    }

    public int getPredkosc() {
        return getWartoscStatystyki(TypStatystyk.PREDKOSC);
    }

    public void zwiekszHP(int zmiana) {
        zwiekszWartoscStatystyki(TypStatystyk.HP, zmiana);
    }

    public void zwiekszPredkosc(int zmiana) {
        zwiekszWartoscStatystyki(TypStatystyk.PREDKOSC, zmiana);
    }
    
    public void mnoznikNaPredkosc(double mnoznik) {
        this.mnoznikNaStatystyke(TypStatystyk.PREDKOSC, mnoznik);
    }

    public void mnoznikNaStatystyke(TypStatystyk statystyka, double mnoznik) {
        PoleStatystyk<Integer> pole = this.pola.get(statystyka);
        int obecnaWartosc = pole.getWartosc();
        this.pola.get(statystyka).setWartosc((int) (obecnaWartosc * mnoznik));
    }

    public void mnoznikNaWszystko(double mnoznik) {
        for (TypStatystyk t : this.pola.keySet()) {
            this.mnoznikNaStatystyke(t, mnoznik);
        }
    }
}
