package core.grafika;

import core.Settings;

import java.awt.*;

public class PrzyciskWMenu extends Przycisk {
    protected int zaokrąglenie;


    public PrzyciskWMenu(int x, int y, String tekst, Color kolor, int zaokrąglenie){
        super(x, y, Settings.PrzyciskWMenu.szerPrzycisku, Settings.PrzyciskWMenu.wysPrzycisku, tekst, kolor);
        this.zaokrąglenie = zaokrąglenie;
    }

    public void rysujPrzycisk(Graphics2D g){
        g.setColor(this.kolor);
        g.fillRoundRect(x, y, Settings.PrzyciskWMenu.szerPrzycisku, Settings.PrzyciskWMenu.wysPrzycisku, zaokrąglenie, zaokrąglenie );
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 22));

        // piszemy tekst w środku przycisku
        FontMetrics fm = g.getFontMetrics();
        int tekstX = x + (width - fm.stringWidth(this.tekst)) / 2;
        int tekstY = y + ((height - fm.getHeight()) / 2) + fm.getAscent();
        g.drawString(this.tekst, tekstX, tekstY);

    }



}
