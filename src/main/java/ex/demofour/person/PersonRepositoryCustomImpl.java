package ex.demofour.person;

import static ex.demofour.person.QPerson.*;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PersonRepositoryCustomImpl implements PersonRepositoryCustom {

    private final JPAQueryFactory query;

    @Override
    public Optional<Person> findByName(String name) {
        Person entity = query.selectFrom(person).where(person.name.eq(name)).fetchOne();
        return Optional.ofNullable(entity);
    }
}
