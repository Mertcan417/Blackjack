package nl.hu.bep2.casino.blackjack.data;

import nl.hu.bep2.casino.blackjack.domain.main.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlackjackRepository extends JpaRepository<Game,Long> {
    Optional<Game> findById(Long id);

    List<Game> findAllByUsername(String username);
    <S extends Game> S save(S s);



    //pas in de game return type van movements (hit etc) aan naar type Game
    //je moet werken met een game id, niet met username. je moet meerdere games kunnen runnen.
}
