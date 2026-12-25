package core.grafika.animacje;


import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

import core.Settings;
import core.fizyka.Ruch;

import javax.imageio.ImageIO;

public class animacjegracza {
    private long licznikKlatek = 0;
    private BufferedImage chodgora1, chodgora2, chodlewo1, chodlewo2, chodprawo1, chodprawo2, choddol1, choddol2, stojgora, stojlewo, stojprawo, stojdol;
    public animacjegracza( ){
        try {
            chodgora1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/chodgora1.png"));
            chodgora2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/chodgora2.png"));
            choddol1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/choddol1.png"));
            choddol2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/choddol2.png"));
            chodlewo1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/chodlewo1.png"));
            chodlewo2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/chodlewo2.png"));
            chodprawo1 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/chodprawo1.png"));
            chodprawo2 = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/chodprawo2.png"));
            stojgora = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/stojgora.png"));
            stojdol = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/stojdol.png"));
            stojlewo = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/stojlewo.png"));
            stojprawo = ImageIO.read(getClass().getResourceAsStream("/core/grafika/images/graczpng/stojprawo.png"));
        }catch(IOException e){
            e.printStackTrace();
        }

    }
    public void rysuj(Graphics g, int x, int y,int myszX ,int myszY, boolean wGore,boolean  wDol,boolean wLewo,boolean wPrawo) {
        if(kierunekwzroku(x,y,myszX,myszY).equals(  "gora")){
            if(wGore || wDol || wLewo || wPrawo){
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
        else if(kierunekwzroku(x,y,myszX,myszY).equals("lewo")){
            if(wGore || wDol || wLewo || wPrawo){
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
        else if(kierunekwzroku(x,y,myszX,myszY).equals( "prawo")){
            if(wGore || wDol || wLewo || wPrawo){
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
        else if(kierunekwzroku(x,y,myszX,myszY).equals( "dol")){
            if(wGore || wDol || wLewo || wPrawo){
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

    public String kierunekwzroku(int x, int y, int myszX, int myszY){
        String kierunek;
        double dx = myszX - x;
        double dy = myszY - y;
        // Funkcja ta wylicza kat pomiedzy srodkiem ukladu wspolrzednych (ktorym jest gracz) a wspolrzednymi kursora;
        double kat = Math.toDegrees(Math.atan2(dy, dx));

        if (kat >= -45 && kat < 45) kierunek = "prawo";
        else if (kat >= 45 && kat < 135) kierunek = "dol";
        else if (kat >= -135 && kat < -45) kierunek = "gora";
        else kierunek = "lewo";
        return kierunek;
    }
}
