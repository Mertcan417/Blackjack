package nl.hu.bep2.casino.blackjack.domain.actors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import nl.hu.bep2.casino.blackjack.domain.supplies.Card;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.springframework.stereotype.Component;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Component
@Entity
public class Hand implements Actor {

    @Id
    @GeneratedValue
    private Long id;

    @OneToMany
    @Cascade(CascadeType.ALL)
    private List<Card> cards;

    public Hand() {
        cards = new ArrayList<Card>();
    }

    public void addCard(Card card) {
        if (card.getNumericValue(card) == 11 && getHandValue() >= 11 && totalCards() >= 1) {
            card.setNumericValue(1);
            cards.add(card);
        }
        cards.add(card);
    }

    @JsonIgnore
    public int getHandValue() {
        //gegenereerd door intelliJ, doorloop de lijst, zet deze om naar integers en gebruik sum() voor het optellen
        int total = cards.stream().mapToInt(card -> card.getNumericValue(card)).sum();
        return total;
    }

    @JsonIgnore
    public List<Card> getCards() {
        return cards;
    }

    public int totalCards() {
        return cards.size();
    }

}
