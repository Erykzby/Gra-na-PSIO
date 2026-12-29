package obiekty.bronie.strategie;

import istoty.Gracz;
import istoty.Istota;
import obiekty.bronie.Bron;
import obiekty.bronie.Pocisk;
import java.util.ArrayList;
import java.util.List;

public class WachlarzStrzalow implements StrategiaStrzalu {
    private final int liczbaPociskow;
    private final double rozrzutKat;

    public WachlarzStrzalow(int liczbaPociskow, double rozrzutKat) {
        this.liczbaPociskow = liczbaPociskow;
        this.rozrzutKat = rozrzutKat;
    }

    @Override
    public List<Pocisk> strzelaj(Bron bron, Istota strzelajacy, int celX, int celY) {
        double startX = strzelajacy.getSrodekX();
        double startY = strzelajacy.getSrodekY();
        double dx = celX - startX;
        double dy = celY - startY;

        double katBazowy = Math.atan2(dy, dx);//Zwraca kąt w radianach między dodatnią osią X a wektorem [dx,dy]
        double dystans =Math.sqrt(dx*dx + dy*dy);//Długość wektora
        boolean odGracza = strzelajacy instanceof Gracz;

        List<Pocisk> wynik = new ArrayList<>(liczbaPociskow);
        for (int i = 0; i < liczbaPociskow; i++) {
            double przesuniecieKat = 0.0;
            if (liczbaPociskow > 1) {
                double krok = rozrzutKat / (liczbaPociskow - 1);
                przesuniecieKat = -rozrzutKat / 2.0 + i * krok;
            }
            double kat = katBazowy + Math.toRadians(przesuniecieKat);
            int nowyCelX = (int) Math.round(startX + Math.cos(kat) * dystans);
            int nowyCelY = (int) Math.round(startY + Math.sin(kat) * dystans);

            wynik.add(new Pocisk(
                    startX,
                    startY,
                    nowyCelX,
                    nowyCelY,
                    bron.getObrazenia(),
                    bron.getPredkoscPocisku(),
                    odGracza
            ));
        }
        return wynik;
    }
}