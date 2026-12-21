package obiekty.bronie;

import core.Settings;
import istoty.Gracz;
import istoty.Istota;

public abstract class Bron implements StrategiaAtaku {
    protected int czasOdnowienia;
    protected double predkoscPocisku;
    protected int obrazenia;

    protected Bron(int czasOdnowienia, double predkoscPocisku, int obrazenia) {
        this.czasOdnowienia = czasOdnowienia;
        this.predkoscPocisku = predkoscPocisku;
        this.obrazenia = obrazenia;
    }

    @Override
    public Pocisk strzelaj(Istota strzelajacy, int celX, int celY) {
        Pocisk pocisk = new Pocisk(
                strzelajacy.getsrodekX(),
                strzelajacy.getsrodekY(),
                Settings.Pocisk.SZEROKOSC,
                Settings.Pocisk.DLUGOSC,
                celX,
                celY,
                strzelajacy instanceof Gracz,
                this.obrazenia
        );
        pocisk.ustawPredkosc(this.predkoscPocisku);
        return pocisk;
    }

    @Override
    public int getCzasOdnowienia() {
        return this.czasOdnowienia;
    }

    @Override
    public int getObrazenia() {
        return this.obrazenia;
    }
}
