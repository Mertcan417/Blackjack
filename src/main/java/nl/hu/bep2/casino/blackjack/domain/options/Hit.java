package nl.hu.bep2.casino.blackjack.domain.options;

import nl.hu.bep2.casino.blackjack.domain.main.Game;
import org.springframework.stereotype.Component;

@Component
public class Hit implements Option {
    @Override
    public void useOption(Game game) {
            game.getDealer().getCardFromDeck(game.getPlayer().getHand());
            game.checkState();
        }

}
