package obiekty.przeszkody;

import core.Settings;
import istoty.Gracz;

import java.awt.*;

public class Ciernie extends Pulapka {
    private int obrazenia;

    public Ciernie(int x, int y) {
        super(x, y, Settings.Przeszkody.Ciernie.szerokosc, Settings.Przeszkody.Ciernie.dlugosc, "src/core/grafika/images/Ciernie.png", Settings.Przeszkody.Ciernie.czasOdnowienia);
        this.obrazenia = Settings.Przeszkody.Ciernie.obrazenia;
    }

    @Override
    public void rysuj(Graphics2D g) {
        if (this.getSprite() != null) {
            g.drawImage(getSprite(), getX(), getY(), getSzerokosc(), getDlugosc(), null);
        }
    }

    @Override
    void aktywujEfekt(Gracz gracz) {
        gracz.zadajObrazenia(this.obrazenia);

    }

    void usunEfekt(Gracz gracz) {
        this.setCzyBylaKolizja(false);
    }


    public int getObrazenia() {
        return obrazenia;
    }
}
