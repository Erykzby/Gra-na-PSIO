package obiekty.bronie;

import core.Settings;
import obiekty.bronie.strategie.PierscienStrzalow;

public class Pierscieniowka extends Bron {
    public Pierscieniowka() {
        super(
                Settings.Bron.czasOdnowieniaPierscieniowki,
                Settings.Bron.predkoscPociskuPierscieniowki,
                Settings.Bron.obrazeniaPierscieniowki
        );
        setStrategia(new PierscienStrzalow(Settings.Bron.liczbaPociskowPierscieniowki));
    }
}