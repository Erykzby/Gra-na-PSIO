package obiekty.bronie;

import core.Settings;
import obiekty.bronie.strategie.WachlarzStrzalow;

public class Shotgun extends Bron {
    public Shotgun() {
        //co 90 klatek, czyli ok. 1,5s
        super(Settings.Bron.czasOdnowieniaShotguna, Settings.Bron.predkoscPociskuShotguna, Settings.Bron.obrazeniaShotguna);
        setStrategia(new WachlarzStrzalow(Settings.Bron.liczbaPociskowShotguna, Settings.Bron.rozrzutKatShotguna));
    }
}