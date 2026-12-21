package core.fizyka;

import java.awt.Rectangle;

import core.Settings;
import istoty.Istota;

// Utility class do wprowadzania korekt ruchu. Przesłany obiekt Ruch jest modyfikowany bezpośrednio a nie zwracany
public class KorektorRuchu {
    private KorektorRuchu() {
    }

    // Sprawdzenie czy istota wykonując ruch nie wejdzie w hitbox drugiej i korekta
    public static void skorygujRuchWzgledemIstoty(Ruch ruch, Istota ruszajacySie, Istota przeszkoda) {
        if (ruszajacySie == przeszkoda) { // nie korygujemy kolizji istoty ze sobą
            return;
        }

        int x = ruszajacySie.getX();
        int y = ruszajacySie.getY();

        Rectangle hitbox1 = ruszajacySie.getHitbox();
        Rectangle hitbox2 = przeszkoda.getHitbox();

        hitbox1.setLocation(x + ruch.deltaX, y);
        if (hitbox1.intersects(hitbox2)) {
            ruch.deltaX = 0;
        }

        hitbox1.setLocation(x, y + ruch.deltaY);
        if (hitbox1.intersects(hitbox2)) {
            ruch.deltaY = 0;
        }

        hitbox1.setLocation(x, y);
    }

    // Sprawdzenie czy istota wykonując ruch nie wyjdzie poza mapę i korekta
    public static void skorygujRuchWzgledemMapy(Ruch ruch, Istota istota) {
        skorygujRuchPoOsiXWzgledemMapy(ruch, istota.getX(), istota.getSzerokosc());
        skorygujRuchPoOsiYWzgledemMapy(ruch, istota.getY(), istota.getWysokosc());
    }

    private static void skorygujRuchPoOsiXWzgledemMapy(Ruch ruch, int x, int szerokosc) {
        // z prawej
        if (x >= Settings.Mapa.SZEROKOSC - szerokosc && ruch.deltaX > 0) {
            ruch.deltaX = 0;
        }
        // z lewej
        if (x <= 0 && ruch.deltaX < 0) {
            ruch.deltaX = 0;
        }
    }

    private static void skorygujRuchPoOsiYWzgledemMapy(Ruch ruch, int y, int wysokosc) {
        // z góry
        if (y <= 0 && ruch.deltaY < 0) {
            ruch.deltaY = 0;
        }
        // z dołu
        if (y >= Settings.Mapa.WYSOKOSC - wysokosc && ruch.deltaY > 0) {
            ruch.deltaY = 0;
        }
    }
}
