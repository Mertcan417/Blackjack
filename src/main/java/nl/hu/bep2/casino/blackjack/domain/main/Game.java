package nl.hu.bep2.casino.blackjack.domain.main;

import com.fasterxml.jackson.annotation.JsonIgnore;
import nl.hu.bep2.casino.blackjack.domain.actors.Dealer;
import nl.hu.bep2.casino.blackjack.domain.actors.Hand;
import nl.hu.bep2.casino.blackjack.domain.actors.Player;
import nl.hu.bep2.casino.blackjack.domain.enums.State;
import nl.hu.bep2.casino.blackjack.domain.supplies.Card;
import nl.hu.bep2.casino.blackjack.domain.supplies.ManyDecks;
import org.hibernate.annotations.Cascade;
import org.springframework.stereotype.Component;

import javax.persistence.*;
import java.util.List;

import static nl.hu.bep2.casino.blackjack.domain.enums.State.*;

@Component
@Entity
public class Game {
    @Id
    @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    public State state;

    @OneToOne
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private ManyDecks manyDecks;

    @ManyToOne
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private Player player;

    @ManyToOne
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private Dealer dealer;

    private Long bet;

    private String username;

    private boolean isStanding = false;

    private int totalDecks;

    public Game() {
    }

    public Game createNewGame() {
        Game game = new Game();
        return game;
    }

    public void startGame(Long bet, String username, int totalDecks) {
        ManyDecks decks = new ManyDecks(totalDecks);
        this.manyDecks = decks;
        this.totalDecks = totalDecks;
        this.player = new Player(new Hand());
        this.dealer = new Dealer(decks, new Hand());
        this.bet = bet;
        this.username = username;
        this.dealer.dealCards(player.getHand());
        this.state = checkState();
    }

    @JsonIgnore
    public boolean isEndGame() {
        if (state != PLAYING) {
            return true;
        }
        return false;
    }

    @JsonIgnore
    public boolean isBlackjack() {
        if (player.getHandValue() == 21 && dealer.getHandValue() != 21 &&
                player.totalCards() == 2 && dealer.totalCards() == 2) {
            return true;
        }
        return false;
    }

    @JsonIgnore
    public boolean isSurrendered() {
        if (state == SURRENDERED && player.getHandValue() <= 21 && dealer.totalCards() == 2) {
            return true;
        }
        return false;
    }

    @JsonIgnore
    public boolean isBust() {
        if (player.getHandValue() > 21 && player.totalCards() > 2 && dealer.totalCards() == 2) {
            return true;
        } else if (isStanding && player.getHandValue() > 21 && player.totalCards() > 2 && dealer.totalCards() == 2) {
            return true;
        }
        return false;
    }

    public boolean underOrEqualsTwentyOne() {
        return player.getHandValue() <= 21 && dealer.getHandValue() <= 21;
    }

    public boolean equalCards() {
        return player.getHandValue() == dealer.getHandValue();
    }

    public boolean dealerMayNotHit() {
        return dealer.getHandValue() >= 17 && dealer.totalCards() == 2;
    }

    @JsonIgnore
    public boolean isPush() {
        if (isStanding && underOrEqualsTwentyOne() && equalCards() && (dealer.totalCards() > 2 || dealerMayNotHit())) {
            return true;
        } else if (dealer.getHandValue() == 21 && player.getHandValue() == 21 && player.totalCards() == 2 && dealer.totalCards() == 2) {
            return true;
        }
        return false;
    }

    @JsonIgnore
    public boolean isWon() {
        if (isStanding && player.getHandValue() <= 21 && (player.getHandValue() > dealer.getHandValue() || dealer.getHandValue() > 21) && (dealer.totalCards() > 2 || dealerMayNotHit())) {
            return true;
        }
        return false;
    }

    @JsonIgnore
    public boolean isLost() {
        if (isStanding && dealer.getHandValue() <= 21 && player.getHandValue() < dealer.getHandValue() && (dealer.totalCards() > 2 || dealerMayNotHit())) {
            return true;
        }
        return false;
    }

    public State checkState() {
        if (isBlackjack()) {
            setState(BLACKJACK);
        } else if (isSurrendered()) {
            setState(SURRENDERED);
        } else if (isBust()) {
            setState(BUST);
        } else if (isPush()) {
            setState(PUSH);
        } else if (isWon()) {
            setState(WON);
        } else if (isLost()) {
            setState(LOST);
        } else {
            setState(PLAYING);
        }
        return state;
    }

    //zie https://www.baeldung.com/java-switch
    public Long computeReward() {
        Long reward = switch (checkState()) {
            case SURRENDERED -> bet = Double.valueOf(bet * 0.5).longValue();
            case PUSH, PLAYING -> bet = bet * 1;
            case BLACKJACK -> bet = Double.valueOf(bet * 1.5).longValue();
            case WON -> bet = bet * 2;
            case BUST, LOST -> bet = bet * 0;
        };
        return reward;
    }

    public String getUsername() {
        return username;
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }

    public Long getId() {
        return id;
    }

    public Player getPlayer() {
        return player;
    }


    public List<Card> getDealerCards() {
        if(checkState() != PLAYING || isStanding){
            return dealer.getCards();
        }
        return dealer.showUpCard();
    }

    @JsonIgnore
    public Dealer getDealer() {
        return dealer;
    }

    public Long getBet() {
        return bet;
    }

    public void setBet(Long bet) {
        this.bet = bet;
    }

    public void setStanding(boolean standing) {
        isStanding = standing;
    }

    public int getTotalDecks() {
        return totalDecks;
    }

    @JsonIgnore
    public boolean isStanding() {
        return isStanding;
    }

}
