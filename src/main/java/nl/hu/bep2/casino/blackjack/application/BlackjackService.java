package nl.hu.bep2.casino.blackjack.application;

import nl.hu.bep2.casino.blackjack.data.BlackjackRepository;
import nl.hu.bep2.casino.blackjack.domain.main.Game;
import nl.hu.bep2.casino.blackjack.domain.options.Movement;
import nl.hu.bep2.casino.chips.application.ChipsService;
import nl.hu.bep2.casino.chips.domain.exception.NegativeNumberException;
import nl.hu.bep2.casino.chips.domain.exception.NotEnoughChipsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

import static nl.hu.bep2.casino.blackjack.domain.enums.State.PLAYING;

@Transactional
@Service
public class BlackjackService {
    private final BlackjackRepository blackjackRepository;
    private final ChipsService chipsService;
    private Game game;
    private Movement movement;

    public BlackjackService(@Autowired BlackjackRepository bR, @Autowired ChipsService cS, @Autowired Game game, @Autowired Movement movement) {
        this.blackjackRepository = bR;
        this.chipsService = cS;
        this.game = game;
        this.movement = movement;
    }

    public Game startGame(String playerName, Long bet, int totalDecks) {
        if(totalDecks <= 0 || Integer.valueOf(totalDecks) == null){
            throw new NegativeNumberException("MISSING POSITIVE TOTALDECK NUMBER!");
        }
        game = game.createNewGame();
        movement = movement.useMovement();
        movement.setOptions();

        game.startGame(bet, playerName, totalDecks);
        chipsService.withdrawChips(playerName, bet);
        if (game.isEndGame()) {
            depositReward(playerName, game);
        }
        blackjackRepository.save(game);
        return game;
    }

    public Game hit(String playerName, Long gameId) {
        Game game = getPlayingGame(gameId);
        movement.optionHit().useOption(game);
        if (game.isEndGame()) {
            depositReward(playerName, game);
        }
        return game;
    }

    public Game stand(String playerName, Long gameId) {
        Game game = getPlayingGame(gameId);
        movement.optionStand().useOption(game);
        if (game.isEndGame()) {
            depositReward(playerName, game);
        }
        return game;
    }

    public Game doubleDown(String playerName, Long gameId) {
        try {
            Game game = getPlayingGame(gameId);
            chipsService.withdrawChips(playerName, game.getBet());
            movement.optionDouble().useOption(game);
            if (game.isEndGame()) {
                depositReward(playerName, game);
            }
            return game;
        } catch (NotEnoughChipsException exception) {
            throw new NotEnoughChipsException(exception.getMessage());
        }
    }

    public Game surrender(String playerName, Long gameId) {
        Game game = getPlayingGame(gameId);
        movement.optionSurrender().useOption(game);
        if (game.isEndGame()) {
            depositReward(playerName, game);
        }
        return game;
    }

    public List<Long> getAllPlayingGames(String playerName) {
        List<Game> games = blackjackRepository.findAllByUsername(playerName);
        List<Long> idOfAllPlayingGames = new ArrayList<>();
        games.forEach(game -> {
            if (!game.isEndGame()) {
                idOfAllPlayingGames.add(game.getId());
            }
        });
        return idOfAllPlayingGames;
    }

    public Game showGameInfo(Long gameId) {
        Game game = blackjackRepository.findById(gameId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return game;
    }

    public Game getPlayingGame(Long gameId) {
        //zie https://www.baeldung.com/java-optional-throw-exception
        Game game = blackjackRepository.findById(gameId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (game.getState() == PLAYING) {
            return game;
        }
        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }

    public void depositReward(String playerName, Game game) {
        chipsService.depositChips(playerName, game.computeReward());
        blackjackRepository.save(game);
    }
}
