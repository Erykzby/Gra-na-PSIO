package obiekty.bronie;

import core.Settings;

public class Snajperka extends Bron {
    public Snajperka() {
        // Atak co 150 klatek to ok. co 2,5s
        super(150, 11.0, Settings.Bron.obrazeniaSnajperki);
    }
}
