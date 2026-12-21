package obiekty.bronie;

import istoty.Gracz;
import istoty.Istota;

public abstract class Bron {
    protected int czasOdnowienia;
    protected double predkoscPocisku;
    protected int obrazenia;

    protected Bron(int czasOdnowienia, double predkoscPocisku, int obrazenia) {
        this.czasOdnowienia = czasOdnowienia;
        this.predkoscPocisku = predkoscPocisku;
        this.obrazenia = obrazenia;
    }

    public Pocisk strzelaj(Istota strzelajacy, int celX, int celY) {
        return new Pocisk(
                strzelajacy.getSrodekX(),
                strzelajacy.getSrodekY(),
                celX,
                celY,
                this.obrazenia,
                this.predkoscPocisku,
                strzelajacy instanceof Gracz
        );
    }

    public int getCzasOdnowienia() {
        return this.czasOdnowienia;
    }

    public int getObrazenia() {
        return this.obrazenia;
    }
}
