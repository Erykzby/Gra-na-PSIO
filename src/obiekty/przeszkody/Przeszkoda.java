package obiekty.przeszkody;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public abstract class Przeszkoda {
    private BufferedImage sprite;
    private int x;
    private int y;
    private int szerokosc;
    private int dlugosc;
    private Rectangle hitbox;
    private boolean czyBylaKolizja;

    public abstract void rysuj(Graphics2D g);

    public Przeszkoda(int x, int y, int szerokosc, int dlugosc, String droga) {
        this.x = x;
        this.y = y;
        this.szerokosc = szerokosc;
        this.dlugosc = dlugosc;
        this.hitbox = new Rectangle(this.x, this.y, szerokosc, dlugosc);
        this.czyBylaKolizja = false;

        stworzSprite(droga);
    }

    public void stworzSprite(String droga) {
        try {
            this.sprite = ImageIO.read(new File(droga));
        } catch (IOException e) {
            e.getMessage();
        }
    }

    public BufferedImage getSprite() {
        return sprite;
    }

    public int getDlugosc() {
        return dlugosc;
    }

    public int getSzerokosc() {
        return szerokosc;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
    public boolean getCzyBylaKolizja(){
        return czyBylaKolizja;
    }

    public void setCzyBylaKolizja(boolean czyBylaKolizja) {
        this.czyBylaKolizja = czyBylaKolizja;
    }
}

