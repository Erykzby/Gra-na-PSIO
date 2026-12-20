package core;

import java.util.Random;
import java.util.ArrayList;

import istoty.Gracz;
import istoty.Przeciwnik;
import obiekty.bronie.Pistolet;
import obiekty.bronie.Snajperka;

public class KonstruktorIstot {
    private static double mnoznik = 1; //po każdum poziomie mnożymy to na stałą w Settings, żeby przeciwnycy byli silniejsi
    public static Gracz stworzGracza(){
        Gracz gracz = new Gracz(200, 200, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP, new Pistolet());
        return gracz;
    }
    public static ArrayList<Przeciwnik> stworzStrzelca(int ilosc){
        ArrayList<Przeciwnik> przeciwnicy = new ArrayList<Przeciwnik>();
        Random random = new Random();
        for (int i = 0; i < ilosc; i++){
            przeciwnicy.add(new Przeciwnik(
                    400 + random.nextInt(1, 5) * 50,
                    200 + random.nextInt(1, 5) * 50,
                    Settings.Gunner.ROZMIAR,
                    Settings.Gunner.ROZMIAR,
                    (int) (10 * mnoznik),
                    new Pistolet(),
                    10
            ));

        }
        return przeciwnicy;
    }

    public static ArrayList<Przeciwnik> stworzSnajpera(int ilosc){
        ArrayList<Przeciwnik> przeciwnicy = new ArrayList<Przeciwnik>();
        Random random = new Random();
        for (int i = 0; i < ilosc; i++){
            przeciwnicy.add(new Przeciwnik(
                    400 + random.nextInt(1, 5) * 50,
                    200 + random.nextInt(1, 5) * 50,
                    Settings.Gunner.ROZMIAR,
                    Settings.Gunner.ROZMIAR,
                    (int) (15 * mnoznik),
                    new Snajperka(),
                    10
            ));
        }
        return przeciwnicy;
    }

}
