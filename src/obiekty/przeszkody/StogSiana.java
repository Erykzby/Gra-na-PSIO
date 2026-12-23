package obiekty.przeszkody;

import core.Settings;

import java.awt.*;

public class StogSiana extends Przeszkoda{

    public StogSiana(int x, int y){
        super(x, y, Settings.Przeszkody.StogSiana.szerokosc, Settings.Przeszkody.StogSiana.dlugosc, "src/core/grafika/images/StogSiana.png");
    }

    @Override
    public void rysuj(Graphics2D g) {
        if (this.getSprite() != null) {
            g.drawImage(getSprite(), getX(), getY(), getSzerokosc(), getDlugosc(), null);
        }

    }
}
