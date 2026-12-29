package istoty;

import obiekty.bronie.Bron;
import obiekty.przedmioty.Ekwipunek;
import obiekty.przedmioty.TypPrzedmiotu;
import core.grafika.animacje.animacjegracza;
import istoty.statystyki.StatystykiBazowe;

import java.awt.*;
import java.awt.event.*;

import core.Settings;
import core.exceptions.OutOfItemException;
import core.fizyka.Ruch;

public class Gracz extends Istota implements KeyListener, MouseListener, MouseMotionListener, MouseWheelListener {
    public final Ekwipunek ekwipunek = new Ekwipunek();
    private boolean wGore, wDol, wLewo, wPrawo;
    private int myszX, myszY, rozmiarEkranuX, rozmiarEkranuY;
    private animacjegracza animacje;
     private double zoom = 2;

    public Gracz(int x, int y, Bron bron) {
        super(x, y, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, StatystykiBazowe.statystykiGracza(), bron);
        animacje = new animacjegracza();
    }


    @Override
    public Ruch pobierzNastepnyRuch() {
        Ruch r = new Ruch(0, 0);
        int predkosc = this.statystyki.getPredkosc();

        // na podstawie wciśniętych klawiszy policz zmianę położenia dla każdej współrzędnej
        if (wGore) {
            r.deltaY -= predkosc;
        }
        if (wDol) {
            r.deltaY += predkosc;
        }
        if (wPrawo) {
            r.deltaX += predkosc;
        }
        if (wLewo) {
            r.deltaX -= predkosc;
        }

        return r;
    }

    @Override
    public void rysuj(Graphics g) {
        animacje.rysuj(g, this.x , this.y ,  getKameraX(myszX), getKameraY(myszY), wGore, wDol, wLewo, wPrawo);
    }
    private int getKameraX(int ekranX) {
        return (int) ((ekranX - rozmiarEkranuX / 2.0) / zoom + this.getSrodekX());
    }

    private int getKameraY(int ekranY) {
        return (int) ((ekranY - rozmiarEkranuY / 2.0) / zoom + this.getSrodekY());
    }
    public double getZoom(){ return zoom;}
    public void aktualizujRozmiarEkranu(int rozmiarEkranuX, int rozmiarEkranuY){
        this.rozmiarEkranuX = rozmiarEkranuX;
        this.rozmiarEkranuY = rozmiarEkranuY;
    }

    public void dodajWalute(int ilosc) {
        this.ekwipunek.dodajWalute(ilosc);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int kod = e.getKeyCode();
        if (kod == KeyEvent.VK_W) this.wGore = true;
        if (kod == KeyEvent.VK_S) this.wDol = true;
        if (kod == KeyEvent.VK_D) this.wPrawo = true;
        if (kod == KeyEvent.VK_A) this.wLewo = true;

        // Używanie przedmiotu (1 - Leczący, 2 - Przyspieszający)
        this.uzyjPrzedmiotu(switch (kod) {
            case KeyEvent.VK_1 -> TypPrzedmiotu.LECZACY;
            case KeyEvent.VK_2 -> TypPrzedmiotu.PRZYSPIESZAJACY;
            default -> null;
        });
    }

    private void uzyjPrzedmiotu(TypPrzedmiotu typPrzedmiotu) {
        if (typPrzedmiotu == null)
            return;

        try {
            this.ekwipunek.uzyjPrzedmiotu(typPrzedmiotu, statystyki);
        } catch (OutOfItemException e) {
            System.out.println(e.typBrakujacegoPrzedmiotu);
            // TODO wyswietlenie informacji o braku przedmiotu, maybe animacja
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int kod = e.getKeyCode();
        if (kod == KeyEvent.VK_W) this.wGore = false;
        if (kod == KeyEvent.VK_S) this.wDol = false;
        if (kod == KeyEvent.VK_D) this.wPrawo = false;
        if (kod == KeyEvent.VK_A) this.wLewo = false;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {// Button 1 - lewy przycisk myszy

            this.sprobujWystrzelicPocisk(getKameraX(e.getX()), getKameraY(e.getY()));
        }
    }
    @Override
    public void mouseMoved(MouseEvent e ){
        myszX = e.getX() ;
        myszY = e.getY() ;
    }
    @Override
    public void mouseDragged(MouseEvent e){
        myszX = e.getX() ;
        myszY = e.getY() ;
    }
    public void mouseWheelMoved(MouseWheelEvent e){
        int kierunek = e.getWheelRotation();

        if(kierunek < 0){
            while(kierunek <0) {
                if (zoom <= 0.5) zoom = 0.5;
                else zoom +=0.1;
                kierunek++;
            }
        }
        else {
            while (kierunek > 0) {
                if (zoom >= 4) zoom = 4;
                else zoom -=0.1;
                kierunek--;

            }
        }
    }

    // Niepotrzebne nam, ale wymagane przez implementację interfejsu
    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }
}
