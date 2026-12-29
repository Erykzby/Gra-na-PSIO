package obiekty.bronie;

import core.Settings;

public class Snajperka extends Bron {
    public Snajperka() {
        // Atak co 150 klatek to ok. co 2,5s
        super(Settings.Bron.czasOdnowieniaSnajperki, Settings.Pocisk.PREDKOSC *Settings.Bron.mnoznikPredkosciSnajperki, Settings.Bron.obrazeniaSnajperki);
    }
}
