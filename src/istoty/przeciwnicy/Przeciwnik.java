package istoty.przeciwnicy;

import core.fizyka.Ruch;
import istoty.Istota;
import istoty.AI.AIPrzeciwnika;
import istoty.statystyki.Statystyki;
import obiekty.bronie.Bron;
import core.grafika.animacje.Animacje;
import java.awt.*;


public abstract class Przeciwnik extends Istota {
    private final AIPrzeciwnika AI;
    private final Animacje animacje;
    private int licznikdokoncakroku = 0;
    private int licznikdokoncadrogi = 0;
    private int nrkroku = 0;
    private int ruchx; //kierunek ruchu jest mi potrzebny do animacji;
    private int ruchy;
    private int graczx;
    private int graczy;
    private boolean czyKorekta = false;
    public final int nagrodaZaPokonanie;

    public Przeciwnik(int x, int y, int szerokosc, int wysokosc, Statystyki statystyki, Bron bron, AIPrzeciwnika ai, Animacje animacje, int nagrodaZaPokonanie) {
        super(x, y, szerokosc, wysokosc, statystyki, bron);

        this.AI = ai;
        this.animacje = animacje;
        this.nagrodaZaPokonanie = nagrodaZaPokonanie;
        AI.generujtrase(x, y, graczx, graczy);
    }

    public void setBron(Bron nowaBron) {
        this.bron = nowaBron;
        this.licznikKlatekDoStrzalu = 0;
    }

    @Override
    public Ruch pobierzNastepnyRuch() {
        int predkosc = this.statystyki.getPredkosc();
        Ruch r = new Ruch(
                AI.listakrokow.get(nrkroku).get(1) * predkosc, // zmiana po x dla kroku od AI
                AI.listakrokow.get(nrkroku).get(2) * predkosc // zmiana po y dla kroku od AI
        );

        licznikdokoncakroku++;
        licznikdokoncadrogi++;
        if(licznikdokoncadrogi%60 == 0) czyKorekta = false;
        if (licznikdokoncakroku == AI.listakrokow.get(nrkroku).get(0)) {
            nrkroku++;
            licznikdokoncakroku = 0;
        }
        if (licznikdokoncadrogi == AI.getDlugoscwykonywaniadrogi()) {
            AI.generujtrase(x, y, graczx, graczy);
            licznikdokoncadrogi = 0;
            nrkroku = 0;

        }
        ruchx = r.deltaX;
        ruchy = r.deltaY;
        return r;
    }
    public  void Generujtrasezwykluczeniem(int kierunekx, int kieruneky){
        AI.generujtrasezwykluczeniem(kierunekx, kieruneky,x, y, graczx, graczy);
        licznikdokoncakroku = 0;
        licznikdokoncadrogi = 0;
        nrkroku = 0;
        czyKorekta = true;
    }

    @Override
    public void rysuj(Graphics g) {

        animacje.rysuj(g, this.x, this.y, graczx, graczy, ruchx, ruchy);
    }
    public void pobierzPozycjeGracza(int x, int y){
        this.graczx = x;
        this.graczy = y;
    }
    public boolean getCzyKorekta(){return czyKorekta;}
    public AIPrzeciwnika getAI(){return AI;};

}
