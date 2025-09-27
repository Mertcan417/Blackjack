package nl.hu.bep2.casino.blackjack.domain.options;

import nl.hu.bep2.casino.blackjack.domain.main.Game;
import org.springframework.stereotype.Component;

import static nl.hu.bep2.casino.blackjack.domain.enums.State.SURRENDERED;

@Component
public class Surrender implements Option {
    @Override
    public void useOption(Game game) {
            game.setState(SURRENDERED);
            game.checkState();
        }
    }

