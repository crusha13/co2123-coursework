package co2123.gamestudio.repository;

import co2123.gamestudio.model.Studio;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface StudioRepository extends CrudRepository<Studio, Integer> {
    Optional<Studio> findByName(String name);
    List<Studio> findByNameContaining(String name);
    List<Studio> findByGamesTitleContaining(String name);
}
