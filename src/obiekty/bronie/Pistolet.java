package obiekty.bronie;

import core.Settings;
import istoty.Istota;

public class Pistolet extends Bron implements StrategiaAtaku {
    public Pistolet() {
        // Przy takich ustawieniach pistolet będzie strzelał co 15 klatek, czyli ok. 1/4 sekundy
        super(15, Settings.Pocisk.OBRAZENIA, Settings.Bron.obrazeniaPistoleta);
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
