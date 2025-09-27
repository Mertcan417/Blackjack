package nl.hu.bep2.casino.blackjack.presentation.controller;


import nl.hu.bep2.casino.blackjack.application.BlackjackService;
import nl.hu.bep2.casino.blackjack.domain.main.Game;
import nl.hu.bep2.casino.blackjack.presentation.dto.GameDTO;
import nl.hu.bep2.casino.chips.domain.exception.NegativeNumberException;
import nl.hu.bep2.casino.chips.domain.exception.NotEnoughChipsException;
import nl.hu.bep2.casino.security.domain.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/blackjack")
public class BlackjackController {
    private final BlackjackService service;

    public BlackjackController(BlackjackService service) {
        this.service = service;
    }

    @PostMapping("/start")
    public Game start(Authentication authentication, @RequestBody GameDTO game) {
        try {
            UserProfile profile = (UserProfile) authentication.getPrincipal();
            return service.startGame(profile.getUsername(), game.amount, game.totaldecks);
        } catch (NegativeNumberException | AuthenticationException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        } catch (NotEnoughChipsException exception) {
            throw new ResponseStatusException(HttpStatus.PAYMENT_REQUIRED, exception.getMessage());
        }
    }

    @PostMapping("/hit")
    public Game hit(Authentication authentication, @RequestBody GameDTO game) {
        try {
            UserProfile profile = (UserProfile) authentication.getPrincipal();
            return service.hit(profile.getUsername(), game.id);
        } catch (NegativeNumberException | AuthenticationException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        }
    }

    @PostMapping("/double")
    public Game doubleDown(Authentication authentication, @RequestBody GameDTO game) {
        try {
            UserProfile profile = (UserProfile) authentication.getPrincipal();
            return service.doubleDown(profile.getUsername(), game.id);
        } catch (NegativeNumberException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        } catch (AuthenticationException exception) {
            throw new ResponseStatusException(HttpStatus.NETWORK_AUTHENTICATION_REQUIRED, exception.getMessage());
        } catch (NotEnoughChipsException exception) {
            throw new ResponseStatusException(HttpStatus.PAYMENT_REQUIRED, exception.getMessage());
        }
    }

    @PostMapping("/stand")
    public Game stand(Authentication authentication, @RequestBody GameDTO game) {
        try {
            UserProfile profile = (UserProfile) authentication.getPrincipal();
            return service.stand(profile.getUsername(), game.id);
        } catch (NegativeNumberException | AuthenticationException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        }
    }

    @PostMapping("/surrender")
    public Game surrender(Authentication authentication, @RequestBody GameDTO game) {
        try {
            UserProfile profile = (UserProfile) authentication.getPrincipal();
            return service.surrender(profile.getUsername(), game.id);
        } catch (NegativeNumberException | AuthenticationException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        }
    }

    @GetMapping("/gamelist")
    public List<Long> allActiveGames(Authentication authentication) {
        try {
            UserProfile profile = (UserProfile) authentication.getPrincipal();
            return service.getAllPlayingGames(profile.getUsername());
        } catch (AuthenticationException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        }
    }

    @GetMapping("/gameinfo")
    public Game gameInfo(@RequestBody GameDTO game) {
        try {
            return service.showGameInfo(game.id);
        } catch (NegativeNumberException | NullPointerException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        }
    }
}
