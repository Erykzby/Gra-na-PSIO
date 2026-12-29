package obiekty.bronie.strategie;

import istoty.Gracz;
import istoty.Istota;
import obiekty.bronie.Bron;
import obiekty.bronie.Pocisk;

public abstract class AbstrakcyjnaStrategiaStrzalu implements StrategiaStrzalu {

    protected Pocisk utworzPocisk(Bron bron, Istota strzelajacy, int celX, int celY) {
        return new Pocisk(
                strzelajacy.getSrodekX(),
                strzelajacy.getSrodekY(),
                celX,
                celY,
                bron.getObrazenia(),
                bron.getPredkoscPocisku(),
                strzelajacy instanceof Gracz
        );
    }

    protected int[] obrocCelWokolStrzelajacego(Istota strzelajacy, int celX, int celY, double przesuniecieKat) {
        double startX = strzelajacy.getSrodekX();
        double startY = strzelajacy.getSrodekY();
        double dx = celX - startX;
        double dy = celY - startY;

        double katBazowy = Math.atan2(dy, dx);
        double dystans =Math.sqrt(dx*dx + dy*dy);
        double kat = katBazowy + Math.toRadians(przesuniecieKat);

        int nowyCelX = (int) Math.round(startX + Math.cos(kat) * dystans);
        int nowyCelY = (int) Math.round(startY + Math.sin(kat) * dystans);
        return new int[]{nowyCelX, nowyCelY};
    }
}