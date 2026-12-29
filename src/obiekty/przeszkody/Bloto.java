package obiekty.przeszkody;

import core.Settings;
import istoty.Gracz;

import java.awt.*;

// zmniejsza prędkość gracza lub zmiania kierunki ruchu
public class Bloto extends Pulapka implements PulapkaJednorazowa{

    public Bloto(int x, int y){
        super(x, y, Settings.Przeszkody.Bloto.szerokosc, Settings.Przeszkody.Bloto.dlugosc, "src/core/grafika/images/Błoto.png", Settings.Przeszkody.Bloto.czasOdnowienia);
    }

    @Override
    public void rysuj(Graphics2D g) {
        if (this.getSprite() != null) {
            g.drawImage(getSprite(), getX(), getY(), getSzerokosc(), getDlugosc(), null);
        }

    }


    @Override
    void aktywujEfekt(Gracz gracz) {
        if(!getCzyBylaKolizja()){
            gracz.statystyki.zmienPredkosc(-Settings.Przeszkody.Bloto.zmianaPredkosci);
            this.setCzyBylaKolizja(true);
        }

    }
    public void usunEfekt(Gracz gracz){
        gracz.statystyki.zmienPredkosc(Settings.Przeszkody.Bloto.zmianaPredkosci);
        this.setCzyBylaKolizja(false);
        this.setCzasOstatniejAktywacji(0);
    }

}
