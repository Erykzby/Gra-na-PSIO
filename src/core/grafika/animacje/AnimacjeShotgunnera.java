package core.grafika.animacje;


import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

import core.Settings;
import core.fizyka.Ruch;

import javax.imageio.ImageIO;

public class AnimacjeShotgunnera extends Animacje{
    private long licznikKlatek = 0;
    private BufferedImage chodgora1, chodgora2, chodlewo1, chodlewo2, chodprawo1, chodprawo2, choddol1, choddol2, stojgora, stojlewo, stojprawo, stojdol;
    public AnimacjeShotgunnera( ){
        try {
            chodgora1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/chodgora1.png"));
            chodgora2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/chodgora2.png"));
            choddol1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/choddol1.png"));
            choddol2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/choddol2.png"));
            chodlewo1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/chodlewo1.png"));
            chodlewo2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/chodlewo2.png"));
            chodprawo1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/chodprawo1.png"));
            chodprawo2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/chodprawo2.png"));
            stojgora = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/stojgora.png"));
            stojdol = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/stojdol.png"));
            stojlewo = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/stojlewo.png"));
            stojprawo = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/shotgunnerpng/stojprawo.png"));
        }catch(IOException e){
            e.printStackTrace();
        }

    }
    @Override
    public void rysuj(Graphics g, int x, int y,int graczX,int graczY, int ruchx, int ruchy) {
        if(kierunekwzroku(x,y,graczX,graczY).equals(  "gora")){
            if(ruchx !=0 || ruchy != 0){
                if((licznikKlatek/15)%2 == 0){
                    g.drawImage(chodgora1, x, y, null);
                }
                else{
                    g.drawImage(chodgora2, x, y, null);
                }
            }
            else{
                g.drawImage(stojgora, x, y, null);
            }
        }
        else if(kierunekwzroku(x,y,graczX,graczY).equals("lewo")){
            if(ruchx !=0 || ruchy != 0){
                if((licznikKlatek/15)%2 == 0){
                    g.drawImage(chodlewo1, x, y, null);
                }
                else{
                    g.drawImage(chodlewo2, x, y, null);
                }
            }
            else{
                g.drawImage(stojlewo, x, y, null);
            }
        }
        else if(kierunekwzroku(x,y,graczX,graczY).equals( "prawo")){
            if(ruchx !=0 || ruchy != 0){
                if((licznikKlatek/15)%2 == 0){
                    g.drawImage(chodprawo1, x, y, null);
                }
                else{
                    g.drawImage(chodprawo2, x, y, null);
                }
            }
            else{
                g.drawImage(stojprawo, x, y, null);
            }
        }
        else if(kierunekwzroku(x,y,graczX,graczY).equals( "dol")){
            if(ruchx !=0 || ruchy != 0){
                if((licznikKlatek/15)%2 == 0){
                    g.drawImage(choddol1, x, y, null);
                }
                else{
                    g.drawImage(choddol2, x, y, null);
                }
            }
            else{
                g.drawImage(stojdol, x, y, null);
            }
        }
        licznikKlatek++;
        //g.setColor(Color.BLACK);
        //g.fillRect(this.x, this.y, this.szerokosc, this.wysokosc);
    }

    public String kierunekwzroku(int x, int y, int graczX, int graczY){
        String kierunek;
        double dx = graczX - x;
        double dy = graczY - y;
        // Funkcja ta wylicza kat pomiedzy srodkiem ukladu wspolrzednych (ktorym jest gracz) a wspolrzednymi kursora;
        double kat = Math.toDegrees(Math.atan2(dy, dx));

        if (kat >= -45 && kat < 45) kierunek = "prawo";
        else if (kat >= 45 && kat < 135) kierunek = "dol";
        else if (kat >= -135 && kat < -45) kierunek = "gora";
        else kierunek = "lewo";
        return kierunek;
    }
    /*g.setColor(Color.RED);
        g.fillRect(this.x, this.y, this.szerokosc, this.wysokosc);
    // tymczasowe wyswietlanie HP przeciwnika dla zobrazowaniassssssssa
        g.setColor(Color.BLACK);
        g.drawString("" + this.HP, (this.x + this.getSrodekX()) / 2, this.getSrodekY());
        */

}

