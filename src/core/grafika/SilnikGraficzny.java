package core.grafika;

import core.grafika.panele.UIPanel;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class SilnikGraficzny {
    private Map<String, UIPanel> panele = new HashMap<>();
    private UIPanel aktualnyPanel;

    public void dodajPanel(String nazwa, UIPanel panel) {
        panele.put(nazwa, panel);
        if (aktualnyPanel == null) {
            aktualnyPanel = panel;
        }
    }

    public void zmienPanel(String nazwa) {
        UIPanel nowy = panele.get(nazwa);
        if (nowy != null) {
            aktualnyPanel = nowy;
        }
    }

    public void rysuj(Graphics2D g, int rozmiarEkranuX, int rozmiarEkranuY) {
        if (aktualnyPanel != null) {
            aktualnyPanel.rysuj(g, rozmiarEkranuX, rozmiarEkranuY);
        }
    }

    public UIPanel getAktualnyPanel() {
        return aktualnyPanel;
    }

    public void klik(int x, int y) {
        if (aktualnyPanel != null) {
            aktualnyPanel.sprawdzKlikniecie(x, y);
        }
    }
}