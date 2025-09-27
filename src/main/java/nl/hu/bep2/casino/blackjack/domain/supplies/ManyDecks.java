package nl.hu.bep2.casino.blackjack.domain.supplies;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
public class ManyDecks implements ChooseDeck, Serializable {
    @Id
    @Column(name = "id")
    @GeneratedValue
    private Long id;

    @OneToMany
    @Cascade(CascadeType.ALL)
    private List<Deck> decks;

    public ManyDecks(int i){
        this.decks = new ArrayList<Deck>();
        amountOfDecks(i);
    }

    public ManyDecks() {}

    public Long getId() {
        return id;
    }

    public List<Deck> getDecks() {
        return decks;
    }

    @Override
    public void amountOfDecks(int i) {
        for (int total = 0;total<i;total++){
            decks.add(new Deck());
        }
    }

    public Card getFirstCardOfChosenDeck(int i){
        return decks.get(i).getFirstCard();
    }

}
