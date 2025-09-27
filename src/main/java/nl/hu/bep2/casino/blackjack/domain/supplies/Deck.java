package nl.hu.bep2.casino.blackjack.domain.supplies;

import nl.hu.bep2.casino.blackjack.domain.enums.Suit;
import nl.hu.bep2.casino.blackjack.domain.enums.Value;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.springframework.stereotype.Component;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
@Entity
public class Deck implements Serializable,ChooseDeck {

    @Id
    @GeneratedValue
    private Long id;

    @OneToMany
    @Cascade(CascadeType.ALL)
    private List<Card> cards;


    public Deck(){
        amountOfDecks(1);
    }

    @Override
    public void amountOfDecks(int i) {
        for (int total = 0;total<i;total++){
            this.cards = new ArrayList<Card>();
            createFullDeck();
            shuffleDeck();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void createFullDeck() {
        for (Suit cardSuit : Suit.values()) {
            for (Value cardValue : Value.values()) {
                Card card = new Card(cardSuit, cardValue);
                this.cards.add(card);
            }
        }
    }

    //zie https://stackoverflow.com/questions/39557701/shuffle-a-deck-of-cards-in-java
    public void shuffleDeck() {
        Collections.shuffle(this.cards);
    }

    public Card getFirstCard() {
        Card card = this.cards.get(0);
        this.cards.remove(card);
        return card;
    }

}
