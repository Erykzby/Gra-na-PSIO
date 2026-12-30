package obiekty.przeszkody;

import Efekty.Efekt;
import Efekty.Spowolnienie;
import core.Settings;
import istoty.Gracz;

import java.awt.*;

// zmniejsza prędkość gracza lub zmiania kierunki ruchu
public class Bloto extends Pulapka {
    Efekt spowolnienie = new Spowolnienie();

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
        gracz.getEfekty().dodajEfekt(spowolnienie);
    }
    public void zdejmijEfekt(Gracz gracz){
       gracz.getEfekty().usunEfekt(spowolnienie);
    }

}
