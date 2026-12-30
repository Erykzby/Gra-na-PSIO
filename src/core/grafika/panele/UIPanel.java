package core.grafika.panele;

import javax.swing.*;
import java.awt.*;
//wzorzec projektowy stan
public interface UIPanel {
    void rysuj(Graphics2D g, int rozmiarEkranuX, int rozmiarEkranuY);
    void sprawdzKlikniecie(int x, int y);

}
