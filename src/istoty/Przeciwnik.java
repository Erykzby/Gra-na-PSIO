package istoty;

import core.Settings;
import core.fizyka.Ruch;
import obiekty.bronie.Bron;

import java.awt.*;

public class Przeciwnik extends Istota {
    private final AIPrzeciwnika AI;
    private int licznikdokoncakroku = 0;
    private int licznikdokoncadrogi = 0;
    private int nrkroku = 0;
    private int ruchx; //kierunek ruchu jest mi potrzebny do animacji;
    private int ruchy;


    public Przeciwnik(int x, int y, int szerokosc, int wysokosc, int HP, Bron bron) {
        super(x, y, szerokosc, wysokosc, Settings.Gracz.PREDKOSC - 2, HP, bron);

        this.AI = new AIPrzeciwnika();
        this.AI.generujtrase();
    }

    public void setBron(Bron nowaBron) {
        this.bron = nowaBron;
        this.licznikKlatekDoStrzalu = 0;
    }

    @Override
    public Ruch pobierzNastepnyRuch() {
        Ruch r = new Ruch(
                AI.listakrokow.get(nrkroku).get(1) * predkosc, // zmiana po x dla kroku od AI
                AI.listakrokow.get(nrkroku).get(2) * predkosc // zmiana po y dla kroku od AI
        );

        licznikdokoncakroku++;
        licznikdokoncadrogi++;
        if (licznikdokoncakroku == AI.listakrokow.get(nrkroku).get(0)) {
            nrkroku++;
            licznikdokoncakroku = 0;
        }
        if (licznikdokoncadrogi == AI.getDlugoscwykonywaniadrogi()) {
            AI.generujtrase();
            licznikdokoncadrogi = 0;
            nrkroku = 0;
        }
        ruchx = r.deltaX;
        ruchy = r.deltaY;
        return r;
    }

    @Override
    public void rysuj(Graphics g) {
        // Tymczasowy prostokąt dla przeciwnika przed wstawieniem pixel arta
        g.setColor(Color.RED);
        g.fillRect(this.x, this.y, this.szerokosc, this.wysokosc);
        // tymczasowe wyswietlanie HP przeciwnika dla zobrazowaniassssssssa
        g.setColor(Color.BLACK);
        g.drawString("" + this.HP, (this.x + this.getSrodekX()) / 2, this.getSrodekY());
    }
}
