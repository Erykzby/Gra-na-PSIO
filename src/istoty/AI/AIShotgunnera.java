package istoty.AI;

import core.Settings;

import java.util.ArrayList;
import java.util.Random;

public class AIShotgunnera extends AIPrzeciwnika{
    public static Random random = new Random();
    //AI działa na zasadzie generowania losowej listy poleceń ruchu (ścieżki) dla przeciwnika przez nastepne 5 sekund
    private static final int dlugoscwykonywaniadrogi = 300;
    private static final int mnoznikwykonywaniaczynnosci = 30;
    int pierwszastrefa = 200;
    int drugastrefa = pierwszastrefa+ 200;


    public AIShotgunnera() {
        super();
    }
    @Override
    public void generujtrase(int przeciwnikx,int  przeciwniky, int graczx, int graczy) {
        listakrokow.clear();
        int limitlosowania = 0;
        int maxliczbakrokow = dlugoscwykonywaniadrogi/mnoznikwykonywaniaczynnosci;
        while (limitlosowania < maxliczbakrokow ) {
            //każdy krok zawiera czas wykonywania w klatkach, kierunek ruchu po osi x oraz kierunek ruchu po osi y
            // na razie zrobilem by lista czynnosci nie wykraczala czasem poza dziesieciokrotnosc minimalnego czasu wykonywania czynnosci, potem moze dodam zmienne by mozna bylo to bardziej modyfikowac
            ArrayList krok = new ArrayList<Integer>();
            int dlugwykczynnosci = random.nextInt(1, 4);
            if(limitlosowania + dlugwykczynnosci > maxliczbakrokow) dlugwykczynnosci = maxliczbakrokow - limitlosowania;
            limitlosowania += dlugwykczynnosci;
            krok.add(dlugwykczynnosci * mnoznikwykonywaniaczynnosci);
            krok.add(random.nextInt(-1, 2));
            krok.add(random.nextInt(-1, 2));
            listakrokow.add(krok);
        }
        super.listakrokow = listakrokow;
    }
    @Override
    public void generujtrasezwykluczeniem(int kierunekx, int kieruneky, int przeciwnikx,int  przeciwniky, int graczx, int graczy){
        listakrokow.clear();
        int limitlosowania = 0;
        int maxliczbakrokow = dlugoscwykonywaniadrogi/mnoznikwykonywaniaczynnosci;
        int[] korektaStrefy1 = czywstrefie(przeciwnikx, przeciwniky, graczx, graczy, 1);
        int[] korektaStrefy2 = czywstrefie(przeciwnikx, przeciwniky, graczx, graczy, 2);
        if(korektaStrefy2[0] ==0 && korektaStrefy2[1] ==0 ){
            if(korektaStrefy1[0] != 0){
                if(-korektaStrefy1[0] == kierunekx) kierunekx = 2;
                else if(kierunekx == 0)kierunekx = korektaStrefy1[0];
            }
            if(korektaStrefy1[1] != 0){
                if(-korektaStrefy1[1] == kieruneky) kieruneky = 2;
                else if(kieruneky == 0)kieruneky = korektaStrefy1[1];
            }
        }
        while (limitlosowania < maxliczbakrokow ) {
            ArrayList krok = new ArrayList<Integer>();
            int dlugwykczynnosci = random.nextInt(1, 4);
            if(limitlosowania + dlugwykczynnosci > maxliczbakrokow) dlugwykczynnosci = maxliczbakrokow - limitlosowania;
            limitlosowania += dlugwykczynnosci;
            krok.add(dlugwykczynnosci * mnoznikwykonywaniaczynnosci);
            if(kierunekx == 1) {krok.add(random.nextInt(-1, 1));}
            else if(kierunekx == -1) {krok.add(random.nextInt(0, 2));}
            else if(kierunekx == 2){krok.add(0);}
            else {krok.add(random.nextInt(-1, 2));}
            if(kieruneky == 1) {krok.add(random.nextInt(-1, 1));}
            else if(kieruneky == -1) {krok.add(random.nextInt(0, 2));}
            else if(kieruneky == 2){krok.add(0);}
            else {krok.add(random.nextInt(-1, 2));}

            if(korektaStrefy2[0] !=0 || korektaStrefy2[1] !=0) {
                limitlosowania = 2;
                krok.set(0, 2 *mnoznikwykonywaniaczynnosci);

                if (kierunekx == -korektaStrefy2[0] && korektaStrefy2[0] != 0) krok.set(1, 0);
                else if (kierunekx != 2 && korektaStrefy2[0] != 0) krok.set(1, -korektaStrefy2[0]);

                if (kieruneky == -korektaStrefy2[1] && korektaStrefy2[1] != 0) krok.set(2, 0);
                else if (kieruneky != 2 && korektaStrefy2[1] != 0) krok.set(2, -korektaStrefy2[1]);

                korektaStrefy2[0] = 0;
                korektaStrefy2[1] = 0;
            }

            listakrokow.add(krok);
        }
    }
    @Override
    public int[] czywstrefie(int przeciwnikx, int przeciwniky, int graczx, int graczy, int ktorastrefa){
        int strefa = 0;
        if(ktorastrefa == 1)  strefa = pierwszastrefa;
        else strefa = drugastrefa;
        int[] srodekG = srodekpostaci(graczx, graczy, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR);
        int[] srodekP = srodekpostaci(przeciwnikx, przeciwniky, Settings.Shotgunner.ROZMIAR, Settings.Shotgunner.ROZMIAR);
        int[] korekta = {0,0};
        int[] odleglosc = {srodekP[0]- srodekG[0], srodekP[1]- srodekG[1]};
        if(Math.abs(odleglosc[1]) > strefa && Math.abs(odleglosc[0]) > strefa && odleglosc[0] > 0) korekta[0] = 1;
        else if(Math.abs(odleglosc[1]) > strefa && Math.abs(odleglosc[0]) > strefa && odleglosc[0] < 0) korekta[0] = -1;
        if(Math.abs(odleglosc[0]) > strefa && Math.abs(odleglosc[1]) > strefa && odleglosc[1] > 0) korekta[1] = 1;
        else if(Math.abs(odleglosc[0]) > strefa &&Math.abs(odleglosc[1]) > strefa && odleglosc[1] < 0) korekta[1] = -1;
        return korekta;
    }

    public int[] srodekpostaci(int x, int y, int szerokosc, int wysokosc){
        int[] srodek = {x + szerokosc/2,y+ wysokosc/2 };
        return srodek;
    }


    public int getDlugoscwykonywaniadrogi() {
        return dlugoscwykonywaniadrogi;
    }
}
