package nl.hu.bep2.casino.blackjack.domain.options;

import nl.hu.bep2.casino.blackjack.domain.main.Game;
import org.springframework.stereotype.Component;

@Component
public class Double implements Option {
    @Override
    public void useOption(Game game) {
        game.setBet(2 * game.getBet());
        game.getDealer().getCardFromDeck(game.getPlayer().getHand());
        game.setStanding(true);
        if (!game.isBust()) {
            game.getDealer().hitUnderSeventeen();
        }
        game.checkState();
    }
}
