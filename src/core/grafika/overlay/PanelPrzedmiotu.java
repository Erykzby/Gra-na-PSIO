package core.grafika.overlay;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.*;

public class PanelPrzedmiotu extends JPanel {
    private final JLabel klawiszLabel, ikonaLabel, iloscLabel;
    private final int rozmiarIkony;
    private Timer animacjaTla;
    private Color kolorTla = null;

    protected PanelPrzedmiotu(String klawisz, ImageIcon ikona, int ilosc) {
        this.rozmiarIkony = ikona.getIconWidth();

        this.klawiszLabel = new JLabel(klawisz);
        this.klawiszLabel.setFont(new Font("Arial", Font.BOLD, rozmiarIkony / 3));
        this.klawiszLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, rozmiarIkony / 2, 0));
        super.add(this.klawiszLabel);

        this.ikonaLabel = new JLabel(ikona);
        super.add(this.ikonaLabel);

        this.iloscLabel = new JLabel("x" + ilosc);
        this.iloscLabel.setFont(new Font("Arial", Font.BOLD, (rozmiarIkony / 3) + 10));
        this.iloscLabel.setBorder(BorderFactory.createEmptyBorder(rozmiarIkony / 4, 0, 0, 0));
        super.add(this.iloscLabel);

        super.setOpaque(false);
    }

    protected void aktualizujIlosc(int ilosc) {
        this.iloscLabel.setText("x" + ilosc);
    }

    // animacja pokazująca graczowi że nie ma przedmiotu którego próbował użyć - chwilowe zmienienie tła
    protected void probaUzyciaBrakujacegoPrzedmiotu() {
        if (this.animacjaTla != null)
            this.animacjaTla.stop(); // zatrzymanie poprzedniej animacji przed zaczęciem kolejnej

        this.kolorTla = new Color(1, 0, 0, .55f); // prześwitujący czerwony
        this.animacjaTla = new Timer(300, _ -> this.kolorTla = null);
        this.animacjaTla.setRepeats(false);
        this.animacjaTla.start();

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (this.kolorTla != null)
            this.zmienKolorTla(g);
    }

    private void zmienKolorTla(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(this.kolorTla);
        g2.setComposite(AlphaComposite.SrcOver);
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.dispose();
    }
}
