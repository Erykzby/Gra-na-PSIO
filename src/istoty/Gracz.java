package istoty;

import obiekty.bronie.Bron;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import core.Settings;
import core.fizyka.Ruch;

public class Gracz extends Istota implements KeyListener, MouseListener {
    private boolean wGore, wDol, wLewo, wPrawo;

    public Gracz(int x, int y, Bron bron) {
        super(x, y, Settings.Gracz.ROZMIAR, Settings.Gracz.ROZMIAR, Settings.Gracz.PREDKOSC, Settings.Gracz.MAX_HP, bron);
    }

    @Override
    public Ruch pobierzNastepnyRuch() {
        Ruch r = new Ruch(0, 0);

        // na podstawie wciśniętych klawiszy policz zmianę położenia dla każdej współrzędnej
        if (wGore) {
            r.deltaY -= this.predkosc;
        }
        if (wDol) {
            r.deltaY += this.predkosc;
        }
        if (wPrawo) {
            r.deltaX += this.predkosc;
        }
        if (wLewo) {
            r.deltaX -= this.predkosc;
        }

        return r;
    }

    @Override
    public void rysuj(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(this.x, this.y, this.szerokosc, this.wysokosc);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int kod = e.getKeyCode();
        if (kod == KeyEvent.VK_W) this.wGore = true;
        if (kod == KeyEvent.VK_S) this.wDol = true;
        if (kod == KeyEvent.VK_D) this.wPrawo = true;
        if (kod == KeyEvent.VK_A) this.wLewo = true;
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
            this.sprobujWystrzelicPocisk(e.getX(), e.getY());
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
