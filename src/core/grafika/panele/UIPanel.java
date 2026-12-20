package core.grafika.panele;

import javax.swing.*;
import java.awt.*;

public abstract class UIPanel extends JPanel {
    protected boolean czyAktywny;

    protected void zamknij(){
        this.czyAktywny = false;
    }
    protected void otworz(){
        this.czyAktywny = true;
    }

    public abstract void rysuj(Graphics2D g);

    public void sprawdzKlikniecie(int x, int y){}

}
