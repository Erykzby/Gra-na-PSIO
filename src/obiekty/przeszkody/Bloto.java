package obiekty.przeszkody;

import core.Settings;
import istoty.Gracz;

import java.awt.*;

// zmniejsza prędkość gracza lub zmiania kierunki ruchu
public class Bloto extends Pulapka {
    private double zmianaPredkosci;

    public Bloto(int x, int y){
        super(x, y, Settings.Przeszkody.Bloto.szerokosc, Settings.Przeszkody.Bloto.dlugosc, "src/core/grafika/images/Błoto.png", Settings.Przeszkody.Bloto.czasOdnowienia);
        this.zmianaPredkosci = Settings.Przeszkody.Bloto.zmianaPredkosci;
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
            gracz.setPredkosc((gracz.getPredkosc() - Settings.Przeszkody.Bloto.zmianaPredkosci));
            this.setCzyBylaKolizja(true);
        }

    }

}
