package nl.hu.bep2.casino.blackjack.domain.options;

import org.springframework.stereotype.Component;

@Component
public class Movement {
    private Double optionDouble;
    private Hit optionHit;
    private Stand optionStand;
    private Surrender optionSurrender;

    public Movement() {}

    public Movement useMovement() {
        Movement movement = new Movement();
        return movement;
    }

    public void setOptions() {
        this.optionDouble = new Double();
        this.optionHit = new Hit();
        this.optionStand = new Stand();
        this.optionSurrender = new Surrender();
    }

    public Hit optionHit() {
        return optionHit;
    }

    public Double optionDouble() {
        return optionDouble;
    }

    public Stand optionStand() {
        return optionStand;
    }

    public Surrender optionSurrender() {
        return optionSurrender;
    }

}
