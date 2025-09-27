package nl.hu.bep2.casino.blackjack.domain.options;


import nl.hu.bep2.casino.blackjack.domain.main.Game;


public interface Option {
    void useOption(Game game);
}
