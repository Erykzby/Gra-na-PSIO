package obiekty.bronie;

import core.Settings;

public class Pistolet extends Bron {
    public Pistolet() {
        // Przy takich ustawieniach pistolet będzie strzelał co 60 klatek, czyli ok. 1 sekunde
        super(Settings.Bron.czasOdnowieniaPistoletu, Settings.Pocisk.PREDKOSC, Settings.Bron.obrazeniaPistoletu);
    }
}
