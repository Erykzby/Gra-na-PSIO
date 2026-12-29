package obiekty.bronie.strategie;

import istoty.Istota;
import obiekty.bronie.Bron;
import obiekty.bronie.Pocisk;
import java.util.ArrayList;
import java.util.List;

public class PierscienStrzalow extends AbstrakcyjnaStrategiaStrzalu {
    private final int liczbaPociskow;
    private final double promienCelowania;

    public PierscienStrzalow(int liczbaPociskow, double promienCelowania) {
        this.liczbaPociskow =liczbaPociskow;
        this.promienCelowania =promienCelowania;
    }
    public PierscienStrzalow(int liczbaPociskow) {
        this(liczbaPociskow, 100.0);
    }//100 to randomowa długość pomocniczego wektora używanego do wyznaczenia punktu (bazaX, bazaY), od którego startuje obrót o kąt w obrocCelWokolStrzelajacego()

    @Override
    public List<Pocisk> strzelaj(Bron bron, Istota strzelajacy, int celX, int celY) {
        List<Pocisk> wynik = new ArrayList<>(liczbaPociskow);
        double krok = 360.0 / liczbaPociskow;

        int bazaX = (int) Math.round(strzelajacy.getSrodekX() + promienCelowania);
        int bazaY = (int) Math.round(strzelajacy.getSrodekY());

        for (int i = 0; i < liczbaPociskow; i++) {
            double kat = i * krok;
            int[] cel = obrocCelWokolStrzelajacego(strzelajacy, bazaX, bazaY, kat);
            wynik.add(utworzPocisk(bron, strzelajacy, cel[0], cel[1]));
        }

        return wynik;
    }
}