package obiekty.bronie.strategie;

import istoty.Gracz;
import istoty.Istota;
import obiekty.bronie.Bron;
import obiekty.bronie.Pocisk;
import java.util.ArrayList;
import java.util.List;

public class WachlarzStrzalow extends AbstrakcyjnaStrategiaStrzalu {
    private final int liczbaPociskow;
    private final double rozrzutKat;

    public WachlarzStrzalow(int liczbaPociskow, double rozrzutKat) {
        this.liczbaPociskow = liczbaPociskow;
        this.rozrzutKat = rozrzutKat;
    }

    @Override
    public List<Pocisk> strzelaj(Bron bron, Istota strzelajacy, int celX, int celY) {
        List<Pocisk> wynik = new ArrayList<>(liczbaPociskow);

        for (int i = 0; i < liczbaPociskow; i++) {
            double przesuniecieKat = 0.0;
            if (liczbaPociskow > 1) {
                double krok = rozrzutKat / (liczbaPociskow - 1);
                przesuniecieKat = -rozrzutKat / 2.0 + i * krok;
            }

            int[] cel = obrocCelWokolStrzelajacego(strzelajacy, celX, celY, przesuniecieKat);
            wynik.add(utworzPocisk(bron, strzelajacy, cel[0], cel[1]));
        }

        return wynik;
    }
}