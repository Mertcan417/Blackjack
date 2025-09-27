package nl.hu.bep2.casino.blackjack.presentation.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

public class GameDTO {

    @NotNull
    public Long id;

    @Positive
    @NotNull
    public Long amount;

    @Positive
    @NotNull
    public int totaldecks;

}

