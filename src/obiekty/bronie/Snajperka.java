package obiekty.bronie;

import core.Settings;
import istoty.Istota;

public class Snajperka extends Bron implements StrategiaAtaku {
    public Snajperka() {
        // Atak co 150 klatek to ok. co 2,5s
        super(150, 11.0, Settings.Bron.obrazeniaSnajperki);
    }

    @Override
    public Pocisk atakuj(Istota strzelajacy, double celX, double celY) {
        return super.strzelaj(strzelajacy, celX, celY, this.predkoscPocisku, this.getObrazenia());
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
