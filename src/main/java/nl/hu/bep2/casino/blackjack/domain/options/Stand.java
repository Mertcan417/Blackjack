package nl.hu.bep2.casino.blackjack.domain.options;

import nl.hu.bep2.casino.blackjack.domain.main.Game;
import org.springframework.stereotype.Component;

@Component
public class Stand implements Option {
    @Override
    public void useOption(Game game) {
        game.setStanding(true);
        game.getDealer().hitUnderSeventeen();
        game.checkState();
    }
}
