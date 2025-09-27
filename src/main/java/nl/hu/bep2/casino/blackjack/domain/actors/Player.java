package nl.hu.bep2.casino.blackjack.domain.actors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import nl.hu.bep2.casino.blackjack.domain.supplies.Card;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.springframework.stereotype.Component;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import java.util.List;

@Component
@Entity
public class Player implements Actor {

    @Id
    @GeneratedValue
    private Long id;

    @OneToOne
    @Cascade(CascadeType.ALL)
    private Hand hand;

    public Player(Hand hand) {
        this.hand = hand;
    }

    public Player() {}

    @JsonIgnore
    public int totalCards() {
        return hand.totalCards();
    }

    @JsonIgnore
    public int getHandValue() {
        return hand.getHandValue();
    }

    public Hand getHand() {
        return hand;
    }

    public List<Card> getCards() {
        return hand.getCards();
    }
}
