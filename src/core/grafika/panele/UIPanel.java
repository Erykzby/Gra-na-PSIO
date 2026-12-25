package core.grafika.panele;

import javax.swing.*;
import java.awt.*;

public abstract class UIPanel extends JPanel {
    protected boolean czyAktywny;

    public abstract void rysuj(Graphics2D g, int rozmiarEkranuX, int rozmiarEkranuY);

    public void sprawdzKlikniecie(int x, int y){}

}
