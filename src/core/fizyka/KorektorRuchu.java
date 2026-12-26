package core.fizyka;

import java.awt.Rectangle;

import core.Settings;
import istoty.Istota;

// Utility class do wprowadzania korekt ruchu. Przesłany obiekt Ruch jest modyfikowany bezpośrednio a nie zwracany
public class KorektorRuchu {

    private KorektorRuchu() {
    }

    // Sprawdzenie czy istota wykonując ruch nie wejdzie w hitbox drugiej i korekta
    public static int[] skorygujRuchWzgledemIstoty(Ruch ruch, Istota ruszajacySie, Istota przeszkoda) {
        int[] blokada = {0,0};
        if (ruszajacySie == przeszkoda) { // nie korygujemy kolizji istoty ze sobą
            return blokada;
        }

        int x = ruszajacySie.getX();
        int y = ruszajacySie.getY();

        Rectangle hitbox1 = ruszajacySie.getHitbox();
        Rectangle hitbox2 = przeszkoda.getHitbox();

        hitbox1.setLocation(x + ruch.deltaX, y);
        if (hitbox1.intersects(hitbox2)) {
            if(ruch.deltaX > 0) blokada[0] = 1;
            else blokada[0] = -1;
            ruch.deltaX = 0;
        }

        hitbox1.setLocation(x, y + ruch.deltaY);
        if (hitbox1.intersects(hitbox2)) {
            if(ruch.deltaY > 0) blokada[1] = 1;
            else blokada[1] = -1;
            ruch.deltaY = 0;
        }

        hitbox1.setLocation(x, y);
        return blokada;
    }

    // Sprawdzenie czy istota wykonując ruch nie wyjdzie poza mapę i korekta
    public static int[] skorygujRuchWzgledemMapy(Ruch ruch, Istota istota) {
        int[] blokada = {0,0};
        blokada[0] = skorygujRuchPoOsiXWzgledemMapy(ruch, istota.getX(), istota.getSzerokosc());
        blokada[1] =skorygujRuchPoOsiYWzgledemMapy(ruch, istota.getY(), istota.getWysokosc());
        return blokada;
    }

    private static int skorygujRuchPoOsiXWzgledemMapy(Ruch ruch, int x, int szerokosc) {
        int blokadaX = 0;
        // z prawej
        if (x >= Settings.Mapa.SZEROKOSC - szerokosc && ruch.deltaX > 0) {
            ruch.deltaX = 0;
            blokadaX = 1;

        }
        // z lewej
        if (x <= 0 && ruch.deltaX < 0) {
            ruch.deltaX = 0;
            blokadaX = -1;
        }
        return blokadaX;
    }

    private static int skorygujRuchPoOsiYWzgledemMapy(Ruch ruch, int y, int wysokosc) {
        int blokadaY = 0;
        // z góry
        if (y <= 0 && ruch.deltaY < 0) {
            ruch.deltaY = 0;
            blokadaY = -1;
        }
        // z dołu
        if (y >= Settings.Mapa.WYSOKOSC - wysokosc && ruch.deltaY > 0) {
            ruch.deltaY = 0;
            blokadaY = 1;
        }
        return blokadaY;
    }
}
