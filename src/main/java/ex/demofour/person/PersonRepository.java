package ex.demofour.person;

import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<@NonNull Person, @NonNull Long>, PersonRepositoryCustom {

}
