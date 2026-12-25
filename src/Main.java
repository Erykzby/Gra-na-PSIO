import core.grafika.Ekran;

import javax.swing.*;
import java.awt.*;

public class Main {
    void main() {
        System.setProperty("sun.java2d.opengl", "true"); //To w 90% eliminuje stuttering
        JFrame window = new JFrame("Mateusz");//Tworzenie okna gry
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//Konieczna linia, żeby po zamknięciu okna program na pewno się skończył

        Ekran ekran = new Ekran();

        window.add(ekran);//Wstawianie panelu do okna
        window.pack();//Dopasowanie wymiarów po wyjściu z fullscreen
        window.setLocationRelativeTo(null);//Wyśrodkowanie okna na środku ekranu
        window.setExtendedState(JFrame.MAXIMIZED_BOTH); // okno domyślnie ustawia się na fulscreen, mozna już je resizować
        window.setVisible(true);//Okno widoczne dla użytkownika (domyślnie jest ukryte)

    }
}