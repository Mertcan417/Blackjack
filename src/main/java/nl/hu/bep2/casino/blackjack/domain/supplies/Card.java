package nl.hu.bep2.casino.blackjack.domain.supplies;

import nl.hu.bep2.casino.blackjack.domain.enums.Suit;
import nl.hu.bep2.casino.blackjack.domain.enums.Value;
import org.springframework.stereotype.Component;

import javax.persistence.*;
import java.io.Serializable;

@Component
@Entity
public class Card implements Serializable {

    @Id
    @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    private Suit suit;

    @Enumerated(EnumType.STRING)
    private Value value;

    private int numericValue;

    public Card(Suit suit, Value value) {
        this.value = value;
        this.suit = suit;
    }

    public Card() {}

    public int getNumericValue(Card card) {
        numericValue = card.value.numericValue;
        return numericValue;
    }

    public void setNumericValue(int value){
        this.numericValue = value;
    }

    public Value getValue() {
        return value;
    }

    public Suit getSuit() {
        return suit;
    }
}

