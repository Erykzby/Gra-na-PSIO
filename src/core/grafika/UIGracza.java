package core.grafika;

import javax.swing.*;
import java.awt.*;

public class UIGracza extends JPanel {
    private final JLabel HPGracza;

    public UIGracza(int hpgracza) {

        setLayout(new BorderLayout()); // potrzebne by mieć kontrolę nad tym gdzie będą się znajdowały poszczegółne elementy UI
        setOpaque(false); // przezroczystość ui
        JPanel dolnyPasek = new JPanel(new FlowLayout(FlowLayout.RIGHT, 30, 10)); // deklaracja paska z danymi, ustawienie go by dodawał dane (HP, ilość przeciwnokow itp) od lewej do prawej
        HPGracza = new JLabel(); //
        HPGracza.setFont(new Font("Arial", Font.BOLD, 20));
        dolnyPasek.add(HPGracza);
        dolnyPasek.setOpaque(false); // przezroczystość paska (tak, każdy element musi mieć to powiedziane osobno)
        add(dolnyPasek, BorderLayout.SOUTH); // dodanie ustawienie paska na dół ekranu
        aktualizuj(hpgracza);

    }

    public void aktualizuj(int hpgracza) {
        int g = hpgracza;
        HPGracza.setText("HP: " + g);
    }
}
