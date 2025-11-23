package ex.demofour.person;

import java.util.Optional;

public interface PersonRepositoryCustom {

    Optional<Person> findByName(String name);
}
