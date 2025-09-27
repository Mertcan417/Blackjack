package nl.hu.bep2.casino.blackjack.domain.actors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import nl.hu.bep2.casino.blackjack.domain.supplies.Card;
import nl.hu.bep2.casino.blackjack.domain.supplies.ManyDecks;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.springframework.stereotype.Component;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
@Entity
public class Dealer implements Actor {
    @Id
    @GeneratedValue
    private Long id;

    @OneToOne
    @Cascade(CascadeType.ALL)
    private Hand hand;

    @OneToOne
    @Cascade(CascadeType.ALL)
    private ManyDecks manyDecks;

    public Dealer() {
    }

    public Dealer(ManyDecks manyDecks, Hand hand) {
        this.manyDecks = manyDecks;
        this.hand = hand;
    }

    public void getCardFromDeck(Hand hand) {
        Random random = new Random();
        int chooseDeck = random.nextInt(manyDecks.getDecks().size());
        Card card = manyDecks.getFirstCardOfChosenDeck(chooseDeck);
        hand.addCard(card);
    }

    public void dealCards(Hand player) {
        getCardFromDeck(player);
        getCardFromDeck(hand);
        getCardFromDeck(player);
        getCardFromDeck(hand);
    }

    @JsonIgnore
    public int getHandValue() {
        return hand.getHandValue();
    }

    @JsonIgnore
    public int totalCards() {
        return hand.totalCards();
    }

    public void hitUnderSeventeen() {
        while (getHandValue() < 17) {
            getCardFromDeck(hand);
        }
    }

    public List<Card> showUpCard() {
        List<Card> showCards = new ArrayList<>();
        showCards.add(hand.getCards().get(0));
        return showCards;
    }

    public List<Card> getCards() {
        return hand.getCards();
    }

    @JsonIgnore
    public Hand getHand() {
        return hand;
    }
}

