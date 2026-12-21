package core;
import core.grafika.SilnikGraficzny;
import istoty.Gracz;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Mysz extends MouseAdapter {
    private SilnikGraficzny silnik;

    public Mysz(SilnikGraficzny silnik) {
        this.silnik = silnik;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        silnik.klik(e.getX(), e.getY());
    }

}
