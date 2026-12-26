package istoty.AI;

import java.util.ArrayList;
import java.util.Random;

public class AIGunnera extends AIPrzeciwnika{
    public static Random random = new Random();
    //AI działa na zasadzie generowania losowej listy poleceń ruchu (ścieżki) dla przeciwnika przez nastepne 5 sekund
    private static final int dlugoscwykonywaniadrogi = 300;
    private static final int mnoznikwykonywaniaczynnosci = 30;

    public AIGunnera() {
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
    public void generujtrasezwykluczeniem(int kierunekx, int kieruneky,int przeciwnikx,int  przeciwniky, int graczx, int graczy){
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
            if(kierunekx == 1) {krok.add(random.nextInt(-1, 1));}
            else if(kierunekx == -1) {krok.add(random.nextInt(0, 2));}
            else if(kierunekx == 2){krok.add(0);}
            else {krok.add(random.nextInt(-1, 2));}
            if(kieruneky == 1) {krok.add(random.nextInt(-1, 1));}
            else if(kieruneky == -1) {krok.add(random.nextInt(0, 2));}
            else if(kieruneky == 2){krok.add(0);}
            else {krok.add(random.nextInt(-1, 2));}
            listakrokow.add(krok);
        }
        super.listakrokow = listakrokow;
    }
    @Override
    public int[] czywstrefie(int przeciwnikx, int przeciwniky, int graczx, int graczy, int ktorastrefa){
        int[] korekta = {0,0};
        return korekta;
    }


    public int getDlugoscwykonywaniadrogi() {
        return dlugoscwykonywaniadrogi;
    }
}
