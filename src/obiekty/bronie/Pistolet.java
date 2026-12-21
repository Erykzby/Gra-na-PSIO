package obiekty.bronie;

import core.Settings;

public class Pistolet extends Bron {
    public Pistolet() {
        // Przy takich ustawieniach pistolet będzie strzelał co 15 klatek, czyli ok. 1/4 sekundy
        super(15, Settings.Pocisk.OBRAZENIA, Settings.Bron.obrazeniaPistoleta);
    }
}
