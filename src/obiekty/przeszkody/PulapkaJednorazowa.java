package obiekty.przeszkody;

import istoty.Gracz;

// po napotkaniu przeszkody ona aktywuje się jeden raz i po wyjściu usuwamy efekt
public interface PulapkaJednorazowa {
    void usunEfekt(Gracz gracz);
}
