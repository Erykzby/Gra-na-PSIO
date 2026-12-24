package core;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Snajperka;
import obiekty.przeszkody.Bloto;
import obiekty.przeszkody.Ciernie;
import obiekty.przeszkody.Przeszkoda;
import obiekty.przeszkody.StogSiana;

// Wzorzec projektowy prosta fabryka (statyczne metody wytwórcze)
public class Fabryka {
    private static final Random random = new Random();
    private static double mnoznik = 1; // po każdum poziomie mnożymy to na stałą w Settings, żeby przeciwnycy byli silniejsi

    public static Gracz stworzGracza() {
        return new Gracz(200, 200, new Pistolet());
    }

    public static List<Przeciwnik> stworzStrzelcow(int ilosc) {
        List<Przeciwnik> przeciwnicy = new ArrayList<Przeciwnik>();
        for (int i = 0; i < ilosc; i++) {
            przeciwnicy.add(stworzStrzelca());
        }

        return przeciwnicy;
    }

    public static List<Przeciwnik> stworzSnajperow(int ilosc) {
        List<Przeciwnik> przeciwnicy = new ArrayList<Przeciwnik>();
        for (int i = 0; i < ilosc; i++) {
            przeciwnicy.add(stworzSnajpera());
        }

        return przeciwnicy;
    }

    public static Przeciwnik stworzStrzelca() {
        return new Przeciwnik(
                400 + random.nextInt(1, 5) * 50,
                200 + random.nextInt(1, 5) * 50,
                Settings.Gunner.ROZMIAR,
                Settings.Gunner.ROZMIAR,
                (int) (10 * mnoznik),
                new Pistolet());
    }

    public static Przeciwnik stworzSnajpera() {
        return new Przeciwnik(
                400 + random.nextInt(1, 5) * 50,
                200 + random.nextInt(1, 5) * 50,
                Settings.Gunner.ROZMIAR,
                Settings.Gunner.ROZMIAR,
                (int) (15 * mnoznik),
                new Snajperka());
    }

    public static Przeszkoda stworzStogSiana(){
        return (Przeszkoda) new StogSiana(
                random.nextInt(1, 500),
                random.nextInt(1, 500)
        );
    }
    public static Przeszkoda stworzBloto(){
        return (Przeszkoda) new Bloto(
                random.nextInt(1, 500),
                random.nextInt(1, 500)
        );
    }

    public static Przeszkoda stworzCiernie(){
        return (Przeszkoda)  new Ciernie(
                random.nextInt(1, 500),
                random.nextInt(1, 500)
        );
    }

}
